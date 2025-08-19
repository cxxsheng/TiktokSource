package X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.media.IChooseMediaAbility;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KS7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KS7 extends ECBaseBridgeMethod implements IECActivityResultListener {
    public Fragment a;
    public ECBaseBridgeMethod.IReturn b;
    public Context c;
    public boolean f;
    public boolean g;
    public int d = 1;
    public String e = "";
    public int h = 60;
    public int i = 15;
    public String j = "";
    public final IChooseMediaAbility k = ECBaseHostService.INSTANCE.getChooseMediaAbility();
    public final String l = "ecChooseMedia";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final void release() {
        this.a = null;
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.l;
    }

    @Override // com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener
    public final void setFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    public final void LIZ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 0);
            jSONObject.put("msg", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.hy.bri.ecc1", "senfares", "org/json/JSONException", ProfileManager.VERSION);
        }
        ECBaseBridgeMethod.IReturn iReturn = this.b;
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject);
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Fragment fragment;
        IChooseMediaAbility iChooseMediaAbility;
        C0KS8 c0ks8;
        C0KS8 c0ks82;
        IChooseMediaAbility iChooseMediaAbility2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.c = context;
        this.b = iReturn;
        this.d = params.optInt("maxCount", 1);
        String strOptString = params.optString("sourceType", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.e = strOptString;
        this.f = params.optBoolean("saveToPhotoAlbum", false);
        this.g = params.optBoolean("needBase64Data", false);
        this.h = params.optInt("albumDuration", 60);
        this.i = params.optInt("cameraDuration", 15);
        String strOptString2 = params.optString("nextButtonTitle", "");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        this.j = strOptString2;
        boolean zOptBoolean = params.optBoolean("adaptForAnnieX", false);
        String str = this.e;
        if (Intrinsics.areEqual(str, "album")) {
            Fragment fragment2 = this.a;
            if (fragment2 != null && (iChooseMediaAbility2 = this.k) != null) {
                iChooseMediaAbility2.startMediaChooseActivity(fragment2, this.c, this.h, this.d, this.j, iReturn);
            }
        } else if (Intrinsics.areEqual(str, "camera") && (fragment = this.a) != null && (iChooseMediaAbility = this.k) != null) {
            iChooseMediaAbility.startRecordActivity(fragment, this.c, this.i, this.f, iReturn);
        }
        if (this.a == null && zOptBoolean) {
            String str2 = this.e;
            if (Intrinsics.areEqual(str2, "album")) {
                Object obj = this.c;
                if ((obj instanceof C0KS8) && (c0ks82 = (C0KS8) obj) != null) {
                    c0ks82.setECAnnieXActivityResultListener(this);
                    IChooseMediaAbility iChooseMediaAbility3 = this.k;
                    if (iChooseMediaAbility3 != null) {
                        iChooseMediaAbility3.startMediaChooseActivity(null, this.c, this.h, this.d, this.j, iReturn);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(str2, "camera")) {
                return;
            }
            Object obj2 = this.c;
            if (!(obj2 instanceof C0KS8) || (c0ks8 = (C0KS8) obj2) == null) {
                return;
            }
            c0ks8.setECAnnieXActivityResultListener(this);
            IChooseMediaAbility iChooseMediaAbility4 = this.k;
            if (iChooseMediaAbility4 == null) {
                return;
            }
            iChooseMediaAbility4.startRecordActivity(null, this.c, this.i, this.f, iReturn);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener
    public final void onActivityResult(int i, int i2, Intent intent) throws JSONException {
        String stringExtra;
        JSONObject jSONObject;
        IChooseMediaAbility iChooseMediaAbility;
        if (i2 != -1) {
            if (i2 == 0) {
                LIZ("cancel for activity_result");
                return;
            }
            return;
        }
        if (i != 2200) {
            return;
        }
        if (intent != null && (stringExtra = intent.getStringExtra("key.media.choose.result")) != null) {
            try {
                JSONArray jSONArray = new JSONArray(stringExtra);
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray2 = new JSONArray();
                int length = jSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i3);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("mediaType", jSONObject3.optString("media_type"));
                    jSONObject4.put("tempFilePath", jSONObject3.optString("media_path"));
                    jSONObject4.put("size", jSONObject3.optLong("size"));
                    if (this.g && (iChooseMediaAbility = this.k) != null) {
                        Intrinsics.checkNotNull(jSONObject3);
                        List<String> base64 = iChooseMediaAbility.getBase64(jSONObject3);
                        if (base64 != null) {
                            String str = base64.get(0);
                            String str2 = base64.get(1);
                            if (str2.length() > 0) {
                                jSONObject4.put("base64DataErrorMsg", str2);
                            }
                            jSONObject4.put("base64Data", str);
                        }
                    }
                    jSONArray2.put(jSONObject4);
                }
                jSONObject2.put("tempFiles", jSONArray2);
                jSONObject = jSONObject2;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.hy.bri.ecc1", "oacres", "org/json/JSONException", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            JSONObject jSONObject5 = new JSONObject();
            try {
                jSONObject5.put("code", 1);
                jSONObject5.put("data", jSONObject);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.hy.bri.ecc1", "sensures", "org/json/JSONException", ProfileManager.VERSION);
            }
            ECBaseBridgeMethod.IReturn iReturn = this.b;
            if (iReturn == null) {
                return;
            }
            iReturn.onRawSuccess(jSONObject5);
            return;
        }
        LIZ("key.media.choose.result is null");
    }
}
