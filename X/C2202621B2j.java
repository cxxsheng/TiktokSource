package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.bytedance.sdk.xbridge.cn.storage.utils.UserDomainNativeProviderFactory;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.1B2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202621B2j implements IInterceptor {
    public Context a;

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "FormatEnterInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        Uri uri2;
        StringBuilder sb = StringBuilderCache.get();
        String path = null;
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            host = uri2.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            path = uri.getPath();
        }
        sb.append(path);
        return Intrinsics.areEqual(StringBuilderCache.release(sb), "webcast_format");
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.os.Bundle r10, org.json.JSONObject r11) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2202621B2j.LIZ(android.os.Bundle, org.json.JSONObject):void");
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(final Context context, RouteIntent routeIntent) {
        IFormatSDKService formatSDKService;
        final LinkedHashMap linkedHashMap;
        long jLongValue;
        String strValueOf;
        Long longOrNull;
        Set<String> setKeySet;
        Object obj;
        ILive live;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
            formatSDKService = live.getFormatSDKService();
        } else {
            formatSDKService = null;
        }
        if (formatSDKService != null && formatSDKService.checkFormatImEnterSwitch()) {
            if (context != null && routeIntent != null) {
                this.a = context;
                Uri uri = routeIntent.getUri();
                if (uri == null) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    linkedHashMap = new LinkedHashMap();
                    String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "format_id");
                    if (queryParameterSafely == null) {
                        queryParameterSafely = "";
                    }
                    LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
                    if (loaderUtil.isNotNullOrEmpty(queryParameterSafely)) {
                        linkedHashMap.put("format_id", queryParameterSafely);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("put formatId ");
                        sb.append(queryParameterSafely);
                        ALogger.i("FormatEnterInterceptor", StringBuilderCache.release(sb));
                    }
                    String queryParameterSafely2 = RouterServiceKt.getQueryParameterSafely(uri, "enter_from");
                    if (queryParameterSafely2 == null) {
                        queryParameterSafely2 = "";
                    }
                    if (loaderUtil.isNotNullOrEmpty(queryParameterSafely2)) {
                        linkedHashMap.put("enter_from", queryParameterSafely2);
                    }
                    String queryParameterSafely3 = RouterServiceKt.getQueryParameterSafely(uri, "enter_method");
                    if (queryParameterSafely3 == null) {
                        queryParameterSafely3 = "";
                    }
                    if (loaderUtil.isNotNullOrEmpty(queryParameterSafely3)) {
                        linkedHashMap.put("enter_method", queryParameterSafely3);
                    }
                }
                ALogger.i("FormatEnterInterceptor", String.valueOf(routeIntent.getUri()));
                Bundle extras = routeIntent.getExtra().getExtras();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("extra:");
                sb2.append(extras);
                ALogger.i("FormatEnterInterceptor", StringBuilderCache.release(sb2));
                if (extras != null && (setKeySet = extras.keySet()) != null) {
                    for (String str : setKeySet) {
                        if (!linkedHashMap.containsKey(str) && (obj = extras.get(str)) != null) {
                            linkedHashMap.put(str, obj.toString());
                        }
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("params:");
                sb3.append(linkedHashMap);
                ALogger.i("FormatEnterInterceptor", StringBuilderCache.release(sb3));
                String strLIZ = DeeplinkUtilsKt.LIZ(linkedHashMap, "format_id");
                if (strLIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                Bundle bundle = new Bundle();
                String strLIZ2 = DeeplinkUtilsKt.LIZ(linkedHashMap, "enter_from");
                if (strLIZ2 == null) {
                    strLIZ2 = "";
                }
                bundle.putString("enter_from", strLIZ2);
                String strLIZ3 = DeeplinkUtilsKt.LIZ(linkedHashMap, "enter_method");
                if (strLIZ3 == null) {
                    strLIZ3 = "";
                }
                bundle.putString("enter_method", strLIZ3);
                Bundle bundle2 = new Bundle();
                String strLIZ4 = DeeplinkUtilsKt.LIZ(linkedHashMap, "search_id");
                if (strLIZ4 == null) {
                    strLIZ4 = "";
                }
                bundle2.putString("search_id", strLIZ4);
                String strLIZ5 = DeeplinkUtilsKt.LIZ(linkedHashMap, "pop_up_keyboard");
                if (strLIZ5 == null) {
                    strLIZ5 = "0";
                }
                bundle2.putString("pop_up_keyboard", strLIZ5);
                String strLIZ6 = DeeplinkUtilsKt.LIZ(linkedHashMap, "action_type");
                if (strLIZ6 == null) {
                    strLIZ6 = "";
                }
                bundle2.putString("action_type", strLIZ6);
                String strLIZ7 = DeeplinkUtilsKt.LIZ(linkedHashMap, "search_result_id");
                if (strLIZ7 == null) {
                    strLIZ7 = "";
                }
                bundle2.putString("search_result_id", strLIZ7);
                String strLIZ8 = DeeplinkUtilsKt.LIZ(linkedHashMap, "cache_key");
                if (strLIZ8 == null) {
                    strLIZ8 = "";
                }
                bundle2.putString("cache_key", strLIZ8);
                String strLIZ9 = DeeplinkUtilsKt.LIZ(linkedHashMap, "sayhi_data");
                if (strLIZ9 == null) {
                    strLIZ9 = "";
                }
                bundle2.putString("sayhi_data", strLIZ9);
                String strLIZ10 = DeeplinkUtilsKt.LIZ(linkedHashMap, "business_extra");
                if (strLIZ10 == null) {
                    strLIZ10 = "";
                }
                bundle2.putString("business_extra", strLIZ10);
                String strLIZ11 = DeeplinkUtilsKt.LIZ(linkedHashMap, "log_extra");
                if (strLIZ11 == null) {
                    strLIZ11 = "";
                }
                bundle2.putString("log_extra", strLIZ11);
                String strLIZ12 = DeeplinkUtilsKt.LIZ(linkedHashMap, "business_extra");
                if (strLIZ12 == null) {
                    strLIZ12 = "";
                }
                bundle2.putString("business_extra", strLIZ12);
                String strLIZ13 = DeeplinkUtilsKt.LIZ(linkedHashMap, "format_item_from");
                if (strLIZ13 == null) {
                    strLIZ13 = "";
                }
                bundle2.putString("format_item_from", strLIZ13);
                String strLIZ14 = DeeplinkUtilsKt.LIZ(linkedHashMap, "format_group_id");
                if (strLIZ14 == null) {
                    strLIZ14 = "";
                }
                bundle2.putString("format_group_id", strLIZ14);
                String strLIZ15 = DeeplinkUtilsKt.LIZ(linkedHashMap, "cache_key");
                if (strLIZ15 == null) {
                    strLIZ15 = "";
                }
                if (strLIZ15.length() != 0) {
                    if (AccountProxyService.userService().isLogin()) {
                        IUserDomainNativeStorage iUserDomainNativeStorageProviderUserDomainNativeStorage = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(context);
                        String curUserId = AccountProxyService.userService().getCurUserId();
                        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                        strValueOf = String.valueOf(iUserDomainNativeStorageProviderUserDomainNativeStorage.getUserDomainStorageItem(curUserId, strLIZ15, "x.getUserDomainStorageItem", "").getThird());
                    } else {
                        strValueOf = String.valueOf(NativeProviderFactory.providerNativeStorage(context).getStorageItem(strLIZ15, "x.getStorageItem", ""));
                    }
                    bundle2.putString("cache_data", strValueOf);
                }
                final Bundle bundle3 = new Bundle();
                bundle3.putLong("format_id", jLongValue);
                bundle3.putBundle("format_mob_param", bundle);
                bundle3.putBundle("format_extra_param", bundle2);
                bundle3.putLong("enter_click_time", System.currentTimeMillis());
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("bundle:");
                sb4.append(bundle3);
                ALogger.i("FormatEnterInterceptor", StringBuilderCache.release(sb4));
                if (AccountProxyService.userService().isLogin()) {
                    LIZIZ(context, bundle3, linkedHashMap);
                    return true;
                }
                formatSDKService.checkUserLogin(context, new C1E0S<C1J3K>() { // from class: X.1B2q
                    @Override // X.C1E0S
                    public final void onFailure(String exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                    }

                    @Override // X.C1E0S
                    public final void onResult(C1J3K c1j3k) {
                        this.LIZ.LIZIZ(context, bundle3, linkedHashMap);
                    }
                });
                return true;
            }
            return false;
        }
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "暂时无法访问，请稍后再试").show();
        return true;
    }

    public static void LIZJ(Context context, String str, JSONObject jSONObject) {
        IFormatSDKService formatSDKService;
        float fFloatValue;
        ILive live;
        if (context == null) {
            return;
        }
        String strOptString = jSONObject.optString("format_enter_from");
        String strOptString2 = jSONObject.optString("format_enter_method");
        boolean zAreEqual = Intrinsics.areEqual(jSONObject.optString("need_float_mode", ""), ProfileManager.VERSION);
        String strOptString3 = jSONObject.optString("float_page_height_bias", "");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString3);
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFormatSingle.getIntValue());
        c0lkr.LIZIZ = str;
        c0lkr.LJI = "format";
        c0lkr.LJII = strOptString2;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
            formatSDKService = live.getFormatSDKService();
        } else {
            formatSDKService = null;
        }
        if (formatSDKService != null && formatSDKService.enterImChatOptSwitch()) {
            Intrinsics.checkNotNull(strOptString);
            Intrinsics.checkNotNull(strOptString2);
            if (Intrinsics.areEqual(strOptString, "message") && Intrinsics.areEqual(strOptString2, "chat_cell")) {
                businessExtra.setEnterFromEnum(3);
            }
        }
        if (zAreEqual) {
            businessExtra.setNeedHalfScreen(true);
            if (floatOrNull != null) {
                fFloatValue = floatOrNull.floatValue();
            } else {
                fFloatValue = 0.7f;
            }
            businessExtra.setHalfScreenHeightRate(fFloatValue);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        businessExtra.setExtraJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        c0lkr.LJIIIIZZ = businessExtra;
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r19, android.os.Bundle r20, java.util.Map<java.lang.String, java.lang.String> r21) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2202621B2j.LIZIZ(android.content.Context, android.os.Bundle, java.util.Map):void");
    }
}
