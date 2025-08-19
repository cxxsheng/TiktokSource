package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendLabelInfoUtils;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1D1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253421D1t implements C1D1D {
    public final C2253121D0p LIZ;
    public final C1D2C LIZIZ;
    public int LIZJ;

    @Override // X.C1D1D
    public final InterfaceC1103540eiL LIZIZ() {
        return null;
    }

    @Override // X.C1D1D
    public final RecyclerView.ItemDecoration LIZJ() {
        return new RecyclerView.ItemDecoration() { // from class: X.1D1u
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                List<Object> listEmptyList;
                FriendRecommendLabelUserStruct friendRecommendLabelUserStruct;
                int iRoundToInt;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                Object objInvoke = this.a.LIZ.LJI.invoke(C1D0T.class);
                if (!(objInvoke instanceof C1D0T)) {
                    objInvoke = null;
                }
                C1D0T c1d0t = (C1D0T) objInvoke;
                if (c1d0t == null || (listEmptyList = c1d0t.getAdapterData()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(listEmptyList, childAdapterPosition);
                if ((orNull instanceof FriendRecommendLabelUserStruct) && (friendRecommendLabelUserStruct = (FriendRecommendLabelUserStruct) orNull) != null) {
                    C2253421D1t c2253421D1t = this.a;
                    List<FriendRecommendLabelUserStruct> listLIZLLL = c2253421D1t.LIZLLL(childAdapterPosition - c2253421D1t.LIZJ);
                    C2253421D1t c2253421D1t2 = this.a;
                    if ((listLIZLLL instanceof Collection) && listLIZLLL.isEmpty()) {
                        iRoundToInt = 0;
                    } else {
                        for (FriendRecommendLabelUserStruct friendRecommendLabelUserStruct2 : listLIZLLL) {
                            C1D2C data = c2253421D1t2.LIZIZ;
                            Intrinsics.checkNotNullParameter(friendRecommendLabelUserStruct2, "<this>");
                            Intrinsics.checkNotNullParameter(data, "data");
                            if (C1212710hYQ.LIZ() && FamiliarRecommendLabelInfoUtils.LJI(data.LIZ, C19448510wC.LIZIZ(friendRecommendLabelUserStruct2))) {
                                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                break;
                            }
                        }
                        iRoundToInt = 0;
                    }
                    List<FriendRecommendLabelUserStruct> listLIZLLL2 = this.a.LIZLLL(childAdapterPosition);
                    if (!(listLIZLLL2 instanceof Collection) || !listLIZLLL2.isEmpty()) {
                        Iterator<T> it = listLIZLLL2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (C19448510wC.LIZ((FriendRecommendLabelUserStruct) it.next())) {
                                if (!C19448510wC.LIZ(friendRecommendLabelUserStruct)) {
                                    outRect.top = (iRoundToInt2 + iRoundToInt4) - iRoundToInt;
                                    return;
                                }
                            }
                        }
                    }
                    if (C19448510wC.LIZ(friendRecommendLabelUserStruct)) {
                        outRect.top = iRoundToInt2 - iRoundToInt;
                        return;
                    } else {
                        outRect.top = iRoundToInt3 - iRoundToInt;
                        return;
                    }
                }
                outRect.top = view.getTop();
            }
        };
    }

    @Override // X.C1D1D
    public final RecyclerView.ItemAnimator LIZ() {
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator() { // from class: X.1BO9
            @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
            public final boolean animateRemove(final RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                final View itemView = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                final ViewPropertyAnimator viewPropertyAnimatorAnimate = itemView.animate();
                viewPropertyAnimatorAnimate.setDuration(150L).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0lUU
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        dispatchRemoveStarting(holder);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        viewPropertyAnimatorAnimate.setListener(null);
                        itemView.setAlpha(1.0f);
                        dispatchRemoveFinished(holder);
                    }
                }).start();
                return true;
            }

            @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
            public final boolean animateAdd(final RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                SpringAnimation springAnimation = new SpringAnimation(holder.itemView, DynamicAnimation.SCALE_X, 1.0f);
                springAnimation.getSpring().setStiffness(286.0f);
                springAnimation.getSpring().setDampingRatio(0.7f);
                springAnimation.setStartValue(0.0f);
                SpringAnimation springAnimation2 = new SpringAnimation(holder.itemView, DynamicAnimation.SCALE_Y, 1.0f);
                springAnimation2.getSpring().setStiffness(286.0f);
                springAnimation2.getSpring().setDampingRatio(0.7f);
                springAnimation2.setStartValue(0.6f);
                SpringAnimation springAnimation3 = new SpringAnimation(holder.itemView, DynamicAnimation.ALPHA, 1.0f);
                springAnimation3.getSpring().setStiffness(286.0f);
                springAnimation3.getSpring().setDampingRatio(0.7f);
                springAnimation3.setStartValue(0.6f);
                holder.itemView.setAlpha(0.0f);
                holder.itemView.setScaleX(0.6f);
                holder.itemView.setScaleY(0.6f);
                holder.itemView.clearAnimation();
                springAnimation.addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: X.1BOA
                    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
                    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                        dispatchAddFinished(holder);
                    }
                });
                springAnimation.start();
                springAnimation2.start();
                springAnimation3.start();
                dispatchAddStarting(holder);
                return false;
            }
        };
        defaultItemAnimator.setMoveDuration(250L);
        defaultItemAnimator.setAddDuration(200L);
        defaultItemAnimator.setRemoveDuration(10L);
        defaultItemAnimator.setChangeDuration(150L);
        return defaultItemAnimator;
    }

    public final boolean LJFF() {
        if (ScreenUtils.getScreenWidth(this.LIZ.LJIIIZ) <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 360, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return true;
        }
        return false;
    }

    @Override // X.C1D1D
    public final RecyclerView.LayoutManager LJ() {
        int i;
        int iRoundToInt;
        Context context = this.LIZ.LJIIIZ;
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, context.getResources().getConfiguration().screenWidthDp, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (LJFF()) {
            i = 1;
        } else {
            i = 3;
        }
        if (LJFF()) {
            iRoundToInt = 0;
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        int iMax = Math.max((int) Math.floor(((iRoundToInt2 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) + iRoundToInt) / (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 112, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iRoundToInt)), i);
        this.LIZJ = iMax;
        return new WrapGridLayoutManager(context, iMax);
    }

    public final List<FriendRecommendLabelUserStruct> LIZLLL(int i) {
        List<Object> listEmptyList;
        if (i < 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Object objInvoke = this.LIZ.LJI.invoke(C1D0T.class);
        if (!(objInvoke instanceof C1D0T)) {
            objInvoke = null;
        }
        C1D0T c1d0t = (C1D0T) objInvoke;
        if (c1d0t == null || (listEmptyList = c1d0t.getAdapterData()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        int i2 = this.LIZJ;
        int i3 = (i / i2) * i2;
        List<Object> listSubList = listEmptyList.subList(i3, Math.min(i2 + i3, listEmptyList.size()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSubList) {
            if (obj instanceof FriendRecommendLabelUserStruct) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public C2253421D1t(C2253121D0p socialTabContext, C1D2C data) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = socialTabContext;
        this.LIZIZ = data;
        this.LIZJ = 3;
    }
}
