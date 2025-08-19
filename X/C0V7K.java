package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.twostep.bean.TwoStepAuthWayType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0V7K, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V7K extends AbstractC800750VMo {
    public final HashMap<String, String> LIZLLL;

    @Override // X.AbstractC800750VMo
    public final String LIZIZ() {
        return "";
    }

    @Override // X.AbstractC800750VMo
    public final String LIZJ(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZ == TwoStepAuthWayType.FACELIVENESS_VERIFY) {
            i = R.string.__res_0x7f11b44d;
        } else {
            i = R.string.__res_0x7f11b44f;
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC800750VMo
    public final String LIZLLL(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZ == TwoStepAuthWayType.FACELIVENESS_VERIFY) {
            i = R.string.__res_0x7f11b44e;
        } else {
            i = R.string.__res_0x7f11b450;
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static void LJFF(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DmtDialog.Builder builder = new DmtDialog.Builder(activity);
        builder.setMessage(activity.getString(R.string.__res_0x7f11b44c));
        builder.setNegativeButton("", (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(activity.getString(R.string.__res_0x7f1114a8), (DialogInterface.OnClickListener) null);
        Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
        dialogShowDmtDialog.setCanceledOnTouchOutside(false);
        C0X1W.LIZJ(dialogShowDmtDialog);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0V7K(TwoStepAuthWayType authWay, JSONObject rawData) {
        super(authWay, rawData);
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(authWay, "authWay");
        HashMap<String, String> map = new HashMap<>();
        this.LIZLLL = map;
        String strLJI = LJI("auth_ticket", rawData);
        map.put("mode", ProfileManager.VERSION);
        map.put(Scene.SCENE_SERVICE, "account_verify_native");
        map.put("ticket", strLJI);
        String strLJI2 = LJI("flow", rawData);
        if (!TextUtils.isEmpty(strLJI2)) {
            map.put("flow", strLJI2);
        }
    }

    public static String LJI(String str, JSONObject jSONObject) {
        String string;
        try {
            if (!jSONObject.has(str)) {
                string = "";
            } else {
                string = JSONObjectProtectorUtils.getString(jSONObject, str);
            }
            Intrinsics.checkNotNull(string);
            return string;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.be.two3", "trgpar", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            return "";
        }
    }
}
