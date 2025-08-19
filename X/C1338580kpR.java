package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.ss.android.ugc.aweme.sticker.ab.PropDetailCacheOptimize;
import com.ss.android.ugc.aweme.sticker.ab.PropDetailRequestCacheAge;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.prop.api.StickerPropApi;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kpR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338580kpR implements InterfaceC1336340klp {
    public static final C1338580kpR LIZ = new C1338580kpR();

    @JvmStatic
    public static final IAVPerformance LJ() {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideAVPerformance();
    }

    @JvmStatic
    public static final StickerPropApi LJFF() {
        if (((Boolean) PropDetailCacheOptimize.LIZ.getValue()).booleanValue()) {
            String API_URL_PREFIX_SI = Api.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
            IBuilder iBuilderCreateRetrofitBuilder = RetrofitFactoryExtKt.createRetrofitBuilder(API_URL_PREFIX_SI);
            C1292890jdk c1292890jdk = new C1292890jdk(null);
            c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(((Number) PropDetailRequestCacheAge.LIZ.getValue()).intValue(), 1, 16, null));
            Object objCreate = iBuilderCreateRetrofitBuilder.setCommonExtraInfo(c1292890jdk).build().create(StickerPropApi.class);
            Intrinsics.checkNotNull(objCreate);
            return (StickerPropApi) objCreate;
        }
        Object objCreate2 = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(StickerPropApi.class);
        Intrinsics.checkNotNull(objCreate2);
        return (StickerPropApi) objCreate2;
    }

    public static String LJII(String str) {
        if (TextUtils.equals(str, "multi_prop_card")) {
            return "click_template";
        }
        return "click_prop_publish";
    }

    @Override // X.InterfaceC1336340klp
    public final boolean LIZIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        return aweme.isGreenScreenSticker();
    }

    @Override // X.InterfaceC1336340klp
    public final boolean LIZJ(NewFaceStickerBean sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return C699860RQn.LJIILJJIL(sticker.extra, "isTextAI");
    }

    @Override // X.InterfaceC1336340klp
    public final boolean LIZ(NewFaceStickerBean sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (!TextUtils.equals(sticker.ownerId, "96972139640") && !TextUtils.isEmpty(sticker.ownerId)) {
            return false;
        }
        return true;
    }

    public static String LIZLLL(String str) throws JSONException {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Object obj = jSONObject.get("list_result_type");
                if (!Intrinsics.areEqual(obj, "video_highlight") && !Intrinsics.areEqual(obj, "video_with_prop")) {
                    jSONObject.put("search_enter_from_second", "prop_page");
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
                return str;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.ut.sti45", "adjseap", "org/json/JSONException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1336340klp
    public final boolean isAICreationProp(NewFaceStickerBean sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (C699860RQn.LJIILJJIL(sticker.extra, "isAI") && AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if (r2.equals("prop_similar_prop") == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
    
        if (r2.equals("music_similar_prop") == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003d, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIIIZZ(java.lang.String r2, java.lang.String r3) {
        /*
            if (r2 == 0) goto L1d
            int r1 = r2.hashCode()
            r0 = -1697783535(0xffffffff9acde111, float:-8.514963E-23)
            if (r1 == r0) goto L31
            r0 = -728615316(0xffffffffd492366c, float:-5.0238262E12)
            if (r1 == r0) goto L26
            r0 = 120922259(0x7352093, float:1.3626499E-34)
            if (r1 != r0) goto L1d
            java.lang.String r1 = "prop_similar_prop"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L3d
        L1d:
            if (r3 == 0) goto L3a
            int r0 = r3.length()
            if (r0 == 0) goto L3a
            return r3
        L26:
            java.lang.String r0 = "prop_card"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1d
            java.lang.String r1 = "prop_card_detail"
            return r1
        L31:
            java.lang.String r1 = "music_similar_prop"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L3d
            goto L1d
        L3a:
            java.lang.String r1 = "prop_page"
            return r1
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1338580kpR.LJIIIIZZ(java.lang.String, java.lang.String):java.lang.String");
    }

    public static String LJI(String str, String str2, String str3) {
        if (TextUtils.equals(str, "prop_creator_push")) {
            return "prop_creator_push";
        }
        String str4 = "prop_similar_prop";
        if (!TextUtils.equals(str3, "prop_similar_prop")) {
            str4 = "video_shoot_page";
            if (!TextUtils.equals(str2, "video_shoot_page")) {
                str4 = "folder_other_page";
                if (!TextUtils.equals(str2, "folder_other_page")) {
                    if (str3 == null) {
                        return "prop_page";
                    }
                    return str3;
                }
            }
        }
        return str4;
    }
}
