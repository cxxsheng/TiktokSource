package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.common.innerpush.model.GrouponInnerPushStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978310bSM {

    @SerializedName("inner_push_struct")
    public final GrouponInnerPushStruct LIZ;
    public long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C978310bSM) && Intrinsics.areEqual(this.LIZ, ((C978310bSM) obj).LIZ);
    }

    public final int hashCode() {
        GrouponInnerPushStruct grouponInnerPushStruct = this.LIZ;
        if (grouponInnerPushStruct == null) {
            return 0;
        }
        return grouponInnerPushStruct.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponInnerPushTaskData(innerPushStruct=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GrouponInnerPushStruct LIZ() {
        return this.LIZ;
    }

    public C978310bSM() {
        this(null);
    }

    public C978310bSM(GrouponInnerPushStruct grouponInnerPushStruct) {
        this.LIZ = grouponInnerPushStruct;
    }
}
