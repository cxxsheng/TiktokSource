package X;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioMessageUpdateOptSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioLogicApi;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;

/* renamed from: X.0vYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1751090vYm implements InterfaceC1751530vZU {
    public final C1833610xhs LIZ;
    public final InterfaceC1751530vZU LIZIZ;
    public final List<Message> LIZJ;
    public Message LIZLLL;
    public Message LJ;
    public final HashMap<String, C1751290vZ6> LJFF;
    public boolean LJI;
    public WeakReference<AudioLogicApi> LJII;
    public final boolean LJIIIIZZ;
    public final List<Long> LJIIIZ;
    public final Lazy LJIIJ;
    public final C1751120vYp LJIIJJI;

    public final void LJ() {
        this.LIZ.LJIIL();
    }

    public final Message LIZJ() {
        if (this.LJI) {
            this.LJI = false;
            return null;
        }
        Message message = this.LJ;
        if (message == null) {
            return null;
        }
        List<Message> list = this.LIZJ;
        Intrinsics.checkNotNull(message);
        int iIndexOf = ((ArrayList) list).indexOf(message);
        if (iIndexOf >= 0 && iIndexOf < ((ArrayList) this.LIZJ).size()) {
            for (int i = iIndexOf - 1; -1 < i; i--) {
                Message message2 = (Message) ((ArrayList) this.LIZJ).get(i);
                if (C1746570vRU.LIZ(message2)) {
                    return message2;
                }
            }
        }
        return null;
    }

    public final void LIZLLL(String str) {
        if (!TextUtils.isEmpty(str) && this.LJFF.containsKey(str)) {
            TypeIntrinsics.asMutableMap(this.LJFF).remove(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1751290vZ6 LIZIZ(java.lang.String r3) {
        /*
            r2 = this;
            r1 = 0
            if (r3 != 0) goto L4
            return r1
        L4:
            com.bytedance.im.core.model.Message r0 = r2.LJ
            if (r0 == 0) goto L33
            java.lang.String r0 = r0.getUuid()
        Lc:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L20
            com.bytedance.im.core.model.Message r0 = r2.LIZLLL
            if (r0 == 0) goto L31
            java.lang.String r0 = r0.getUuid()
        L1a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L35
        L20:
            java.util.HashMap<java.lang.String, X.0vZ6> r0 = r2.LJFF
            boolean r0 = r0.containsKey(r3)
            if (r0 == 0) goto L35
            java.util.HashMap<java.lang.String, X.0vZ6> r0 = r2.LJFF
            java.lang.Object r0 = r0.get(r3)
            X.0vZ6 r0 = (X.C1751290vZ6) r0
            return r0
        L31:
            r0 = r1
            goto L1a
        L33:
            r0 = r1
            goto Lc
        L35:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1751090vYm.LIZIZ(java.lang.String):X.0vZ6");
    }

    @Override // X.InterfaceC1751530vZU
    public final void LIZ(C1751290vZ6 c1751290vZ6) throws JSONException {
        String uuid;
        if (c1751290vZ6 == null) {
        }
        String audioContentType = "audio";
        switch (C1751200vYx.LIZ[c1751290vZ6.LIZJ.ordinal()]) {
            case 1:
            case 2:
                this.LIZIZ.LIZ(c1751290vZ6);
                break;
            case 3:
                String str = c1751290vZ6.LIZIZ;
                Message message = this.LIZLLL;
                if (message != null) {
                    uuid = message.getUuid();
                } else {
                    uuid = null;
                }
                c1751290vZ6.LJFF = Intrinsics.areEqual(str, uuid);
                this.LIZIZ.LIZ(c1751290vZ6);
                Message message2 = this.LIZLLL;
                if (message2 == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lastTryDownMessage == null msgId = ");
                    sb.append(c1751290vZ6.LIZIZ);
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                    String str2 = c1751290vZ6.LIZIZ;
                    HashMap<String, C1752320val> map = C1752310vak.LIZ;
                    if (map.containsKey(str2)) {
                        TypeIntrinsics.asMutableMap(map).remove(str2);
                    }
                    LIZLLL(c1751290vZ6.LIZIZ);
                    break;
                } else if (Intrinsics.areEqual(c1751290vZ6.LIZIZ, message2.getUuid())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("play Message msgId = ");
                    sb2.append(c1751290vZ6.LIZIZ);
                    IMLog.i(StringBuilderCache.release(sb2));
                    LJII(this.LIZLLL, true, "download", false);
                    this.LIZLLL = null;
                    C1752310vak.LIZ(c1751290vZ6.LIZIZ, true);
                    break;
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("filePath.isNullOrEmpty() or lastTryDownMessage == null msgId = ");
                    sb3.append(c1751290vZ6.LIZIZ);
                    IMLog.i(StringBuilderCache.release(sb3));
                    String str3 = c1751290vZ6.LIZIZ;
                    HashMap<String, C1752320val> map2 = C1752310vak.LIZ;
                    if (map2.containsKey(str3)) {
                        TypeIntrinsics.asMutableMap(map2).remove(str3);
                    }
                    LIZLLL(c1751290vZ6.LIZIZ);
                    break;
                }
            case 4:
                this.LIZIZ.LIZ(c1751290vZ6);
                LIZLLL(c1751290vZ6.LIZIZ);
                this.LIZLLL = null;
                C1752310vak.LIZIZ(c1751290vZ6.LIZIZ, c1751290vZ6.LJI);
                C1752310vak.LJFF(c1751290vZ6.LIZIZ, "audio", false);
                break;
            case 5:
            case 6:
                this.LIZIZ.LIZ(c1751290vZ6);
                break;
            case 7:
                this.LIZIZ.LIZ(c1751290vZ6);
                Message message3 = this.LJ;
                if (message3 != null) {
                    C1746570vRU.LJI(message3, true);
                }
                C1752310vak.LIZJ(c1751290vZ6.LIZIZ);
                C1752310vak.LJFF(c1751290vZ6.LIZIZ, "audio", true);
                break;
            case 8:
                this.LIZIZ.LIZ(c1751290vZ6);
                break;
            case 9:
                this.LIZIZ.LIZ(c1751290vZ6);
                break;
            case 10:
                this.LIZIZ.LIZ(c1751290vZ6);
                LIZLLL(c1751290vZ6.LIZIZ);
                this.LJ = null;
                break;
            case 11:
                C1752310vak.LIZIZ(c1751290vZ6.LIZIZ, c1751290vZ6.LJI);
                C1752310vak.LJFF(c1751290vZ6.LIZIZ, "audio", false);
                this.LIZIZ.LIZ(c1751290vZ6);
                LIZLLL(c1751290vZ6.LIZIZ);
                this.LJ = null;
                break;
            case 12:
                this.LIZIZ.LIZ(c1751290vZ6);
                LIZLLL(c1751290vZ6.LIZIZ);
                Message message4 = this.LJ;
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", "chat");
                if (message4 != null && message4.getContentObj() != null && (message4.getContentObj() instanceof AudioContent)) {
                    AudioContent audioContent = (AudioContent) message4.getContentObj();
                    if (audioContent.isAINewVoice()) {
                        c1849320y7D.LJIL(1, "is_ai");
                        if (audioContent.getAudioContentType() != null) {
                            audioContentType = audioContent.getAudioContentType();
                        }
                        c1849320y7D.LJJIFFI("ai_message_type", audioContentType);
                    }
                }
                C1866710yZG.LJFF("audio_message_play_finish", c1849320y7D.builder());
                Message messageLIZJ = LIZJ();
                if (messageLIZJ != null) {
                    LJII(messageLIZJ, false, "onCompletion", true);
                    break;
                } else {
                    this.LJ = null;
                    this.LIZ.LJIIJJI("onCompletion no next");
                    break;
                }
                break;
        }
    }

    public final void LJI(String from, boolean z) {
        String uuid;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopPlaying from = ");
        sb.append(from);
        sb.append(" isOnStop = ");
        sb.append(z);
        sb.append(" msgId = ");
        Message message = this.LJ;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        IMLog.i(StringBuilderCache.release(sb));
        this.LIZLLL = null;
        this.LJ = null;
        this.LIZ.LJIILL(from, z);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0vYp] */
    public C1751090vYm(C1833610xhs playManager, C1751170vYu callback) {
        Intrinsics.checkNotNullParameter(playManager, "playManager");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = playManager;
        this.LIZIZ = callback;
        this.LIZJ = new ArrayList();
        this.LJFF = new HashMap<>();
        this.LJIIIIZZ = ABIMAudioMessageUpdateOptSetting.LIZ();
        this.LJIIIZ = new ArrayList();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 98));
        this.LJIIJJI = new SensorEventListener() { // from class: X.0vYp
            @Override // android.hardware.SensorEventListener
            public final void onAccuracyChanged(Sensor sensor, int i) {
            }

            /* JADX WARN: Removed duplicated region for block: B:80:0x012d  */
            @Override // android.hardware.SensorEventListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSensorChanged(android.hardware.SensorEvent r15) {
                /*
                    Method dump skipped, instructions count: 422
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1751120vYp.onSensorChanged(android.hardware.SensorEvent):void");
            }
        };
    }

    public final void LJFF(Message message, float f) {
        long j;
        Intrinsics.checkNotNullParameter(message, "message");
        this.LJ = message;
        this.LIZLLL = null;
        C1751270vZ4 c1751270vZ4 = new C1751270vZ4(C1751490vZQ.LIZ, message.getUuid());
        c1751270vZ4.LIZJ().LIZ = C1746570vRU.LJ(message);
        Object contentObj = message.getContentObj();
        if (contentObj instanceof AudioContent) {
            j = ((AudioContent) contentObj).duration;
        } else {
            AudioContent audioContentLIZJ = C577340Mdt.LIZJ(message);
            if (audioContentLIZJ != null) {
                j = audioContentLIZJ.duration;
            } else {
                j = 0;
            }
        }
        c1751270vZ4.LIZJ().LIZIZ = Long.valueOf(j);
        c1751270vZ4.LIZJ().LIZLLL = f;
        c1751270vZ4.LIZIZ("seekToPlay");
        C1751290vZ6 c1751290vZ6LIZ = c1751270vZ4.LIZ();
        String str = c1751290vZ6LIZ.LIZIZ;
        if (str != null) {
            this.LJFF.put(str, c1751290vZ6LIZ);
        }
        this.LIZ.LJIIIIZZ(c1751290vZ6LIZ);
    }

    public final void LJII(Message message, boolean z, String from, boolean z2) {
        long j;
        AudioContent audioContent;
        Intrinsics.checkNotNullParameter(from, "from");
        if (message == null) {
            return;
        }
        if (this.LJIIIIZZ) {
            if (((ArrayList) this.LJIIIZ).contains(Long.valueOf(message.getMsgId()))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("msg is recalled, msgId = ");
                sb.append(message.getMsgId());
                IMLog.i(StringBuilderCache.release(sb));
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("play from = ");
        sb2.append(from);
        sb2.append(" downComplete = ");
        sb2.append(z);
        sb2.append(" msgId = ");
        sb2.append(message.getUuid());
        IMLog.i(StringBuilderCache.release(sb2));
        if (Intrinsics.areEqual(message, this.LJ)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("from = ");
            sb3.append(from);
            sb3.append(" down = ");
            sb3.append(z);
            sb3.append(" msgId = ");
            sb3.append(message.getUuid());
            LJI(StringBuilderCache.release(sb3), false);
            return;
        }
        if (this.LIZ.LIZLLL()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("isPlaying from = ");
            sb4.append(from);
            sb4.append(" down = ");
            sb4.append(z);
            sb4.append(" msgId = ");
            sb4.append(message.getUuid());
            LJI(StringBuilderCache.release(sb4), false);
        }
        if (!z) {
            C1752310vak.LJ(message.getUuid());
        }
        File fileLJ = C1746570vRU.LJ(message);
        if (z2) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("event_type", "play");
            Object contentObj = message.getContentObj();
            if ((contentObj instanceof AudioContent) && (audioContent = (AudioContent) contentObj) != null && audioContent.isAINewVoice()) {
                c1849320y7D.LJIL(1, "is_ai");
                String str = audioContent.audioContentType;
                if (str == null) {
                    str = "audio";
                }
                c1849320y7D.LJJIFFI("ai_message_type", str);
            }
            C1866710yZG.LJFF("audio_message_play", c1849320y7D.builder());
        }
        if (fileLJ == null) {
            this.LIZLLL = message;
            this.LJ = null;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("play with audioFile null from=");
            sb5.append(from);
            sb5.append(" downComplete=");
            sb5.append(z);
            sb5.append(" msgId=");
            sb5.append(message.getUuid());
            IMLog.i(StringBuilderCache.release(sb5));
            C1751270vZ4 c1751270vZ4 = new C1751270vZ4(C1751490vZQ.LIZ, message.getUuid());
            AudioPlayStatus status = AudioPlayStatus.DOWN_START;
            Intrinsics.checkNotNullParameter(status, "status");
            C1751290vZ6 c1751290vZ6 = c1751270vZ4.LIZIZ;
            c1751290vZ6.getClass();
            c1751290vZ6.LIZJ = status;
            c1751270vZ4.LIZIZ(from);
            final C1751290vZ6 c1751290vZ6LIZ = c1751270vZ4.LIZ();
            String str2 = c1751290vZ6LIZ.LIZIZ;
            if (str2 != null) {
                this.LJFF.put(str2, c1751290vZ6LIZ);
            }
            LIZ(c1751290vZ6LIZ);
            C1746440vRH.LJ().LIZLLL(message, new InterfaceC1746370vRA(c1751290vZ6LIZ) { // from class: X.0vYw
                public final C1751290vZ6 a;

                @Override // X.InterfaceC1746370vRA
                public final void LIZJ(C558620Lon c558620Lon) throws JSONException {
                    C1751090vYm c1751090vYm = this.b;
                    C1751290vZ6 c1751290vZ62 = this.a;
                    if (c1751290vZ62 != null) {
                        c1751290vZ62.LIZ(AudioPlayStatus.DOWN_ERROR);
                    } else {
                        c1751290vZ62 = null;
                    }
                    c1751090vYm.LIZ(c1751290vZ62);
                }

                @Override // X.InterfaceC1746370vRA
                public final void LIZIZ(double d) throws JSONException {
                    String str3;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("msgId = ");
                    C1751290vZ6 c1751290vZ62 = this.a;
                    C1751290vZ6 c1751290vZ63 = null;
                    if (c1751290vZ62 != null) {
                        str3 = c1751290vZ62.LIZIZ;
                    } else {
                        str3 = null;
                    }
                    sb6.append(str3);
                    sb6.append(", percent = ");
                    sb6.append(d);
                    IMLog.i(StringBuilderCache.release(sb6));
                    C1751290vZ6 c1751290vZ64 = this.a;
                    C1751090vYm c1751090vYm = this.b;
                    if (c1751290vZ64 != null) {
                        c1751290vZ64.LIZ(AudioPlayStatus.DOWN_PROGRESS);
                        c1751290vZ63 = c1751290vZ64;
                    }
                    c1751090vYm.LIZ(c1751290vZ63);
                }

                {
                    this.a = c1751290vZ6LIZ;
                }

                @Override // X.InterfaceC1746370vRA
                public final void onSuccess(String str3, UrlModel urlModel) throws JSONException {
                    boolean z3;
                    if (str3 != null && str3.length() != 0) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    C1751290vZ6 c1751290vZ62 = null;
                    if (z3) {
                        C1751290vZ6 c1751290vZ63 = this.a;
                        if (c1751290vZ63 != null) {
                            C558610Lom c558610Lom = new C558610Lom(4);
                            c558610Lom.LIZ(-29L);
                            C558620Lon c558620Lon = c558610Lom.LIZ;
                            c558620Lon.LIZLLL = "AudioDownloadCallback";
                            c1751290vZ63.LJI = c558620Lon;
                        }
                        C1751090vYm c1751090vYm = this.b;
                        C1751290vZ6 c1751290vZ64 = this.a;
                        if (c1751290vZ64 != null) {
                            c1751290vZ64.LIZ(AudioPlayStatus.DOWN_ERROR);
                            c1751290vZ62 = c1751290vZ64;
                        }
                        c1751090vYm.LIZ(c1751290vZ62);
                        return;
                    }
                    C1751090vYm c1751090vYm2 = this.b;
                    C1751290vZ6 c1751290vZ65 = this.a;
                    if (c1751290vZ65 != null) {
                        c1751290vZ65.LIZ(AudioPlayStatus.DOWN_COMPLETE);
                        c1751290vZ62 = c1751290vZ65;
                    }
                    c1751090vYm2.LIZ(c1751290vZ62);
                }
            }, "AudioPlayHelper.tryPlay");
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("realPlay msgId = ");
        sb6.append(message.getUuid());
        sb6.append(" from = ");
        sb6.append(from);
        IMLog.i(StringBuilderCache.release(sb6));
        C1752310vak.LIZLLL(message.getUuid());
        C1751270vZ4 c1751270vZ42 = new C1751270vZ4(C1751490vZQ.LIZ, message.getUuid());
        c1751270vZ42.LIZJ().LIZ = fileLJ;
        Object contentObj2 = message.getContentObj();
        if (contentObj2 instanceof AudioContent) {
            j = ((AudioContent) contentObj2).duration;
        } else {
            AudioContent audioContentLIZJ = C577340Mdt.LIZJ(message);
            if (audioContentLIZJ != null) {
                j = audioContentLIZJ.duration;
            } else {
                j = 0;
            }
        }
        c1751270vZ42.LIZJ().LIZIZ = Long.valueOf(j);
        c1751270vZ42.LIZJ().LIZLLL = 0.0f;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("realPlay from = ");
        sb7.append(from);
        c1751270vZ42.LIZIZ(StringBuilderCache.release(sb7));
        C1751290vZ6 c1751290vZ6LIZ2 = c1751270vZ42.LIZ();
        String str3 = c1751290vZ6LIZ2.LIZIZ;
        if (str3 != null) {
            this.LJFF.put(str3, c1751290vZ6LIZ2);
        }
        this.LIZ.LJIIIIZZ(c1751290vZ6LIZ2);
        this.LJ = message;
        this.LIZLLL = null;
    }
}
