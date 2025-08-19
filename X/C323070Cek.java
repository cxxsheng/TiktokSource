package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice.AnchorV4Tab;
import com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice.Group;
import com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice.TabSelection;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323070Cek extends LinearLayout {
    public Map<Integer, View> a;
    public TextWithOneIconElementView b;
    public AnchorV4Tab c;
    public final C337460D4r d;

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.rec98.AnchorV4ReceivingNoticeView", "com_bytedance_android_shopping_anchorv4_voavhs_receivingnotice_AnchorV4ReceivingNoticeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C323070Cek(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        C337460D4r c337460D4r = new C337460D4r(this);
        this.d = c337460D4r;
        LinearLayout.inflate(context, R.layout.__res_0x7f0d3408, this);
        setOrientation(1);
        setBackgroundColor(-1);
        c337460D4r.LJFF(new Radius(8, 8, 8, 8));
        ((LinearLayout) LIZ(R.id.tcq)).setShowDividers(2);
        ((LinearLayout) LIZ(R.id.tcq)).setDividerDrawable(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(138)));
        ((LinearLayout) LIZ(R.id.vi4)).setShowDividers(2);
    }

    public final void LIZJ(TextWithOneIconElementView textWithOneIconElementView, AnchorV4Tab anchorV4Tab, Boolean bool) {
        String statusId;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            TextWithOneIconElementView.LIZ(textWithOneIconElementView, anchorV4Tab.getTabName(), TabSelection.SELECTED.getValue(), false, null, 12);
            this.b = textWithOneIconElementView;
            this.c = anchorV4Tab;
        } else {
            if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                TextWithOneIconElementView.LIZ(textWithOneIconElementView, anchorV4Tab.getTabName(), TabSelection.UNSELECTED.getValue(), false, null, 12);
                return;
            }
            if (bool == null) {
                TextWithOneIconElementView.LIZ(textWithOneIconElementView, anchorV4Tab.getTabName(), null, false, null, 14);
                TextWithOneIconElement tabName = anchorV4Tab.getTabName();
                if (tabName != null) {
                    statusId = tabName.getStatusId();
                } else {
                    statusId = null;
                }
                if (!Intrinsics.areEqual(statusId, TabSelection.SELECTED.getValue())) {
                    return;
                }
                this.b = textWithOneIconElementView;
                this.c = anchorV4Tab;
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public final void LIZIZ(List list, InterfaceC319430CXi interfaceC319430CXi, boolean z) {
        boolean z2;
        int iLIZIZ;
        TagsScrollBoxComponent headButtons;
        List<TextWithOneIconElement> buttonList;
        TextWithOneIconElement textWithOneIconElement;
        ImageModel icon;
        int iLIZIZ2;
        int iLIZIZ3;
        List<TextWithOneIconElement> buttonList2;
        TextWithOneIconElement textWithOneIconElement2;
        int i = R.id.vi4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LIZ(R.id.vi4));
        if (list != null) {
            ?? r5 = 0;
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Group group = (Group) obj;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3409, (ViewGroup) LIZ(i), r5);
                if (z) {
                    viewInflate.setPadding(r5, C357840Dtj.LIZIZ(16), r5, C357840Dtj.LIZIZ(16));
                }
                int i4 = R.id.j_z_res_0x7f0a45ec;
                ((LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j_z_res_0x7f0a45ec)).setShowDividers(2);
                ((LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j_z_res_0x7f0a45ec)).setDividerDrawable(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(144)));
                ((TextElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.h12)).LJIJJ(group.getGroupName());
                List<LongContentLabelComponent> groupTips = group.getGroupTips();
                if (groupTips != null) {
                    int i5 = 0;
                    LongContentLabelComponent longContentLabelComponent = null;
                    for (Object obj2 : groupTips) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        LongContentLabelComponent longContentLabelComponent2 = (LongContentLabelComponent) obj2;
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        LongContentLabelComponentView longContentLabelComponentView = new LongContentLabelComponentView(context2, null, null);
                        longContentLabelComponentView.bind(longContentLabelComponent2);
                        TagsScrollBoxComponent headButtons2 = longContentLabelComponent2.getHeadButtons();
                        if (headButtons2 != null && (buttonList2 = headButtons2.getButtonList()) != null && (textWithOneIconElement2 = (TextWithOneIconElement) CollectionsKt___CollectionsKt.firstOrNull((List) buttonList2)) != null && textWithOneIconElement2.getIcon() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, i4);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        if (i5 != 0) {
                            if (longContentLabelComponent != null && !z2 && (headButtons = longContentLabelComponent.getHeadButtons()) != null && (buttonList = headButtons.getButtonList()) != null && (textWithOneIconElement = (TextWithOneIconElement) CollectionsKt___CollectionsKt.firstOrNull((List) buttonList)) != null && (icon = textWithOneIconElement.getIcon()) != null) {
                                ECUrlModel remote = icon.getRemote();
                                if (remote != null) {
                                    iLIZIZ2 = C357840Dtj.LIZIZ(Integer.valueOf(remote.getWidth()));
                                } else {
                                    iLIZIZ2 = 0;
                                }
                                TagsScrollBoxComponent headButtons3 = longContentLabelComponent.getHeadButtons();
                                if (headButtons3 != null) {
                                    iLIZIZ3 = C357840Dtj.LIZIZ(Integer.valueOf(headButtons3.getSpace()));
                                } else {
                                    iLIZIZ3 = 0;
                                }
                                iLIZIZ = (iLIZIZ2 + iLIZIZ3) - C357840Dtj.LIZIZ(Double.valueOf(0.5d));
                            } else {
                                iLIZIZ = 0;
                            }
                            layoutParams.leftMargin = iLIZIZ;
                        }
                        viewGroup.addView(longContentLabelComponentView, layoutParams);
                        if (z2) {
                            longContentLabelComponent = longContentLabelComponent2;
                        }
                        i5 = i6;
                        i = R.id.vi4;
                        i4 = R.id.j_z_res_0x7f0a45ec;
                    }
                }
                ((ViewGroup) LIZ(i)).addView(viewInflate);
                i2 = i3;
                r5 = 0;
            }
        }
        ExtensionsKt.LJ((ViewGroup) LIZ(i), interfaceC319430CXi);
    }
}
