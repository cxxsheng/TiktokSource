package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.02G4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02G4 {
    public static final /* synthetic */ int LIZLLL = 0;
    public String LIZ;
    public Map<String, String> LIZIZ;
    public final Uri LIZJ;

    public final String LIZJ() {
        return this.LIZJ.getPath();
    }

    public final String LJ() {
        return this.LIZJ.getScheme();
    }

    public final String LIZ() {
        if (this.LIZ == null) {
            this.LIZ = C5767026o.LIZIZ(this.LIZJ);
        }
        return this.LIZ;
    }

    public final String toString() {
        String string = this.LIZJ.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "real.toString()");
        return string;
    }

    public final String LIZIZ() {
        String path;
        String host = this.LIZJ.getHost();
        if ((host == null || host.length() == 0) && ((path = this.LIZJ.getPath()) == null || path.length() == 0)) {
            return null;
        }
        String host2 = this.LIZJ.getHost();
        if (host2 != null && host2.length() != 0) {
            String path2 = this.LIZJ.getPath();
            if (path2 != null && path2.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZJ.getHost());
                sb.append(this.LIZJ.getPath());
                return StringBuilderCache.release(sb);
            }
            return this.LIZJ.getHost();
        }
        return this.LIZJ.getPath();
    }

    public final Uri LJFF() {
        String strReplace$default;
        String strLIZ = C5767026o.LIZ(this.LIZJ);
        if (strLIZ != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(strLIZ, "\\", "/", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        Uri uriBuild = new Uri.Builder().scheme(this.LIZJ.getScheme()).encodedAuthority(strReplace$default).encodedPath(this.LIZJ.getEncodedPath()).encodedQuery(this.LIZJ.getEncodedQuery()).build();
        Intrinsics.checkExpressionValueIsNotNull(uriBuild, "Uri.Builder()\n          …ery)\n            .build()");
        return uriBuild;
    }

    public C02G4(Uri uri) {
        this.LIZJ = uri;
    }

    public final Map<String, String> LIZLLL(boolean z) {
        Object objCreateFailure;
        if (this.LIZIZ == null || !z) {
            try {
                objCreateFailure = C02G7.LIZIZ(this.LIZJ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ki.ne.SecureUri", "gqma", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = mapEmptyMap;
            }
            this.LIZIZ = (Map) objCreateFailure;
        }
        Map<String, String> map = this.LIZIZ;
        if (map == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return map;
    }
}
