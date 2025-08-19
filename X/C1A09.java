package X;

import android.content.Context;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A09, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A09 {
    public static final /* synthetic */ int LIZJ = 0;
    public final Context LIZ;
    public C1A0C LIZIZ;

    public C1A09(Context context) {
        this.LIZ = context;
    }

    public final void LIZ(Cert cert, LocationCallback locationCallback, boolean z) {
        try {
            if (!C1A08.LIZIZ(this.LIZ)) {
                if (locationCallback != null) {
                    locationCallback.onLocationError(new LocationException("101", null, "无定位权限", null));
                }
            } else {
                C1A0C c1a0c = this.LIZIZ;
                if (c1a0c != null) {
                    c1a0c.LJIIJ(cert, locationCallback, z);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.loc2.loc27", "con66loc1", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("contiLocation crash:");
            sb.append(th.getMessage());
            CrashlyticsWrapper.log(4, "contiLocation", StringBuilderCache.release(sb));
        }
    }

    public final void LIZIZ(Cert cert, boolean z, C1251710iZK c1251710iZK, C1014360cOV config) {
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            Context context = this.LIZ;
            boolean z2 = true;
            if (!config.LIZLLL) {
                z2 = false;
            }
            if (!C1A08.LIZJ(context, z2)) {
                c1251710iZK.onLocationError(new LocationException("101", null, "无定位权限", null));
                return;
            }
            C1A0C c1a0c = this.LIZIZ;
            if (c1a0c != null) {
                c1a0c.LIZIZ(cert, z, c1251710iZK, config);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.loc27", "trtloc3", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryToLocate crash:");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(4, "tryToLocate", StringBuilderCache.release(sb));
        }
    }
}
