package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04F6, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04F6 extends RelativeLayout {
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.sti12", "com_bytedance_android_live_effect_sticker_ui_StickerItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04F6(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View view = new View(context);
        view.setId(R.id.xn7);
        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.live.effect.sticker.ui.StickerItemView.<init>()");
        int iLIZ = (int) C1752906my.LIZ(context, 58.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iLIZ, iLIZ);
        layoutParams.topMargin = C1621630sBy.LIZJ(5.0f);
        layoutParams.addRule(10);
        layoutParams.addRule(14);
        view.setBackgroundResource(R.drawable.__res_0x7f086722);
        view.setVisibility(4);
        addView(view, layoutParams);
        ImageView imageView = new ImageView(context);
        imageView.setId(R.id.image);
        SceneContextHookUtil.setViewInvokePoint(imageView, "com.bytedance.android.live.effect.sticker.ui.StickerItemView.<init>()");
        C1752906my.LIZ(context, 8.0f);
        int iLIZ2 = (int) C1752906my.LIZ(context, 54.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iLIZ2, iLIZ2);
        layoutParams2.addRule(14);
        layoutParams2.addRule(6);
        layoutParams2.topMargin = C1621630sBy.LIZJ(7.0f);
        imageView.setImageResource(R.drawable.__res_0x7f086755);
        addView(imageView, layoutParams2);
        View view2 = new View(context);
        view2.setId(R.id.ei5);
        SceneContextHookUtil.setViewInvokePoint(view2, "com.bytedance.android.live.effect.sticker.ui.StickerItemView.<init>()");
        int iLIZ3 = (int) C1752906my.LIZ(context, 6.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iLIZ3, iLIZ3);
        layoutParams3.addRule(6, imageView.getId());
        layoutParams3.addRule(7, imageView.getId());
        view2.setBackgroundResource(R.drawable.__res_0x7f086742);
        view2.setVisibility(4);
        addView(view2, layoutParams3);
        View imageView2 = new ImageView(context);
        imageView2.setId(R.id.e3s);
        SceneContextHookUtil.setViewInvokePoint(imageView2, "com.bytedance.android.live.effect.sticker.ui.StickerItemView.<init>()");
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(8, imageView.getId());
        layoutParams4.addRule(7, imageView.getId());
        imageView2.setBackgroundResource(R.drawable.__res_0x7f08675b);
        addView(imageView2, layoutParams4);
        View progressBar = new ProgressBar(context);
        progressBar.setId(R.id.loading);
        SceneContextHookUtil.setViewInvokePoint(progressBar, "com.bytedance.android.live.effect.sticker.ui.StickerItemView.<init>()");
        int iLIZ4 = (int) C1752906my.LIZ(context, 15.0f);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iLIZ4, iLIZ4);
        layoutParams5.addRule(14);
        layoutParams5.addRule(6);
        layoutParams5.topMargin = C1621630sBy.LIZJ(26.5f);
        progressBar.setVisibility(4);
        addView(progressBar, layoutParams5);
        C10859046k c10859046k = new C10859046k(context);
        c10859046k.setId(R.id.title);
        SceneContextHookUtil.setViewInvokePoint(c10859046k, "com.bytedance.android.live.effect.sticker.ui.StickerItemView.<init>()");
        c10859046k.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06123b));
        c10859046k.setTextSize(2, 10.0f);
        c10859046k.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        c10859046k.setSingleLine();
        c10859046k.setMaxEms(5);
        c10859046k.setFocusableInTouchMode(true);
        c10859046k.setHorizontalFadingEdgeEnabled(true);
        c10859046k.setImportantForAccessibility(2);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(14);
        layoutParams6.addRule(3, imageView.getId());
        layoutParams6.topMargin = C1621630sBy.LIZJ(2.0f);
        layoutParams6.bottomMargin = C1621630sBy.LIZJ(3.0f);
        addView(c10859046k, layoutParams6);
        C10859046k c10859046k2 = new C10859046k(context);
        c10859046k2.setId(R.id.y4q);
        SceneContextHookUtil.setViewInvokePoint(c10859046k2, "com.bytedance.android.live.effect.sticker.ui.StickerItemView.<init>()");
        c10859046k2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061ef8));
        c10859046k2.setTextSize(2, 8.0f);
        c10859046k2.setWidth(C1621630sBy.LIZJ(39.0f));
        c10859046k2.setHeight(C1621630sBy.LIZJ(14.0f));
        c10859046k2.setGravity(17);
        c10859046k2.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        c10859046k2.setBackgroundResource(R.drawable.__res_0x7f086724);
        c10859046k2.setText("主播在用");
        c10859046k2.setVisibility(8);
        c10859046k2.setSingleLine();
        c10859046k2.setMaxEms(5);
        c10859046k2.setFocusableInTouchMode(true);
        c10859046k2.setHorizontalFadingEdgeEnabled(true);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(6, imageView.getId());
        layoutParams7.addRule(7, imageView.getId());
        layoutParams7.topMargin = C1621630sBy.LIZJ(3.0f);
        layoutParams7.rightMargin = C1621630sBy.LIZJ(3.0f);
        addView(c10859046k2, layoutParams7);
        View view3 = new View(context);
        view3.setId(R.id.kzw);
        SceneContextHookUtil.setViewInvokePoint(view3, "com.bytedance.android.live.effect.sticker.ui.StickerItemView.<init>()");
        int iLIZ5 = (int) C1752906my.LIZ(context, 60.0f);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(iLIZ5, iLIZ5);
        layoutParams8.topMargin = C1621630sBy.LIZJ(5.0f);
        layoutParams8.addRule(10);
        layoutParams8.addRule(14);
        view3.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061efa));
        view3.setVisibility(4);
        addView(view3, layoutParams8);
    }
}
