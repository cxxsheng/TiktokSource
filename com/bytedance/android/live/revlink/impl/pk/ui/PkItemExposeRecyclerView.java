package com.bytedance.android.live.revlink.impl.pk.ui;

import X.C0XNL;
import Y.ARunnableS379S0100000_43;
import Y.ASListenerS31S0100000_43;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public class PkItemExposeRecyclerView extends RecyclerView {
    public static final /* synthetic */ int d = 0;
    public String a;
    public boolean b;
    public final HashSet<String> c;

    public final boolean getDisableScrollTouch() {
        return this.b;
    }

    public final String getInviteIconPanelType() {
        return this.a;
    }

    public final void LJIJJLI() {
        this.c.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ() {
        /*
            r9 = this;
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            boolean r0 = r9.isShown()
            r5 = 1
            if (r0 == 0) goto L8f
            boolean r0 = r9.getGlobalVisibleRect(r1)
            if (r0 == 0) goto L8f
            int r4 = r9.getChildCount()
            r3 = 0
        L17:
            if (r3 >= r4) goto L8e
            android.view.View r8 = r9.getChildAt(r3)
            if (r8 == 0) goto L72
            androidx.recyclerview.widget.RecyclerView$ViewHolder r6 = r9.getChildViewHolder(r8)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r9.getLayoutManager()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L8c
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            if (r1 == 0) goto L8c
            int r7 = r1.getOrientation()
        L33:
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            boolean r0 = r8.isShown()
            if (r0 == 0) goto L72
            boolean r0 = r8.getGlobalVisibleRect(r1)
            if (r0 == 0) goto L72
            if (r7 != r5) goto L75
            int r1 = r1.height()
            int r0 = r8.getMeasuredHeight()
            int r0 = r0 / 2
            if (r1 <= r0) goto L72
        L52:
            boolean r0 = r6 instanceof X.InterfaceC21063717Oe
            if (r0 == 0) goto L72
            X.17Oe r6 = (X.InterfaceC21063717Oe) r6
            java.lang.String r1 = r6.LJIILLIIL()
            java.util.HashSet<java.lang.String> r0 = r9.c
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L72
            java.lang.String r0 = r9.a
            r6.LJIJI(r0)
            java.util.HashSet<java.lang.String> r1 = r9.c
            java.lang.String r0 = r6.LJIILLIIL()
            r1.add(r0)
        L72:
            int r3 = r3 + 1
            goto L17
        L75:
            r2 = 0
            if (r7 != 0) goto L8a
            int r1 = r1.width()
            int r0 = r8.getMeasuredWidth()
            int r0 = r0 / 2
            if (r1 <= r0) goto L8a
            r0 = 1
        L85:
            if (r2 != 0) goto L52
            if (r0 == 0) goto L72
            goto L52
        L8a:
            r0 = 0
            goto L85
        L8c:
            r7 = -1
            goto L33
        L8e:
            return
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerView.LJJ():void");
    }

    public final void setDisableScrollTouch(boolean z) {
        this.b = z;
    }

    public final void setInviteIconPanelType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter<?> adapter) {
        super.setAdapter(adapter);
        if (adapter != null) {
            adapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.17Of
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onChanged() {
                    PkItemExposeRecyclerView pkItemExposeRecyclerView = this.LIZ;
                    TimonTransmit.android_view_View_postDelayed(pkItemExposeRecyclerView, new ARunnableS379S0100000_43(pkItemExposeRecyclerView, 25), 200L);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeChanged(int i, int i2, Object obj) {
                    super.onItemRangeChanged(i, i2, obj);
                    PkItemExposeRecyclerView pkItemExposeRecyclerView = this.LIZ;
                    TimonTransmit.android_view_View_postDelayed(pkItemExposeRecyclerView, new ARunnableS379S0100000_43(pkItemExposeRecyclerView, 26), 200L);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (this.b) {
            zOnInterceptTouchEvent = false;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ui.PkItemExposeRecyclerView", "com_bytedance_android_live_revlink_impl_pk_ui_PkItemExposeRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.b) {
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ui.PkItemExposeRecyclerView", "com_bytedance_android_live_revlink_impl_pk_ui_PkItemExposeRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkItemExposeRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "";
        this.c = new HashSet<>();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: X.17Od
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.a.LJJ();
            }
        });
        addOnScrollListener(new ASListenerS31S0100000_43(this, 11));
    }
}
