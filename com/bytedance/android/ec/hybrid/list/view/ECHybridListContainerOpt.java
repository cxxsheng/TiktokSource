package com.bytedance.android.ec.hybrid.list.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreAbility;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ECHybridListContainerOpt extends ECHybridListContainer {
    @Override // com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer
    public final ECHybridRecyclerView LIZ() {
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ECHybridRecyclerView(context) { // from class: X.0Myf
            public final ArrayList<View> g1;
            public final ArrayList<BaseViewHolder> p1;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.g1 = new ArrayList<>();
                this.p1 = new ArrayList<>();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.RecyclerView
            public final void onChildAttachedToWindow(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                this.g1.add(child);
                RecyclerView.ViewHolder childViewHolder = getChildViewHolder(child);
                if ((childViewHolder instanceof BaseViewHolder) && childViewHolder != null) {
                    this.p1.add(childViewHolder);
                }
                super.onChildAttachedToWindow(child);
            }

            @Override // androidx.recyclerview.widget.RecyclerView
            public final void onChildDetachedFromWindow(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                this.g1.remove(child);
                RecyclerView.ViewHolder childViewHolder = getChildViewHolder(child);
                if ((childViewHolder instanceof BaseViewHolder) && childViewHolder != null) {
                    this.p1.remove(childViewHolder);
                }
                super.onChildDetachedFromWindow(child);
            }

            @Override // com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.e.hy.lis.v.ech6", "com_bytedance_android_ec_hybrid_list_view_ECHybridRecyclerViewOpt_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView
            public final void LJJIL(int i, int i2) {
                AbilityManager abilityManager;
                LoadMoreAbility loadMoreAbility;
                Pair<Integer, Integer> pairLJJIJ = LJJIJ(getLayoutManager());
                pairLJJIJ.getFirst().intValue();
                int iIntValue = pairLJJIJ.getSecond().intValue();
                Iterator<BaseViewHolder> it = this.p1.iterator();
                while (it.hasNext()) {
                    BaseViewHolder next = it.next();
                    if (next.needScrollEvent()) {
                        next.onListScroll(i, i2, next.getExposurePercent());
                    }
                }
                if (LJJJJLL(iIntValue) && LJJIJIIJI(iIntValue) != null && (abilityManager = getAbilityManager()) != null && (loadMoreAbility = (LoadMoreAbility) abilityManager.getAbility(LoadMoreAbility.class)) != null) {
                    loadMoreAbility.loadMore();
                }
            }
        };
    }

    @Override // com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.lis.v.ECHybridListContainerOpt", "com_bytedance_android_ec_hybrid_list_view_ECHybridListContainerOpt_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECHybridListContainerOpt(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
