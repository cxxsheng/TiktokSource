package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20835616Yl extends PublishGeneralAnchorSettingItem {
    public AnchorTransData r;

    private final int getPlaceholderIcon() {
        return R.drawable.__res_0x7f08324c;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.pu.ui.OrderShowPublishSettingItem", "com_ss_android_ugc_aweme_commerce_sdk_anchor_publish_ui_OrderShowPublishSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20835616Yl(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        getRightClickRegion().setVisibility(8);
        getSubtitleText().setVisibility(8);
        if (TiktokSkinHelper.isNightMode()) {
            getDivider().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060841));
        } else {
            getDivider().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06083d));
        }
    }

    public final void LJI(AnchorTransData anchorTransData) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        this.r = anchorTransData;
        ViewGroup.LayoutParams layoutParams = getTitleText().getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.rightMargin = C047S.LIZ(16);
        }
        setTagText("");
        setSubtitle("");
        setLabelText("");
        setSingleLine(true);
        AnchorTransData anchorTransData2 = this.r;
        if (anchorTransData2 != null) {
            setTagText(anchorTransData2.getAnchorTag());
            setTitle(anchorTransData2.getTitle());
            getLeftDrawableView().getHierarchy().setFailureImage(getPlaceholderIcon());
            FrescoHelper.LJIIJJI(anchorTransData2.getAnchorIcon(), getLeftDrawableView());
        }
        LIZJ();
    }
}
