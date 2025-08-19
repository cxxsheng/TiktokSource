package X;

import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import com.ss.android.ugc.aweme.im.service.IIMMessageSplitService;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Llg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556690Llg extends FrameLayout {
    public final C556720Llj a;
    public final AObjectS151S0100000_13 b;
    public final BaseAdapter<Object> c;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C556720Llj c556720Llj;
        super.onAttachedToWindow();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LifecycleOwner lifecycleOwnerLIZ = C0FXH.LIZ(context, LifecycleOwner.class);
        if (lifecycleOwnerLIZ != null && (c556720Llj = this.a) != null) {
            AObjectS151S0100000_13 observer = this.b;
            Intrinsics.checkNotNullParameter(observer, "observer");
            c556720Llj.a.observe(lifecycleOwnerLIZ, observer);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C556720Llj c556720Llj;
        super.onDetachedFromWindow();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (C0FXH.LIZ(context, LifecycleOwner.class) != null && (c556720Llj = this.a) != null) {
            AObjectS151S0100000_13 observer = this.b;
            Intrinsics.checkNotNullParameter(observer, "observer");
            c556720Llj.a.removeObserver(observer);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.inn4.sky.FriendTabTopContainer", "com_ss_android_ugc_aweme_familiar_innerview_skylight_FriendTabTopContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C556690Llg(final Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        RecyclerView.ItemDecoration itemDecoration = new RecyclerView.ItemDecoration() { // from class: X.0LgS
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.left = MapModeKtxKt.LIZ(12);
                } else {
                    outRect.left = MapModeKtxKt.LIZ(2);
                }
            }
        };
        RecyclerView recyclerView = new RecyclerView(context) { // from class: X.06Zk
            public int a;
            public int b;
            public VelocityTracker c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Integer numValueOf;
                if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                    numValueOf.intValue();
                }
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.inn4.sky.FamiliarTopRecyclerView", "com_ss_android_ugc_aweme_familiar_innerview_skylight_FamiliarTopRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x0092  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x00c8  */
            @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "e"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    float r0 = r7.getX()
                    int r5 = (int) r0
                    float r0 = r7.getY()
                    int r4 = (int) r0
                    android.view.VelocityTracker r0 = r6.c
                    if (r0 != 0) goto L19
                    android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
                    r6.c = r0
                L19:
                    android.view.VelocityTracker r0 = r6.c
                    if (r0 == 0) goto L20
                    r0.addMovement(r7)
                L20:
                    int r1 = r7.getAction()
                    if (r1 == 0) goto La4
                    r2 = 0
                    r3 = 1
                    if (r1 == r3) goto L92
                    r0 = 2
                    if (r1 == r0) goto L48
                    r0 = 3
                    if (r1 == r0) goto L92
                    android.view.VelocityTracker r0 = r6.c
                    if (r0 == 0) goto L39
                    r0.recycle()
                    r6.c = r2
                L39:
                    boolean r3 = super.onInterceptTouchEvent(r7)
                L3d:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
                    if (r0 == 0) goto Lc8
                    boolean r5 = r0.booleanValue()
                    goto La9
                L48:
                    android.view.VelocityTracker r0 = r6.c
                    if (r0 != 0) goto L52
                    android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
                    r6.c = r0
                L52:
                    android.view.VelocityTracker r1 = r6.c
                    if (r1 == 0) goto L5b
                    r0 = 1000(0x3e8, float:1.401E-42)
                    r1.computeCurrentVelocity(r0)
                L5b:
                    android.view.VelocityTracker r0 = r6.c
                    r2 = 0
                    if (r0 == 0) goto L90
                    float r1 = r0.getXVelocity()
                L64:
                    android.view.VelocityTracker r0 = r6.c
                    if (r0 == 0) goto L6c
                    float r2 = r0.getYVelocity()
                L6c:
                    float r1 = java.lang.Math.abs(r1)
                    float r0 = java.lang.Math.abs(r2)
                    int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                    if (r0 <= 0) goto L39
                    int r0 = r6.a
                    int r5 = r5 - r0
                    int r1 = java.lang.Math.abs(r5)
                    int r0 = r6.b
                    int r4 = r4 - r0
                    int r0 = java.lang.Math.abs(r4)
                    if (r1 <= r0) goto L39
                    android.view.ViewParent r0 = r6.getParent()
                    r0.requestDisallowInterceptTouchEvent(r3)
                    goto L3d
                L90:
                    r1 = 0
                    goto L64
                L92:
                    android.view.ViewParent r1 = r6.getParent()
                    r0 = 0
                    r1.requestDisallowInterceptTouchEvent(r0)
                    android.view.VelocityTracker r0 = r6.c
                    if (r0 == 0) goto L39
                    r0.recycle()
                    r6.c = r2
                    goto L39
                La4:
                    r6.a = r5
                    r6.b = r4
                    goto L39
                La9:
                    X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lbb
                    boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lbb
                    if (r0 == 0) goto Lc7
                    X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lbb
                    boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lbb
                    if (r0 == 0) goto Lc7
                    defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Lbb
                    return r5
                Lbb:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.fa.inn4.sky.FamiliarTopRecyclerView"
                    java.lang.String r0 = "com_ss_android_ugc_aweme_familiar_innerview_skylight_FamiliarTopRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                Lc7:
                    return r5
                Lc8:
                    java.lang.NullPointerException r1 = new java.lang.NullPointerException
                    java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                    r1.<init>(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1670906Zk.onInterceptTouchEvent(android.view.MotionEvent):boolean");
            }
        };
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new FrameLayout.LayoutParams(-1, -1));
        recyclerView.setNestedScrollingEnabled(false);
        LayoutParamExtensionsKt.LJIILJJIL(MapModeKtxKt.LIZ(16), recyclerView);
        recyclerView.addItemDecoration(itemDecoration);
        IIMMessageSplitService iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin = IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false);
        BaseAdapter<Object> baseAdapterCreateFriendTabTopAdapter = iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin != null ? iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin.createFriendTabTopAdapter(context) : null;
        this.c = baseAdapterCreateFriendTabTopAdapter;
        if (baseAdapterCreateFriendTabTopAdapter != null) {
            baseAdapterCreateFriendTabTopAdapter.setShowFooter(false);
            baseAdapterCreateFriendTabTopAdapter.s = 0;
        }
        recyclerView.setAdapter(baseAdapterCreateFriendTabTopAdapter);
        FragmentActivity activity = (FragmentActivity) context;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = (C556720Llj) ViewModelProviders.of(activity).get(C556720Llj.class);
        this.b = new AObjectS151S0100000_13(this, 118);
        addView(recyclerView);
    }
}
