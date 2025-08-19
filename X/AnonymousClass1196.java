package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1196, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1196 {
    public static final void LIZLLL(List list) {
        final String str = "leads_merchant_page";
        final String str2 = "click_contant_merchant";
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final OfflineInfo.Phone phone = (OfflineInfo.Phone) it.next();
            LIZ(phone, AFLambdaS336S0000000_38.get$arr$(176), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.enterprise.model.OfflineInfoPhoneHelperKt$setEnterFrom$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    OfflineInfo.Phone phone2 = phone;
                    String str3 = str;
                    String str4 = str2;
                    try {
                        Uri uri = Uri.parse(phone2.getSecretNumDialogUrl());
                        Uri.Builder builderBuildUpon = uri.buildUpon();
                        String queryParameter = uri.getQueryParameter("enter_from");
                        if ((queryParameter == null || queryParameter.length() == 0) && str3.length() > 0) {
                            builderBuildUpon.appendQueryParameter("enter_from", str3);
                        }
                        String queryParameter2 = uri.getQueryParameter("enter_method");
                        if ((queryParameter2 == null || queryParameter2.length() == 0) && str4.length() > 0) {
                            builderBuildUpon.appendQueryParameter("enter_method", str3);
                        }
                        phone2.setSecretNumDialogUrl(builderBuildUpon.build().toString());
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.mo.OfflineInfoPhoneHelperKt$setEnterFrom$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static final void LIZJ(OfflineInfo.Phone phone, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ab_args");
        if (jSONObjectOptJSONObject != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObjectOptJSONObject.opt(next));
            }
            phone.setAbArgs(linkedHashMap);
        }
        String strOptString = jSONObject.optString("secret_num_dialog_url", "");
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() > 0) {
            phone.setSecretNumDialogUrl(strOptString);
        }
    }

    public static final void LIZ(OfflineInfo.Phone phone, Function0<Unit> reject, Function0<Unit> resolve) {
        Object obj;
        Map<String, Object> abArgs;
        Intrinsics.checkNotNullParameter(reject, "reject");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        if (phone != null && (abArgs = phone.getAbArgs()) != null) {
            obj = abArgs.get("virtual_number_group_param");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, ProfileManager.VERSION)) {
            resolve.invoke();
        } else {
            reject.invoke();
        }
    }
}
