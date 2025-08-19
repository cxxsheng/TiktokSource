package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.RitTagTrack;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: X.0O4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617620O4f extends LinearLayout implements C0OQD {
    public List<ECRitTag> a;
    public StringBuilder b;
    public C0OIG c;
    public final C617640O4h d;

    public String getType() {
        return "user_right_tag_widget";
    }

    @Override // X.C0OQD
    public final void release() {
    }

    @Override // X.C0OQD
    public String getCurrentContentDescription() {
        String str;
        StringBuilder sb;
        StringBuilder sb2 = this.b;
        if (sb2 != null) {
            StringsKt.clear(sb2);
        }
        List<ECRitTag> list = this.a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<String> text = ((ECRitTag) it.next()).getText();
                if (text != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) text)) != null && (sb = this.b) != null) {
                    sb.append(str);
                }
            }
        }
        StringBuilder sb3 = this.b;
        if (sb3 != null) {
            return String.valueOf(sb3);
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C617620O4f(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new C617640O4h();
        setGravity(8388627);
        setOrientation(0);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.inf7.w.ECUserRightsTagWidget", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_info_widget_ECUserRightsTagWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setUserRightsAssuranceTagArea(java.util.List<com.bytedance.android.ec.model.response.ECRitTag> r16) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C617620O4f.setUserRightsAssuranceTagArea(java.util.List):void");
    }

    public final void LIZ(List<ECRitTag> tagList, C0OIG uiConfig) {
        Intrinsics.checkNotNullParameter(tagList, "tagList");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        this.b = new StringBuilder();
        this.c = uiConfig;
        if (!tagList.isEmpty()) {
            setUserRightsAssuranceTagArea(tagList);
            Iterator<T> it = tagList.iterator();
            while (it.hasNext()) {
                RitTagTrack tagTrack = ((ECRitTag) it.next()).getTagTrack();
                if (tagTrack != null) {
                    tagTrack.setVisibile(true);
                }
            }
        }
    }

    public final View LIZIZ(ECUrlModel eCUrlModel, boolean z, boolean z2) {
        LinearLayout.LayoutParams layoutParams;
        int iLIZJ;
        View viewLIZ = this.d.LIZ(new InterfaceC617650O4i<ECDraweeView>() { // from class: X.0O4V
            @Override // X.InterfaceC617650O4i
            public final String type() {
                return "tag_item_image";
            }

            @Override // X.InterfaceC617650O4i
            public final ECDraweeView create() {
                Context context = this.LIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, new LinearLayout.LayoutParams(-2, -2));
                return eCDraweeView;
            }
        });
        GenericDraweeView genericDraweeView = (GenericDraweeView) viewLIZ;
        ViewGroup.LayoutParams layoutParams2 = genericDraweeView.getLayoutParams();
        if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
            int iLIZJ2 = 0;
            if (z2) {
                iLIZJ = UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(4.0f));
            } else {
                iLIZJ = 0;
            }
            layoutParams.rightMargin = iLIZJ;
            if (z) {
                iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(4.0f));
            }
            layoutParams.leftMargin = iLIZJ2;
        }
        String firstUrl = eCUrlModel.getFirstUrl();
        if (firstUrl == null) {
            firstUrl = "";
        }
        ECFrescoHelper.bindImageResize(genericDraweeView, firstUrl, UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(eCUrlModel.getWidth())), UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(eCUrlModel.getHeight())));
        return viewLIZ;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                if (childAt.getLeft() + childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    childAt.layout(i, i2, i, i4);
                } else {
                    if (Intrinsics.areEqual(childAt.getTag(), "divider")) {
                        childAt.layout(i, i2, i, i4);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
