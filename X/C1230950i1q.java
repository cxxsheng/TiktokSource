package X;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.popviewmanager.debug.UnitUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewLayout;
import com.ss.android.ugc.aweme.search.api.back.SearchBackData;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230950i1q extends FloatViewLayout {
    public final Path A;
    public final Paint r;
    public float[] s;

    /* renamed from: t, reason: collision with root package name */
    public float f3099t;
    public float u;
    public View v;
    public TextView w;
    public View x;
    public View y;
    public final RectF z;

    public final void setCloseAreaListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view = this.y;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, listener);
        }
    }

    public final void setContentAreaListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view = this.x;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewLayout, com.bytedance.dux.widget.RadiusLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.bac4.SearchBackView", "com_ss_android_ugc_aweme_search_back_SearchBackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.dux.widget.RadiusLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float left;
        float top;
        float right;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.f3099t;
        float f2 = this.u;
        View view = this.v;
        float bottom = 0.0f;
        if (view != null) {
            left = view.getLeft();
            top = view.getTop();
            right = view.getRight();
            bottom = view.getBottom();
        } else {
            left = 0.0f;
            top = 0.0f;
            right = 0.0f;
        }
        this.r.setColor(637534208);
        this.r.setMaskFilter(new BlurMaskFilter(f2, BlurMaskFilter.Blur.NORMAL));
        this.z.set(left, top + f, right, bottom + f);
        this.A.reset();
        Path path = this.A;
        RectF rectF = this.z;
        float[] fArr = this.s;
        if (fArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shadowRadiusArray");
            fArr = null;
        }
        path.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.A, this.r);
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1230950i1q(Context context, SearchBackData searchBackData) throws Throwable {
        TextView textView;
        TextPaint paint;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchBackData, "searchBackData");
        this.r = new Paint(1);
        this.z = new RectF();
        this.A = new Path();
        setLayerType(1, null);
        UnitUtils unitUtils = UnitUtils.INSTANCE;
        float fDp2px = unitUtils.dp2px(99.0f);
        float fDp2px2 = unitUtils.dp2px(108.0f);
        int screenHeight = UIUtils.getScreenHeight(getContext());
        getFloatViewConfig().setAdsorptionLeftFlag(true);
        getFloatViewConfig().setNeedLRWeltWhenDrag(true);
        getFloatViewConfig().setAdsorptionLeftStart(fDp2px);
        getFloatViewConfig().setAdsorptionLeftEnd(screenHeight - fDp2px2);
        getFloatViewConfig().setDragFlag(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d09b9, this, true);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w3__res_0x7f0a96e0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w3__res_0x7f0a96e3);
        this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w4a);
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w3_);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w39);
        TextView textView2 = this.w;
        if (textView2 != null && (paint = textView2.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
        String btnName = searchBackData.getBtnName();
        if (btnName != null && btnName.length() != 0 && (textView = this.w) != null) {
            textView.setText(btnName);
        }
        float fDip2Px = UIUtils.dip2Px(getContext(), 20.0f);
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 8.0f);
        setPadding(0, iDip2Px, iDip2Px, iDip2Px);
        View view = this.v;
        if (view != null) {
            LayoutParamsExtKt.setLayoutGravity(view, 16);
        }
        this.s = new float[]{0.0f, 0.0f, fDip2Px, fDip2Px, fDip2Px, fDip2Px, 0.0f, 0.0f};
        this.f3099t = UIUtils.dip2Px(getContext(), 2.0f);
        this.u = UIUtils.dip2Px(getContext(), 5.0f);
    }
}
