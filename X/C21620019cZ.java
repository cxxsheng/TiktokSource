package X;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19cZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21620019cZ extends DiffUtil.Callback {
    public final List<C21618719cM> a;
    public final List<C21618719cM> b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return ((ArrayList) this.a).size();
    }

    public C21620019cZ(List<C21618719cM> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.a = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.addAll(items);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        ArrayList<CoCreatorStruct> arrayList;
        String str;
        C21618719cM c21618719cM = (C21618719cM) ((ArrayList) this.a).get(i);
        C21618719cM c21618719cM2 = (C21618719cM) ((ArrayList) this.b).get(i2);
        ArrayList<CoCreatorStruct> arrayList2 = c21618719cM.LJ;
        if (arrayList2 != null && !arrayList2.isEmpty() && (arrayList = c21618719cM2.LJ) != null && !arrayList.isEmpty()) {
            CoCreatorStruct coCreatorStruct = (CoCreatorStruct) CollectionsKt___CollectionsKt.getOrNull(c21618719cM.LJ, 0);
            String str2 = null;
            if (coCreatorStruct != null) {
                str = coCreatorStruct.uid;
            } else {
                str = null;
            }
            CoCreatorStruct coCreatorStruct2 = (CoCreatorStruct) CollectionsKt___CollectionsKt.getOrNull(c21618719cM2.LJ, 0);
            if (coCreatorStruct2 != null) {
                str2 = coCreatorStruct2.uid;
            }
            if (Intrinsics.areEqual(str, str2) && c21618719cM.LJ.size() == c21618719cM2.LJ.size()) {
                return true;
            }
            return false;
        }
        if (c21618719cM.LIZ == 6 || c21618719cM2.LIZ == 6) {
            return false;
        }
        return Intrinsics.areEqual(c21618719cM, c21618719cM2);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        ArrayList<CoCreatorStruct> arrayList;
        String str;
        C21618719cM c21618719cM = (C21618719cM) ((ArrayList) this.a).get(i);
        C21618719cM c21618719cM2 = (C21618719cM) ((ArrayList) this.b).get(i2);
        ArrayList<CoCreatorStruct> arrayList2 = c21618719cM.LJ;
        if (arrayList2 != null && !arrayList2.isEmpty() && (arrayList = c21618719cM2.LJ) != null && !arrayList.isEmpty()) {
            CoCreatorStruct coCreatorStruct = (CoCreatorStruct) CollectionsKt___CollectionsKt.getOrNull(c21618719cM.LJ, 0);
            String str2 = null;
            if (coCreatorStruct != null) {
                str = coCreatorStruct.uid;
            } else {
                str = null;
            }
            CoCreatorStruct coCreatorStruct2 = (CoCreatorStruct) CollectionsKt___CollectionsKt.getOrNull(c21618719cM2.LJ, 0);
            if (coCreatorStruct2 != null) {
                str2 = coCreatorStruct2.uid;
            }
            return Intrinsics.areEqual(str, str2);
        }
        if (c21618719cM.LIZ == 6 || c21618719cM2.LIZ == 6) {
            return false;
        }
        return Intrinsics.areEqual(c21618719cM, c21618719cM2);
    }
}
