package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.KolReviewElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.MediaScrollBoxComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.TagsScrollBoxComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.MediaBoxElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.MultiCommentComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CgF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324000CgF extends RelativeLayout implements ActionHubAccessor {
    public final C337460D4r A;
    public AnchorV4VM B;
    public AnchorV4CommentMeta C;
    public boolean D;
    public InterfaceC319430CXi a;
    public Map<Integer, View> b;
    public final LongContentLabelComponentView c;
    public final TagsScrollBoxComponentView d;
    public final TagsScrollBoxComponentView e;
    public final TextElementView f;
    public final MediaScrollBoxComponentView g;
    public final LinearLayout h;
    public final View i;
    public final LongContentLabelComponentView j;
    public final MediaScrollBoxComponentView k;
    public final LongContentLabelComponentView l;

    /* renamed from: m, reason: collision with root package name */
    public final LinearLayout f1462m;
    public final View n;
    public final View o;
    public final LongContentLabelComponentView p;
    public final TagsScrollBoxComponentView q;
    public final View r;
    public final LongContentLabelComponentView s;

    /* renamed from: t, reason: collision with root package name */
    public final ConstraintLayout f1463t;
    public final TextWithOneIconElementView u;
    public final TextElementView v;
    public final TextWithOneIconElementView w;
    public final TextWithOneIconElementView x;
    public final MediaBoxElementView y;
    public final HorizontalScrollView z;

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Action associatedAction() {
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Object descriptionVO() {
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final InterfaceC319430CXi actionHub() {
        return this.a;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final void dispatchPossibleShow() {
        ActionHubAccessor.DefaultImpls.LIZIZ(this);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final String getOnLimitClickBindKey(Action action) {
        return ActionHubAccessor.DefaultImpls.LIZJ(action);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public void setActionHub(InterfaceC319430CXi hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.a = hub;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.A.LJ(canvas);
        super.draw(canvas);
        this.A.LIZLLL(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.com4.AnchorV4CommentView", "com_bytedance_android_shopping_anchorv4_voavhs_comment_AnchorV4CommentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setKolReviewV1(AnchorV4CommentDisplay anchorV4CommentDisplay) {
        TextWithOneIconElement textWithOneIconElement;
        TextWithOneIconElement textWithOneIconElement2;
        TextWithOneIconElementView.LIZ(this.u, anchorV4CommentDisplay.getKolReviewUser(), null, false, null, 14);
        this.v.LJIJJ(anchorV4CommentDisplay.getKolReviewContent());
        List<TextWithOneIconElement> kolReviewStatistics = anchorV4CommentDisplay.getKolReviewStatistics();
        if (kolReviewStatistics != null && (textWithOneIconElement2 = (TextWithOneIconElement) CollectionsKt___CollectionsKt.getOrNull(kolReviewStatistics, 0)) != null) {
            TextWithOneIconElementView.LIZ(this.w, textWithOneIconElement2, null, false, null, 14);
        }
        List<TextWithOneIconElement> kolReviewStatistics2 = anchorV4CommentDisplay.getKolReviewStatistics();
        if (kolReviewStatistics2 != null && (textWithOneIconElement = (TextWithOneIconElement) CollectionsKt___CollectionsKt.getOrNull(kolReviewStatistics2, 1)) != null) {
            TextWithOneIconElementView.LIZ(this.x, textWithOneIconElement, null, false, null, 14);
        }
        MediaBoxElementView.LIZIZ(this.y, anchorV4CommentDisplay.getKolReviewVideo(), null, true, 2);
    }

    private final void setDividerVisibility(AnchorV4CommentDisplay anchorV4CommentDisplay) {
        boolean z;
        boolean z2;
        boolean z3;
        TagsScrollBoxComponent headButtons;
        List<TextWithOneIconElement> buttonList;
        TagsScrollBoxComponent headButtons2;
        List<TextWithOneIconElement> buttonList2;
        TagsScrollBoxComponent headButtons3;
        List<TextWithOneIconElement> buttonList3;
        TagsScrollBoxComponent headButtons4;
        List<TextWithOneIconElement> buttonList4;
        LongContentLabelComponent buyersShowTitle = anchorV4CommentDisplay.getBuyersShowTitle();
        boolean z4 = false;
        if (buyersShowTitle != null && (headButtons4 = buyersShowTitle.getHeadButtons()) != null && (buttonList4 = headButtons4.getButtonList()) != null && (!buttonList4.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        LongContentLabelComponent otherGoodsReviewTitle = anchorV4CommentDisplay.getOtherGoodsReviewTitle();
        if (otherGoodsReviewTitle != null && (headButtons3 = otherGoodsReviewTitle.getHeadButtons()) != null && (buttonList3 = headButtons3.getButtonList()) != null && (!buttonList3.isEmpty())) {
            z2 = true;
        } else {
            z2 = false;
        }
        LongContentLabelComponent kolReviewTitle = anchorV4CommentDisplay.getKolReviewTitle();
        if (kolReviewTitle != null && (headButtons2 = kolReviewTitle.getHeadButtons()) != null && (buttonList2 = headButtons2.getButtonList()) != null && (!buttonList2.isEmpty())) {
            z3 = true;
        } else {
            z3 = false;
        }
        LongContentLabelComponent askAroundTitle = anchorV4CommentDisplay.getAskAroundTitle();
        if (askAroundTitle != null && (headButtons = askAroundTitle.getHeadButtons()) != null && (buttonList = headButtons.getButtonList()) != null && (!buttonList.isEmpty())) {
            z4 = true;
        }
        C0DU9.LJII(this.i, z);
        C0DU9.LJII(this.o, z2);
        C0DU9.LJII(this.r, z3);
        C0DU9.LJII(this.n, z4);
    }

    private final void setKolReviewV2(List<KolReviewElement> list) {
        boolean z;
        int i = 0;
        this.z.setVisibility(0);
        this.z.setHorizontalFadingEdgeEnabled(false);
        LinearLayout linearLayout = new LinearLayout(getContext());
        if (list != null && list.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C323100Cen c323100Cen = new C323100Cen(context);
            c323100Cen.LIZ((KolReviewElement) CollectionsKt___CollectionsKt.firstOrNull((List) list), null);
            linearLayout.addView(c323100Cen, SharedUtils.SCREEN_WIDTH_WITH_PADDING_40, -2);
        } else if (list != null && (!list.isEmpty())) {
            float fLIZIZ = (SharedUtils.SCREEN_WIDTH_WITH_PADDING_40 - (C357840Dtj.LIZIZ(8) * (((int) (1 / r3)) - 1))) * ((KolReviewElement) CollectionsKt___CollectionsKt.first((List) list)).getEdgePercent();
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C323100Cen c323100Cen2 = new C323100Cen(context2);
                int i3 = (int) fLIZIZ;
                c323100Cen2.LIZ((KolReviewElement) obj, new ViewGroup.MarginLayoutParams(i3, i3));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, -2);
                if (i > 0) {
                    layoutParams.leftMargin = C357840Dtj.LIZIZ(8);
                }
                linearLayout.addView(c323100Cen2, layoutParams);
                i = i2;
            }
        }
        this.z.addView(linearLayout, -2, -2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C324000CgF(Context context) {
        super(context, null);
        View view = null;
        this.a = null;
        this.b = new LinkedHashMap();
        C337460D4r c337460D4r = new C337460D4r(this);
        this.A = c337460D4r;
        if (context != null) {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d50, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.asj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (LongContentLabelComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.asi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TagsScrollBoxComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ask);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TagsScrollBoxComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ar6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (TextElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.asf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (MediaScrollBoxComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.at_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ar7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ar2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.j = (LongContentLabelComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ar3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.k = (MediaScrollBoxComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.arm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        LongContentLabelComponentView longContentLabelComponentView = (LongContentLabelComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.l = longContentLabelComponentView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aty);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.f1462m = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ar__res_0x7f0a0970);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ar8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.asg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.p = (LongContentLabelComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ash);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.q = (TagsScrollBoxComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ar9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ar_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.s = (LongContentLabelComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ar4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.f1463t = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.asd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.u = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ar__res_0x7f0a0973);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.v = (TextElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.asa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        this.w = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ar__res_0x7f0a0972);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
        this.x = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.asc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "findViewById(...)");
        this.y = (MediaBoxElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.at1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24, "findViewById(...)");
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24;
        this.z = horizontalScrollView;
        ActionHubAccessor.DefaultImpls.LIZ(this, longContentLabelComponentView, new Action("click_askaround_module", null, null, null, null));
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 = (View) ((LinkedHashMap) this.b).get(Integer.valueOf(R.id.ar4));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ar4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 != null) {
                this.b.put(Integer.valueOf(R.id.ar4), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25);
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25;
            }
        } else {
            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25;
        }
        ActionHubAccessor.DefaultImpls.LIZ(this, view, new Action("comment_good_goods_review", null, null, null, null));
        ActionHubAccessor.DefaultImpls.LIZ(this, horizontalScrollView, new Action("kol_review_video_list", null, null, null, null));
        c337460D4r.LJFF(new Radius(8, 8, 8, 8));
    }

    public final void LIZ(AnchorV4CommentDisplay anchorV4CommentDisplay, AnchorV4VM viewModel, AnchorV4CommentMeta anchorV4CommentMeta) {
        Boolean boolValueOf;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (anchorV4CommentDisplay == null) {
            return;
        }
        this.B = viewModel;
        this.C = anchorV4CommentMeta;
        this.c.bind(anchorV4CommentDisplay.getCommentTitle());
        CommonMeta commonMetaBl1 = viewModel.bl1();
        if (commonMetaBl1 != null) {
            boolValueOf = Boolean.valueOf(commonMetaBl1.getEnablePDPOptimize());
        } else {
            boolValueOf = null;
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
            LongContentLabelComponentView longContentLabelComponentView = this.c;
            ViewGroup.LayoutParams layoutParams = longContentLabelComponentView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(longContentLabelComponentView, marginLayoutParams);
            }
            this.A.LJFF(new Radius(12, 12, 12, 12));
        }
        this.d.LIZ(anchorV4CommentDisplay.getCommentTags(), null, false, null);
        this.e.LIZ(anchorV4CommentDisplay.getCommentUser(), null, false, null);
        this.f.LJIJJ(anchorV4CommentDisplay.getCommentDesc());
        this.g.LIZ(anchorV4CommentDisplay.getCommentMedias(), false);
        this.j.bind(anchorV4CommentDisplay.getBuyersShowTitle());
        boolean z = true;
        this.k.LIZ(anchorV4CommentDisplay.getBuyersShowMedias(), true);
        this.l.bind(anchorV4CommentDisplay.getAskAroundTitle());
        List<LongContentLabelComponent> askAroundItems = anchorV4CommentDisplay.getAskAroundItems();
        if (askAroundItems != null) {
            int i = 0;
            for (Object obj : askAroundItems) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.f1462m);
                this.f1462m.setVisibility(0);
                LinearLayout linearLayout = this.f1462m;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                LongContentLabelComponentView longContentLabelComponentView2 = new LongContentLabelComponentView(context, null, null);
                longContentLabelComponentView2.bind((LongContentLabelComponent) obj);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                if (i > 0) {
                    layoutParams2.topMargin = C357840Dtj.LIZIZ(8);
                }
                linearLayout.addView(longContentLabelComponentView2, layoutParams2);
                i = i2;
            }
        }
        this.p.bind(anchorV4CommentDisplay.getOtherGoodsReviewTitle());
        this.q.LIZ(anchorV4CommentDisplay.getOtherGoodsReviewTags(), null, false, null);
        this.s.bind(anchorV4CommentDisplay.getKolReviewTitle());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.h);
        List<KolReviewElement> kolReviewList = anchorV4CommentDisplay.getKolReviewList();
        if (kolReviewList != null && !kolReviewList.isEmpty()) {
            setKolReviewV2(anchorV4CommentDisplay.getKolReviewList());
            this.f1463t.setVisibility(8);
        } else {
            ConstraintLayout constraintLayout = this.f1463t;
            if (anchorV4CommentDisplay.getKolReviewTitle() == null) {
                z = false;
            }
            C0DU9.LJII(constraintLayout, z);
            setKolReviewV1(anchorV4CommentDisplay);
        }
        List<MultiCommentComponent> multiComments = anchorV4CommentDisplay.getMultiComments();
        if (multiComments != null) {
            this.h.setVisibility(0);
            for (MultiCommentComponent multiCommentComponent : multiComments) {
                if (multiCommentComponent != null && multiCommentComponent.getCommentUser() != null) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    TagsScrollBoxComponentView tagsScrollBoxComponentView = new TagsScrollBoxComponentView(context2, null, 14);
                    tagsScrollBoxComponentView.LIZ(multiCommentComponent.getCommentUser(), null, false, null);
                    LinearLayout linearLayout2 = this.h;
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams3.topMargin = C357840Dtj.LIZIZ(12);
                    linearLayout2.addView(tagsScrollBoxComponentView, layoutParams3);
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    TextElementView textElementView = new TextElementView(context3, null, null, 30);
                    textElementView.LJIJJ(multiCommentComponent.getCommentDesc());
                    LinearLayout linearLayout3 = this.h;
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams4.topMargin = C357840Dtj.LIZIZ(8);
                    linearLayout3.addView(textElementView, layoutParams4);
                    Context context4 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    MediaScrollBoxComponentView mediaScrollBoxComponentView = new MediaScrollBoxComponentView(context4, null, 14);
                    mediaScrollBoxComponentView.LIZ(multiCommentComponent.getCommentMedias(), false);
                    LinearLayout linearLayout4 = this.h;
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams5.topMargin = C357840Dtj.LIZIZ(12);
                    linearLayout4.addView(mediaScrollBoxComponentView, layoutParams5);
                }
            }
        } else {
            this.h.setVisibility(8);
        }
        setDividerVisibility(anchorV4CommentDisplay);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.A.LIZJ(i, i2);
    }

    public final void LIZIZ(int i, int i2, boolean z, Long l, View view) {
        Long lValueOf;
        String strLJIIJ;
        C324040CgJ trackMeta;
        C324040CgJ trackMeta2;
        C324040CgJ trackMeta3;
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.B;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            Integer numLJIJJLI = null;
            if (C0D1R.LIZ(view)) {
                Pair[] pairArr = new Pair[10];
                pairArr[0] = TuplesKt.to("comment_entrance", "comment_region");
                pairArr[1] = TuplesKt.to("comment_module", "product_comment");
                AnchorV4CommentMeta anchorV4CommentMeta = this.C;
                if (anchorV4CommentMeta != null && (trackMeta3 = anchorV4CommentMeta.getTrackMeta()) != null) {
                    lValueOf = Long.valueOf(trackMeta3.LIZLLL());
                } else {
                    lValueOf = null;
                }
                pairArr[2] = TuplesKt.to("comment_id", String.valueOf(lValueOf));
                String str = ProfileManager.VERSION;
                pairArr[3] = TuplesKt.to("comment_rank", ProfileManager.VERSION);
                pairArr[4] = TuplesKt.to("picture_num", String.valueOf(i));
                pairArr[5] = TuplesKt.to("video_num", String.valueOf(i2));
                pairArr[6] = TuplesKt.to("user_comment_level", l);
                AnchorV4CommentMeta anchorV4CommentMeta2 = this.C;
                if (anchorV4CommentMeta2 != null && (trackMeta2 = anchorV4CommentMeta2.getTrackMeta()) != null) {
                    strLJIIJ = trackMeta2.LJIIJ();
                } else {
                    strLJIIJ = null;
                }
                pairArr[7] = TuplesKt.to("comment_module", strLJIIJ);
                AnchorV4CommentMeta anchorV4CommentMeta3 = this.C;
                if (anchorV4CommentMeta3 != null && (trackMeta = anchorV4CommentMeta3.getTrackMeta()) != null) {
                    numLJIJJLI = trackMeta.LJIJJLI();
                }
                pairArr[8] = TuplesKt.to("with_same_comment", numLJIJJLI);
                if (!z) {
                    str = "0";
                }
                pairArr[9] = TuplesKt.to("show_selected_comment", str);
                anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                anchorV4TrackerImplLIZIZ.LIZ("single_comment_show", false, "", false, null);
            }
        }
    }
}
