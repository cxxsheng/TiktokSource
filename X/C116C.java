package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.116C, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C116C extends AbstractC812540VnN {
    public boolean LIZIZ;
    public boolean LIZJ;
    public JSONObject LIZLLL;

    public static Map LJFF(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (jSONObject.optJSONObject(next) != null) {
                try {
                    Map mapLJFF = LJFF(jSONObject.optJSONObject(next));
                    Intrinsics.checkNotNull(mapLJFF);
                    map.putAll(mapLJFF);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.tem1.im.br.lau7", "tstrma", "java/lang/NullPointerException", ProfileManager.VERSION);
                    e.getMessage();
                }
            } else {
                map.put(next, jSONObject.optString(next));
            }
        }
        return map;
    }

    @Override // X.AbstractC812540VnN
    public final Object LIZ(List<?> list) {
        Object orNull;
        Map mapEmptyMap;
        Object orNull2;
        FunctionToken functionToken;
        String str;
        final int i;
        JSONObject jSONObject;
        Context context;
        View view;
        KeyEvent.Callback callback;
        final Activity activity;
        final IMUser iMUser = new IMUser();
        if (list != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            orNull = null;
        }
        if (orNull instanceof Map) {
            mapEmptyMap = (Map) orNull;
        } else {
            mapEmptyMap = null;
        }
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        JSONObject jSONObject2 = new JSONObject(mapEmptyMap);
        if (list != null) {
            orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
        } else {
            orNull2 = null;
        }
        if (orNull2 instanceof FunctionToken) {
            functionToken = (FunctionToken) orNull2;
        } else {
            functionToken = null;
        }
        iMUser.setUid(jSONObject2.optString("uid"));
        iMUser.setNickName(jSONObject2.optString("nick_name"));
        iMUser.setSignature(jSONObject2.optString(MiPushMessage.KEY_ALIAS));
        iMUser.setSecUid(jSONObject2.optString("sec_uid"));
        iMUser.setEnterprise(jSONObject2.optBoolean("is_enterprise", false));
        iMUser.setFake(true);
        boolean zOptBoolean = jSONObject2.optBoolean("is_author_service");
        if (zOptBoolean) {
            str = "message";
        } else {
            str = "poi_page";
        }
        if (zOptBoolean) {
            i = 12;
        } else {
            i = 0;
        }
        final String strOptString = jSONObject2.optString("commerce_scene");
        final String str2 = "";
        if (strOptString == null) {
            strOptString = "";
        }
        final String strOptString2 = jSONObject2.optString("object_id");
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        final JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("ad_extra_data");
        final String strOptString3 = jSONObject2.optString("creative_id");
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        String strOptString4 = jSONObject2.optString("log_extra");
        if (strOptString4 != null) {
            str2 = strOptString4;
        }
        this.LIZIZ = jSONObject2.optBoolean("load_by_half_screen", false);
        this.LIZJ = jSONObject2.optBoolean("show_live_float", false);
        try {
            jSONObject = new JSONObject(jSONObject2.optString("extra_data"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.tem1.im.br.lau7", "h", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = null;
        }
        this.LIZLLL = jSONObject;
        if (!AccountProxyService.userService().isLogin()) {
            C1868210ybg c1868210ybg = this.LIZ;
            if (c1868210ybg != null) {
                callback = c1868210ybg.LIZIZ;
            } else {
                callback = null;
            }
            if (callback instanceof Activity) {
                activity = (Activity) callback;
            } else {
                activity = null;
            }
            if (activity != null) {
                final FunctionToken functionToken2 = functionToken;
                AccountProxyService.showLogin(activity, str, "click_chat_button", null, new AccountProxyService.OnLoginCallback() { // from class: X.116D
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        if (this.a.LIZLLL(activity, iMUser, i, strOptString, strOptString2, jSONObjectOptJSONObject, strOptString3, str2)) {
                            this.a.LJ(functionToken2, 1);
                        } else {
                            this.a.LJ(functionToken2, 0);
                        }
                    }
                });
            }
            return Boolean.TRUE;
        }
        C1868210ybg c1868210ybg2 = this.LIZ;
        if (c1868210ybg2 != null && (view = c1868210ybg2.LIZIZ) != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if (!(context instanceof Activity)) {
            context = null;
        }
        if (LIZLLL(context, iMUser, i, strOptString, strOptString2, jSONObjectOptJSONObject, strOptString3, str2)) {
            LJ(functionToken, 1);
        } else {
            LJ(functionToken, 0);
        }
        return Boolean.TRUE;
    }

    public final void LJ(FunctionToken functionToken, int i) {
        if (functionToken != null) {
            LIZIZ(functionToken, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("code", Integer.valueOf(i))));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a7  */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(android.content.Context r92, com.ss.android.ugc.aweme.im.service.model.IMUser r93, int r94, java.lang.String r95, java.lang.String r96, org.json.JSONObject r97, java.lang.String r98, java.lang.String r99) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C116C.LIZLLL(android.content.Context, com.ss.android.ugc.aweme.im.service.model.IMUser, int, java.lang.String, java.lang.String, org.json.JSONObject, java.lang.String, java.lang.String):boolean");
    }
}
