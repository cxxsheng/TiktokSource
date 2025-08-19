package X;

import com.bytedance.android.ec.model.response.action.ECDialogData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OSc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623830OSc {

    @SerializedName("dialog")
    public final ECDialogData LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C623830OSc) && Intrinsics.areEqual(this.LIZ, ((C623830OSc) obj).LIZ);
    }

    public final int hashCode() {
        ECDialogData eCDialogData = this.LIZ;
        if (eCDialogData == null) {
            return 0;
        }
        return eCDialogData.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBizParamsOpenPageListShowDialog(dialog=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECDialogData LIZ() {
        return this.LIZ;
    }

    public C623830OSc() {
        this(null);
    }

    public C623830OSc(ECDialogData eCDialogData) {
        this.LIZ = eCDialogData;
    }
}
