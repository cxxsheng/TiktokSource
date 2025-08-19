package X;

import Y.ACListenerS17S0200000_3;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Z7, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16Z7 extends PublishGeneralAnchorSettingItem implements InterfaceC20835416Yj {
    public AnchorPublishStruct r;

    public View getView() {
        return this;
    }

    public void setOnWindowVisibilityChangedListener(InterfaceC20840616a9 l) {
        Intrinsics.checkNotNullParameter(l, "l");
    }

    public final void LJI() {
        int tagAnchorDefaultDrawable;
        setDrawableRight(R.drawable.__res_0x7f08345e);
        setTagText("");
        setSubtitle("");
        setLabelText("");
        setSingleLine(true);
        AnchorPublishStruct anchorPublishStruct = this.r;
        if (anchorPublishStruct != null) {
            setTitle(TextUtils.concat(getContext().getString(R.string.__res_0x7f1116e4), anchorPublishStruct.getTitle()).toString());
            String strLJ = anchorPublishStruct.LJ();
            if (strLJ != null) {
                if (Intrinsics.areEqual("star_order", anchorPublishStruct.LIZJ())) {
                    setLabelText(strLJ);
                } else {
                    setSubtitle(strLJ);
                }
            }
            GenericDraweeHierarchy hierarchy = getLeftDrawableView().getHierarchy();
            int type = anchorPublishStruct.getType();
            if (type == AnchorBusinessType.SEEDING.getTYPE()) {
                tagAnchorDefaultDrawable = R.drawable.__res_0x7f083257;
            } else if (type != AnchorBusinessType.MICRO_APP.getTYPE() && type != AnchorBusinessType.IDOL.getTYPE()) {
                if (type == AnchorBusinessType.ARTICLE.getTYPE()) {
                    tagAnchorDefaultDrawable = R.drawable.__res_0x7f08324e;
                } else if (type == AnchorBusinessType.LIVE_RESERVATION.getTYPE()) {
                    tagAnchorDefaultDrawable = R.drawable.__res_0x7f08438d;
                } else if (type == AnchorBusinessType.MEDIUM.getTYPE()) {
                    tagAnchorDefaultDrawable = R.drawable.__res_0x7f08324b;
                } else if (type == AnchorBusinessType.FILM.getTYPE()) {
                    tagAnchorDefaultDrawable = R.drawable.__res_0x7f083247;
                } else if (type == AnchorBusinessType.GAME.getTYPE()) {
                    tagAnchorDefaultDrawable = R.drawable.__res_0x7f083248;
                } else if (type == AnchorBusinessType.COUPON.getTYPE()) {
                    if (Intrinsics.areEqual((Object) null, "star_order")) {
                        tagAnchorDefaultDrawable = R.drawable.__res_0x7f083255;
                    } else {
                        tagAnchorDefaultDrawable = R.drawable.__res_0x7f082a05;
                    }
                } else {
                    tagAnchorDefaultDrawable = type != AnchorBusinessType.EC_INSTANT_ANCHOR.getTYPE() ? R.drawable.__res_0x7f08324f : R.drawable.__res_0x7f08324f;
                }
            } else {
                tagAnchorDefaultDrawable = R.drawable.__res_0x7f08324a;
            }
            hierarchy.setFailureImage(tagAnchorDefaultDrawable);
            FrescoHelper.LJIIJJI(anchorPublishStruct.LJI(), getLeftDrawableView());
            String strLJ2 = anchorPublishStruct.LJ();
            if (strLJ2 != null) {
                setSubtitle(strLJ2);
            }
        }
        LIZJ();
    }

    public C16Z7(Context context) {
        super(context);
    }

    public final void LJII(AnchorPublishStruct anchorPublishStruct) {
        this.r = anchorPublishStruct;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.an.ui.GeneralAnchorSettingItem", "com_ss_android_ugc_aweme_commercialize_anchor_ui_GeneralAnchorSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        String string = null;
        if (this.q) {
            TextView titleText = getTitleText();
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) getTitleText().getText());
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f112353);
            }
            sb.append(string);
            titleText.setContentDescription(StringBuilderCache.release(sb));
            return;
        }
        TextView titleText2 = getTitleText();
        Context context2 = getContext();
        if (context2 != null) {
            string = context2.getString(R.string.__res_0x7f112383);
        }
        titleText2.setContentDescription(string);
    }

    public C16Z7(Context context, int i) {
        super(context, 0);
    }

    public final void LJIIIIZZ(UrlModel addIcon, String title, String tag, Function0 clearAction) {
        String string;
        Intrinsics.checkNotNullParameter(addIcon, "addIcon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(clearAction, "clearAction");
        FrescoHelper.LJIIJJI(addIcon, getLeftDrawableView());
        setDrawableRight(R.drawable.__res_0x7f083244);
        ImageView iconRight = getIconRight();
        Context context = getContext();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f11232d);
        } else {
            string = null;
        }
        iconRight.setContentDescription(string);
        setRightIconListener(new ACListenerS17S0200000_3(this, clearAction, 64));
        setTagText(tag);
        setTitle(title);
        setSubtitle("");
        setLabelText("");
    }
}
