package X;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.DefaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1;
import com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.DefaultChangeAnimator$animateChangeImplForOld$$inlined$forEach$lambda$1;
import com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.RecyclerViewItemAnimatorV2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1829680xbX extends AbstractC1829700xbZ {
    public final LinearInterpolator LIZ = new LinearInterpolator();
    public final long LIZIZ = 267;
    public final long LIZJ = 333;
    public final Map<RecyclerView.ViewHolder, C1829690xbY> LIZLLL = new LinkedHashMap();
    public final Map<RecyclerView.ViewHolder, C1829690xbY> LJ = new LinkedHashMap();
    public final Map<RecyclerView.ViewHolder, Boolean> LJFF = new LinkedHashMap();
    public final RecyclerViewItemAnimatorV2 LJI;

    @Override // X.AbstractC1829700xbZ
    public final boolean LIZLLL() {
        if ((!this.LIZLLL.isEmpty()) || (!this.LJ.isEmpty()) || (!this.LJFF.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1829700xbZ
    public final void LIZJ() {
        if (!LIZLLL()) {
            return;
        }
        Iterator it = MapsKt__MapsKt.toMap(this.LIZLLL).entrySet().iterator();
        while (it.hasNext()) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) ((Map.Entry) it.next()).getKey();
            LJFF(viewHolder);
            this.LJI.dispatchChangeFinished(viewHolder, true);
        }
        ((LinkedHashMap) this.LIZLLL).clear();
        Iterator it2 = MapsKt__MapsKt.toMap(this.LJ).entrySet().iterator();
        while (it2.hasNext()) {
            RecyclerView.ViewHolder viewHolder2 = (RecyclerView.ViewHolder) ((Map.Entry) it2.next()).getKey();
            LJFF(viewHolder2);
            this.LJI.dispatchChangeFinished(viewHolder2, false);
        }
        ((LinkedHashMap) this.LJ).clear();
        Iterator it3 = MapsKt__MapsKt.toMap(this.LJFF).entrySet().iterator();
        while (it3.hasNext()) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = ((RecyclerView.ViewHolder) ((Map.Entry) it3.next()).getKey()).itemView.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
        }
    }

    @Override // X.AbstractC1829700xbZ
    public final void LJ() {
        if (this.LIZLLL.isEmpty() && (!this.LJ.isEmpty())) {
            return;
        }
        for (Map.Entry entry : MapsKt__MapsKt.toMap(this.LIZLLL).entrySet()) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) entry.getKey();
            C1829690xbY c1829690xbY = (C1829690xbY) entry.getValue();
            this.LIZLLL.remove(viewHolder);
            this.LJFF.put(viewHolder, Boolean.TRUE);
            View view = viewHolder.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view, "oldHolder.itemView");
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            viewPropertyAnimatorAnimate.setDuration(this.LIZIZ).setInterpolator(this.LIZ).translationX(c1829690xbY.LIZJ - c1829690xbY.LIZ).translationY(c1829690xbY.LIZLLL - c1829690xbY.LIZIZ).alpha(0.0f).setListener(new DefaultChangeAnimator$animateChangeImplForOld$$inlined$forEach$lambda$1(viewHolder, viewPropertyAnimatorAnimate, this)).start();
        }
        Iterator it = MapsKt__MapsKt.toMap(this.LJ).entrySet().iterator();
        while (it.hasNext()) {
            RecyclerView.ViewHolder viewHolder2 = (RecyclerView.ViewHolder) ((Map.Entry) it.next()).getKey();
            View view2 = viewHolder2.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view2, "newHolder.itemView");
            ViewCompat.postOnAnimationDelayed(view2, new DefaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1(viewHolder2, view2, this), this.LIZIZ);
        }
    }

    public static void LJFF(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    public C1829680xbX(RecyclerViewItemAnimatorV2 recyclerViewItemAnimatorV2) {
        this.LJI = recyclerViewItemAnimatorV2;
    }

    @Override // X.AbstractC1829700xbZ
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder) {
        viewHolder.itemView.animate().cancel();
        if (this.LIZLLL.remove(viewHolder) != null) {
            LJFF(viewHolder);
            this.LJI.dispatchChangeFinished(viewHolder, true);
        }
        if (this.LJ.remove(viewHolder) != null) {
            LJFF(viewHolder);
            this.LJI.dispatchChangeFinished(viewHolder, false);
        }
        Boolean boolRemove = this.LJFF.remove(viewHolder);
        if (Intrinsics.areEqual(boolRemove, Boolean.TRUE)) {
            LJFF(viewHolder);
            this.LJI.dispatchChangeFinished(viewHolder, true);
        }
        if (Intrinsics.areEqual(boolRemove, Boolean.FALSE)) {
            LJFF(viewHolder);
            this.LJI.dispatchChangeFinished(viewHolder, false);
        }
    }

    @Override // X.AbstractC1829700xbZ
    public final void LIZ(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-Main", new ALambdaS561S0200000_36(viewHolder, viewHolder2, 5));
        View view = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "oldHolder.itemView");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        this.LJI.endAnimation(viewHolder);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        this.LIZLLL.put(viewHolder, new C1829690xbY(i, i2, i3, i4));
        if (viewHolder2 != null) {
            View view2 = viewHolder2.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view2, "newHolder.itemView");
            this.LJI.endAnimation(viewHolder2);
            view2.setTranslationX(-((i3 - i) - translationX));
            view2.setTranslationY(-((i4 - i2) - translationY));
            view2.setAlpha(0.0f);
            this.LJ.put(viewHolder2, new C1829690xbY(i, i2, i3, i4));
        }
    }
}
