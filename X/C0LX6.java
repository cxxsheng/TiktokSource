package X;

import android.content.Context;
import android.content.res.Configuration;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayer;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LX6, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LX6 extends FrameLayout {
    public boolean a;
    public View b;
    public FrameLayout.LayoutParams c;

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    public final View getExpandLayout() {
        return this.b;
    }

    public final FrameLayout.LayoutParams getMContainerViewLayoutParams() {
        return this.c;
    }

    public final boolean getNeedMatchWidth() {
        return this.a;
    }

    public final void LIZIZ() {
        BulletContainerView bulletContainerView = getBulletContainerView();
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LIZ(C896280Yz9.LIZ(context));
    }

    public final BulletContainerView getBulletContainerView() {
        if (getChildCount() <= 0) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof BulletContainerView)) {
            return null;
        }
        return (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
    }

    public final void setExpandLayout(View view) {
        this.b = view;
    }

    public final void setMContainerViewLayoutParams(FrameLayout.LayoutParams layoutParams) {
        this.c = layoutParams;
    }

    public final void setNeedMatchWidth(boolean z) {
        this.a = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LX6(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        LIZ(C896280Yz9.LIZ(context));
    }

    public final void LIZ(BulletContainerView bulletContainerView) {
        addView(bulletContainerView);
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        addView(new FrameLayout(context) { // from class: X.0LYI
            private final C0LX6 getBulletWrapperView() {
                for (Object parent = getParent(); parent instanceof ViewGroup; parent = ((View) parent).getParent()) {
                    if (parent instanceof C0LX6) {
                        return (C0LX6) parent;
                    }
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                ViewStub viewStub = new ViewStub(context);
                viewStub.setVisibility(8);
                viewStub.setId(R.id.g2v);
                SceneContextHookUtil.setViewInvokePoint(viewStub, "com.ss.android.ugc.aweme.search.common.kiwifruit.widget.ECSearchPlayerBottomExtraLayout.initView()");
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 80;
                addView(viewStub, layoutParams);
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.kiw1.w.ECSearchPlayerBottomExtraLayout", "com_ss_android_ugc_aweme_search_common_kiwifruit_widget_ECSearchPlayerBottomExtraLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.widget.FrameLayout, android.view.View
            public final void onMeasure(int i, int i2) {
                View view;
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g2v) == null) {
                    C0LX6 bulletWrapperView = getBulletWrapperView();
                    Object obj = null;
                    if (bulletWrapperView != null) {
                        obj = (SearchPlayer) C0YN2.LIZIZ(bulletWrapperView, SearchPlayer.class);
                    }
                    if ((obj instanceof View) && (view = (View) obj) != null) {
                        super.onMeasure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
                        return;
                    } else {
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                super.onMeasure(i, i2);
            }

            @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
            public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
                Object obj;
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g2v) == null) {
                    C0LX6 bulletWrapperView = getBulletWrapperView();
                    View view = null;
                    if (bulletWrapperView != null) {
                        obj = (SearchPlayer) C0YN2.LIZIZ(bulletWrapperView, SearchPlayer.class);
                    } else {
                        obj = null;
                    }
                    if (obj instanceof View) {
                        view = (View) obj;
                    }
                    if (bulletWrapperView != null && view != null) {
                        C0LYJ c0lyjLJ = C0YN2.LJ(view, bulletWrapperView);
                        C0LYJ c0lyjLJ2 = C0YN2.LJ(this, bulletWrapperView);
                        int i5 = c0lyjLJ.LIZ - c0lyjLJ2.LIZ;
                        int i6 = c0lyjLJ.LIZIZ - c0lyjLJ2.LIZIZ;
                        super.onLayout(z, i5, i6, i5 + getMeasuredWidth(), i6 + getMeasuredHeight());
                        return;
                    }
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                }
                super.onLayout(z, i, i2, i3, i4);
            }
        }, new FrameLayout.LayoutParams(-2, -2));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.kiw1.w.ECBulletWrapperView", "com_ss_android_ugc_aweme_search_common_kiwifruit_widget_ECBulletWrapperView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
