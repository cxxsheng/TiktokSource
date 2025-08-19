package X;

import Y.ACListenerS17S0200000_3;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Yf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20835016Yf extends PublishGeneralAnchorSettingItem {
    public boolean r;
    public AnchorPublishStruct s;

    /* renamed from: t, reason: collision with root package name */
    public int f4300t;
    public int u;

    public final void setStateChangeCB(InterfaceC20835116Yg interfaceC20835116Yg) {
    }

    public final AnchorPublishStruct getAnchorStruct() {
        return this.s;
    }

    public final void LJI() {
        int type;
        setDrawableRight(R.drawable.__res_0x7f081213);
        AnchorPublishStruct anchorPublishStruct = this.s;
        if (anchorPublishStruct != null) {
            type = anchorPublishStruct.getType();
        } else {
            type = 0;
        }
        if (type == AnchorBusinessType.EC_MALL_ANCHOR.getTYPE()) {
            this.f4300t = R.string.__res_0x7f1116d3;
            this.u = R.drawable.__res_0x7f0810a5;
        } else if (type == AnchorBusinessType.EC_STORE_ANCHOR.getTYPE()) {
            this.f4300t = R.string.__res_0x7f1116dd;
            this.u = R.drawable.__res_0x7f0810a8;
        } else if (type == AnchorBusinessType.EC_BOOK_ANCHOR.getTYPE()) {
            this.f4300t = R.string.__res_0x7f1116cf;
            this.u = R.drawable.__res_0x7f0810a3;
        } else if (type == AnchorBusinessType.EC_SHOP_STORE_ANCHOR.getTYPE()) {
            this.f4300t = R.string.__res_0x7f1116dc;
            this.u = R.drawable.__res_0x7f0810a7;
        } else if (type == AnchorBusinessType.EC_SEARCH_ANCHOR.getTYPE()) {
            this.f4300t = R.string.__res_0x7f1116d5;
            this.u = R.drawable.__res_0x7f0810a6;
        } else if (type == AnchorBusinessType.EC_INSTANT_ANCHOR.getTYPE()) {
            this.f4300t = R.string.__res_0x7f11178e;
            this.u = R.drawable.__res_0x7f08109b;
        } else if (type == AnchorBusinessType.EC_FOOD_TAKEOUT_ANCHOR.getTYPE()) {
            this.f4300t = R.string.__res_0x7f11178d;
            this.u = R.drawable.__res_0x7f08109b;
        }
        int i = this.f4300t;
        if (i > 0) {
            setTitle(i);
        }
        int i2 = this.u;
        if (i2 > 0) {
            setDrawableLeft(i2);
        }
        setSubtitle((String) null);
        LIZJ();
    }

    public final void setAnchorStruct(AnchorPublishStruct anchorPublishStruct) {
        this.s = anchorPublishStruct;
    }

    public C20835016Yf(Context context) {
        super(context);
        this.f4300t = -1;
        this.u = -1;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.ECCommonAnchorPublishSettingItem", "com_ss_android_ugc_aweme_commerce_sdk_anchor_ECCommonAnchorPublishSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setECAnchorInfo(AnchorTransData anchorTransData) {
        if (anchorTransData == null) {
            return;
        }
        if (!TextUtils.isEmpty(anchorTransData.getTitle())) {
            setTitle(anchorTransData.getTitle());
            this.r = true;
            FrescoHelper.LJIIJJI(anchorTransData.getAnchorIcon(), getLeftDrawableView());
        } else {
            setTitle(this.f4300t);
            setDrawableLeft(this.u);
            this.r = false;
        }
        setSubtitle((String) null);
    }

    public final void LJII(UrlModel addIcon, String title, String tag, Function0<Unit> clearAction) {
        String string;
        Intrinsics.checkNotNullParameter(addIcon, "addIcon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(clearAction, "clearAction");
        FrescoHelper.LJIIJJI(addIcon, getLeftDrawableView());
        setDrawableRight(R.drawable.__res_0x7f0811e8);
        ImageView iconRight = getIconRight();
        Context context = getContext();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f11179e);
        } else {
            string = null;
        }
        iconRight.setContentDescription(string);
        setRightIconListener(new ACListenerS17S0200000_3(this, clearAction, 63));
        setTagText(tag);
        setTitle(title);
        setSubtitle("");
        setLabelText("");
    }
}
