package X;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.DynamicType;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.model.GeckoSource;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.pollyfill.DownloadDepender;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.forest.pollyfill.TTNetDepender;
import com.bytedance.forest.postprocessor.PostProcessRequest;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.forest.utils.UriParser;
import com.bytedance.forest.utils.UriParserKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0pnU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529570pnU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, Request request, List list, GeckoSource geckoSource) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GeckoModel channelBundleByPrefix = UriParser.INSTANCE.parseChannelBundleByPrefix(str, (String) it.next());
            if (channelBundleByPrefix != null) {
                request.setGeckoSource(geckoSource);
                request.getGeckoModel().LIZIZ = channelBundleByPrefix.getChannel();
                request.getGeckoModel().LIZJ = channelBundleByPrefix.getBundle();
                return;
            }
        }
    }

    public static Request LIZ(Forest forest, RequestParams requestParams, C1530850ppY c1530850ppY, String str, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean zLIZ;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        ArrayList arrayList;
        InterfaceC1530750ppO tTNetDepender;
        Request postProcessRequest;
        Integer intOrNull;
        Boolean boolValueOf;
        boolean waitGeckoUpdate;
        Scene scene;
        Scene scene2;
        GeckoConfig geckoConfig;
        C1530670ppG.LIZ(c1530850ppY.LJI, 4, "buildRequest", "build request start. ", true, null, "req_build_start", 16);
        Map<String, Object> mapLIZIZ = requestParams.LIZIZ();
        String accessKey = requestParams.getAccessKey();
        if (accessKey.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && ((geckoConfig = forest.getConfig().getGeckoConfig()) == null || (accessKey = geckoConfig.getAccessKey()) == null)) {
            accessKey = "";
        }
        GeckoModel geckoModel = new GeckoModel(accessKey, "", "");
        boolean z6 = requestParams.LIZJ;
        boolean zLJIIIZ = requestParams.LJIIIZ();
        if (!requestParams.LJII && !requestParams.LJIIIZ() && (scene2 = requestParams.LJJIFFI) != Scene.LYNX_IMAGE && scene2 != Scene.LYNX_FONT && scene2 != Scene.LYNX_VIDEO) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!requestParams.LIZLLL() && ((StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) && requestParams.LJJIFFI != Scene.LYNX_IMAGE)) {
            z4 = false;
        } else {
            z4 = true;
        }
        boolean zLIZJ = requestParams.LIZJ();
        boolean zLJ = requestParams.LJ();
        boolean z7 = requestParams.LJI;
        boolean z8 = requestParams.LJ;
        boolean z9 = requestParams.LIZLLL;
        if (z9 && ((!requestParams.LJIIZILJ || z8) && (scene = requestParams.LJJIFFI) != Scene.LYNX_IMAGE && scene != Scene.LYNX_FONT && scene != Scene.LYNX_VIDEO)) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z10 = requestParams.LJFF;
        if (z9) {
            zLIZ = false;
        } else {
            zLIZ = requestParams.LIZ();
        }
        int i = requestParams.LJIIIIZZ;
        Scene scene3 = requestParams.LJJIFFI;
        String str2 = requestParams.LJIIIZ;
        Boolean boolLJII = requestParams.LJII();
        if (boolLJII != null) {
            zBooleanValue = boolLJII.booleanValue();
        } else {
            zBooleanValue = forest.getConfig().LJ;
        }
        Boolean boolLJI = requestParams.LJI();
        if (boolLJI != null) {
            zBooleanValue2 = boolLJI.booleanValue();
        } else {
            zBooleanValue2 = forest.getConfig().LJFF;
        }
        Boolean boolLJFF = requestParams.LJFF();
        if (boolLJFF != null) {
            zBooleanValue3 = boolLJFF.booleanValue();
        } else {
            zBooleanValue3 = forest.getConfig().LJI;
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) requestParams.LIZ);
        boolean z11 = requestParams.LJIIL;
        boolean z12 = requestParams.LJIILIIL;
        boolean z13 = requestParams.LJIILJJIL;
        String str3 = requestParams.LJIIJ;
        WebResourceRequest webResourceRequest = requestParams.LJIILL;
        boolean z14 = requestParams.LJIIZILJ;
        int i2 = requestParams.LJIJ;
        boolean z15 = requestParams.LJIJI;
        Map<String, String> map = requestParams.LJIJJ;
        Set<String> set = requestParams.LJIJJLI;
        boolean z16 = requestParams.LJIL;
        boolean z17 = requestParams.LJJ;
        List<String> list = requestParams.LJJI;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str4 : list) {
                Locale locale = Locale.ENGLISH;
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ENGLISH");
                if (str4 != null) {
                    String lowerCase = str4.toLowerCase(locale);
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    arrayList.add(lowerCase);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            }
        } else {
            arrayList = null;
        }
        Request request = new Request(str, forest, mapLIZIZ, geckoModel, z6, zLJIIIZ, z4, zLIZJ, zLJ, z7, z5, z8, z10, zLIZ, i, scene3, z, str2, zBooleanValue, zBooleanValue2, zBooleanValue3, mutableList, z11, z12, z13, str3, webResourceRequest, z3, z14, i2, z15, map, set, z16, z17, arrayList);
        request.setOnlyOnline(requestParams.LJIIJ());
        NetWorker netWorker = NetWorker.Downloader;
        if ((!request.getNeedLocalFile() || netWorker == null) && (netWorker = requestParams.LJIILLIIL) == null) {
            netWorker = forest.getConfig().LIZ;
        }
        int i3 = C1529580pnV.LIZ[netWorker.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                tTNetDepender = new DownloadDepender(c1530850ppY);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            tTNetDepender = new TTNetDepender(c1530850ppY);
        }
        request.setNetDepender$forest_release(tTNetDepender);
        if (!(requestParams instanceof C1528640plz)) {
            postProcessRequest = request;
        } else {
            postProcessRequest = new PostProcessRequest(request, ((C1528640plz) requestParams).LJJII);
        }
        Uri originUri = postProcessRequest.getOriginUri();
        if (!originUri.isHierarchical()) {
            return postProcessRequest;
        }
        forest.getGeckoXAdapter().isGeckoCDNAndMergeConfig(originUri, str, postProcessRequest);
        if (postProcessRequest.getGeckoModel().LIZIZ()) {
            String strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(originUri, "gecko_channel");
            if (strSafeGetQueryParameter == null) {
                strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(originUri, "channel");
            }
            String strSafeGetQueryParameter2 = UriParserKt.safeGetQueryParameter(originUri, "gecko_bundle");
            if (strSafeGetQueryParameter2 == null) {
                strSafeGetQueryParameter2 = UriParserKt.safeGetQueryParameter(originUri, "bundle");
            }
            LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
            if (loaderUtils.isNotNullOrEmpty(strSafeGetQueryParameter) && loaderUtils.isNotNullOrEmpty(strSafeGetQueryParameter2)) {
                GeckoModel geckoModel2 = postProcessRequest.getGeckoModel();
                if (strSafeGetQueryParameter == null) {
                    Intrinsics.throwNpe();
                }
                geckoModel2.LIZIZ = strSafeGetQueryParameter;
                GeckoModel geckoModel3 = postProcessRequest.getGeckoModel();
                if (strSafeGetQueryParameter2 == null) {
                    Intrinsics.throwNpe();
                }
                geckoModel3.LIZJ = strSafeGetQueryParameter2;
                String ak = originUri.getQueryParameter("accessKey");
                if (ak == null) {
                    ak = originUri.getQueryParameter("gecko_access_key");
                }
                if (loaderUtils.isNotNullOrEmpty(ak)) {
                    GeckoModel geckoModel4 = postProcessRequest.getGeckoModel();
                    Intrinsics.checkExpressionValueIsNotNull(ak, "ak");
                    geckoModel4.LIZ = ak;
                }
                postProcessRequest.setGeckoSource(GeckoSource.URL_QUERY);
            }
        }
        if (postProcessRequest.getGeckoModel().LIZIZ()) {
            String queryParameter = originUri.getQueryParameter("prefix");
            if (queryParameter == null) {
                queryParameter = "";
            }
            LIZIZ(str, postProcessRequest, CollectionsKt__CollectionsJVMKt.listOf(queryParameter), GeckoSource.QUERIED_PREFIX);
        }
        if (postProcessRequest.getGeckoModel().LIZIZ()) {
            GeckoModel geckoModel5 = postProcessRequest.getGeckoModel();
            String channel = requestParams.getChannel();
            if (channel == null) {
                channel = "";
            }
            geckoModel5.LIZIZ = channel;
            GeckoModel geckoModel6 = postProcessRequest.getGeckoModel();
            String bundle = requestParams.getBundle();
            if (bundle == null) {
                bundle = "";
            }
            geckoModel6.LIZJ = bundle;
        }
        if (postProcessRequest.getGeckoModel().LIZIZ()) {
            List<String> listEmptyList = requestParams.LIZIZ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            LIZIZ(str, postProcessRequest, listEmptyList, GeckoSource.INJECTED_PREFIXES);
        }
        Uri originUri2 = postProcessRequest.getOriginUri();
        String strSafeGetQueryParameter3 = UriParserKt.safeGetQueryParameter(originUri2, "only_online");
        if (strSafeGetQueryParameter3 != null) {
            postProcessRequest.setOnlyOnline(Intrinsics.areEqual(strSafeGetQueryParameter3, ProfileManager.VERSION));
        }
        if (postProcessRequest.getGeckoSource() != GeckoSource.REMOTE_SETTING) {
            String strSafeGetQueryParameter4 = UriParserKt.safeGetQueryParameter(originUri2, "wait_gecko_update");
            if (strSafeGetQueryParameter4 != null) {
                boolValueOf = Boolean.valueOf(Intrinsics.areEqual(strSafeGetQueryParameter4, ProfileManager.VERSION));
            } else {
                String strSafeGetQueryParameter5 = UriParserKt.safeGetQueryParameter(originUri2, "dynamic");
                if (strSafeGetQueryParameter5 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strSafeGetQueryParameter5)) != null) {
                    boolValueOf = Boolean.valueOf(DynamicType.INSTANCE.asWaitGeckoUpdate(intOrNull.intValue()));
                }
                waitGeckoUpdate = postProcessRequest.getWaitGeckoUpdate();
                postProcessRequest.setWaitGeckoUpdate(waitGeckoUpdate);
            }
            if (boolValueOf != null) {
                waitGeckoUpdate = boolValueOf.booleanValue();
            } else {
                waitGeckoUpdate = postProcessRequest.getWaitGeckoUpdate();
            }
            postProcessRequest.setWaitGeckoUpdate(waitGeckoUpdate);
        }
        return postProcessRequest;
    }
}
