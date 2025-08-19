package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.041x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10742041x extends LinearLayout {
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.StickerSlideTabItemView", "com_bytedance_android_live_effect_sticker_ui_StickerSlideTabItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10742041x(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setGravity(1);
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        simpleDraweeView.setId(R.id.icon);
        SceneContextHookUtil.setViewInvokePoint(simpleDraweeView, "com.bytedance.android.live.effect.sticker.ui.StickerSlideTabItemView.<init>()");
        int iLIZ = (int) C1752906my.LIZ(context, 13.0f);
        int iLIZ2 = (int) C1752906my.LIZ(context, 3.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iLIZ, iLIZ);
        layoutParams.gravity = 1;
        layoutParams.rightMargin = iLIZ2;
        simpleDraweeView.setVisibility(8);
        addView(simpleDraweeView, layoutParams);
        View textView = new TextView(context);
        textView.setId(R.id.text);
        SceneContextHookUtil.setViewInvokePoint(textView, "com.bytedance.android.live.effect.sticker.ui.StickerSlideTabItemView.<init>()");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        addView(textView, layoutParams2);
        View view = new View(context);
        view.setId(R.id.ztz);
        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.live.effect.sticker.ui.StickerSlideTabItemView.<init>()");
        int iLIZ3 = (int) C1752906my.LIZ(context, 6.0f);
        int iLIZ4 = (int) C1752906my.LIZ(context, 9.0f);
        int iLIZ5 = (int) C1752906my.LIZ(context, 5.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(iLIZ3, iLIZ3);
        layoutParams3.topMargin = iLIZ4;
        layoutParams3.rightMargin = iLIZ5;
        addView(view, layoutParams3);
    }
}
