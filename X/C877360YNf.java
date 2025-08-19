package X;

import Y.ACListenerS34S0200000_21;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.aladdin.AladdinInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.aladdin.Display;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0YNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C877360YNf extends C0YJO implements InterfaceC872890Y6a {
    public static final /* synthetic */ int C = 0;
    public final ImageView A;
    public final C877390YNi B;
    public final Integer w;
    public final SmartImageView x;
    public final LinearLayout y;
    public final DuxTextView z;

    @Override // X.C0YJO, X.InterfaceC877010YLw
    public final void LJJIL() {
        C877390YNi c877390YNi = this.B;
        c877390YNi.getClass();
        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(c877390YNi.LJJJIL());
        c877390YNi.LIZJ(searchResultShowMobEvent, c877390YNi.LJJJIL());
        searchResultShowMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        super.LJJII(param);
        C877390YNi c877390YNi = this.B;
        c877390YNi.getClass();
        c877390YNi.d = param;
    }

    @Override // X.C0YJO
    public final void C2(String buttonType, String str) {
        AladdinInfo aladdinInfo;
        Display display;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        String linkSchema = null;
        if (searchAggregateCommodity != null && (aladdinInfo = searchAggregateCommodity.getAladdinInfo()) != null && (display = aladdinInfo.getDisplay()) != null) {
            linkSchema = display.getLinkSchema();
        }
        this.B.LIZLLL(linkSchema).post();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, kotlin.Unit] */
    public C877360YNf(View itemView, Integer num) {
        super(itemView, null, 254);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.w = num;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bn1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.arr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.x = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bo3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.y = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bo4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.z = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.boj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.A = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.B = new C877390YNi(itemView);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new C10838045p((int) UIUtils.dip2Px(itemView.getContext(), 16.0f)));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS34S0200000_21(this, itemView, 19));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v35, types: [T, kotlin.Unit] */
    @Override // X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        UrlModel bannerImage;
        float fFloatValue;
        ConstraintLayout.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        Display display;
        String linkDesc;
        Display display2;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Integer num = this.w;
        if (num != null) {
            int iIntValue = num.intValue();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable drawableLIZJ = C1184560gp1.LIZJ(R.drawable.__res_0x7f0856cf, iIntValue, context);
            if (drawableLIZJ != null) {
                this.A.setBackground(drawableLIZJ);
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        this.B.LIZ(i, searchAggregateCommodity, LJJJIL());
        AladdinInfo aladdinInfo = searchAggregateCommodity.getAladdinInfo();
        if (aladdinInfo != null && (display2 = aladdinInfo.getDisplay()) != null) {
            bannerImage = display2.getBannerImage();
        } else {
            bannerImage = null;
        }
        if (bannerImage == null) {
            this.x.setVisibility(8);
        } else {
            this.x.setVisibility(0);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(bannerImage));
            lightenImageRequestBuilderLoad.callerId(C877360YNf.class.getName());
            lightenImageRequestBuilderLoad.into(this.x);
            lightenImageRequestBuilderLoad.display();
            SmartImageView smartImageView = this.x;
            ViewGroup.LayoutParams layoutParams3 = smartImageView.getLayoutParams();
            if (layoutParams3 != null) {
                try {
                    float fIntValue = bannerImage.getWidth().intValue();
                    Integer height = bannerImage.getHeight();
                    Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                    fFloatValue = fIntValue / height.floatValue();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.ban.sea406", "bibanim", "java/lang/Exception", ProfileManager.VERSION);
                    fFloatValue = 0.0f;
                }
                if (fFloatValue <= 0.0f) {
                    if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
                        layoutParams.dimensionRatio = String.valueOf(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(fFloatValue, 3.0f), 0.75f));
                    }
                } else if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
                    layoutParams2.dimensionRatio = String.valueOf(fFloatValue);
                }
            } else {
                layoutParams3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams3);
        }
        AladdinInfo aladdinInfo2 = searchAggregateCommodity.getAladdinInfo();
        if (aladdinInfo2 != null && (display = aladdinInfo2.getDisplay()) != null && (linkDesc = display.getLinkDesc()) != null) {
            this.y.setVisibility(0);
            this.z.setText(linkDesc);
            Integer num2 = this.w;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                DuxTextView duxTextView = this.z;
                Context context2 = duxTextView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                duxTextView.setTextColor(C1184560gp1.LIZIZ(context2, R.color.TextPrimary, iIntValue2, false));
                return;
            }
            return;
        }
        this.y.setVisibility(8);
    }
}
