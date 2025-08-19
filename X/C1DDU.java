package X;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGame;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DDU, reason: invalid class name */
/* loaded from: classes44.dex */
public class C1DDU extends DiffUtil.Callback {
    public final List<EffectGame> a;
    public final List<EffectGame> b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.a.size();
    }

    public C1DDU(List<EffectGame> oldList, List<EffectGame> newList) {
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.a = oldList;
        this.b = newList;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return Intrinsics.areEqual(this.a.get(i).getEffectId(), this.b.get(i2).getEffectId());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areContentsTheSame(int i, int i2) {
        EffectGame effectGame = this.a.get(i);
        EffectGame effectGame2 = this.b.get(i2);
        if (Intrinsics.areEqual(effectGame.getCoverUrl(), effectGame2.getCoverUrl()) && Intrinsics.areEqual(effectGame.getParseBgColor(), effectGame2.getParseBgColor())) {
            return true;
        }
        return false;
    }
}
