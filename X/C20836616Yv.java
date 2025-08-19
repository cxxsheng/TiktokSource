package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20836616Yv extends PublishGeneralAnchorSettingItem {
    public String r;
    public boolean s;

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem
    public final boolean LIZIZ() {
        return false;
    }

    public final String getDefaultDescription() {
        return this.r;
    }

    public final void LJI() {
        this.s = true;
        setTitle(getContext().getResources().getString(R.string.__res_0x7f1102b4));
        String str = this.r;
        if (str == null) {
            str = "";
        }
        setSubtitle(str);
        setDrawableRight(R.drawable.__res_0x7f08345e);
        LIZJ();
    }

    public final void setClearState(boolean z) {
        this.s = z;
    }

    public final void setDefaultDescription(String str) {
        this.r = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20836616Yv(Context context) {
        super(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setSingleLine(true);
        setDrawableLeft(R.drawable.__res_0x7f083256);
        setTagText("");
        LJI();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mar9.pu.EnterpriseMarketingToolPublishSettingItem", "com_ss_android_ugc_aweme_enterprise_marketingtools_publish_EnterpriseMarketingToolPublishSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
