package X;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.aweme.interaction.clonex.compose.ComposeUserModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ATy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184311ATy extends DiffUtil.Callback {
    public final List<Object> a;
    public final List<Object> b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return areContentsTheSame(i, i2);
    }

    public C2184311ATy(List<? extends Object> origin, List<? extends Object> newList) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.a = origin;
        this.b = newList;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if ((obj instanceof ComposeUserModel) && (obj2 instanceof ComposeUserModel)) {
            ComposeUserModel composeUserModel = (ComposeUserModel) obj;
            if (composeUserModel.LIZJ && composeUserModel.LJFF) {
                ComposeUserModel composeUserModel2 = (ComposeUserModel) obj2;
                if (composeUserModel2.LIZJ && composeUserModel2.LJFF) {
                    return true;
                }
            }
            if (composeUserModel.LJFF()) {
                ComposeUserModel composeUserModel3 = (ComposeUserModel) obj2;
                if (composeUserModel3.LJFF()) {
                    return C2184291ATw.LIZ(composeUserModel.LIZ(), composeUserModel3.LIZ());
                }
            }
            if (!composeUserModel.LJFF()) {
                ComposeUserModel composeUserModel4 = (ComposeUserModel) obj2;
                if (!composeUserModel4.LJFF()) {
                    return C2184291ATw.LIZ(composeUserModel.LIZIZ(), composeUserModel4.LIZIZ());
                }
            }
        }
        return false;
    }
}
