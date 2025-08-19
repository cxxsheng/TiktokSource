package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978520bSh {
    public final PopupDataStruct LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C978520bSh)) {
            return false;
        }
        C978520bSh c978520bSh = (C978520bSh) obj;
        return Intrinsics.areEqual(this.LIZ, c978520bSh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c978520bSh.LIZIZ);
    }

    public final int hashCode() {
        PopupDataStruct popupDataStruct = this.LIZ;
        return ((popupDataStruct == null ? 0 : popupDataStruct.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedCommondDialogShowData(popupData=");
        sb.append(this.LIZ);
        sb.append(", addTaskReason=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C978520bSh(PopupDataStruct popupDataStruct, String addTaskReason) {
        Intrinsics.checkNotNullParameter(addTaskReason, "addTaskReason");
        this.LIZ = popupDataStruct;
        this.LIZIZ = addTaskReason;
    }
}
