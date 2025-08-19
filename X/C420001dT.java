package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C420001dT {

    @SerializedName("default_select_user_ids")
    public final String[] LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateGroupBizData(defaultSelectUsers=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZ;
    }

    public C420001dT() {
        this(null);
    }

    public final int hashCode() {
        String[] strArr = this.LIZ;
        if (strArr != null) {
            return Arrays.hashCode(strArr);
        }
        return 0;
    }

    public C420001dT(String[] strArr) {
        this.LIZ = strArr;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C420001dT.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.backpack.CreateGroupBizData");
        C420001dT c420001dT = (C420001dT) obj;
        String[] strArr = this.LIZ;
        if (strArr != null) {
            String[] strArr2 = c420001dT.LIZ;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (c420001dT.LIZ != null) {
            return false;
        }
        return true;
    }
}
