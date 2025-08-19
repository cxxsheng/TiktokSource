package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xzO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844470xzO {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("prompts")
    public final String LIZIZ;

    @SerializedName("toast")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1844470xzO)) {
            return false;
        }
        C1844470xzO c1844470xzO = (C1844470xzO) obj;
        return Intrinsics.areEqual(this.LIZ, c1844470xzO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1844470xzO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1844470xzO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1844470xzO.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NormalTaskResponse(message=");
        sb.append(this.LIZ);
        sb.append(", prompts=");
        sb.append(this.LIZIZ);
        sb.append(", toast=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C1844470xzO() {
        this(null, null, null, null);
    }

    public final C2063907w2 LIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = (C2063907w2) C0WXH.LIZ(this.LIZLLL, C2063907w2.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.api.mo.NormalTaskResponse", "gex", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C2063907w2) objCreateFailure;
    }

    public C1844470xzO(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
