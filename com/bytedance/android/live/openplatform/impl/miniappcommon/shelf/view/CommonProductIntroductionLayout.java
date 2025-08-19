package com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view;

import X.C0XNL;
import X.C2253608lX;
import X.C2254108lc;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductIntroductionInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CommonProductIntroductionLayout extends RecyclerView {
    public final C2254108lc a;

    public final void LJIJJLI(List<ProductIntroductionInfo> introductionList) {
        Intrinsics.checkNotNullParameter(introductionList, "introductionList");
        List<ProductIntroductionInfo> list = this.a.a;
        list.clear();
        list.addAll(introductionList);
        this.a.notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min26.she.v.CommonProductIntroductionLayout", "com_bytedance_android_live_openplatform_impl_miniappcommon_shelf_view_CommonProductIntroductionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonProductIntroductionLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C2254108lc c2254108lc = new C2254108lc(new ArrayList());
        this.a = c2254108lc;
        setLayoutManager(new LinearLayoutManager(context) { // from class: com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductIntroductionLayout.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }
        });
        C2253608lX c2253608lX = new C2253608lX(context);
        Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f087052);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        c2253608lX.b = drawable;
        addItemDecoration(c2253608lX);
        setAdapter(c2254108lc);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getLeft() + childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this, childAt);
            } else {
                return;
            }
        }
    }
}
