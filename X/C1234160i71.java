package X;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.network.observer.NetworkState;
import com.ss.android.ugc.network.observer.NetworkStateDetector;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS964S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i71, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234160i71 implements C1DRZ {
    public final InterfaceC1234150i70 LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final Function2<NetworkState, HashMap<String, HashMap<String, Object>>, Unit> LJI;
    public final Function1<HashMap<String, Object>, Unit> LJII;

    @Override // X.C1DRZ
    public final void LIZIZ() {
        this.LIZIZ = false;
    }

    @Override // X.C1DRZ
    public final void LIZ() {
        LJ();
    }

    public final void LIZJ() {
        try {
            this.LIZJ = LIZLLL();
            this.LIZLLL = System.currentTimeMillis();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.mus.net5.mus42", "rest", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final long LIZLLL() {
        String simpleName;
        ConcurrentHashMap<Long, C980360bVf> concurrentHashMap = NetworkStateDetector.LIZ;
        C980350bVe c980350bVe = new C980350bVe(new String[]{"114.114.114.114:80", "aweme-eagle-hl.snssdk.com:443", "www.baidu.com:443"});
        Activity currentActivity = IMusicExternalServiceKt.LIZ().LIZ().getCurrentActivity();
        if (currentActivity != null) {
            simpleName = currentActivity.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        return NetworkStateDetector.LIZ(c980350bVe, new C980390bVi(simpleName, ""), this.LJI, this.LJII);
    }

    public final void LJ() {
        try {
            this.LJ = true;
            this.LJFF = true;
            ConcurrentHashMap<Long, C980360bVf> concurrentHashMap = NetworkStateDetector.LIZ;
            NetworkStateDetector.LIZIZ(this.LIZJ);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.mus.net5.mus42", "des", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public C1234160i71(C1234180i73 detectorCallBack) {
        Intrinsics.checkNotNullParameter(detectorCallBack, "detectorCallBack");
        this.LIZ = detectorCallBack;
        this.LIZIZ = true;
        this.LIZJ = -1L;
        this.LIZLLL = -1L;
        this.LJI = new ALambdaS964S0100000_27(this, 3);
        this.LJII = new ALambdaS911S0100000_27(this, 79);
    }
}
