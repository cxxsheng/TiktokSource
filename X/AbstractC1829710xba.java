package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.AbsAnimator;
import com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.AnimateType;
import com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.RecyclerViewItemAnimatorV2;

/* renamed from: X.0xba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1829710xba extends AbsAnimator {
    public abstract boolean LJIIIIZZ(RecyclerView.ViewHolder viewHolder);

    public AbstractC1829710xba(RecyclerViewItemAnimatorV2 recyclerViewItemAnimatorV2) {
        super(AnimateType.ADD, recyclerViewItemAnimatorV2);
    }
}
