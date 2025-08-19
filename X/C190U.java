package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.appinfo.NativeSiteConfigH5;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.190U, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C190U {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static C19586611dN LIZ(C19574011bL downloadBarParams) {
        Context context;
        Aweme awemeLJIIJJI;
        AwemeRawAd awemeRawAdLIZIZ;
        InterfaceC21506818zP interfaceC21506818zPLIZLLL;
        InterfaceC21506818zP interfaceC21506818zPLIZLLL2;
        InterfaceC877700YOn interfaceC877700YOnLJIIJ;
        View viewRealView;
        Intrinsics.checkNotNullParameter(downloadBarParams, "downloadBarParams");
        ViewGroup viewGroup = downloadBarParams.LIZ;
        TextView textView = null;
        if (viewGroup == null || (context = viewGroup.getContext()) == null) {
            return null;
        }
        if (downloadBarParams.LIZIZ == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d21ea, viewGroup, false);
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            C19586611dN c19586611dN = new C19586611dN();
            c19586611dN.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oz__res_0x7f0a63ea);
            }
            c19586611dN.LIZIZ = textView;
            return c19586611dN;
        }
        NativeSiteConfigH5 nativeSiteConfigH5 = downloadBarParams.LIZJ;
        if (nativeSiteConfigH5 == null) {
            String str = downloadBarParams.LIZLLL;
            if (str != null && (awemeLJIIJJI = AwemeService.LJIJI().LJIIJJI(str)) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJIIJJI)) != null) {
                AwemeAdData awemeAdData = awemeRawAdLIZIZ.adData;
                String logExtra = awemeRawAdLIZIZ.getLogExtra();
                StyleTemplate styleTemplate = awemeRawAdLIZIZ.styleTemplate;
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = "douyin_landpage";
                }
                InterfaceC215114190j interfaceC215114190jLIZJ = C21505118z8.LIZ.LIZJ(new C21505918zG(context, awemeAdData, logExtra, styleTemplate, (String) callScope.getCallResult().value, new LinkedHashMap(), null, new C21510218zx(new LinkedHashMap(), new MannorContextProviderFactory(), null, 4), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("value", awemeRawAdLIZIZ.getCreativeIdStr()), TuplesKt.to("rit", Integer.valueOf(awemeRawAdLIZIZ.getRit())), TuplesKt.to("container_type", "mannor")), null, null, null, null, null, null, false, 2095104));
                if (interfaceC215114190jLIZJ != null) {
                    interfaceC21506818zPLIZLLL = interfaceC215114190jLIZJ.LIZLLL("1271");
                } else {
                    interfaceC21506818zPLIZLLL = null;
                }
                if (!(interfaceC21506818zPLIZLLL instanceof C21509918zu) && interfaceC215114190jLIZJ != null && (interfaceC21506818zPLIZLLL2 = interfaceC215114190jLIZJ.LIZLLL("1271")) != null && (interfaceC877700YOnLJIIJ = interfaceC21506818zPLIZLLL2.LJIIJ()) != null && (viewRealView = interfaceC877700YOnLJIIJ.realView()) != null) {
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRealView, R.id.xh6);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                        viewGroup.setBackgroundResource(R.color.transparent);
                        viewGroup.addView(viewRealView);
                        C19586611dN c19586611dN2 = new C19586611dN();
                        c19586611dN2.LIZ = viewRealView;
                        c19586611dN2.LIZIZ = textView2;
                        return c19586611dN2;
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams2);
            viewGroup.setBackgroundResource(R.color.transparent);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2663, viewGroup, false);
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.user_avatar);
            RoundingParams roundingParams = new RoundingParams();
            roundingParams.setBorder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.BGInput), UIUtils.dip2Px(context, 0.5f));
            roundingParams.setRoundAsCircle(true);
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilderNewInstance = GenericDraweeHierarchyBuilder.newInstance(context.getResources());
            genericDraweeHierarchyBuilderNewInstance.setRoundingParams(roundingParams);
            smartImageView.setHierarchy(genericDraweeHierarchyBuilderNewInstance.build());
            String appIconUrl = nativeSiteConfigH5.getAppIconUrl();
            if (appIconUrl != null) {
                smartImageView.display(new LightenImageRequestBuilder(appIconUrl).LIZ());
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._1o2_res_0x7f0ab41f)).setText(nativeSiteConfigH5.getAppName());
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.db);
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.zw0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.zw1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.zw2));
            Iterator it = listMutableListOf.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(8);
            }
            List<String> label = nativeSiteConfigH5.getLabel();
            if (label != null) {
                int i = 0;
                for (Object obj : label) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str2 = (String) obj;
                    if (i < listMutableListOf.size()) {
                        ((View) listMutableListOf.get(i)).setVisibility(0);
                        ((TextView) listMutableListOf.get(i)).setText(str2);
                    }
                    i = i2;
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.xh6);
            int color = nativeSiteConfigH5.getColor();
            if (color == 0) {
                color = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06103a);
            }
            textView3.setBackgroundColor(color);
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.white));
            C19586611dN c19586611dN3 = new C19586611dN();
            c19586611dN3.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
            c19586611dN3.LIZIZ = textView3;
            return c19586611dN3;
        }
        return null;
    }
}
