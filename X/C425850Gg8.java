package X;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.tools.draft.settings.DraftBoxChooseAllFlashAndManagerFlash;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gg8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425850Gg8 extends DiffUtil.Callback {
    public final List<BriefAwemeDraft> a;
    public final List<BriefAwemeDraft> b;
    public final List<Integer> c;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        List<BriefAwemeDraft> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C425850Gg8(List<? extends BriefAwemeDraft> displayedList, List<? extends BriefAwemeDraft> list) {
        Intrinsics.checkNotNullParameter(displayedList, "displayedList");
        this.a = displayedList;
        this.b = list;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        BriefAwemeDraft briefAwemeDraft;
        if (DraftBoxChooseAllFlashAndManagerFlash.LIZ()) {
            BriefAwemeDraft briefAwemeDraft2 = this.a.get(i2);
            List<BriefAwemeDraft> list = this.b;
            if (list == null || (briefAwemeDraft = list.get(i)) == null || briefAwemeDraft2.LJFF() == briefAwemeDraft.LJFF()) {
                return false;
            }
            ((ArrayList) this.c).add(Integer.valueOf(i2));
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        BriefAwemeDraft briefAwemeDraft;
        BriefAwemeDraft briefAwemeDraft2 = this.a.get(i2);
        List<BriefAwemeDraft> list = this.b;
        Class<?> cls = null;
        if (list != null) {
            briefAwemeDraft = list.get(i);
        } else {
            briefAwemeDraft = null;
        }
        Class<?> cls2 = briefAwemeDraft2.getClass();
        if (briefAwemeDraft != null) {
            cls = briefAwemeDraft.getClass();
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        if (briefAwemeDraft2 instanceof C0GHD) {
            return true;
        }
        return Intrinsics.areEqual(briefAwemeDraft2.LIZIZ(), briefAwemeDraft.LIZIZ());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final Object getChangePayload(int i, int i2) {
        BriefAwemeDraft briefAwemeDraft;
        if (DraftBoxChooseAllFlashAndManagerFlash.LIZ()) {
            if (((ArrayList) this.c).contains(Integer.valueOf(i2))) {
                BriefAwemeDraft briefAwemeDraft2 = this.a.get(i2);
                List<BriefAwemeDraft> list = this.b;
                if (list != null) {
                    briefAwemeDraft = list.get(i);
                } else {
                    briefAwemeDraft = null;
                }
                ((ArrayList) this.c).remove(Integer.valueOf(i2));
                if (briefAwemeDraft == null || briefAwemeDraft2.LJFF() != briefAwemeDraft.LJFF()) {
                    return "CHECKBOX_PAYLOAD";
                }
            }
        }
        return null;
    }
}
