package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12hw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19869712hw extends BaseCommonJavaMethod implements ActivityResultListener {
    public BaseCommonJavaMethod.IReturn a;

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
        extraInfo.setHashTokenValue(1737527367);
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

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19869712hw(IESJsBridge jsBridge) {
        super(jsBridge);
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
    }

    public static void LJIIIZ(Activity activity) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.PICK");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setType("vnd.android.cursor.dir/phone_v2");
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject params, final BaseCommonJavaMethod.IReturn iReturn) {
        final Activity activity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context actContext = getActContext();
        if ((actContext instanceof Activity) && (activity = (Activity) actContext) != 0 && (activity instanceof IActivityResult)) {
            ((IActivityResult) activity).setActivityResultListener(this);
            this.a = iReturn;
            int iOptInt = params.optInt("skipPermissionRequest");
            if (params.optInt("forceSkipPermissionRequest") == 1) {
                LJIIIZ(activity);
                return;
            }
            if (iOptInt == 1) {
                if (EzPermission.isAllGranted(activity, "android.permission.READ_CONTACTS")) {
                    LJIIIZ(activity);
                    return;
                }
                C2318031Fhe.LIZ.getClass();
                C2318031Fhe.LIZIZ("contacts_log", "jsb chooseContact call failed, not system contact permission", null);
                iReturn.onFailed(0, "no contacts permission");
                return;
            }
            C0W3K c0w3kLIZIZ = C19343610fH.LIZIZ.LIZIZ();
            C0W32 c0w32 = new C0W32(activity, TokenCert.Companion.with("bpea-contact_jsb_choose_contact_method"), new C1146250fpE().LIZ());
            c0w32.LIZLLL = 3;
            c0w32.LJFF = false;
            c0w32.LJI = false;
            c0w32.LJ = new InterfaceC19353310gq() { // from class: X.12hx
                @Override // X.InterfaceC19353310gq
                public final void onFail() {
                    iReturn.onFailed(0, null);
                }

                @Override // X.InterfaceC19353310gq
                public final void onSuccess() {
                    C19869712hw c19869712hw = this.LIZ;
                    Activity activity2 = activity;
                    c19869712hw.getClass();
                    C19869712hw.LJIIIZ(activity2);
                }
            };
            c0w3kLIZIZ.LJI(c0w32.LIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) throws JSONException {
        Uri data;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        if (i == 1 && i2 == -1 && intent != null && (data = intent.getData()) != null && (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(getActContext().getContentResolver(), data, new String[]{"display_name", "data1"}, null, null, null)) != null) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LJIIIIZZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "display_name"));
                String string2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LJIIIIZZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "data1"));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", string);
                jSONObject.put("phoneNumber", string2);
                BaseCommonJavaMethod.IReturn iReturn = this.a;
                if (iReturn != null) {
                    iReturn.onSuccess(jSONObject);
                }
            }
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
        }
        return true;
    }
}
