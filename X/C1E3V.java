package X;

import O.O;
import X.C1E3X;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.bytedance.speech.speechengine.SpeechEngineGenerator;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.1E3V, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1E3V<T extends C1E3X> {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public final AtomicInteger LIZIZ;
    public volatile String LIZJ;
    public final SpeechEngine LIZLLL;
    public volatile boolean LJ;
    public T LJFF;

    public boolean LIZ() {
        return LIZLLL();
    }

    public final boolean LIZLLL() {
        int i = this.LIZIZ.get();
        if (i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final void LJIIIIZZ() {
        if (!this.LJ) {
            return;
        }
        this.LIZLLL.sendDirective(2001, "");
    }

    public final boolean LJII() {
        Room value;
        InterfaceC1162204Zt<Room> room;
        Room value2;
        InterfaceC1162204Zt<Room> room2;
        if (!this.LJ) {
            return false;
        }
        LJIIIIZZ();
        this.LIZIZ.set(2);
        int iSendDirective = this.LIZLLL.sendDirective(1000, "");
        if (iSendDirective == 0) {
            LJ("start engine success");
            String engineName = this.LIZ;
            Intrinsics.checkNotNullParameter(engineName, "engineName");
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null) {
                value2 = room2.getValue();
            } else {
                value2 = null;
            }
            C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(InteractivityMonitor.Event.SpeechEngineStart, value2, null);
            c944720aaBLIZ.LJIILIIL(0);
            c944720aaBLIZ.LJIILJJIL("start engine success");
            c944720aaBLIZ.LJ("engine_name", engineName);
            c944720aaBLIZ.LIZ().LIZ();
            return LIZLLL();
        }
        this.LIZIZ.set(1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start engine failed. code=");
        sb.append(iSendDirective);
        LJFF(StringBuilderCache.release(sb));
        String engineName2 = this.LIZ;
        Intrinsics.checkNotNullParameter(engineName2, "engineName");
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        C944720aaB c944720aaBLIZ2 = InteractivityMonitor.LIZ(InteractivityMonitor.Event.SpeechEngineStart, value, null);
        c944720aaBLIZ2.LJIILIIL(iSendDirective);
        c944720aaBLIZ2.LJIILJJIL("start engine failed");
        c944720aaBLIZ2.LJ("engine_name", engineName2);
        c944720aaBLIZ2.LIZ().LIZ();
        return false;
    }

    public C1E3V(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = new AtomicInteger(0);
        SpeechEngine speechEngineGenerator = SpeechEngineGenerator.getInstance();
        Intrinsics.checkNotNullExpressionValue(speechEngineGenerator, "getInstance(...)");
        this.LIZLLL = speechEngineGenerator;
    }

    public final void LJ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(": ");
        sb.append(info);
        C1950207dh.LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJFF(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(": ");
        sb.append(info);
        C1950207dh.LIZ(StringBuilderCache.release(sb));
    }

    public static File LIZJ(String str) {
        boolean z;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C442650HHg.LIZ())) == null) {
            return null;
        }
        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, str);
        if (!file.exists()) {
            try {
                file.mkdir();
                return file;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.asr.eng.bas69", "gdirinfil3", "java/lang/Exception", ProfileManager.VERSION);
                C1950207dh.LIZIZ(O.C("create dir ", file.getPath(), " failed"), e);
                return null;
            }
        }
        return file;
    }

    public final void LIZIZ(byte[] bArr, Integer num) {
        int length;
        String str;
        if (bArr != null && this.LJ && LIZ()) {
            if (num != null) {
                length = num.intValue();
            } else {
                length = bArr.length;
            }
            int iFeedAudio = this.LIZLLL.feedAudio(bArr, length);
            if (iFeedAudio != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("feed audio error. ret=");
                sb.append(iFeedAudio);
                sb.append(" state=");
                int i = this.LIZIZ.get();
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    str = "unknown";
                                } else {
                                    str = "stopping";
                                }
                            } else {
                                str = "running";
                            }
                        } else {
                            str = "starting";
                        }
                    } else {
                        str = "idle";
                    }
                } else {
                    str = "invalid";
                }
                sb.append(str);
                LJFF(StringBuilderCache.release(sb));
            }
        }
    }

    public void LJI(int i, byte[] data) {
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(data, "data");
        Room value = null;
        switch (i) {
            case 1001:
                String str = new String(data, Charsets.UTF_8);
                this.LIZJ = str;
                this.LIZIZ.set(3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" on engine start. req=");
                sb.append(str);
                LJ(StringBuilderCache.release(sb));
                T t2 = this.LJFF;
                if (t2 != null) {
                    t2.onStart(str);
                    break;
                }
                break;
            case 1002:
                String str2 = new String(data, Charsets.UTF_8);
                this.LIZIZ.set(1);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZ);
                sb2.append(" on engine stop. reqId=");
                sb2.append(str2);
                LJ(StringBuilderCache.release(sb2));
                T t3 = this.LJFF;
                if (t3 != null) {
                    t3.onStop(str2);
                }
                this.LIZJ = null;
                break;
            case 1003:
                try {
                    C1E3W c1e3w = (C1E3W) GsonHelper.get().fromJson(new String(data, Charsets.UTF_8), C1E3W.class);
                    if (c1e3w != null) {
                        this.LIZIZ.set(4);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.LIZ);
                        sb3.append(" on engine error. ");
                        sb3.append(GsonProtectorUtils.toJson(GsonHelper.get(), c1e3w));
                        LJFF(StringBuilderCache.release(sb3));
                        T t4 = this.LJFF;
                        if (t4 != null) {
                            t4.LIZJ(c1e3w);
                        }
                        String engineName = this.LIZ;
                        int iLIZ = c1e3w.LIZ();
                        String strLIZIZ = c1e3w.LIZIZ();
                        String strLIZJ = c1e3w.LIZJ();
                        Intrinsics.checkNotNullParameter(engineName, "engineName");
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                            value = room.getValue();
                        }
                        C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(InteractivityMonitor.Event.SpeechEngineError, value, strLIZJ);
                        c944720aaBLIZ.LJIILIIL(iLIZ);
                        c944720aaBLIZ.LJIILJJIL(strLIZIZ);
                        c944720aaBLIZ.LJ("engine_name", engineName);
                        c944720aaBLIZ.LIZ().LIZ();
                        break;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.asr.eng.bas69", "ger", "java/lang/Exception", ProfileManager.VERSION);
                    SafetyGuard.ensureNotReachHere("AnchorAsr get engine error failed", null, e);
                    return;
                }
                break;
        }
    }
}
