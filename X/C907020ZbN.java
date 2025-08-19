package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907020ZbN<T> implements Observer<T> {
    public static final boolean e = ((PlayerOptimizeConfig) LivePlayerService.INSTANCE.getConfig(PlayerOptimizeConfig.class)).getPlayerLoggerSimplify();
    public final InterfaceC905600ZXv a;
    public final LiveData<T> b;
    public final String c;
    public final Observer<? super T> d;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(T t2) throws Exception {
        String name = this.d.getClass().getName();
        try {
            if (!e) {
                InterfaceC905600ZXv interfaceC905600ZXv = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.c);
                sb.append('(');
                sb.append(this.b.getValue());
                sb.append(") value change ; notify ");
                sb.append(name);
                sb.append(' ');
                interfaceC905600ZXv.logPlayerClientEventHub(StringBuilderCache.release(sb), null);
            }
            this.d.onChanged(t2);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.pl.log58", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC905600ZXv interfaceC905600ZXv2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LoggerObserver onChanged exception : ");
            sb2.append(e2.getMessage());
            interfaceC905600ZXv2.logPlayerClientEventHub(StringBuilderCache.release(sb2), null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            throw e2;
        }
    }

    public C907020ZbN(InterfaceC905600ZXv logger, LiveData<T> liveData, String eventName, Observer<? super T> wrapperObserver) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(wrapperObserver, "wrapperObserver");
        this.a = logger;
        this.b = liveData;
        this.c = eventName;
        this.d = wrapperObserver;
    }
}
