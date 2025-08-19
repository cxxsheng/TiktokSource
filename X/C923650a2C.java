package X;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a2C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923650a2C {
    public final int LIZ;
    public final int LIZIZ;
    public final Pair<Float, Float> LIZJ;
    public float LIZLLL;
    public float LJ;
    public int LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public final HashMap<String, String> LJIIJ;
    public boolean LJIIJJI;
    public final long LJIIL;
    public final VelocityTracker LJIILIIL;

    public final String toString() {
        String string = this.LJIIJ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LIZ(int i) {
        this.LJIIJ.put("respond", String.valueOf(i));
        this.LJIIJ.put("actionDuration", String.valueOf(System.currentTimeMillis() - this.LJIIL));
    }

    public C923650a2C(MotionEvent ev, int i, int i2, int i3, int i4) {
        InterfaceC912590ZkM featureManager;
        Integer num;
        int y;
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = new Pair<>(Float.valueOf(ev.getX()), Float.valueOf(ev.getY()));
        this.LIZLLL = ev.getX();
        this.LJ = ev.getY();
        this.LJFF = -1;
        this.LJI = -1.0f;
        this.LJII = -1.0f;
        this.LJIIIIZZ = -1.0f;
        this.LJIIIZ = -1.0f;
        HashMap<String, String> map = new HashMap<>();
        this.LJIIJ = map;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJIIL = jCurrentTimeMillis;
        VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
        Intrinsics.checkNotNullExpressionValue(velocityTrackerObtain, "obtain(...)");
        this.LJIILIIL = velocityTrackerObtain;
        velocityTrackerObtain.addMovement(ev);
        map.put("respond", ProfileManager.VERSION);
        map.put("timestamp", String.valueOf(jCurrentTimeMillis));
        map.put("respond", ProfileManager.VERSION);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ev.getX());
        sb.append(';');
        sb.append(ev.getY());
        map.put("downEv", StringBuilderCache.release(sb));
        if (i3 > 3 && i4 > 6 && ev.getX() < i3 && ev.getY() < i4 && 1 <= (y = (((int) (ev.getY() / (i4 / 6))) * 3) + ((int) (ev.getX() / (i3 / 3))) + 1) && y < 19) {
            map.put("downArea", String.valueOf(y));
        } else {
            map.put("downArea", "0");
        }
        try {
            Lazy lazy = ServiceCache.LIZ;
            IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
            if (iFeatureService != null) {
                featureManager = iFeatureService.getFeatureManager();
            } else {
                featureManager = null;
            }
            if (featureManager != null) {
                num = (Integer) featureManager.getFeature("solaria_features_cl_ai_har", 0);
            } else {
                num = null;
            }
            map.put("har", String.valueOf(num));
            map.put("ohr", String.valueOf(featureManager != null ? (Integer) featureManager.getFeature("solaria_features_cl_ai_ohr", 0) : null));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.fee9.liv503", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
