package X;

import Y.ACListenerS34S0200000_21;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.aladdin.AladdinInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.aladdin.CapsuleStyle;
import com.ss.android.ugc.aweme.discover.model.commodity.aladdin.Display;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C877370YNg extends AbstractC875700YGv implements InterfaceC872890Y6a {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f2595J = 0;
    public final DuxTextView A;
    public final DuxTextView B;
    public final DuxTextView C;
    public final ViewGroup D;
    public final DuxTextView E;
    public final ImageView F;
    public int G;
    public int H;
    public final C877390YNi I;
    public final Integer x;
    public final View y;
    public final SmartImageView z;

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        super.LJJII(param);
        C877390YNi c877390YNi = this.I;
        c877390YNi.getClass();
        c877390YNi.d = param;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    public C877370YNg(View itemView, Integer num) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.x = num;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ark);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bn7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.z = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.A = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uvg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.B = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cfk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.C = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cpj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.D = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cpi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.E = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hro);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.F = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.ConstTextInverse);
        this.H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060156);
        this.I = new C877390YNi(itemView);
        C0YN2.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 8, true, true, true, true);
        C0YN2.LJIIJ(smartImageView, 6, true, true, true, true);
        C0YN2.LJIIJ(duxTextView, 100, true, true, true, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS34S0200000_21(this, itemView, 20));
        if (num != null) {
            int iIntValue = num.intValue();
            Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(C1184560gp1.LIZIZ(context, R.color.BGPrimary, iIntValue, false));
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v59, types: [T, kotlin.Unit] */
    @Override // X.AbstractC875700YGv
    public final void J2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        UrlModel bannerImage;
        String linkSubDesc;
        String linkDesc;
        String arrowText;
        String buttonText;
        Display display;
        Display display2;
        Display display3;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Integer num = this.x;
        if (num != null) {
            int iIntValue = num.intValue();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.G = C1184560gp1.LIZIZ(context, R.color.ConstTextInverse, iIntValue, true);
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.H = C1184560gp1.LIZIZ(context2, R.color.__res_0x7f060156, iIntValue, false);
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            Drawable drawableLIZJ = C1184560gp1.LIZJ(R.drawable.__res_0x7f0856cf, iIntValue, context3);
            if (drawableLIZJ != null) {
                this.F.setBackground(drawableLIZJ);
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        this.I.LIZ(i, searchAggregateCommodity, LJJJIL());
        C877390YNi c877390YNi = this.I;
        c877390YNi.getClass();
        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(c877390YNi.LJJJIL());
        c877390YNi.LIZJ(searchResultShowMobEvent, c877390YNi.LJJJIL());
        searchResultShowMobEvent.post();
        AladdinInfo aladdinInfo = searchAggregateCommodity.getAladdinInfo();
        CapsuleStyle capsuleStyle = null;
        if (aladdinInfo != null && (display3 = aladdinInfo.getDisplay()) != null) {
            bannerImage = display3.getBannerImage();
        } else {
            bannerImage = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(bannerImage));
        lightenImageRequestBuilderLoad.callerId(C877370YNg.class.getName());
        lightenImageRequestBuilderLoad.into(this.z);
        lightenImageRequestBuilderLoad.display();
        AladdinInfo aladdinInfo2 = searchAggregateCommodity.getAladdinInfo();
        if (aladdinInfo2 != null && (display2 = aladdinInfo2.getDisplay()) != null) {
            linkDesc = display2.getLinkDesc();
            linkSubDesc = display2.getLinkSubDesc();
        } else {
            linkSubDesc = null;
            linkDesc = null;
        }
        Integer num2 = this.x;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            DuxTextView duxTextView = this.A;
            Context context4 = duxTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            duxTextView.setTextColor(C1184560gp1.LIZIZ(context4, R.color.TextPrimary, iIntValue2, false));
            DuxTextView duxTextView2 = this.B;
            Context context5 = duxTextView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            duxTextView2.setTextColor(C1184560gp1.LIZIZ(context5, R.color.TextSecondary, iIntValue2, false));
        }
        this.A.setText(linkDesc);
        this.B.setText(linkSubDesc);
        AladdinInfo aladdinInfo3 = searchAggregateCommodity.getAladdinInfo();
        if (aladdinInfo3 != null && (display = aladdinInfo3.getDisplay()) != null) {
            capsuleStyle = display.getCapsuleStyle();
            arrowText = display.getArrowText();
        } else {
            arrowText = null;
        }
        if (capsuleStyle != null && (buttonText = capsuleStyle.getButtonText()) != null && buttonText.length() != 0) {
            this.C.setVisibility(0);
            this.D.setVisibility(8);
            this.C.setText(capsuleStyle.getButtonText());
            try {
                String buttonBgColor = capsuleStyle.getButtonBgColor();
                if (buttonBgColor != null && buttonBgColor.length() != 0) {
                    this.C.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(capsuleStyle.getButtonBgColor()));
                } else {
                    this.C.setBackgroundColor(this.H);
                }
                String buttonTextColor = capsuleStyle.getButtonTextColor();
                if (buttonTextColor != null && buttonTextColor.length() != 0) {
                    this.C.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(capsuleStyle.getButtonTextColor()));
                    return;
                } else {
                    this.C.setTextColor(this.G);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.ban.sea377", "bienbt", "java/lang/Exception", ProfileManager.VERSION);
                C1181120gjT.LIZJ("SearchWeakBannerViewHolder", "bindEnterBtn: ", e);
                this.C.setBackgroundColor(this.H);
                this.C.setTextColor(this.G);
                return;
            }
        }
        this.D.setVisibility(0);
        this.C.setVisibility(8);
        this.E.setText(arrowText);
        if (arrowText != null && arrowText.length() != 0) {
            this.E.setVisibility(0);
        } else {
            this.E.setVisibility(8);
        }
    }
}
