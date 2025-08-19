package X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.subaccount.ChooseSubAccountFragment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.cert_api.CertService;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796230V5e extends C0V73 {
    public static final /* synthetic */ int LJI = 0;
    public final JSONObject LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public final Function1<CommonRequestResponse, Unit> LJ;
    public final Function1<CommonRequestResponse, Unit> LJFF;

    @Override // X.C0V73
    public final boolean LIZ() {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String str;
        String strOptString4;
        String strOptString5;
        final FragmentActivity activity = this.LIZ.getActivity();
        if (activity == null || this.LIZIZ == null) {
            return true;
        }
        C0V5M c0v5m = (C0V5M) ViewModelProviders.of(activity).get(C0V5M.class);
        String strOptString6 = this.LIZIZ.optString(MiPushMessage.KEY_DESC);
        String str2 = "";
        if (strOptString6 == null) {
            strOptString6 = "";
        }
        try {
            Gson gson = new Gson();
            String strOptString7 = this.LIZIZ.optString("bizErrData");
            if (strOptString7 == null) {
                strOptString7 = "";
            }
            C796270V5i c796270V5i = (C796270V5i) gson.fromJson(strOptString7, C796270V5i.class);
            if (c796270V5i == null) {
                this.LIZ.showErrorToast(strOptString6);
                return true;
            }
            Integer numLIZ = c796270V5i.LIZ();
            if (numLIZ == null) {
                return true;
            }
            final int iIntValue = numLIZ.intValue();
            String strLIZIZ = c796270V5i.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            JSONObject jSONObject = new JSONObject(strLIZIZ);
            String strOptString8 = jSONObject.optString("sec_uid", "");
            Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
            this.LIZLLL = strOptString8;
            if (iIntValue == 1) {
                strOptString4 = jSONObject.optString("block_title");
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                strOptString5 = jSONObject.optString("block_content");
                if (strOptString5 == null) {
                    strOptString5 = "";
                }
                strOptString = "";
                strOptString2 = "";
                strOptString3 = "";
                str = "";
            } else {
                String strOptString9 = jSONObject.optString("auth_ticket");
                if (strOptString9 == null) {
                    strOptString9 = "";
                }
                strOptString = jSONObject.optString("cert_app_id");
                if (strOptString == null) {
                    strOptString = "";
                }
                strOptString2 = jSONObject.optString("flow");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                strOptString3 = jSONObject.optString(Scene.SCENE_SERVICE);
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                String strOptString10 = jSONObject.optString("country_code");
                if (strOptString10 == null) {
                    strOptString10 = "";
                }
                String strOptString11 = jSONObject.optString("mobile");
                if (strOptString11 == null) {
                    strOptString11 = "";
                }
                MediatorLiveData<String> mediatorLiveData = c0v5m.d;
                str = "";
                StringBuilder sb = StringBuilderCache.get();
                sb.append('+');
                sb.append(strOptString10);
                sb.append(' ');
                sb.append(strOptString11);
                mediatorLiveData.setValue(StringBuilderCache.release(sb));
                strOptString4 = str;
                strOptString5 = str;
                str2 = strOptString9;
            }
            AccountLog.LIZJ("CommonBusinessHandler", "extra = " + this.LIZIZ);
            if (iIntValue == 1) {
                C0V7I.LIZ(activity, strOptString4, strOptString5);
                return true;
            }
            MediatorLiveData<String> mediatorLiveData2 = c0v5m.a;
            String strOptString12 = this.LIZIZ.optString("verify_ticket");
            if (strOptString12 != null) {
                str = strOptString12;
            }
            mediatorLiveData2.setValue(str);
            HashMap<String, String> map = new HashMap<>();
            int appId = AppContextManager.INSTANCE.getAppId();
            map.put(Scene.SCENE_SERVICE, strOptString3);
            if (strOptString.length() == 0) {
                strOptString = String.valueOf(appId);
            }
            map.put("cert_app_id", strOptString);
            map.put("ticket", str2);
            map.put("use_new_api", "true");
            map.put("flow", strOptString2);
            CertService.Companion.get().LIZJ(activity, map, new IAwemeCert.H5CallbackProxy() { // from class: X.0V5W
                @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.H5CallbackProxy
                public final void onH5Close(JSONObject data) {
                    String strOptString13;
                    List arrayList;
                    String[] stringArray;
                    Intrinsics.checkNotNullParameter(data, "data");
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    AccountLog.LIZJ("BusinessErrorHandler", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    JSONObject jSONObjectOptJSONObject = data.optJSONObject("ext_data");
                    if (jSONObjectOptJSONObject != null) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("state");
                        String strOptString14 = data.optString("error_msg");
                        if (jSONObjectOptJSONObject2 != null && TextUtils.equals(strOptString14, "certificate_success") && jSONObjectOptJSONObject2.optInt("living_detect_state", 0) == 1) {
                            C796230V5e c796230V5e = this.LIZ;
                            int i = iIntValue;
                            JSONObject jSONObject2 = c796230V5e.LIZIZ;
                            Integer numValueOf = null;
                            if (jSONObject2 != null) {
                                strOptString13 = jSONObject2.optString("verify_ticket");
                            } else {
                                strOptString13 = null;
                            }
                            JSONObject jSONObject3 = c796230V5e.LIZIZ;
                            if (jSONObject3 != null) {
                                numValueOf = Integer.valueOf(jSONObject3.optInt("passport_enterprise_user_type"));
                            }
                            if (StringExtKt.isNotNullOrEmpty(strOptString13) && numValueOf != null && numValueOf.intValue() == 6) {
                                Bundle arguments = c796230V5e.LIZ.getArguments();
                                if (arguments == null || (stringArray = arguments.getStringArray("business_active_list")) == null || (arrayList = ArraysKt___ArraysKt.toMutableList(stringArray)) == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(c796230V5e.LIZLLL);
                                Bundle arguments2 = c796230V5e.LIZ.getArguments();
                                if (arguments2 != null) {
                                    arguments2.putStringArray("business_active_list", (String[]) arrayList.toArray(new String[0]));
                                }
                                BaseAccountFlowFragment baseAccountFlowFragment = c796230V5e.LIZ;
                                if (baseAccountFlowFragment instanceof ChooseSubAccountFragment) {
                                    ChooseSubAccountFragment chooseSubAccountFragment = (ChooseSubAccountFragment) baseAccountFlowFragment;
                                    chooseSubAccountFragment.getClass();
                                    try {
                                        chooseSubAccountFragment.YV(chooseSubAccountFragment.P.b);
                                        chooseSubAccountFragment.P.notifyDataSetChanged();
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.sub5.cho5", "uact2sta", "java/lang/Exception", ProfileManager.VERSION);
                                        EnsureManager.ensureNotReachHere(e);
                                    }
                                    C0X1W.LIZJ(((ChooseSubAccountFragment) c796230V5e.LIZ).M);
                                }
                                if (strOptString13 == null) {
                                    strOptString13 = "";
                                }
                                NetworkHelper.LJIILLIIL(strOptString13, c796230V5e.LJ, c796230V5e.LJFF);
                                return;
                            }
                            if (i == 4) {
                                Bundle arguments3 = c796230V5e.LIZ.getArguments();
                                if (arguments3 == null) {
                                    arguments3 = new Bundle();
                                }
                                arguments3.putInt("next_page_need_to_jump", Step.SAFE_MOBILE_VERIFY.getValue());
                                arguments3.putBoolean("is_safe_mobile", true);
                                c796230V5e.LIZ.notifyResult(arguments3, 1);
                                return;
                            }
                            Bundle arguments4 = c796230V5e.LIZ.getArguments();
                            if (arguments4 == null) {
                                arguments4 = new Bundle();
                            }
                            arguments4.putInt("next_page_need_to_jump", Step.SAFE_MOBILE_BIND.getValue());
                            arguments4.putString("safe_bind_mobile_source", c796230V5e.LIZJ);
                            arguments4.putInt("current_scene", com.ss.android.ugc.aweme.account.business.common.Scene.LOGIN.getValue());
                            c796230V5e.LIZ.notifyResult(arguments4, 1);
                            return;
                        }
                    }
                    if (data.optInt("error_code", 0) == -10000) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("plugin not install source = ");
                        sb2.append(this.LIZ.LIZJ);
                        AccountLog.LIZJ("CommonBusiness", StringBuilderCache.release(sb2));
                        DmtToast.makeNeutralToast(activity, "实名操作失败，请稍后重试").show();
                    }
                }
            }, new IAwemeCert.IWebEventCallbackProxy() { // from class: X.0V5j
                @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IWebEventCallbackProxy
                public void onWebEvent(String str3, JSONObject jSONObject2) {
                }
            }, true);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.n.err.com363", "h", "java/lang/Exception", ProfileManager.VERSION);
            this.LIZ.showErrorToast(strOptString6);
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C796230V5e(BaseAccountFlowFragment fragment, String source, JSONObject jSONObject) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZIZ = jSONObject;
        this.LIZJ = source;
        this.LIZLLL = "";
        this.LJ = new ALambdaS903S0100000_19(fragment, 158);
        this.LJFF = new ALambdaS903S0100000_19(fragment, 157);
    }
}
