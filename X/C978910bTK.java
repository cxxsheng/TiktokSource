package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0bTK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978910bTK {
    public static final /* synthetic */ int LIZ = 0;

    public static JsonObject LIZJ(String str) {
        boolean z;
        Object objCreateFailure;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Object obj = null;
        if (z) {
            return null;
        }
        try {
            objCreateFailure = (JsonObject) GsonUtil.fromJson(str, JsonObject.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.top3.top12", "fjsaf", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JsonObject) obj;
    }

    public static String LIZ(JsonObject paramObj, String originSchema) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(paramObj, "paramObj");
        try {
            Uri element = Uri.parse(originSchema).buildUpon().build();
            Set<Map.Entry<String, JsonElement>> setEntrySet = paramObj.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Intrinsics.checkNotNullExpressionValue(element, "element");
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                String str = (String) key;
                JsonElement jsonElement = (JsonElement) entry.getValue();
                String strLJIIIIZZ = "";
                if (jsonElement != null && !(jsonElement instanceof JsonNull)) {
                    if (jsonElement instanceof JsonPrimitive) {
                        strLJIIIIZZ = ((JsonPrimitive) jsonElement).getAsString();
                        Intrinsics.checkNotNull(strLJIIIIZZ);
                    } else {
                        strLJIIIIZZ = C021S.LJIIIIZZ(jsonElement);
                    }
                }
                element = C978920bTL.LIZ(element, str, strLJIIIIZZ);
            }
            objCreateFailure = element.toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.top3.top12", "appar2tsc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str2 = (String) objCreateFailure;
        if (str2 != null) {
            return str2;
        }
        return originSchema;
    }

    public static String LIZIZ(String originSchema, JsonObject jsonObject, String targetQueryParameterName) {
        Object objCreateFailure;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(targetQueryParameterName, "targetQueryParameterName");
        if (jsonObject == null) {
            return originSchema;
        }
        try {
            Uri uri = Uri.parse(originSchema);
            Intrinsics.checkNotNull(uri);
            JsonObject jsonObjectLIZJ = LIZJ(C978920bTL.LIZIZ(uri, targetQueryParameterName));
            JsonObject jsonObject2 = new JsonObject();
            Set<Map.Entry<String, JsonElement>> setEntrySet2 = jsonObject.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet2, "entrySet(...)");
            Iterator<T> it = setEntrySet2.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                jsonObject2.add((String) entry.getKey(), (JsonElement) entry.getValue());
            }
            if (jsonObjectLIZJ != null && (setEntrySet = jsonObjectLIZJ.entrySet()) != null) {
                Iterator<T> it2 = setEntrySet.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    jsonObject2.add((String) entry2.getKey(), (JsonElement) entry2.getValue());
                }
            }
            objCreateFailure = C978920bTL.LIZ(uri, targetQueryParameterName, C021S.LJIIIIZZ(jsonObject2)).toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.top3.top12", "appar2ttarpar1insc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str != null) {
            return str;
        }
        return originSchema;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, java.lang.String] */
    public static void LIZLLL(String originSchema, NearbyPageType pageType, String str, JsonObject jsonObject) {
        String name;
        String strLIZ;
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        final Context mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null) {
            mainActivity = ApplicationHolder.getApplication();
        }
        JsonObject jsonObjectLIZJ = LIZJ(C989900bl3.LJFF(pageType));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = originSchema;
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(pageType);
        if (nearbyEnterStatusHelperLIZ != null && (strLIZ = nearbyEnterStatusHelperLIZ.LIZ().LIZ()) != null) {
            String str2 = (String) objectRef.element;
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("previous_enter_from", strLIZ);
            objectRef.element = LIZIZ(str2, jsonObject2, "log_params");
        }
        ?? LIZIZ = LIZIZ((String) objectRef.element, jsonObjectLIZJ, "life_track_params");
        objectRef.element = LIZIZ;
        objectRef.element = LIZIZ(LIZIZ, jsonObjectLIZJ, "life_extra_info");
        String strLIZIZ = C997300bwz.LIZIZ(pageType);
        NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(pageType);
        if (cityBeanLIZIZ != null) {
            name = cityBeanLIZIZ.getName();
        } else {
            name = null;
        }
        if (Intrinsics.areEqual("collection_entry", str)) {
            String str3 = (String) objectRef.element;
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty("life_homepage_fresh_type", strLIZIZ);
            jsonObject3.addProperty("tab_city", name);
            ?? LIZIZ2 = LIZIZ(str3, jsonObject3, "common_track_params");
            objectRef.element = LIZIZ2;
            JsonObject jsonObject4 = new JsonObject();
            jsonObject4.addProperty("life_homepage_fresh_type", strLIZIZ);
            jsonObject4.addProperty("tab_city", name);
            jsonObject4.addProperty("is_nearby_collection_poi", (Number) 1);
            objectRef.element = LIZIZ(LIZIZ2, jsonObject4, "ditom_extra_biz_params");
        } else {
            String str4 = (String) objectRef.element;
            JsonObject jsonObject5 = new JsonObject();
            jsonObject5.addProperty("life_homepage_fresh_type", strLIZIZ);
            jsonObject5.addProperty("tab_city", name);
            objectRef.element = LIZ(jsonObject5, str4);
        }
        if (jsonObject != null) {
            objectRef.element = LIZ(jsonObject, (String) objectRef.element);
        }
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(mainActivity, C997300bwz.LIZIZ(pageType), "click_top_tools", null, new AccountProxyService.OnLoginCallback() { // from class: X.05OS
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    SmartRouter.buildRoute((Context) mainActivity, objectRef.element).open();
                }
            });
        } else {
            SmartRouter.buildRoute(mainActivity, (String) objectRef.element).open();
        }
    }
}
