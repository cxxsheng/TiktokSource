package com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim;

import X.C1829740xbd;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.common.init.YataSDK;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;

/* loaded from: classes31.dex */
public abstract class AbsAnimator {
    public final ArrayList<RecyclerView.ViewHolder> LIZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LIZIZ = new ArrayList<>();
    public final AnimateType LIZJ;
    public final RecyclerViewItemAnimatorV2 LIZLLL;

    public abstract ViewPropertyAnimator LJ(RecyclerView.ViewHolder viewHolder);

    public abstract void LJII(RecyclerView.ViewHolder viewHolder);

    public final boolean LJFF() {
        if ((!this.LIZ.isEmpty()) || (!this.LIZIZ.isEmpty())) {
            return true;
        }
        return false;
    }

    public final void LIZLLL() {
        if (!LJFF()) {
            YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-AbsAnimator", new ALambdaS867S0100000_36(this, 7));
            return;
        }
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-AbsAnimator", new ALambdaS867S0100000_36(this, 8));
        List<RecyclerView.ViewHolder> list = CollectionsKt___CollectionsKt.toList(this.LIZ);
        this.LIZ.clear();
        for (RecyclerView.ViewHolder viewHolder : list) {
            LJII(viewHolder);
            this.LIZLLL.dispatchAddFinished(viewHolder);
        }
        Iterator it = CollectionsKt___CollectionsKt.toList(this.LIZIZ).iterator();
        while (it.hasNext()) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = ((RecyclerView.ViewHolder) it.next()).itemView.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
        }
    }

    public final void LJI() {
        if (this.LIZ.isEmpty()) {
            return;
        }
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-AbsAnimator", new ALambdaS867S0100000_36(this, 11));
        List<RecyclerView.ViewHolder> list = CollectionsKt___CollectionsKt.toList(this.LIZ);
        this.LIZ.clear();
        for (RecyclerView.ViewHolder viewHolder : list) {
            YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-AbsAnimator", new ALambdaS561S0200000_36(this, viewHolder, 4));
            this.LIZIZ.add(viewHolder);
            ViewPropertyAnimator viewPropertyAnimatorLJ = LJ(viewHolder);
            viewPropertyAnimatorLJ.setListener(new AbsAnimator$handleAnimateImpl$2(this, viewHolder, viewPropertyAnimatorLJ)).start();
        }
    }

    public final void LIZIZ(RecyclerView.ViewHolder viewHolder) {
        int i = C1829740xbd.LIZ[this.LIZJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    YaTaLog yaTaLog = YaTaLog.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("仅支持ADD、MOVE、REMOVE动画，不支持");
                    sb.append(this.LIZJ);
                    String strRelease = StringBuilderCache.release(sb);
                    yaTaLog.getClass();
                    YaTaLog.LIZIZ("RecyclerViewItemAnimator-AbsAnimator", strRelease);
                    return;
                }
                this.LIZLLL.dispatchRemoveFinished(viewHolder);
                return;
            }
            this.LIZLLL.dispatchMoveFinished(viewHolder);
            return;
        }
        this.LIZLLL.dispatchAddFinished(viewHolder);
    }

    public final void LIZJ(RecyclerView.ViewHolder viewHolder) {
        viewHolder.itemView.animate().cancel();
        YataSDK.INSTANCE.getClass();
        if (YataSDK.LIZIZ() && this.LIZIZ.contains(viewHolder)) {
            YaTaLog.INSTANCE.getClass();
            YaTaLog.LIZIZ("RecyclerViewItemAnimator-AbsAnimator", "after animation is cancelled, item should not be in progressing");
        }
        if (this.LIZ.remove(viewHolder) || this.LIZIZ.remove(viewHolder)) {
            YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-AbsAnimator", new ALambdaS561S0200000_36(this, viewHolder, 3));
            LJII(viewHolder);
            this.LIZLLL.dispatchAddFinished(viewHolder);
        }
    }

    public AbsAnimator(AnimateType animateType, RecyclerViewItemAnimatorV2 recyclerViewItemAnimatorV2) {
        this.LIZJ = animateType;
        this.LIZLLL = recyclerViewItemAnimatorV2;
    }

    public final boolean LIZ(RecyclerView.ViewHolder viewHolder, boolean z, Function0<Unit> function0) {
        this.LIZLLL.endAnimation(viewHolder);
        if (z) {
            function0.invoke();
            this.LIZ.add(viewHolder);
            YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-AbsAnimator", new ALambdaS561S0200000_36(this, viewHolder, 1));
            return true;
        }
        LIZIZ(viewHolder);
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-AbsAnimator", new ALambdaS561S0200000_36(this, viewHolder, 2));
        return false;
    }
}
