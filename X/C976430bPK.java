package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bPK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976430bPK {
    public final String LIZ;
    public final List<Integer> LIZIZ;
    public final boolean LIZJ;

    public C976430bPK() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C976430bPK)) {
            return false;
        }
        C976430bPK c976430bPK = (C976430bPK) obj;
        return Intrinsics.areEqual(this.LIZ, c976430bPK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c976430bPK.LIZIZ) && this.LIZJ == c976430bPK.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Integer> list = this.LIZIZ;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonEventRefreshEventPayload(extraRequestParam=");
        sb.append(this.LIZ);
        sb.append(", requestResourceType=");
        sb.append(this.LIZIZ);
        sb.append(", feedPartlyRefresh=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        Object objCreateFailure;
        String str = this.LIZ;
        Object obj = null;
        if (str == null) {
            return null;
        }
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "feed_param"));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.com67.mo.com121", "gneafeexp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public final String LIZIZ() {
        Object objCreateFailure;
        String str = this.LIZ;
        Object obj = null;
        if (str == null) {
            return null;
        }
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "settings_param"));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.com67.mo.com121", "gneaset1exp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public C976430bPK(String str, List list, int i) {
        boolean z;
        str = (i & 1) != 0 ? null : str;
        list = (i & 2) != 0 ? null : list;
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = z;
    }
}
