package X;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.privacy.av.api.AudioAndVideoException;
import com.bytedance.android.live.core.privacy.av.api.PrivacyConfig;
import com.bytedance.android.live.core.privacy.av.impl.AudioAndVideoCallbackSystemImpl;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ohe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487510ohe implements InterfaceC1487440ohX, InterfaceC1487570ohk {
    public static int LJIIIIZZ = -1;
    public final InterfaceC1487550ohi LIZ;
    public final InterfaceC1448940nhR LIZIZ;
    public final PrivacyConfig LIZJ;
    public final AtomicInteger LIZLLL;
    public final Map<Integer, List<Integer>> LJ;
    public final List<C1487530ohg> LJFF;
    public final Map<Integer, String> LJI;
    public final TransmitHandler LJII;

    @Override // X.InterfaceC1487570ohk
    public final void LIZ() {
        TransmitHandler transmitHandler = this.LJII;
        AsyncStackHandler.sendMessageAtFrontOfQueue(transmitHandler, Message.obtain(transmitHandler, 2, new C1487580ohl(-1)));
    }

    @Override // X.InterfaceC1487570ohk
    public final void LJ() {
        TransmitHandler transmitHandler = this.LJII;
        AsyncStackHandler.sendMessageAtFrontOfQueue(transmitHandler, Message.obtain(transmitHandler, 1, new C1487580ohl(-1)));
    }

    @Override // X.InterfaceC1487440ohX
    public final void LJI() {
        int i;
        if (LiveInfraSettingKeys.LIVE_AV_PRIVACY_DETECT_SYS_AUDIO_OPT.getValue().booleanValue() && (i = LJIIIIZZ) > -1) {
            LIZJ(i);
            LJIIIIZZ = -1;
        }
    }

    @Override // X.InterfaceC1487570ohk
    public final void LJLJLJ() {
        TransmitHandler transmitHandler = this.LJII;
        AsyncStackHandler.sendMessageAtFrontOfQueue(transmitHandler, Message.obtain(transmitHandler, 3, new C1487580ohl(-1)));
    }

    @Override // X.InterfaceC1487570ohk
    public final void LJLJLLL() {
        TransmitHandler transmitHandler = this.LJII;
        AsyncStackHandler.sendMessageAtFrontOfQueue(transmitHandler, Message.obtain(transmitHandler, 4, new C1487580ohl(-1)));
    }

    @Override // X.InterfaceC1487440ohX
    public final void LIZJ(int i) {
        TransmitHandler transmitHandler = this.LJII;
        AsyncStackHandler.sendMessageAtFrontOfQueue(transmitHandler, Message.obtain(transmitHandler, 5, new C1487580ohl(i)));
    }

    public C1487510ohe(C1487480ohb checker, AudioAndVideoCallbackSystemImpl systemCallback, PrivacyConfig privacyConfig) {
        Intrinsics.checkNotNullParameter(checker, "checker");
        Intrinsics.checkNotNullParameter(systemCallback, "systemCallback");
        Intrinsics.checkNotNullParameter(privacyConfig, "privacyConfig");
        this.LIZ = checker;
        this.LIZIZ = systemCallback;
        this.LIZJ = privacyConfig;
        this.LIZLLL = new AtomicInteger(1);
        this.LJ = new ConcurrentHashMap();
        this.LJFF = new CopyOnWriteArrayList();
        this.LJI = MapsKt__MapsKt.mapOf(new Pair(4, "audio_open"), new Pair(1, "audio_release"), new Pair(2, "video_release"), new Pair(3, "video_open"));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0ohf
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ(message);
                    StackCarrier.restore();
                    return false;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            public final void LIZ(Message it) {
                C1487530ohg c1487530ohg;
                boolean zLIZ;
                int i;
                C1487580ohl c1487580ohl;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.obj instanceof C1487580ohl) {
                    Iterator it2 = ((CopyOnWriteArrayList) this.a.LJFF).iterator();
                    while (it2.hasNext()) {
                        C1487530ohg c1487530ohg2 = (C1487530ohg) it2.next();
                        if (c1487530ohg2.LJI == it.what) {
                            c1487530ohg2.LJII = true;
                        }
                        Object obj = it.obj;
                        if ((obj instanceof C1487580ohl) && (c1487580ohl = (C1487580ohl) obj) != null) {
                            i = c1487580ohl.LIZ;
                        } else {
                            i = -1;
                        }
                        if (c1487530ohg2.LIZ != i) {
                            List list = (List) ((ConcurrentHashMap) this.a.LJ).get(Integer.valueOf(i));
                            if (list == null || !list.contains(Integer.valueOf(c1487530ohg2.LIZ))) {
                            }
                        }
                        c1487530ohg2.LJII = true;
                    }
                }
                Object obj2 = it.obj;
                if ((obj2 instanceof C1487530ohg) && (c1487530ohg = (C1487530ohg) obj2) != null) {
                    ((CopyOnWriteArrayList) this.a.LJFF).remove(c1487530ohg);
                    int i2 = it.what;
                    String str = c1487530ohg.LIZIZ;
                    String str2 = c1487530ohg.LIZJ;
                    C1451820nm5 c1451820nm5 = c1487530ohg.LJFF;
                    Map<String, String> map = c1487530ohg.LIZLLL;
                    InterfaceC1448940nhR interfaceC1448940nhR = c1487530ohg.LJ;
                    String str3 = this.a.LJI.get(Integer.valueOf(i2));
                    if (str3 == null) {
                        str3 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                    }
                    if (c1487530ohg.LJII) {
                        interfaceC1448940nhR.LIZJ(str, str2, str3, map, c1451820nm5);
                        this.a.LIZIZ.LIZJ(str, str2, str3, map, c1451820nm5);
                        return;
                    }
                    List<String> listLIZJ = this.a.LIZJ.LIZJ();
                    if (listLIZJ != null && listLIZJ.contains(str)) {
                        interfaceC1448940nhR.LIZJ(str, str2, str3, map, c1451820nm5);
                        this.a.LIZIZ.LIZJ(str, str2, str3, map, c1451820nm5);
                        return;
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 == 4) {
                                    zLIZ = this.a.LIZ.LIZLLL(c1451820nm5.LIZIZ());
                                }
                                interfaceC1448940nhR.LIZLLL(str, str2, str3, map, c1451820nm5);
                                this.a.LIZIZ.LIZLLL(str, str2, str3, map, c1451820nm5);
                            }
                            zLIZ = this.a.LIZ.LIZIZ(c1451820nm5.LIZIZ());
                        } else {
                            zLIZ = this.a.LIZ.LIZJ(c1451820nm5.LIZIZ());
                        }
                    } else {
                        zLIZ = this.a.LIZ.LIZ(c1451820nm5.LIZIZ());
                    }
                    if (!zLIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append('-');
                        sb.append(str2);
                        sb.append('-');
                        sb.append(str3);
                        sb.append(" check failed");
                        AudioAndVideoException audioAndVideoException = new AudioAndVideoException(StringBuilderCache.release(sb));
                        interfaceC1448940nhR.LIZ(str, str2, str3, map, c1451820nm5, audioAndVideoException);
                        this.a.LIZIZ.LIZ(str, str2, str3, map, c1451820nm5, audioAndVideoException);
                        return;
                    }
                    interfaceC1448940nhR.LIZLLL(str, str2, str3, map, c1451820nm5);
                    this.a.LIZIZ.LIZLLL(str, str2, str3, map, c1451820nm5);
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "AudioAndVideoEnsureImpl_<init>_handler");
        this.LJII = transmitHandler;
    }

    @Override // X.InterfaceC1487440ohX
    public final int LIZIZ(String biz, String sense, Map<String, String> params, InterfaceC1448940nhR callback, C1451820nm5 config) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        int andIncrement = this.LIZLLL.getAndIncrement();
        config.LIZJ = andIncrement;
        int iLJFF = LJFF(biz, sense, params, callback, config);
        int iLIZLLL = LIZLLL(biz, sense, params, callback, config);
        ((ConcurrentHashMap) this.LJ).put(Integer.valueOf(andIncrement), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(iLJFF), Integer.valueOf(iLIZLLL)}));
        return andIncrement;
    }

    @Override // X.InterfaceC1487440ohX
    public final int LIZLLL(String biz, String sense, Map<String, String> params, InterfaceC1448940nhR callback, C1451820nm5 config) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        int andIncrement = this.LIZLLL.getAndIncrement();
        if (config.LIZJ < 0) {
            config.LIZJ = andIncrement;
        }
        C1487530ohg c1487530ohg = new C1487530ohg(andIncrement, biz, sense, params, callback, config, 2);
        Message messageObtain = Message.obtain(this.LJII, 2, c1487530ohg);
        ((CopyOnWriteArrayList) this.LJFF).add(c1487530ohg);
        if (config.LIZ() <= 0) {
            iLIZ = this.LIZJ.LIZ();
        } else {
            iLIZ = config.LIZ();
        }
        this.LJII.sendMessageDelayed(messageObtain, iLIZ);
        callback.LIZIZ(biz, sense, "video_release", params, config);
        this.LIZIZ.LIZIZ(biz, sense, "video_release", params, config);
        return andIncrement;
    }

    @Override // X.InterfaceC1487440ohX
    public final int LJFF(String biz, String sense, Map<String, String> params, InterfaceC1448940nhR callback, C1451820nm5 config) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        int andIncrement = this.LIZLLL.getAndIncrement();
        if (config.LIZJ < 0) {
            config.LIZJ = andIncrement;
        }
        if (config.LIZIZ()) {
            LJIIIIZZ = andIncrement;
        }
        C1487530ohg c1487530ohg = new C1487530ohg(andIncrement, biz, sense, params, callback, config, 1);
        Message messageObtain = Message.obtain(this.LJII, 1, c1487530ohg);
        ((CopyOnWriteArrayList) this.LJFF).add(c1487530ohg);
        if (config.LIZ() <= 0) {
            iLIZ = this.LIZJ.LIZ();
        } else {
            iLIZ = config.LIZ();
        }
        this.LJII.sendMessageDelayed(messageObtain, iLIZ);
        callback.LIZIZ(biz, sense, "audio_release", params, config);
        this.LIZIZ.LIZIZ(biz, sense, "audio_release", params, config);
        return andIncrement;
    }
}
