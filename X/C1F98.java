package X;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F98, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F98 extends DiffUtil.Callback {
    public final List<SlipEffect> a;
    public final List<SlipEffect> b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.a.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1F98(List<? extends SlipEffect> oldList, List<? extends SlipEffect> newList) {
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.a = oldList;
        this.b = newList;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        SlipEffect slipEffect = this.a.get(i);
        SlipEffect slipEffect2 = this.b.get(i2);
        if ((slipEffect instanceof C2301291Evk) && (slipEffect2 instanceof C2301291Evk)) {
            return true;
        }
        if (((slipEffect instanceof C2301231Eve) && (slipEffect2 instanceof C0QNC)) || slipEffect == slipEffect2) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        String id;
        Object obj = (SlipEffect) this.a.get(i);
        Object obj2 = (SlipEffect) this.b.get(i2);
        if ((obj instanceof C0QNC) && (obj2 instanceof C0QNC)) {
            C0QNC c0qnc = (C0QNC) obj;
            C0QNC c0qnc2 = (C0QNC) obj2;
            if (Intrinsics.areEqual(c0qnc.getEffect().getEffectId(), c0qnc2.getEffect().getEffectId()) && Intrinsics.areEqual(c0qnc.getEffect().getName(), c0qnc2.getEffect().getName()) && Intrinsics.areEqual(CollectionsKt___CollectionsKt.firstOrNull((List) c0qnc.getEffect().getIconUrl().getUrlList()), CollectionsKt___CollectionsKt.firstOrNull((List) c0qnc2.getEffect().getIconUrl().getUrlList()))) {
                return true;
            }
            return false;
        }
        if ((obj instanceof C2301291Evk) && (obj2 instanceof C2301291Evk)) {
            if (((C2301291Evk) obj).LIZ == ((C2301291Evk) obj2).LIZ) {
                return true;
            }
            return false;
        }
        if ((obj instanceof C2301231Eve) && (obj2 instanceof C2301231Eve)) {
            Effect effect = ((C2301231Eve) obj).LIZ;
            String id2 = null;
            if (effect != null) {
                id = effect.getId();
            } else {
                id = null;
            }
            Effect effect2 = ((C2301231Eve) obj2).LIZ;
            if (effect2 != null) {
                id2 = effect2.getId();
            }
            return Intrinsics.areEqual(id, id2);
        }
        if (obj == obj2) {
            return true;
        }
        return false;
    }
}
