package com.bytedance.android.livesdk.interactivity.medialink.dialog.ui;

import X.C0XNL;
import Y.ASListenerS7S0100000_14;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.ui.MediaLinkAnchorItemExposeRecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class MediaLinkAnchorItemExposeRecyclerView extends RecyclerView {
    public String a;
    public final HashSet<String> b;

    public final String getInviteIconPanelType() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI() {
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
            boolean r0 = r6 instanceof X.InterfaceC619180OAf
            if (r0 == 0) goto L72
            X.0OAf r6 = (X.InterfaceC619180OAf) r6
            java.lang.String r1 = r6.LJIILLIIL()
            java.util.HashSet<java.lang.String> r0 = r9.b
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L72
            java.lang.String r0 = r9.a
            r6.LJIJI(r0)
            java.util.HashSet<java.lang.String> r1 = r9.b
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.medialink.dialog.ui.MediaLinkAnchorItemExposeRecyclerView.LJIJJLI():void");
    }

    public final void setInviteIconPanelType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter<?> adapter) {
        super.setAdapter(adapter);
        if (adapter != null) {
            adapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0OAg
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onChanged() {
                    final MediaLinkAnchorItemExposeRecyclerView mediaLinkAnchorItemExposeRecyclerView = this.LIZ;
                    TimonTransmit.android_view_View_postDelayed(mediaLinkAnchorItemExposeRecyclerView, new Runnable() { // from class: X.0OAh
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            mediaLinkAnchorItemExposeRecyclerView.LJIJJLI();
                        }
                    }, 200L);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeChanged(int i, int i2, Object obj) {
                    super.onItemRangeChanged(i, i2, obj);
                    final MediaLinkAnchorItemExposeRecyclerView mediaLinkAnchorItemExposeRecyclerView = this.LIZ;
                    TimonTransmit.android_view_View_postDelayed(mediaLinkAnchorItemExposeRecyclerView, new Runnable() { // from class: X.0OAi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            mediaLinkAnchorItemExposeRecyclerView.LJIJJLI();
                        }
                    }, 200L);
                }
            });
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.di.ui.MediaLinkAnchorItemExposeRecyclerView", "com_bytedance_android_livesdk_interactivity_medialink_dialog_ui_MediaLinkAnchorItemExposeRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLinkAnchorItemExposeRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "anchor";
        this.b = new HashSet<>();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0OAe
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.a.LJIJJLI();
            }
        });
        addOnScrollListener(new ASListenerS7S0100000_14(this, 37));
    }
}
