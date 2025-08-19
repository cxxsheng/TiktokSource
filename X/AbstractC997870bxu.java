package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.view.C2TextStyleLoader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.card.NearbyC2AnchorMob;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.ugc.aweme.GrouponDualRoomInfoStruct;
import com.ss.ugc.aweme.NearbyFeedDualAnchorInfoStruct;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bxu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC997870bxu extends LinearLayout implements InterfaceC997790bxm {
    public DuxTextView a;
    public SmartImageView b;
    public DuxTextView c;
    public SmartImageView d;
    public SmartImageView e;
    public TextView f;
    public Aweme g;
    public NearbyPageType h;

    public abstract void LJ();

    @Override // X.InterfaceC997790bxm
    public abstract /* synthetic */ View getView();

    public final SmartImageView getIcAnchor() {
        return this.b;
    }

    public final SmartImageView getIcGroup() {
        return this.d;
    }

    public final Aweme getMAweme() {
        return this.g;
    }

    public final NearbyPageType getMPageType() {
        return this.h;
    }

    public final SmartImageView getSplit() {
        return this.e;
    }

    public final DuxTextView getTvAnchor() {
        return this.a;
    }

    public final DuxTextView getTvName() {
        return this.c;
    }

    public final TextView getTvRightTag() {
        return this.f;
    }

    private final NearbyVideoAttribute.NearbyTags getGrouponBottomRightTag() {
        NearbyVideoAttribute nearbyVideoAttribute;
        Aweme aweme = this.g;
        if (aweme != null && (nearbyVideoAttribute = aweme.nearbyVideoAttribute) != null) {
            return nearbyVideoAttribute.grouponBottomRightTag;
        }
        return null;
    }

    private final NearbyVideoAttribute.NearbyTags getGrouponBottomTag() {
        NearbyVideoAttribute nearbyVideoAttribute;
        Aweme aweme = this.g;
        if (aweme != null && (nearbyVideoAttribute = aweme.nearbyVideoAttribute) != null) {
            return nearbyVideoAttribute.grouponBottomTag;
        }
        return null;
    }

    @Override // X.InterfaceC997790bxm
    public final void LIZ() {
        Aweme aweme = this.g;
        if (aweme != null) {
            C972830bJW<NearbyC2AnchorMob> c972830bJW = NearbyC2AnchorMob.LIZJ;
            NearbyC2AnchorMob nearbyC2AnchorMobLIZ = C985040bdD.LIZ(this.h);
            if (nearbyC2AnchorMobLIZ != null) {
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                nearbyC2AnchorMobLIZ.LIZ(aid, aweme.nearbyFeedDualAnchorInfo);
            }
        }
    }

    public C2226908hE getGrouponIcon() {
        UrlStruct groupIcon;
        NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStructLIZJ = LIZJ(this.g);
        if (nearbyFeedDualAnchorInfoStructLIZJ != null && (groupIcon = nearbyFeedDualAnchorInfoStructLIZJ.getGroupIcon()) != null) {
            return C997920bxz.LIZ(groupIcon);
        }
        return null;
    }

    private final String getAnchorIconText() {
        NearbyVideoAttribute nearbyVideoAttribute;
        NearbyVideoAttribute.NearbyTags nearbyTags;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct;
        String str;
        Aweme aweme = this.g;
        if (aweme != null && (nearbyVideoAttribute = aweme.nearbyVideoAttribute) != null && (nearbyTags = nearbyVideoAttribute.grouponBottomTag) != null && (grouponTagStruct = nearbyTags.c) != null && (grouponTextStruct = grouponTagStruct.b) != null && (str = grouponTextStruct.a) != null) {
            return str;
        }
        NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStructLIZJ = LIZJ(aweme);
        if (nearbyFeedDualAnchorInfoStructLIZJ != null) {
            return nearbyFeedDualAnchorInfoStructLIZJ.getAnchorIconText();
        }
        return null;
    }

    private final String getAnchorName() {
        NearbyVideoAttribute nearbyVideoAttribute;
        NearbyVideoAttribute.NearbyTags nearbyTags;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct;
        String str;
        Aweme aweme = this.g;
        if (aweme != null && (nearbyVideoAttribute = aweme.nearbyVideoAttribute) != null && (nearbyTags = nearbyVideoAttribute.grouponBottomTag) != null && (grouponTagStruct = nearbyTags.e) != null && (grouponTextStruct = grouponTagStruct.b) != null && (str = grouponTextStruct.a) != null) {
            return str;
        }
        NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStructLIZJ = LIZJ(aweme);
        if (nearbyFeedDualAnchorInfoStructLIZJ != null) {
            return nearbyFeedDualAnchorInfoStructLIZJ.getName();
        }
        return null;
    }

    public final boolean LIZLLL() {
        SmartImageView smartImageView = this.b;
        if (smartImageView != null && ViewExtensionsKt.isVisibile(smartImageView)) {
            return true;
        }
        DuxTextView duxTextView = this.a;
        if (duxTextView != null && ViewExtensionsKt.isVisibile(duxTextView)) {
            return true;
        }
        DuxTextView duxTextView2 = this.c;
        if (duxTextView2 != null && ViewExtensionsKt.isVisibile(duxTextView2)) {
            return true;
        }
        SmartImageView smartImageView2 = this.b;
        if (smartImageView2 != null && ViewExtensionsKt.isVisibile(smartImageView2)) {
            return true;
        }
        TextView textView = this.f;
        if (textView != null && ViewExtensionsKt.isVisibile(textView)) {
            return true;
        }
        return false;
    }

    private final C2226908hE getAnchorIcon() {
        UrlStruct anchorIcon;
        NearbyVideoAttribute.NearbyTags nearbyTags;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct;
        UrlModel urlModel;
        NearbyVideoAttribute.NearbyTags nearbyTags2;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct2;
        UrlModel urlModel2;
        Aweme aweme = this.g;
        if (aweme != null) {
            NearbyVideoAttribute nearbyVideoAttribute = aweme.nearbyVideoAttribute;
            if (nearbyVideoAttribute != null && (nearbyTags2 = nearbyVideoAttribute.grouponBottomTag) != null && (grouponTagStruct2 = nearbyTags2.c) != null && (urlModel2 = grouponTagStruct2.a) != null) {
                return C2227308hI.LIZ(urlModel2);
            }
            NearbyVideoAttribute nearbyVideoAttribute2 = aweme.nearbyVideoAttribute;
            if (nearbyVideoAttribute2 != null && (nearbyTags = nearbyVideoAttribute2.grouponBottomTag) != null && (grouponTagStruct = nearbyTags.e) != null && (urlModel = grouponTagStruct.a) != null) {
                return C2227308hI.LIZ(urlModel);
            }
        }
        NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStructLIZJ = LIZJ(aweme);
        if (nearbyFeedDualAnchorInfoStructLIZJ != null && (anchorIcon = nearbyFeedDualAnchorInfoStructLIZJ.getAnchorIcon()) != null) {
            return C997920bxz.LIZ(anchorIcon);
        }
        return null;
    }

    public void LJFF() {
        C2226908hE grouponIcon = getGrouponIcon();
        SmartImageView smartImageView = this.d;
        if (smartImageView != null) {
            if (grouponIcon != null) {
                smartImageView.setVisibility(0);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(grouponIcon);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                DuxTextView duxTextView = this.c;
                if (duxTextView != null) {
                    ViewExtKt.LIZJ((int) UIUtils.dip2Px(smartImageView.getContext(), 4.0f), duxTextView);
                    return;
                }
                return;
            }
            smartImageView.setVisibility(8);
            DuxTextView duxTextView2 = this.c;
            if (duxTextView2 == null) {
                return;
            }
            ViewExtKt.LIZJ((int) UIUtils.dip2Px(smartImageView.getContext(), 8.0f), duxTextView2);
        }
    }

    public void LJI() {
        String anchorName;
        UrlModel urlModel;
        SmartImageView smartImageView = this.e;
        if (smartImageView != null) {
            String anchorIconText = getAnchorIconText();
            if (anchorIconText != null && anchorIconText.length() != 0 && (anchorName = getAnchorName()) != null && anchorName.length() != 0) {
                ViewExtensionsKt.LJIIIIZZ(smartImageView);
                smartImageView.setImageDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smartImageView.getContext(), R.color.__res_0x7f0614ab)));
                NearbyVideoAttribute.NearbyTags grouponBottomTag = getGrouponBottomTag();
                if (grouponBottomTag != null && (urlModel = grouponBottomTag.d) != null) {
                    NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(NearbyFeedPreloadManager.LJIIIIZZ(urlModel));
                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.display();
                    return;
                }
                return;
            }
            ViewExtensionsKt.makeGone(smartImageView);
        }
    }

    public final void setIcAnchor(SmartImageView smartImageView) {
        this.b = smartImageView;
    }

    public final void setIcGroup(SmartImageView smartImageView) {
        this.d = smartImageView;
    }

    public final void setMAweme(Aweme aweme) {
        this.g = aweme;
    }

    public final void setSplit(SmartImageView smartImageView) {
        this.e = smartImageView;
    }

    public final void setTvAnchor(DuxTextView duxTextView) {
        this.a = duxTextView;
    }

    public final void setTvName(DuxTextView duxTextView) {
        this.c = duxTextView;
    }

    public final void setTvRightTag(TextView textView) {
        this.f = textView;
    }

    public final void setMPageType(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<set-?>");
        this.h = nearbyPageType;
    }

    public static NearbyFeedDualAnchorInfoStruct LIZJ(Aweme aweme) {
        if (aweme != null) {
            NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct = aweme.nearbyFeedDualAnchorInfo;
            if (nearbyFeedDualAnchorInfoStruct == null) {
                GrouponDualRoomInfoStruct grouponDualRoomInfoStruct = aweme.grouponDualRoomInfoStruct;
                if (grouponDualRoomInfoStruct != null) {
                    return grouponDualRoomInfoStruct.getAnchorInfo();
                }
                return null;
            }
            return nearbyFeedDualAnchorInfoStruct;
        }
        return null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.car.BaseNearbyCardAnchorView", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_card_BaseNearbyCardAnchorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC997790bxm
    public final void LIZIZ(Aweme aweme, NearbyPageType pageType) {
        String aid;
        NearbyVideoAttribute nearbyVideoAttribute;
        String str;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct2;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct3;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct2;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct3;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct4;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct4;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct5;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.h = pageType;
        this.g = aweme;
        C2226908hE anchorIcon = getAnchorIcon();
        SmartImageView smartImageView = this.b;
        if (smartImageView != null) {
            if (anchorIcon != null) {
                smartImageView.setVisibility(0);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(anchorIcon);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.into(this.b);
                lightenImageRequestBuilderLoad.display();
            } else {
                smartImageView.setVisibility(8);
            }
        }
        String anchorIconText = getAnchorIconText();
        DuxTextView duxTextView = this.a;
        NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct = null;
        if (duxTextView != null) {
            if (anchorIconText != null && anchorIconText.length() != 0) {
                ViewExtensionsKt.LJIIIIZZ(duxTextView);
                duxTextView.setText(anchorIconText);
                NearbyVideoAttribute.NearbyTags grouponBottomTag = getGrouponBottomTag();
                if (grouponBottomTag != null && (grouponTagStruct5 = grouponBottomTag.c) != null) {
                    grouponTextStruct4 = grouponTagStruct5.b;
                } else {
                    grouponTextStruct4 = null;
                }
                C2TextStyleLoader.LIZ(duxTextView, grouponTextStruct4, C2TextStyleLoader.LIZLLL(R.color.__res_0x7f060095, false, 12), false, false);
            } else {
                ViewExtensionsKt.makeGone(duxTextView);
            }
        }
        LJI();
        String anchorName = getAnchorName();
        DuxTextView duxTextView2 = this.c;
        if (duxTextView2 != null) {
            if (anchorName != null && anchorName.length() != 0) {
                ViewExtensionsKt.LJIIIIZZ(duxTextView2);
                duxTextView2.setText(anchorName);
                NearbyVideoAttribute.NearbyTags grouponBottomTag2 = getGrouponBottomTag();
                if (grouponBottomTag2 != null && (grouponTagStruct4 = grouponBottomTag2.e) != null) {
                    grouponTextStruct3 = grouponTagStruct4.b;
                } else {
                    grouponTextStruct3 = null;
                }
                C2TextStyleLoader.LIZ(duxTextView2, grouponTextStruct3, C2TextStyleLoader.LIZLLL(R.color.__res_0x7f060095, false, 12), false, false);
            } else {
                ViewExtensionsKt.makeGone(duxTextView2);
            }
        }
        LJFF();
        Aweme aweme2 = this.g;
        if (aweme2 != null && (nearbyVideoAttribute = aweme2.nearbyVideoAttribute) != null && nearbyVideoAttribute.hasAdTag) {
            NearbyVideoAttribute.NearbyTags grouponBottomRightTag = getGrouponBottomRightTag();
            if (grouponBottomRightTag != null && (grouponTagStruct3 = grouponBottomRightTag.e) != null && (grouponTextStruct2 = grouponTagStruct3.b) != null) {
                str = grouponTextStruct2.a;
            } else {
                str = null;
            }
            if (!C1009520cGh.LIZ(str)) {
                str = "广告";
            }
            TextView textView = this.f;
            if (textView != null) {
                ViewExtensionsKt.LJIIIIZZ(textView);
                NearbyVideoAttribute.NearbyTags grouponBottomRightTag2 = getGrouponBottomRightTag();
                if (grouponBottomRightTag2 != null && (grouponTagStruct = grouponBottomRightTag2.e) != null && grouponTagStruct.b != null) {
                    NearbyVideoAttribute.NearbyTags grouponBottomRightTag3 = getGrouponBottomRightTag();
                    if (grouponBottomRightTag3 != null && (grouponTagStruct2 = grouponBottomRightTag3.e) != null) {
                        grouponTextStruct = grouponTagStruct2.b;
                    } else {
                        grouponTextStruct = null;
                    }
                    C2TextStyleLoader.LIZ(textView, grouponTextStruct, C2TextStyleLoader.LIZLLL(R.color.__res_0x7f0614a0, false, 12), false, false);
                }
                textView.setText(str);
            }
            Integer numLIZIZ = C997880bxv.LIZIZ(getGrouponBottomRightTag());
            if (numLIZIZ != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = numLIZIZ.intValue();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06149f);
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(getContext().getResources().getDimension(R.dimen.__res_0x7f070897));
            gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            setBackground(gradientDrawable);
        } else {
            TextView textView2 = this.f;
            if (textView2 != null) {
                ViewExtensionsKt.makeGone(textView2);
            }
        }
        LJ();
        C972830bJW<NearbyC2AnchorMob> c972830bJW = NearbyC2AnchorMob.LIZJ;
        NearbyC2AnchorMob nearbyC2AnchorMobLIZ = C985040bdD.LIZ(this.h);
        if (nearbyC2AnchorMobLIZ != null) {
            Aweme aweme3 = this.g;
            if (aweme3 == null || (aid = aweme3.getAid()) == null) {
                aid = "";
            }
            Aweme aweme4 = this.g;
            if (aweme4 != null) {
                nearbyFeedDualAnchorInfoStruct = aweme4.nearbyFeedDualAnchorInfo;
            }
            nearbyC2AnchorMobLIZ.LIZIZ(aid, nearbyFeedDualAnchorInfoStruct);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC997870bxu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = NearbyPageType.TAB_NEARBY;
    }
}
