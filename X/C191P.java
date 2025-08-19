package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedLynxAdLightFeedbackServiceImpl;
import com.ss.android.ugc.aweme.ad.feed.lynx.IFeedLynxAdLightFeedbackService;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.MannorSlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.open.WechatOpenUtilsImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.landpage.AwemeRawAdUserExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.191P, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C191P {
    public static Map LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        try {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next).toString());
            }
            return map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.man1.com70.cre21", "con1jsonobtma", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return MapsKt__MapsKt.emptyMap();
        }
    }

    @JvmStatic
    public static final int LIZIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        ComponentData componentData;
        Object objCreateFailure;
        Object obj;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (styleTemplate = awemeRawAdLIZIZ.styleTemplate) != null && (componentDataMap = styleTemplate.getComponentDataMap()) != null && (componentData = componentDataMap.get("1253")) != null) {
            Object obj2 = null;
            if (componentData.getDataModel() != null) {
                Object dataModel = componentData.getDataModel();
                if (dataModel instanceof TemplateData) {
                    obj2 = dataModel;
                }
                obj = (TemplateData) obj2;
            } else {
                try {
                    objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: X.191Q
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.man1.com70.cre21", "gcre1com2ty", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj2 = objCreateFailure;
                }
                obj = (InterfaceC891803Tt) obj2;
                componentData.setDataModel(obj);
            }
            TemplateData templateData = (TemplateData) obj;
            if (templateData != null) {
                return templateData.getCreativeComponentType();
            }
            return 0;
        }
        return 0;
    }

    @JvmStatic
    public static final void LIZLLL(C146D c146d) {
        View rootView;
        Context context;
        Aweme aweme;
        AnonymousClass1939 anonymousClass1939LIZ;
        if (c146d == null || (rootView = c146d.getRootView()) == null || (context = rootView.getContext()) == null || (aweme = c146d.getAweme()) == null || (anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ()) == null) {
            return;
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_auto", 0));
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "close";
        anonymousClass1922.LIZJ = "card";
        anonymousClass1922.LIZ = aweme;
        anonymousClass1922.LIZIZ(anonymousClass1939LIZ.LIZJ(aweme));
        anonymousClass1922.LJIIIIZZ = anonymousClass1939LIZ.LJIILIIL(aweme);
        anonymousClass1922.LIZ(mapMapOf);
        anonymousClass1939LIZ.LIZLLL(context, anonymousClass1922.LIZLLL());
    }

    @JvmStatic
    public static final void LJI(C146D c146d) {
        View rootView;
        Context context;
        Aweme aweme;
        AnonymousClass1939 anonymousClass1939LIZ;
        if (c146d == null || (rootView = c146d.getRootView()) == null || (context = rootView.getContext()) == null || (aweme = c146d.getAweme()) == null || (anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ()) == null) {
            return;
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_auto", 0));
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "close";
        anonymousClass1922.LIZJ = "card";
        anonymousClass1922.LIZ = aweme;
        anonymousClass1922.LIZIZ(anonymousClass1939LIZ.LIZJ(aweme));
        anonymousClass1922.LJIIIIZZ = anonymousClass1939LIZ.LJIILIIL(aweme);
        anonymousClass1922.LIZ(mapMapOf);
        anonymousClass1939LIZ.LIZLLL(context, anonymousClass1922.LIZLLL());
    }

    @JvmStatic
    public static final void LJIIIIZZ(C146D c146d, String failReason) {
        View rootView;
        Context context;
        Aweme aweme;
        AnonymousClass1939 anonymousClass1939LIZ;
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        if (c146d == null || (rootView = c146d.getRootView()) == null || (context = rootView.getContext()) == null || (aweme = c146d.getAweme()) == null || (anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ()) == null) {
            return;
        }
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "othershow_fail";
        anonymousClass1922.LIZJ = "card";
        anonymousClass1922.LIZLLL = failReason;
        anonymousClass1922.LIZ = aweme;
        anonymousClass1922.LJI = false;
        anonymousClass1922.LIZIZ(anonymousClass1939LIZ.LIZJ(aweme));
        anonymousClass1922.LJIIIIZZ = anonymousClass1939LIZ.LJIILIIL(aweme);
        anonymousClass1922.LIZ(MapsKt__MapsJVMKt.mapOf(new Pair("is_scroll_back", Boolean.valueOf(MannorSlideBackExperiment.LIZ(c146d)))));
        anonymousClass1922.LIZ(MapsKt__MapsJVMKt.mapOf(new Pair("is_direct_show", Boolean.valueOf(AdComponentDirectShowExperiment.LIZ(c146d, true)))));
        anonymousClass1922.LIZ(MapsKt__MapsJVMKt.mapOf(new Pair("is_mannor", Boolean.TRUE)));
        anonymousClass1939LIZ.LIZLLL(context, anonymousClass1922.LIZLLL());
    }

    @JvmStatic
    public static final void LJ(Context context, Fragment fragment, Aweme aweme) {
        C195J c195j;
        C1673830tYA<Boolean> c1673830tYA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AnonymousClass1939 anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ();
        if (anonymousClass1939LIZ == null) {
            return;
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null && (c195j = (C195J) viewModelProviderLIZ.get(C195J.class)) != null && (c1673830tYA = c195j.v) != null) {
            c1673830tYA.postValue(Boolean.TRUE);
        }
        String strLIZJ = anonymousClass1939LIZ.LIZJ(aweme);
        long jLJIILIIL = anonymousClass1939LIZ.LJIILIIL(aweme);
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_auto", 1));
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "close";
        anonymousClass1922.LIZJ = "card";
        anonymousClass1922.LIZ = aweme;
        anonymousClass1922.LIZIZ(strLIZJ);
        anonymousClass1922.LJIIIIZZ = jLJIILIIL;
        anonymousClass1922.LIZ(mapMapOf);
        anonymousClass1939LIZ.LIZLLL(context, anonymousClass1922.LIZLLL());
        anonymousClass1939LIZ.LJJIJIIJI();
    }

    @JvmStatic
    public static final void LJII(Context context, Fragment fragment, Aweme aweme) {
        C195J c195j;
        C1673830tYA<Boolean> c1673830tYA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AnonymousClass1939 anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ();
        if (anonymousClass1939LIZ == null) {
            return;
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null && (c195j = (C195J) viewModelProviderLIZ.get(C195J.class)) != null && (c1673830tYA = c195j.v) != null) {
            c1673830tYA.postValue(Boolean.TRUE);
        }
        String strLIZJ = anonymousClass1939LIZ.LIZJ(aweme);
        long jLJIILIIL = anonymousClass1939LIZ.LJIILIIL(aweme);
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_auto", 1));
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "close";
        anonymousClass1922.LIZJ = "card";
        anonymousClass1922.LIZ = aweme;
        anonymousClass1922.LIZIZ(strLIZJ);
        anonymousClass1922.LJIIIIZZ = jLJIILIIL;
        anonymousClass1922.LIZ(mapMapOf);
        anonymousClass1939LIZ.LIZLLL(context, anonymousClass1922.LIZLLL());
        anonymousClass1939LIZ.LJJIJIIJI();
    }

    @JvmStatic
    public static final void LIZJ(Context context, Aweme aweme, JSONObject params) {
        Long adId;
        User author;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        AnonymousClass1939 anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ();
        if (anonymousClass1939LIZ == null) {
            return;
        }
        IFeedLynxAdLightFeedbackService iFeedLynxAdLightFeedbackServiceLIZIZ = FeedLynxAdLightFeedbackServiceImpl.LIZIZ();
        if (iFeedLynxAdLightFeedbackServiceLIZIZ != null) {
            iFeedLynxAdLightFeedbackServiceLIZIZ.LIZ();
        }
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "click";
        anonymousClass1922.LIZJ = "card";
        anonymousClass1922.LIZ(LIZ(params.optJSONObject("ad_extra_data")));
        anonymousClass1922.LIZ = aweme;
        C215245195k c215245195kLIZLLL = anonymousClass1922.LIZLLL();
        anonymousClass1939LIZ.LIZLLL(context, c215245195kLIZLLL);
        anonymousClass1939LIZ.LJJIIZ(AwemeRawAdExtensions.LIZIZ(aweme));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onImageCardClick id=");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        String webUrl = null;
        if (awemeRawAdLIZIZ != null) {
            adId = awemeRawAdLIZIZ.getAdId();
        } else {
            adId = null;
        }
        sb.append(adId);
        sb.append(", label=click, refer=card, params=");
        sb.append(c215245195kLIZLLL);
        AdALogHelper.LJIIIIZZ("Spider_Mannor_SDK_Info", StringBuilderCache.release(sb));
        if (aweme.isAd() && aweme.getAuthor() != null && (author = aweme.getAuthor()) != null && author.isLive()) {
            C196Y.LIZIZ.LJIIIIZZ(aweme, "homepage_hot");
        }
        if (WechatOpenUtilsImpl.LJI().LJFF(context, AwemeRawAdExtensions.LIZIZ(aweme)) || anonymousClass1939LIZ.LIZIZ(context, aweme) || anonymousClass1939LIZ.LJI(context, aweme) || anonymousClass1939LIZ.LJFF(context, aweme, 33) || anonymousClass1939LIZ.LJIIJ(context, aweme)) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null) {
                webUrl = awemeRawAdLIZIZ3.getWebUrl();
            }
        } else {
            webUrl = "";
        }
        if (!TextUtils.isEmpty(webUrl)) {
            anonymousClass1939LIZ.LJJIFFI();
            if (CommonAdDataBaseUtils.LJJJLIIL(aweme) || AwemeRawAdUserExtensions.LIZIZ(awemeRawAdLIZIZ2) != null || (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.getRealUserProfileAdType() > 0)) {
                anonymousClass1939LIZ.LJJI(context);
                return;
            }
        }
        anonymousClass1939LIZ.LJII(context, aweme);
    }

    @JvmStatic
    public static final void LJFF(Context context, Aweme aweme, JSONObject params) {
        Long adId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        AnonymousClass1939 anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ();
        if (anonymousClass1939LIZ == null) {
            return;
        }
        IFeedLynxAdLightFeedbackService iFeedLynxAdLightFeedbackServiceLIZIZ = FeedLynxAdLightFeedbackServiceImpl.LIZIZ();
        if (iFeedLynxAdLightFeedbackServiceLIZIZ != null) {
            iFeedLynxAdLightFeedbackServiceLIZIZ.LIZ();
        }
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "click";
        anonymousClass1922.LIZJ = "card";
        anonymousClass1922.LIZ(LIZ(params.optJSONObject("ad_extra_data")));
        anonymousClass1922.LIZ = aweme;
        C215245195k c215245195kLIZLLL = anonymousClass1922.LIZLLL();
        anonymousClass1939LIZ.LIZLLL(context, c215245195kLIZLLL);
        anonymousClass1939LIZ.LJJIIZ(AwemeRawAdExtensions.LIZIZ(aweme));
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShopCardClick id=");
        String webUrl = null;
        if (awemeRawAdLIZIZ != null) {
            adId = awemeRawAdLIZIZ.getAdId();
        } else {
            adId = null;
        }
        sb.append(adId);
        sb.append(", label=click, refer=card, params=");
        sb.append(c215245195kLIZLLL);
        AdALogHelper.LJIIIIZZ("Spider_Mannor_SDK_Info", StringBuilderCache.release(sb));
        if (WechatOpenUtilsImpl.LJI().LJFF(context, awemeRawAdLIZIZ) || anonymousClass1939LIZ.LIZIZ(context, aweme) || anonymousClass1939LIZ.LJI(context, aweme) || anonymousClass1939LIZ.LJFF(context, aweme, 2)) {
            return;
        }
        if (aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                webUrl = awemeRawAdLIZIZ2.getWebUrl();
            }
        } else {
            webUrl = "";
        }
        if (!TextUtils.isEmpty(webUrl)) {
            anonymousClass1939LIZ.LJJIFFI();
            if (CommonAdDataBaseUtils.LJJJLIIL(aweme) || AwemeRawAdUserExtensions.LIZIZ(awemeRawAdLIZIZ) != null || (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getRealUserProfileAdType() > 0)) {
                anonymousClass1939LIZ.LJJI(context);
                return;
            }
        }
        anonymousClass1939LIZ.LJII(context, aweme);
    }
}
