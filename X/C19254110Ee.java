package X;

import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19254110Ee implements QModel {
    public final BottomSheetDialog a;
    public final C10EA b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19254110Ee)) {
            return false;
        }
        C19254110Ee c19254110Ee = (C19254110Ee) obj;
        return Intrinsics.areEqual(this.a, c19254110Ee.a) && Intrinsics.areEqual(this.b, c19254110Ee.b);
    }

    public final int hashCode() {
        BottomSheetDialog bottomSheetDialog = this.a;
        int iHashCode = (bottomSheetDialog == null ? 0 : bottomSheetDialog.hashCode()) * 31;
        C10EA c10ea = this.b;
        return iHashCode + (c10ea != null ? c10ea.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentModel(dialog=");
        sb.append(this.a);
        sb.append(", config=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19254110Ee(BottomSheetDialog bottomSheetDialog, C10EA c10ea) {
        this.a = bottomSheetDialog;
        this.b = c10ea;
    }
}
