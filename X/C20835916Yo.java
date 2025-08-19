package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Yo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20835916Yo extends PublishGeneralAnchorSettingItem {
    public boolean r;

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem
    public final boolean LIZIZ() {
        return false;
    }

    public final boolean getNeedJump() {
        return this.r;
    }

    public final void setNeedJump(boolean z) {
        this.r = z;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.HotSpotTagSettingItem", "com_ss_android_ugc_aweme_shortvideo_ui_HotSpotTagSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20835916Yo(Context context) {
        super(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.r = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getTitleText(), new LinearLayout.LayoutParams(-2, -2));
        getSubtitleText().setEllipsize(TextUtils.TruncateAt.END);
        getSubtitleText().setGravity(5);
        getSubtitleText().setText("未选择");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.leftMargin = (int) UIUtils.dip2Px(context, 16.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getSubtitleText(), layoutParams);
        getSubtitleText().setSingleLine(true);
        setSingleLine(true);
        setTitle("申请关联热点");
        setDrawableLeft(getContext().getResources().getDrawable(R.drawable.__res_0x7f081f94));
        getLeftDrawableView().getLayoutParams().height = (int) UIUtils.dip2Px(context, 20.0f);
        getLeftDrawableView().getLayoutParams().width = (int) UIUtils.dip2Px(context, 20.0f);
        getLeftDrawableView().setPadding((int) UIUtils.dip2Px(context, 3.0f), (int) UIUtils.dip2Px(context, 1.0f), (int) UIUtils.dip2Px(context, 3.0f), (int) UIUtils.dip2Px(context, 1.0f));
    }
}
