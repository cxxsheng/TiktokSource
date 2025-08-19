package X;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.uikit.dialog.AlertDialog;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import org.json.JSONObject;

/* renamed from: X.0nXJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442660nXJ extends BaseStatefulMethod<JSONObject, Object> {
    public final Fragment a;
    public TokenCert b = TokenCert.with("bpea-live_getContactMethod_jsb_get_read_contacts");

    public static int LJIIIIZZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-738083292);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public C1442660nXJ(Fragment fragment) {
        this.a = fragment;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext callContext) {
        JSONObject jSONObject2 = jSONObject;
        if (callContext != null && (callContext.getContext() instanceof Activity)) {
            String strOptString = jSONObject2.optString("token", "");
            if (strOptString != null && !strOptString.isEmpty()) {
                this.b = TokenCert.with(strOptString);
            }
            Activity activity = (Activity) callContext.getContext();
            AlertDialog.setNightMode(new C0WW1());
            SettingKey<Boolean> settingKey = C0WW3.LIZ;
            new C21244117y8(activity).LIZIZ(new InterfaceC1774330wAG() { // from class: X.0nY3
                @Override // X.InterfaceC1774330wAG
                public final void LIZ(String... strArr) {
                    this.LIZ.finishWithFailure();
                }

                @Override // X.InterfaceC1774330wAG
                public final void LIZJ(String... strArr) {
                    C1442660nXJ c1442660nXJ = this.LIZ;
                    if (c1442660nXJ.a != null) {
                        Intent intent = new Intent();
                        intent.setAction("android.intent.action.PICK");
                        intent.addCategory("android.intent.category.DEFAULT");
                        intent.setType("vnd.android.cursor.dir/phone_v2");
                        c1442660nXJ.a.startActivityForResult(intent, 998);
                        return;
                    }
                    c1442660nXJ.finishWithFailure();
                }
            }, null, this.b, "android.permission.READ_CONTACTS");
            return;
        }
        finishWithFailure();
    }
}
