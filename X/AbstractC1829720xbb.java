package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.AbsAnimator;
import com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.AnimateType;
import com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.RecyclerViewItemAnimatorV2;

/* renamed from: X.0xbb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1829720xbb extends AbsAnimator {
    public abstract boolean LJIIIIZZ(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4);

    public AbstractC1829720xbb(RecyclerViewItemAnimatorV2 recyclerViewItemAnimatorV2) {
        super(AnimateType.MOVE, recyclerViewItemAnimatorV2);
    }
}
