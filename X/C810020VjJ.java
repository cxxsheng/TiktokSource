package X;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.IBDAccount;
import com.bytedance.sdk.account.api.IBDAccountCoreApi;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.account.TTAccountInit;
import com.ss.android.token.TTTokenManager;
import com.ss.android.token.TTTokenMonitor;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VjJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810020VjJ<T extends BaseApiResponse> implements WeakHandler.IHandler, IBDAccount {
    public static C810070VjO[] u1 = {new C810070VjO("mobile"), new C810070VjO("email"), new C810070VjO("google"), new C810070VjO("facebook"), new C810070VjO("twitter"), new C810070VjO("instagram"), new C810070VjO("line"), new C810070VjO("kakaotalk"), new C810070VjO("vk"), new C810070VjO("tiktok")};
    public static volatile C810020VjJ v1;
    public static final List<InterfaceC810560VkB> x1;
    public final C810090VjQ B;
    public final C810260Vjh C;
    public final C810530Vk8 D;
    public final C803360VWp E;
    public final C810540Vk9 F;
    public final C803410VWu G;
    public final C0VSL H;
    public final C810520Vk7 H0;
    public final C810010VjI I;

    /* renamed from: J, reason: collision with root package name */
    public final C810310Vjm f2342J;
    public final C810320Vjn K;
    public final C810330Vjo L;
    public final C810380Vjt L0;
    public final C810170VjY M;
    public final C810440Vjz N;

    /* renamed from: O, reason: collision with root package name */
    public final C810450Vk0 f2343O;
    public final C810190Vja P;
    public final C810270Vji P0;
    public final C810200Vjb Q;
    public final C810210Vjc R;
    public final C810220Vjd S;
    public final C810360Vjr T;
    public final C810040VjL U;
    public final C804020VZd V;
    public Context V0;
    public final C810370Vjs W;

    /* renamed from: X, reason: collision with root package name */
    public final C810100VjR f2344X;

    /* renamed from: Y, reason: collision with root package name */
    public final C810110VjS f2345Y;
    public final C810060VjN Z;
    public final SharedPreferences b1;
    public final WeakHandler g1;
    public final Set<C0VTY> p1;
    public final C0VSI a = new C0VSM<IBDAccountCoreApi>() { // from class: X.0VSI
        @Override // X.C0VSM
        public final IBDAccountCoreApi LIZIZ() {
            Context context = this.LIZLLL.V0;
            if (C0VP0.LIZIZ == null) {
                synchronized (C0VP0.class) {
                    if (C0VP0.LIZIZ == null) {
                        C0VP0.LIZIZ = new C0VP0(context);
                    }
                }
            }
            return C0VP0.LIZIZ;
        }
    };
    public volatile String b = "";
    public final C810430Vjy c = new C0VSM<String>() { // from class: X.0Vjy
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("area", "");
        }
    };
    public final C810490Vk4 d = new C0VSM<String>() { // from class: X.0Vk4
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("avatar_url", "");
        }
    };
    public final C810550VkA e = new C0VSM<String>() { // from class: X.0VkA
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("bg_img_url", "");
        }
    };
    public final C810390Vju f = new C0VSM<String>() { // from class: X.0Vju
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("user_birthday", "");
        }
    };
    public final C810140VjV g = new C0VSM<Integer>() { // from class: X.0VjV
        @Override // X.C0VSM
        public final Integer LIZIZ() {
            return Integer.valueOf(this.LIZLLL.b1.getInt("can_be_found_by_phone", 1));
        }
    };
    public final C810410Vjw h = new C0VSM<String>() { // from class: X.0Vjw
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("user_description", "");
        }
    };
    public final C810420Vjx i = new C0VSM<String>() { // from class: X.0Vjx
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("user_email", "");
        }
    };
    public final C810130VjU j = new C0VSM<Integer>() { // from class: X.0VjU
        @Override // X.C0VSM
        public final Integer LIZIZ() {
            return Integer.valueOf(this.LIZLLL.b1.getInt("user_gender", 0));
        }
    };
    public final C810400Vjv k = new C0VSM<String>() { // from class: X.0Vjv
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("user_industry", "");
        }
    };
    public final C810150VjW l = new C0VSM<Integer>() { // from class: X.0VjW
        @Override // X.C0VSM
        public final Integer LIZIZ() {
            return Integer.valueOf(this.LIZLLL.b1.getInt("is_blocked", 0));
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final C810160VjX f2346m = new C0VSM<Integer>() { // from class: X.0VjX
        @Override // X.C0VSM
        public final Integer LIZIZ() {
            return Integer.valueOf(this.LIZLLL.b1.getInt("is_blocking", 0));
        }
    };
    public final C810340Vjp n = new C0VSM<Boolean>() { // from class: X.0Vjp
        @Override // X.C0VSM
        public final Boolean LIZIZ() {
            return Boolean.valueOf(this.LIZLLL.b1.getBoolean("is_recommend_allowed", false));
        }
    };
    public final C810350Vjq o = new C0VSM<Boolean>() { // from class: X.0Vjq
        @Override // X.C0VSM
        public final Boolean LIZIZ() {
            return Boolean.valueOf(this.LIZLLL.b1.getBoolean("is_toutiao", false));
        }
    };
    public final C810180VjZ p = new C0VSM<Long>() { // from class: X.0VjZ
        @Override // X.C0VSM
        public final Long LIZIZ() {
            return Long.valueOf(this.LIZLLL.b1.getLong("media_id", 0L));
        }
    };
    public final C810460Vk1 q = new C0VSM<String>() { // from class: X.0Vk1
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("user_mobile", "");
        }
    };
    public final C810470Vk2 r = new C0VSM<String>() { // from class: X.0Vk2
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("user_name", "");
        }
    };
    public final C804030VZe s = new C0VSM<String>() { // from class: X.0VZe
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("screen_name", "");
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public final C810480Vk3 f2347t = new C0VSM<String>() { // from class: X.0Vk3
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("recommend_hint_message", "");
        }
    };
    public final C810230Vje u = new C0VSM<Integer>() { // from class: X.0Vje
        @Override // X.C0VSM
        public final Integer LIZIZ() {
            return Integer.valueOf(this.LIZLLL.b1.getInt("can_sync_share", 0));
        }
    };
    public final C810240Vjf v = new C0VSM<Integer>() { // from class: X.0Vjf
        @Override // X.C0VSM
        public final Integer LIZIZ() {
            return Integer.valueOf(this.LIZLLL.b1.getInt("user_privacy_extend", 0));
        }
    };
    public final C810250Vjg w = new C0VSM<Integer>() { // from class: X.0Vjg
        @Override // X.C0VSM
        public final Integer LIZIZ() {
            return Integer.valueOf(this.LIZLLL.b1.getInt("user_privacy_extend_value", 2147483646));
        }
    };
    public final C0VSK x = new C0VSM<String>() { // from class: X.0VSK
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("multi_sids", "");
        }
    };
    public final C0VSJ y = new C0VSM<String>() { // from class: X.0VSJ
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("sec_multi_sids", "");
        }

        @Override // X.C0VSM
        public final void LIZJ(String str) {
            String str2 = str;
            super.LIZJ(str2);
            this.LIZLLL.b1.edit().putString("sec_multi_sids", str2).apply();
        }
    };
    public final C810500Vk5 z = new C0VSM<String>() { // from class: X.0Vk5
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("user_auth_info", "");
        }
    };
    public final C810510Vk6 A = new C0VSM<String>() { // from class: X.0Vk6
        @Override // X.C0VSM
        public final String LIZIZ() {
            return this.LIZLLL.b1.getString("user_decoration", "");
        }
    };

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final String LIZIZ() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:243:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:263:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(X.C810080VjP r29, boolean r30, boolean r31, java.util.Map<java.lang.String, java.lang.String> r32, com.bytedance.sdk.account.api.call.BaseApiResponse r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2063
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C810020VjJ.LJIJI(X.0VjP, boolean, boolean, java.util.Map, com.bytedance.sdk.account.api.call.BaseApiResponse):void");
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final String LIZ() {
        return LIZ();
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final String LIZLLL() {
        return LIZ();
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final int LJFF() {
        return LIZ().intValue();
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final String LJI() {
        return LIZ();
    }

    public final String LJIIJJI() {
        return LIZ();
    }

    public final String LJIILIIL() {
        return LIZ();
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final String getSecUserId() {
        return LIZ();
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final long getUserId() {
        return LIZ().longValue();
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final C810080VjP getUserInfo() {
        return LIZ();
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final boolean isLogin() {
        return LIZ().booleanValue();
    }

    public final void LJJI() {
        long j;
        if (this.g1 != null) {
            if (TTAccountInit.LIZJ != null) {
                j = TTAccountInit.LIZJ.LIZ;
            } else {
                j = 600000;
            }
            this.g1.sendEmptyMessageDelayed(1000, j);
        }
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final String getSessionKey() {
        C0VRX.LIZ();
        if (C0VRX.LJJI) {
            return LIZ();
        }
        return LIZ();
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final void LJIIIIZZ() {
        if (!isLogin()) {
            LJJI();
        } else if (LIZ() != null) {
            LIZ().LJIILL("polling", new C0VGQ() { // from class: X.0VbS
                @Override // X.AbstractC795540V2n
                public final void LJFF(BaseApiResponse baseApiResponse) {
                    this.c.LJJI();
                }

                @Override // X.AbstractC795540V2n
                public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                    this.c.LJJI();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final void LJIIIZ() {
        LJII(true);
        if (LIZ() != null) {
            boolean z = TTTokenManager.LIZ;
            final String strLJIIJJI = C0VZ8.LJII().LJIIJJI(null, false, true);
            if (!TextUtils.isEmpty(strLJIIJJI)) {
                C0VRT.LJIILJJIL(this.V0, strLJIIJJI, new C0VGS() { // from class: X.0VRo
                    @Override // X.AbstractC795540V2n
                    public final /* bridge */ /* synthetic */ void LJFF(BaseApiResponse baseApiResponse) {
                    }

                    @Override // X.AbstractC795540V2n
                    public final void LIZLLL(BaseApiResponse baseApiResponse, int i) throws JSONException {
                        String str;
                        C801910VRa c801910VRa = (C801910VRa) baseApiResponse;
                        if (c801910VRa != null) {
                            if ("session_expired".equalsIgnoreCase(c801910VRa.LIZ)) {
                                String str2 = strLJIIJJI;
                                if (TTTokenManager.LIZ) {
                                    C0VZ8.LJII().LJIJJLI(str2, null, true, null);
                                    return;
                                }
                                return;
                            }
                            str = c801910VRa.errorMsg;
                        } else {
                            str = "";
                        }
                        TTTokenMonitor.LJIIIIZZ(i, str);
                    }
                }).LJIIJJI();
            }
        }
        LIZ().LJIILL("wap_login", null);
    }

    static {
        ArrayList arrayList = new ArrayList();
        x1 = arrayList;
        arrayList.add(new InterfaceC810560VkB() { // from class: X.0VRk
            @Override // X.InterfaceC810560VkB
            public final void LIZ(BaseApiResponse baseApiResponse, C802020VRl c802020VRl) throws JSONException {
                C810080VjP userInfo;
                String str;
                String str2;
                int i;
                Map<String, String> mapOnSendBDAccountEvent = null;
                if (baseApiResponse instanceof C795340V1t) {
                    userInfo = ((C795340V1t) baseApiResponse).LIZ;
                } else if (baseApiResponse instanceof C0V19) {
                    T t2 = ((C0V19) baseApiResponse).LIZ;
                    if (t2 instanceof C0VGW) {
                        userInfo = ((C0VGW) t2).getUserInfo();
                    } else {
                        return;
                    }
                } else if (baseApiResponse instanceof C795040V0p) {
                    userInfo = ((C795040V0p) baseApiResponse).LIZIZ;
                } else {
                    return;
                }
                if (userInfo != null) {
                    long userId = C810020VjJ.v1.getUserId();
                    AbsApiCall<T> absApiCall = c802020VRl.LIZ;
                    if (absApiCall != 0) {
                        mapOnSendBDAccountEvent = absApiCall.onSendBDAccountEvent(baseApiResponse);
                    }
                    StringBuilder sb = new StringBuilder();
                    List<C0VTE> list = baseApiResponse.headers;
                    String string = "";
                    if (list == null || list.isEmpty()) {
                        str = "";
                        str2 = "";
                    } else {
                        str2 = "";
                        str = "";
                        for (C0VTE c0vte : list) {
                            if (c0vte != null && !TextUtils.isEmpty(c0vte.LIZ) && !TextUtils.isEmpty(c0vte.LIZIZ)) {
                                String lowerCase = c0vte.LIZ.toLowerCase();
                                sb.append(lowerCase);
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                lowerCase.getClass();
                                if (!lowerCase.equals("x-tt-token")) {
                                    if (lowerCase.equals("x-tt-passport-session-id")) {
                                        str2 = c0vte.LIZIZ;
                                    }
                                } else {
                                    str = c0vte.LIZIZ;
                                }
                            }
                        }
                    }
                    C810020VjJ.v1.LJIJI(userInfo, true, !TextUtils.isEmpty(str), mapOnSendBDAccountEvent, baseApiResponse);
                    C810020VjJ.v1.LJIJ(str2);
                    if (TextUtils.isEmpty(str2)) {
                        C0VRX.LIZ();
                        if (C0VRX.LJJI) {
                            String str3 = baseApiResponse.mRequestUrl;
                            String str4 = baseApiResponse.logId;
                            String str5 = userInfo.LJII;
                            String string2 = sb.toString();
                            long j = userInfo.LIZ;
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str3);
                                jSONObject.put("logid", str4);
                                if (str5 != null && !str5.isEmpty()) {
                                    int length = str5.length();
                                    string = "*";
                                    if (6 < length) {
                                        StringBuilder sb2 = new StringBuilder();
                                        int i2 = 0;
                                        sb2.append((CharSequence) str5, 0, 3);
                                        while (true) {
                                            i = length - 3;
                                            if (i2 >= i - 3) {
                                                break;
                                            }
                                            sb2.append("*");
                                            i2++;
                                        }
                                        sb2.append((CharSequence) str5, i, length);
                                        string = sb2.toString();
                                    }
                                }
                                jSONObject.put("body_session_key", string);
                                jSONObject.put("header_keys", string2);
                                jSONObject.put("uid", j);
                                C804750Vao.LIZ("passport_response_header_sessionid_miss", jSONObject);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "monitorResponseHeaderSessionIdMiss", "org/json/JSONException", ProfileManager.VERSION);
                                C0VYC.LIZJ("AccountSDK", "monitorResponseHeaderSessionIdMiss error", e);
                            }
                        }
                    }
                    long j2 = userInfo.LIZ;
                    if (userId != j2) {
                        TTTokenMonitor.LJIIJ(Long.valueOf(userId), Long.valueOf(j2), TTTokenMonitor.LIZ(baseApiResponse.mRequestUrl), "api");
                    }
                }
            }
        });
        arrayList.add(new InterfaceC810560VkB() { // from class: X.0VRj
            @Override // X.InterfaceC810560VkB
            public final void LIZ(BaseApiResponse baseApiResponse, C802020VRl c802020VRl) throws JSONException {
                String str;
                if (baseApiResponse.api == 10001 && baseApiResponse.success) {
                    C810020VjJ c810020VjJLJIILJJIL = C810020VjJ.LJIILJJIL(TTAccountInit.getConfig().getApplicationContext());
                    Long lValueOf = Long.valueOf(c810020VjJLJIILJJIL.getUserId());
                    c810020VjJLJIILJJIL.LJ(false);
                    TTTokenMonitor.LJIIJ(lValueOf, 0L, TTTokenMonitor.LIZ(baseApiResponse.mRequestUrl), "logout");
                    if (baseApiResponse instanceof C798910VFm) {
                        str = ((C798910VFm) baseApiResponse).LIZ;
                    } else {
                        str = "";
                    }
                    C0VMA c0vma = new C0VMA(1);
                    if (!TextUtils.isEmpty(str)) {
                        str.getClass();
                    }
                    AbsApiCall<T> absApiCall = c802020VRl.LIZ;
                    if (absApiCall != 0) {
                        c0vma.LIZLLL = absApiCall.onSendBDAccountEvent(c802020VRl.LIZIZ);
                    }
                    c810020VjJLJIILJJIL.LJIIZILJ(c0vma);
                }
            }
        });
        arrayList.add(new InterfaceC810560VkB() { // from class: X.0VjM
            @Override // X.InterfaceC810560VkB
            public final void LIZ(BaseApiResponse baseApiResponse, C802020VRl c802020VRl) throws JSONException {
                boolean z;
                Context applicationContext = TTAccountInit.getConfig().getApplicationContext();
                if (baseApiResponse instanceof C810120VjT) {
                    if (baseApiResponse.success) {
                        Bundle bundle = new Bundle();
                        baseApiResponse.getClass();
                        bundle.putString("access_token", null);
                        bundle.putLong("expires_in", 0L);
                        bundle.putLong("refresh_time", 0L);
                        bundle.putString("open_id", null);
                        bundle.putString("scopes", null);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ThirdTokenHandler.handle: api=");
                        sb.append(baseApiResponse.api);
                        sb.append(", updatePlatformInfo. resp=");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ThirdTokenResponse{platformName='");
                        sb2.append((String) null);
                        sb2.append('\'');
                        sb2.append(", platformAppId=");
                        sb2.append(0);
                        sb2.append(", accessToken='");
                        sb2.append(C810070VjO.LIZJ(null));
                        sb2.append('\'');
                        sb2.append(", expiresIn=");
                        sb2.append(0L);
                        sb2.append(", openId='");
                        sb2.append(C810070VjO.LIZJ(null));
                        sb2.append('\'');
                        sb2.append(", scopes='");
                        sb2.append((String) null);
                        sb2.append('\'');
                        sb2.append('}');
                        sb.append(StringBuilderCache.release(sb2));
                        C0VYC.LIZ("BDAccountManager", StringBuilderCache.release(sb));
                        C810020VjJ.LJIILJJIL(applicationContext).LJJIII(bundle);
                        return;
                    }
                    int i = baseApiResponse.error;
                    if (i != 1058 && i != 1059) {
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("ThirdTokenHandler.handle: api=");
                    sb3.append(baseApiResponse.api);
                    sb3.append(", clearPlatformInfoInner. errCode=");
                    sb3.append(baseApiResponse.error);
                    C0VYC.LIZ("BDAccountManager", StringBuilderCache.release(sb3));
                    C810020VjJ c810020VjJLJIILJJIL = C810020VjJ.LJIILJJIL(applicationContext);
                    if (baseApiResponse.error == 1058) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c810020VjJLJIILJJIL.getClass();
                    if (TextUtils.isEmpty(null) || !c810020VjJLJIILJJIL.K.LIZ().booleanValue() || c810020VjJLJIILJJIL.f2345Y.LIZ() == null || c810020VjJLJIILJJIL.U.LIZ() == null) {
                        return;
                    }
                    if (z) {
                        C810070VjO c810070VjO = new C810070VjO(null);
                        c810070VjO.l = 0;
                        try {
                            JSONArray jSONArrayOptJSONArray = c810020VjJLJIILJJIL.f2345Y.LIZ().optJSONObject("data").optJSONArray("connects");
                            int i2 = 0;
                            while (true) {
                                if (i2 >= jSONArrayOptJSONArray.length()) {
                                    break;
                                }
                                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                                if (TextUtils.equals(jSONObject.optString("platform"), null) && jSONObject.optInt("platform_app_id") == 0) {
                                    JSONObject jSONObjectOptJSONObject = c810020VjJLJIILJJIL.f2345Y.LIZ().optJSONObject("data");
                                    jSONArrayOptJSONArray.remove(i2);
                                    jSONObjectOptJSONObject.put("connects", jSONArrayOptJSONArray);
                                    C810080VjP c810080VjPLIZ = c810020VjJLJIILJJIL.U.LIZ();
                                    JSONObject jSONObjectLIZ = c810020VjJLJIILJJIL.f2345Y.LIZ();
                                    c810080VjPLIZ.LJIILL = jSONObjectLIZ;
                                    JSONObject jSONObjectOptJSONObject2 = jSONObjectLIZ.optJSONObject("data");
                                    c810080VjPLIZ.LJIILJJIL = jSONObjectOptJSONObject2;
                                    c810080VjPLIZ.LJIILLIIL = jSONObjectOptJSONObject2;
                                    break;
                                }
                                i2++;
                            }
                            ((HashMap) c810020VjJLJIILJJIL.U.LIZ().LIZJ).put(null, c810070VjO);
                            Map map = (Map) ((HashMap) c810020VjJLJIILJJIL.U.LIZ().LIZLLL).get(null);
                            if (map != null) {
                                map.put(String.valueOf(0), c810070VjO);
                            }
                            SharedPreferences.Editor editorEdit = c810020VjJLJIILJJIL.b1.edit();
                            c810020VjJLJIILJJIL.LJIJJLI(editorEdit);
                            c810020VjJLJIILJJIL.LJIL(editorEdit);
                            c810020VjJLJIILJJIL.LJJ();
                            c810020VjJLJIILJJIL.LJIILLIIL("clearPlatformInfoInner");
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.BDAccountManager", "clearPlatformInfoInner", "java/lang/Exception", ProfileManager.VERSION);
                            return;
                        }
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("access_token", "");
                    bundle2.putString("open_id", "");
                    bundle2.putString("scopes", "");
                    bundle2.putLong("expires_in", 0L);
                    bundle2.putLong("refresh_time", 0L);
                    c810020VjJLJIILJJIL.LJJIII(bundle2);
                }
            }
        });
    }

    public final void LJJ() {
        JSONObject jSONObjectLJIIL;
        if (LIZ() == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.b1.edit();
        Set<String> stringSet = this.b1.getStringSet("store_key_saved_platform_app_id", null);
        if (stringSet != null) {
            for (String str : stringSet) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("_platform_");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                String string = this.b1.getString(strRelease, null);
                if (TextUtils.isEmpty(string)) {
                    editorEdit.remove(strRelease);
                } else {
                    try {
                        Map map = (Map) ((HashMap) LIZ().LIZLLL).get(new JSONObject(string).optString("mName"));
                        if (map != null && !map.isEmpty()) {
                            C810070VjO c810070VjO = (C810070VjO) map.get(str);
                            if (c810070VjO == null || !c810070VjO.b) {
                                editorEdit.remove(strRelease);
                            }
                        } else {
                            editorEdit.remove(strRelease);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.BDAccountManager", "saveThirdPlatform", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Map map2 : ((HashMap) LIZ().LIZLLL).values()) {
            if (map2 != null && !map2.isEmpty()) {
                for (String str2 : map2.keySet()) {
                    C810070VjO c810070VjO2 = (C810070VjO) map2.get(str2);
                    if (c810070VjO2 != null && c810070VjO2.b && (jSONObjectLJIIL = LJIIL(c810070VjO2)) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("_platform_");
                        sb2.append(str2);
                        editorEdit.putString(StringBuilderCache.release(sb2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIL));
                        hashSet.add(str2);
                    }
                }
            }
        }
        editorEdit.putStringSet("store_key_saved_platform_app_id", hashSet);
        editorEdit.apply();
    }

    public final void LJIJJ() throws JSONException {
        SharedPreferences.Editor editorEdit = this.b1.edit();
        LJIL(editorEdit);
        LJJ();
        editorEdit.remove("session");
        editorEdit.putBoolean("is_login", LIZ().booleanValue());
        editorEdit.putLong("user_id", LIZ().longValue());
        editorEdit.putInt("odin_user_type", LIZ().intValue());
        editorEdit.putString("sec_user_id", LIZ());
        editorEdit.putString("session_key", LIZ());
        editorEdit.putString("session_sign", LIZ());
        editorEdit.putString("user_name", LIZ());
        editorEdit.putString("verified_content", LIZ());
        editorEdit.putInt("user_gender", LIZ().intValue());
        editorEdit.putString("screen_name", LIZ());
        editorEdit.putBoolean("user_verified", LIZ().booleanValue());
        editorEdit.putString("avatar_url", LIZ());
        editorEdit.putBoolean("is_new_user", LIZ().booleanValue());
        editorEdit.putString("user_email", LIZ());
        editorEdit.putString("user_mobile", LIZ());
        editorEdit.putInt("is_blocked", LIZ().intValue());
        editorEdit.putInt("is_blocking", LIZ().intValue());
        editorEdit.putBoolean("is_toutiao", LIZ().booleanValue());
        editorEdit.putBoolean("user_has_pwd", LIZ().booleanValue());
        editorEdit.putInt("country_code", LIZ().intValue());
        editorEdit.putString("area", LIZ());
        editorEdit.putString("user_industry", LIZ());
        editorEdit.putString("user_decoration", LIZ());
        editorEdit.putString("user_birthday", LIZ());
        editorEdit.putLong("pgc_mediaid", LIZ().longValue());
        editorEdit.putString("pgc_avatar_url", LIZ());
        editorEdit.putString("pgc_name", LIZ());
        editorEdit.putString("user_description", LIZ());
        editorEdit.putBoolean("is_recommend_allowed", LIZ().booleanValue());
        editorEdit.putString("recommend_hint_message", LIZ());
        editorEdit.putInt("can_be_found_by_phone", LIZ().intValue());
        editorEdit.putInt("can_sync_share", LIZ().intValue());
        editorEdit.putInt("following_count", LIZ().intValue());
        editorEdit.putInt("followers_count", LIZ().intValue());
        editorEdit.putInt("visitors_count", LIZ().intValue());
        editorEdit.putLong("media_id", LIZ().longValue());
        editorEdit.putString("bg_img_url", LIZ());
        editorEdit.putInt("display_ocr_entrance", LIZ().intValue());
        editorEdit.putString("user_auth_info", LIZ());
        editorEdit.putInt("user_privacy_extend", LIZ().intValue());
        editorEdit.putInt("user_privacy_extend_value", LIZ().intValue());
        editorEdit.putBoolean("is_visitor_account", LIZ().booleanValue());
        editorEdit.putBoolean("is_kids_mode", LIZ().booleanValue());
        LJIJJLI(editorEdit);
        if (LIZ() == null) {
            editorEdit.putString("expend_attrs", "");
        } else {
            editorEdit.putString("expend_attrs", toString());
        }
        editorEdit.putBoolean("use_hm_region", LIZ().booleanValue());
        editorEdit.putInt("hm_region", LIZ().intValue());
        if (LIZ() == null) {
            editorEdit.putString("raw_json", "");
        } else {
            editorEdit.putString("raw_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ()));
        }
        SharedPrefsEditorCompat.apply(editorEdit);
        LJIILLIIL("saveData");
    }

    public final void LJIJJLI(SharedPreferences.Editor editor) {
        if (LIZ() == null) {
            editor.putString("raw_json", "");
        } else {
            editor.putString("raw_json", toString());
        }
        editor.apply();
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final void onReceiveLongConnectionMessage(String str) {
        if (C802030VRm.LIZLLL == null) {
            synchronized (C802030VRm.class) {
                if (C802030VRm.LIZLLL == null) {
                    C802030VRm.LIZLLL = new C802030VRm(this);
                }
            }
        }
        C802030VRm.LIZLLL.LIZIZ(str);
    }

    public static C810020VjJ LJIILJJIL(Context context) {
        if (v1 == null) {
            synchronized (C810020VjJ.class) {
                if (v1 == null) {
                    v1 = new C810020VjJ(context);
                }
            }
        }
        if (v1.V0 == null && context.getApplicationContext() != null) {
            v1.V0 = context.getApplicationContext();
        }
        return v1;
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final void LIZJ(C810030VjK c810030VjK) throws JSONException {
        long userId = getUserId();
        LIZJ(c810030VjK);
        long j = c810030VjK.LIZ;
        LJIJI(c810030VjK, false, false, null, null);
        LJIJ(c810030VjK.LJII);
        if (userId != j) {
            TTTokenMonitor.LJIIJ(Long.valueOf(userId), Long.valueOf(j), null, "account_manager");
        }
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final void LJII(boolean z) {
        LIZJ(Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = this.b1.edit();
        editorEdit.putBoolean("is_login", LIZ().booleanValue());
        editorEdit.apply();
    }

    public final void LJIIZILJ(C0VMA c0vma) {
        synchronized (this.p1) {
            Iterator it = ((HashSet) this.p1).iterator();
            while (it.hasNext()) {
                C0VTY c0vty = (C0VTY) it.next();
                if (c0vty != null) {
                    c0vty.onReceiveAccountEvent(c0vma);
                }
            }
        }
    }

    public final void LJIJ(String str) {
        if (!TextUtils.equals(str, LIZ())) {
            LIZJ(str);
            SharedPreferences.Editor editorEdit = this.b1.edit();
            editorEdit.putString("header_session_id", LIZ());
            SharedPrefsEditorCompat.apply(editorEdit);
            LJJIFFI(LIZ().longValue(), getSessionKey());
        }
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final void LJIIJ(C0VTY c0vty) {
        if (c0vty == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addListener(), listener is null, ");
            sb.append(Log.getStackTraceString(new Throwable()));
            C0VYC.LIZIZ("BDAccountManager", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addListener(), ");
        sb2.append(c0vty.getClass().getName());
        C0VYC.LIZLLL("BDAccountManager", StringBuilderCache.release(sb2));
        synchronized (this.p1) {
            ((HashSet) this.p1).add(c0vty);
        }
    }

    public final void LJIL(SharedPreferences.Editor editor) throws JSONException {
        for (C810070VjO c810070VjO : LIZ()) {
            if (!LIZ().booleanValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("_platform_");
                sb.append(c810070VjO.a);
                editor.putString(StringBuilderCache.release(sb), "");
            } else {
                JSONObject jSONObjectLJIIL = LJIIL(c810070VjO);
                if (jSONObjectLJIIL != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("_platform_");
                    sb2.append(c810070VjO.a);
                    editor.putString(StringBuilderCache.release(sb2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIL));
                }
            }
        }
        editor.apply();
    }

    public final boolean LJJII(String str) {
        if (TextUtils.isEmpty(str)) {
            this.b = "";
            C0VYC.LIZLLL("BDAccountManager", "setVerifyPortraitFlag empty");
            return true;
        }
        if (str.contains(".")) {
            C0VYC.LIZLLL("BDAccountManager", "verify portrait flag contains '.'");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UUID.randomUUID());
        sb.append(".");
        sb.append(str);
        this.b = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setVerifyPortraitFlag ");
        sb2.append(this.b);
        C0VYC.LIZLLL("BDAccountManager", StringBuilderCache.release(sb2));
        return true;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        C802020VRl c802020VRl;
        T t2;
        if (message.what == 100) {
            Object obj = message.obj;
            if ((obj instanceof C802020VRl) && (t2 = (c802020VRl = (C802020VRl) obj).LIZIZ) != null) {
                Iterator it = ((ArrayList) x1).iterator();
                while (it.hasNext()) {
                    ((InterfaceC810560VkB) it.next()).LIZ(t2, c802020VRl);
                }
                AbsApiCall<T> absApiCall = c802020VRl.LIZ;
                if (absApiCall != null) {
                    absApiCall.dispatchOnResponse(c802020VRl.LIZIZ);
                    InterfaceC801990VRi interfaceC801990VRi = absApiCall.a;
                    if (interfaceC801990VRi != null) {
                        ((C0VRO) interfaceC801990VRi).LJ = null;
                    }
                }
            }
        }
        if (message.what == 1000) {
            QmiHandler.removeMessages2(this.g1, 1000);
            LJIIIIZZ();
        }
    }

    public static JSONObject LJIIL(C810070VjO c810070VjO) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mName", c810070VjO.a);
            jSONObject.put("mPlatformId", c810070VjO.l);
            jSONObject.put("mNickname", c810070VjO.c);
            jSONObject.put("mAvatar", c810070VjO.d);
            jSONObject.put("mPlatformUid", c810070VjO.e);
            jSONObject.put("mExpire", c810070VjO.i);
            jSONObject.put("mExpireIn", c810070VjO.j);
            jSONObject.put("isLogin", c810070VjO.b);
            jSONObject.put("mUserId", c810070VjO.k);
            jSONObject.put("mModifyTime", c810070VjO.h);
            jSONObject.put("mSecPlatformUid", c810070VjO.f);
            jSONObject.put("mAccessToken", c810070VjO.f2348m);
            jSONObject.put("mOpenId", c810070VjO.n);
            jSONObject.put("mScope", c810070VjO.o);
            jSONObject.put("refreshAt", c810070VjO.q);
            jSONObject.put("refreshTime", c810070VjO.r);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.BDAccountManager", "getPlatformJsonObject", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJIILLIIL(String str) {
        if (LIZ() == null) {
            C0VYC.LIZ("BDAccountManager", "mUserInfo == null");
            return;
        }
        C0VYC.LIZ("BDAccountManager", String.format("%s: bind map entities", str));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isLogin==");
        sb.append(this.K);
        C0VYC.LIZ("BDAccountManager", StringBuilderCache.release(sb));
        Iterator it = ((HashMap) LIZ().LIZJ).values().iterator();
        while (it.hasNext()) {
            C0VYC.LIZ("BDAccountManager", String.format("%1s: bind map entity = %2s", str, ((C810070VjO) it.next()).LIZIZ()));
        }
        C0VYC.LIZ("BDAccountManager", String.format("%s: third platform entities", str));
        Iterator it2 = ((HashMap) LIZ().LIZLLL).values().iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((Map) it2.next()).values().iterator();
            while (it3.hasNext()) {
                C0VYC.LIZ("BDAccountManager", String.format("%1s: third platform entity = %2s", str, ((C810070VjO) it3.next()).LIZIZ()));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0VSI] */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Vjv] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0VjW] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0VjX] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0Vjp] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0Vjq] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0VjZ] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0Vk1] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0Vk2] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0VZe] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0Vk3] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Vjy] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0Vje] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0Vjf] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0Vjg] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0VSK] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0VSJ] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0Vk5] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0Vk6] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0Vjh] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.0Vk8] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0VWp] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Vk4] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0Vk9] */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.0VWu] */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.0VSL] */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.0VjI] */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0Vjm] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0Vjn] */
    /* JADX WARN: Type inference failed for: r0v36, types: [X.0Vjo] */
    /* JADX WARN: Type inference failed for: r0v37, types: [X.0VjY] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.0Vjz] */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.0Vk0] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0VkA] */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.0Vja] */
    /* JADX WARN: Type inference failed for: r0v41, types: [X.0Vjb] */
    /* JADX WARN: Type inference failed for: r0v42, types: [X.0Vjc] */
    /* JADX WARN: Type inference failed for: r0v43, types: [X.0Vjd] */
    /* JADX WARN: Type inference failed for: r0v44, types: [X.0Vjr] */
    /* JADX WARN: Type inference failed for: r0v45, types: [X.0VjL] */
    /* JADX WARN: Type inference failed for: r0v46, types: [X.0VZd] */
    /* JADX WARN: Type inference failed for: r0v47, types: [X.0Vjs] */
    /* JADX WARN: Type inference failed for: r0v48, types: [X.0VjR] */
    /* JADX WARN: Type inference failed for: r0v49, types: [X.0VjS] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Vju] */
    /* JADX WARN: Type inference failed for: r0v50, types: [X.0VjN] */
    /* JADX WARN: Type inference failed for: r0v51, types: [X.0Vk7] */
    /* JADX WARN: Type inference failed for: r0v52, types: [X.0Vjt] */
    /* JADX WARN: Type inference failed for: r0v53, types: [X.0Vji] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0VjV] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Vjw] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Vjx] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0VjU] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0VSM, X.0VjQ] */
    public C810020VjJ(Context context) {
        ?? r3 = new C0VSM<Long>() { // from class: X.0VjQ
            @Override // X.C0VSM
            public final Long LIZIZ() {
                long j = 0;
                long j2 = this.LIZLLL.b1.getLong("user_id", 0L);
                if (LIZ().booleanValue() && j2 <= 0) {
                    LIZJ(Boolean.FALSE);
                    LIZJ("");
                    LIZJ(0);
                } else if (!LIZ().booleanValue() && j2 > 0) {
                    LIZJ("");
                    LIZJ(0);
                } else {
                    j = j2;
                }
                return Long.valueOf(j);
            }
        };
        this.B = r3;
        this.C = new C0VSM<Integer>() { // from class: X.0Vjh
            @Override // X.C0VSM
            public final Integer LIZIZ() {
                return Integer.valueOf(this.LIZLLL.b1.getInt("odin_user_type", 0));
            }
        };
        this.D = new C0VSM<String>() { // from class: X.0Vk8
            @Override // X.C0VSM
            public final String LIZIZ() {
                return this.LIZLLL.b1.getString("sec_user_id", "");
            }
        };
        this.E = new C0VSM<Boolean>() { // from class: X.0VWp
            @Override // X.C0VSM
            public final Boolean LIZIZ() {
                return Boolean.valueOf(this.LIZLLL.b1.getBoolean("user_verified", false));
            }
        };
        this.F = new C0VSM<String>() { // from class: X.0Vk9
            @Override // X.C0VSM
            public final String LIZIZ() {
                return this.LIZLLL.b1.getString("verified_content", "");
            }
        };
        this.G = new C0VSM<String>() { // from class: X.0VWu
            @Override // X.C0VSM
            public final String LIZIZ() {
                return this.LIZLLL.b1.getString("session_key", "");
            }
        };
        this.H = new C0VSM<String>() { // from class: X.0VSL
            @Override // X.C0VSM
            public final String LIZIZ() {
                return this.LIZLLL.b1.getString("session_sign", "");
            }
        };
        this.I = new C0VSM<Integer>() { // from class: X.0VjI
            @Override // X.C0VSM
            public final Integer LIZIZ() {
                return Integer.valueOf(this.LIZLLL.b1.getInt("country_code", 0));
            }
        };
        this.f2342J = new C0VSM<Boolean>() { // from class: X.0Vjm
            @Override // X.C0VSM
            public final Boolean LIZIZ() {
                return Boolean.valueOf(this.LIZLLL.b1.getBoolean("is_new_user", false));
            }
        };
        this.K = new C0VSM<Boolean>() { // from class: X.0Vjn
            @Override // X.C0VSM
            public final Boolean LIZIZ() {
                return Boolean.valueOf(this.LIZLLL.b1.getBoolean("is_login", false));
            }
        };
        this.L = new C0VSM<Boolean>() { // from class: X.0Vjo
            @Override // X.C0VSM
            public final Boolean LIZIZ() {
                return Boolean.valueOf(this.LIZLLL.b1.getBoolean("user_has_pwd", false));
            }
        };
        this.M = new C0VSM<Long>() { // from class: X.0VjY
            @Override // X.C0VSM
            public final Long LIZIZ() {
                return Long.valueOf(this.LIZLLL.b1.getLong("pgc_mediaid", 0L));
            }
        };
        this.N = new C0VSM<String>() { // from class: X.0Vjz
            @Override // X.C0VSM
            public final String LIZIZ() {
                return this.LIZLLL.b1.getString("pgc_avatar_url", "");
            }
        };
        this.f2343O = new C0VSM<String>() { // from class: X.0Vk0
            @Override // X.C0VSM
            public final String LIZIZ() {
                return this.LIZLLL.b1.getString("pgc_name", "");
            }
        };
        this.P = new C0VSM<Integer>() { // from class: X.0Vja
            @Override // X.C0VSM
            public final Integer LIZIZ() {
                return Integer.valueOf(this.LIZLLL.b1.getInt("display_ocr_entrance", 0));
            }
        };
        this.Q = new C0VSM<Integer>() { // from class: X.0Vjb
            @Override // X.C0VSM
            public final Integer LIZIZ() {
                return Integer.valueOf(this.LIZLLL.b1.getInt("following_count", 0));
            }
        };
        this.R = new C0VSM<Integer>() { // from class: X.0Vjc
            @Override // X.C0VSM
            public final Integer LIZIZ() {
                return Integer.valueOf(this.LIZLLL.b1.getInt("followers_count", 0));
            }
        };
        this.S = new C0VSM<Integer>() { // from class: X.0Vjd
            @Override // X.C0VSM
            public final Integer LIZIZ() {
                return Integer.valueOf(this.LIZLLL.b1.getInt("visitors_count", 0));
            }
        };
        this.T = new C0VSM<Boolean>() { // from class: X.0Vjr
            @Override // X.C0VSM
            public final Boolean LIZIZ() {
                return Boolean.valueOf(this.LIZLLL.b1.getBoolean("is_visitor_account", false));
            }
        };
        this.U = new C0VSM<C810080VjP>() { // from class: X.0VjL
            @Override // X.C0VSM
            public final C810080VjP LIZIZ() {
                C810020VjJ c810020VjJ = this.LIZLLL;
                c810020VjJ.getClass();
                C810030VjK c810030VjK = new C810030VjK(c810020VjJ.f2345Y.LIZ());
                c810030VjK.LIZ = c810020VjJ.B.LIZ().longValue();
                c810030VjK.LIZIZ = c810020VjJ.C.LIZ().intValue();
                c810030VjK.LJI = c810020VjJ.f2342J.LIZ().booleanValue();
                c810030VjK.LJII = c810020VjJ.G.LIZ();
                c810030VjK.LJIIZILJ = c810020VjJ.r.LIZ();
                c810030VjK.LJJIJL = c810020VjJ.j.LIZ().intValue();
                c810030VjK.LJIJJ = c810020VjJ.s.LIZ();
                c810030VjK.LJIJJLI = c810020VjJ.F.LIZ();
                c810030VjK.LJIJI = c810020VjJ.d.LIZ();
                c810030VjK.LJJIL = c810020VjJ.f.LIZ();
                c810030VjK.LJJIJLIJ = c810020VjJ.E.LIZ().booleanValue();
                c810030VjK.LJJIZ = c810020VjJ.c.LIZ();
                c810030VjK.LJJJ = c810020VjJ.k.LIZ();
                c810030VjK.LJJIII = c810020VjJ.A.LIZ();
                c810030VjK.LJIJ = c810020VjJ.h.LIZ();
                c810030VjK.LJJIFFI = c810020VjJ.n.LIZ().booleanValue();
                c810030VjK.LJJII = c810020VjJ.f2347t.LIZ();
                c810030VjK.LJJIIJZLJL = c810020VjJ.g.LIZ().intValue();
                c810030VjK.LJJIIZ = c810020VjJ.u.LIZ().intValue();
                c810030VjK.LJJIJIIJIL = c810020VjJ.e.LIZ();
                c810020VjJ.Q.LIZ().intValue();
                c810020VjJ.R.LIZ().intValue();
                c810020VjJ.S.LIZ().intValue();
                c810030VjK.LJJIJIIJI = c810020VjJ.p.LIZ().longValue();
                c810030VjK.LJIIIZ = c810020VjJ.i.LIZ();
                c810030VjK.LJJIIJ = c810020VjJ.z.LIZ();
                c810030VjK.LJJIJIL = c810020VjJ.P.LIZ().intValue();
                c810030VjK.LJJIJ = c810020VjJ.w.LIZ().intValue();
                c810030VjK.LJJIIZI = c810020VjJ.v.LIZ().intValue();
                c810030VjK.LJJJIL = c810020VjJ.l.LIZ().intValue();
                c810030VjK.LJJJI = c810020VjJ.f2346m.LIZ().intValue();
                c810030VjK.LJJJJ = c810020VjJ.o.LIZ().booleanValue();
                c810030VjK.LJJJJI = c810020VjJ.L.LIZ().booleanValue();
                c810030VjK.LJJ = c810020VjJ.N.LIZ();
                c810030VjK.LJIL = c810020VjJ.p.LIZ().longValue();
                c810030VjK.LJJI = c810020VjJ.f2343O.LIZ();
                c810030VjK.LJFF = c810020VjJ.I.LIZ().intValue();
                c810030VjK.LJIIJ = c810020VjJ.D.LIZ();
                c810030VjK.LJIIL = c810020VjJ.T.LIZ().booleanValue();
                c810030VjK.LJIILIIL = c810020VjJ.W.LIZ().booleanValue();
                c810030VjK.LJJJJJ = c810020VjJ.f2344X.LIZ();
                for (C810070VjO c810070VjO : c810020VjJ.Z.LIZ()) {
                    if (!TextUtils.isEmpty(c810070VjO.a) && c810070VjO.b) {
                        ((HashMap) c810030VjK.LIZJ).put(c810070VjO.a, c810070VjO);
                    }
                }
                c810030VjK.LJJJJJL = c810020VjJ.P0.LIZ().intValue();
                c810030VjK.LJJJJL = c810020VjJ.L0.LIZ().booleanValue();
                return c810030VjK;
            }
        };
        this.V = new C0VSM<Set<String>>() { // from class: X.0VZd
            @Override // X.C0VSM
            public final Set<String> LIZIZ() {
                return this.LIZLLL.b1.getStringSet("has_update_sec_uids", new HashSet());
            }
        };
        this.W = new C0VSM<Boolean>() { // from class: X.0Vjs
            @Override // X.C0VSM
            public final Boolean LIZIZ() {
                return Boolean.valueOf(this.LIZLLL.b1.getBoolean("is_kids_mode", false));
            }
        };
        this.f2344X = new C0VSM<JSONObject>() { // from class: X.0VjR
            @Override // X.C0VSM
            public final JSONObject LIZIZ() {
                try {
                    return new JSONObject(this.LIZLLL.b1.getString("expend_attrs", "{}"));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.BDAccountManager$50", "initialValue", "org/json/JSONException", ProfileManager.VERSION);
                    return new JSONObject();
                }
            }
        };
        this.f2345Y = new C0VSM<JSONObject>() { // from class: X.0VjS
            @Override // X.C0VSM
            public final JSONObject LIZIZ() {
                try {
                    return new JSONObject(this.LIZLLL.b1.getString("raw_json", "{}"));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.BDAccountManager$51", "initialValue", "org/json/JSONException", ProfileManager.VERSION);
                    return new JSONObject();
                }
            }
        };
        this.Z = new C0VSM<C810070VjO[]>() { // from class: X.0VjN
            @Override // X.C0VSM
            public final C810070VjO[] LIZIZ() {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.sdk.account.impl.BDAccountManagerAdapter").getMethod("init", new Class[0]), null, new Object[0]);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.BDAccountManager$52", "initialValue", "java/lang/Exception", ProfileManager.VERSION);
                    C0VYC.LIZJ("BDAccountManager", "try init BDAccountManagerAdapter fail", e);
                }
                C810070VjO[] c810070VjOArr = C810020VjJ.u1;
                C810020VjJ c810020VjJ = this.LIZLLL;
                for (C810070VjO c810070VjO : c810070VjOArr) {
                    c810070VjO.b = false;
                    try {
                        if (!TextUtils.isEmpty(c810070VjO.a)) {
                            SharedPreferences sharedPreferences = c810020VjJ.b1;
                            new StringBuilder();
                            String string = sharedPreferences.getString(O.C("_platform_", c810070VjO.a), null);
                            if (!TextUtils.isEmpty(string)) {
                                C810020VjJ.LJIILL(new JSONObject(string), c810070VjO);
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.sd.ac.im.BDAccountManager", "loadPlatform", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
                return c810070VjOArr;
            }
        };
        this.H0 = new C0VSM<String>() { // from class: X.0Vk7
            @Override // X.C0VSM
            public final String LIZIZ() {
                return this.LIZLLL.b1.getString("header_session_id", "");
            }
        };
        this.L0 = new C0VSM<Boolean>() { // from class: X.0Vjt
            @Override // X.C0VSM
            public final Boolean LIZIZ() {
                return Boolean.valueOf(this.LIZLLL.b1.getBoolean("use_hm_region", false));
            }
        };
        this.P0 = new C0VSM<Integer>() { // from class: X.0Vji
            @Override // X.C0VSM
            public final Integer LIZIZ() {
                return Integer.valueOf(this.LIZLLL.b1.getInt("hm_region", 0));
            }
        };
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "BDAccountManager_<init>_mHandler");
        this.g1 = weakHandler;
        this.p1 = new HashSet();
        Context applicationContext = context.getApplicationContext();
        this.V0 = applicationContext;
        this.b1 = KevaSpAopHook.getSharedPreferences(applicationContext, "com.bytedance.sdk.account_setting", 0);
        r3.LIZ();
        C0VZT c0vzt = new C0VZT() { // from class: X.0Vjk
            @Override // X.C0VZT
            public final void onInitFinish() {
                if (LIZ().longValue() > 0) {
                    C810020VjJ.LJJIFFI(LIZ().longValue(), this.LIZ.getSessionKey());
                }
            }
        };
        boolean z = TTTokenManager.LIZ;
        C0VZ8.LIZ(c0vzt);
    }

    @Override // com.bytedance.sdk.account.api.IBDAccount
    public final void LJ(boolean z) throws JSONException {
        if (LIZ().booleanValue()) {
            C810310Vjm c810310Vjm = this.f2342J;
            Boolean bool = Boolean.FALSE;
            c810310Vjm.LIZJ(bool);
            LIZJ(bool);
            LIZJ(0L);
            LIZJ("");
            LIZJ(0);
            LIZJ("");
            LIZJ("");
            LJJIFFI(LIZ().longValue(), "");
            LIZJ("");
            LIZJ(0);
            LIZJ("");
            LIZJ("");
            LIZJ("");
            LIZJ("");
            LIZJ("");
            LIZJ(0);
            LIZJ(0);
            LIZJ("");
            LIZJ("");
            LIZJ(bool);
            LIZJ(bool);
            LIZJ(bool);
            LIZJ(0);
            LIZJ(0);
            LIZJ(0);
            LIZJ(0);
            LIZJ(bool);
            LIZJ(0L);
            LIZJ("");
            LIZJ("");
            LIZJ("");
            LIZJ(0);
            LIZJ("");
            LIZJ(0L);
            LIZJ("");
            LIZJ("");
            LIZJ(bool);
            for (C810070VjO c810070VjO : LIZ()) {
                c810070VjO.LJFF();
            }
            Iterator it = ((HashMap) LIZ().LIZLLL).values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((Map) it.next()).values().iterator();
                while (it2.hasNext()) {
                    ((C810070VjO) it2.next()).LJFF();
                }
            }
            LIZJ(0);
            LIZJ(Boolean.FALSE);
            LJIJJ();
            LIZJ("");
            SharedPreferences.Editor editorEdit = this.b1.edit();
            editorEdit.putString("header_session_id", LIZ());
            SharedPrefsEditorCompat.apply(editorEdit);
        }
        if (z) {
            C0VMA c0vma = new C0VMA(2);
            if (C802030VRm.LIZLLL != null) {
                C802030VRm c802030VRm = C802030VRm.LIZLLL;
                C801630VPy c801630VPy = c802030VRm.LIZJ;
                c802030VRm.LIZJ = null;
                if (c801630VPy != null) {
                    c0vma.LIZIZ = c801630VPy.LIZJ;
                    c0vma.LIZJ = c801630VPy;
                }
            }
            synchronized (this.p1) {
                Iterator it3 = ((HashSet) this.p1).iterator();
                while (it3.hasNext()) {
                    ((C0VTY) it3.next()).onReceiveAccountEvent(c0vma);
                }
            }
        }
    }

    public final void LJJIII(Bundle bundle) throws JSONException {
        long j;
        long j2;
        long jCurrentTimeMillis;
        if (!TextUtils.isEmpty(null) && !bundle.isEmpty() && LIZ().booleanValue() && LIZ() != null) {
            String strValueOf = String.valueOf(0);
            Map map = (Map) ((HashMap) LIZ().LIZLLL).get(null);
            if (map == null) {
                map = new HashMap();
                ((HashMap) LIZ().LIZLLL).put(null, map);
            }
            C810070VjO c810070VjO = (C810070VjO) map.get(strValueOf);
            if (c810070VjO == null) {
                c810070VjO = new C810070VjO(null);
                c810070VjO.l = 0;
                c810070VjO.b = true;
                c810070VjO.k = LIZ().longValue();
                map.put(strValueOf, c810070VjO);
            }
            C810070VjO c810070VjO2 = (C810070VjO) ((HashMap) LIZ().LIZJ).get(null);
            if (c810070VjO2 == null) {
                ((HashMap) LIZ().LIZJ).put(null, c810070VjO);
                c810070VjO2 = c810070VjO;
            }
            if (bundle.containsKey("access_token")) {
                String string = bundle.getString("access_token", null);
                c810070VjO2.f2348m = string;
                c810070VjO.f2348m = string;
            }
            if (bundle.containsKey("expires_in")) {
                j = bundle.getLong("expires_in", 0L);
                if (j != 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() + (j * 1000);
                } else {
                    jCurrentTimeMillis = 0;
                }
                c810070VjO2.j = j;
                c810070VjO2.i = jCurrentTimeMillis;
                c810070VjO.j = j;
                c810070VjO.i = jCurrentTimeMillis;
            } else {
                j = 0;
            }
            if (bundle.containsKey("open_id")) {
                String string2 = bundle.getString("open_id", null);
                c810070VjO2.n = string2;
                c810070VjO.n = string2;
            }
            if (bundle.containsKey("scopes")) {
                String string3 = bundle.getString("scopes", null);
                c810070VjO2.o = string3;
                c810070VjO.o = string3;
            }
            if (bundle.containsKey(MiPushMessage.KEY_EXTRA)) {
                String string4 = bundle.getString(MiPushMessage.KEY_EXTRA, null);
                c810070VjO2.p = string4;
                c810070VjO.p = string4;
            }
            if (bundle.containsKey("refresh_time")) {
                long j3 = bundle.getLong("refresh_time", 0L);
                if (j > j3) {
                    j2 = c810070VjO.i - (1000 * j3);
                } else {
                    j2 = c810070VjO.i;
                }
                c810070VjO2.r = j3;
                c810070VjO2.q = j2;
                c810070VjO.r = j3;
                c810070VjO.q = j2;
            }
            HashMap map2 = (HashMap) LIZ().LIZJ;
            if (map2 != null && !map2.isEmpty()) {
                for (C810070VjO c810070VjO3 : LIZ()) {
                    c810070VjO3.b = false;
                    C810070VjO c810070VjO4 = (C810070VjO) map2.get(c810070VjO3.a);
                    if (c810070VjO4 == null) {
                        c810070VjO3.LJFF();
                    } else {
                        if (!c810070VjO3.b) {
                            c810070VjO3.b = true;
                        }
                        c810070VjO3.l = c810070VjO4.l;
                        c810070VjO3.i = c810070VjO4.i;
                        c810070VjO3.j = c810070VjO4.j;
                        c810070VjO3.c = c810070VjO4.c;
                        c810070VjO3.d = c810070VjO4.d;
                        c810070VjO3.e = c810070VjO4.e;
                        c810070VjO3.k = c810070VjO4.k;
                        c810070VjO3.h = c810070VjO4.h;
                        c810070VjO3.f2348m = c810070VjO4.f2348m;
                        c810070VjO3.n = c810070VjO4.n;
                        c810070VjO3.o = c810070VjO4.o;
                        c810070VjO3.r = c810070VjO4.r;
                        c810070VjO3.q = c810070VjO4.q;
                        c810070VjO3.p = c810070VjO4.p;
                    }
                }
            }
            LJIL(this.b1.edit());
            LJJ();
            LJIILLIIL("updatePlatformInfo");
        }
    }

    public static void LJJIFFI(long j, String str) {
        try {
            InterfaceC802540VTl monitor = TTAccountInit.getConfig().getMonitor();
            if (monitor != null) {
                monitor.LIZ(j, str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.BDAccountManager", "setAppLogInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIILL(JSONObject jSONObject, C810070VjO c810070VjO) {
        String strOptString = jSONObject.optString("mName", "");
        if (TextUtils.isEmpty(strOptString) || !TextUtils.equals(strOptString, c810070VjO.a)) {
            return;
        }
        if (jSONObject.has("mPlatformId")) {
            c810070VjO.l = jSONObject.optLong("mPlatformId", 0L);
        }
        if (jSONObject.has("mNickname")) {
            c810070VjO.c = jSONObject.optString("mNickname", "");
        }
        if (jSONObject.has("mAvatar")) {
            c810070VjO.d = jSONObject.optString("mAvatar", "");
        }
        if (jSONObject.has("mPlatformUid")) {
            c810070VjO.e = jSONObject.optString("mPlatformUid", "");
        }
        if (jSONObject.has("mExpire")) {
            c810070VjO.i = jSONObject.optLong("mExpire", c810070VjO.i);
        }
        if (jSONObject.has("mExpireIn")) {
            c810070VjO.j = jSONObject.optLong("mExpireIn", c810070VjO.j);
        }
        if (jSONObject.has("isLogin")) {
            c810070VjO.b = jSONObject.optBoolean("isLogin", false);
        }
        if (jSONObject.has("mUserId")) {
            c810070VjO.k = jSONObject.optLong("mUserId", 0L);
        }
        if (jSONObject.has("mModifyTime")) {
            c810070VjO.h = jSONObject.optLong("mModifyTime");
        }
        if (jSONObject.has("mSecPlatformUid")) {
            c810070VjO.f = jSONObject.optString("mSecPlatformUid");
        }
        if (jSONObject.has("mAccessToken")) {
            c810070VjO.f2348m = jSONObject.optString("mAccessToken");
        }
        if (jSONObject.has("mOpenId")) {
            c810070VjO.n = jSONObject.optString("mOpenId");
        }
        if (jSONObject.has("mScope")) {
            c810070VjO.o = jSONObject.optString("mScope");
        }
        if (jSONObject.has("refreshAt")) {
            c810070VjO.q = jSONObject.optLong("refreshAt", c810070VjO.q);
        }
        if (jSONObject.has("refreshTime")) {
            c810070VjO.r = jSONObject.optLong("refreshTime", c810070VjO.r);
        }
    }
}
