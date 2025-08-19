package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.android.ttcjpaysdk.base.service.IHostApi;
import com.android.ttcjpaysdk.base.service.IPayLifecycle;
import com.android.ttcjpaysdk.base.service.ITTCJPayComponent;
import com.android.ttcjpaysdk.ttcjpayapi.IH5NotificationCallback;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayAlipayAuthCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayRealNameAuthCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayRealNamePasswordCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.live.wallet.platform.business.verify.VerifyAuthDialog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12fT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19854412fT implements InterfaceC1417570msq, C07VH {
    public final TTCJPayUtils a = TTCJPayUtils.Companion.getInstance();
    public final String b = String.valueOf(((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).tU());
    public final C1410980miD c = new C1410980miD();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1417570msq
    public final C1410980miD LJJIJIIJI() {
        return this.c;
    }

    @Override // X.InterfaceC1417570msq
    public final void LJJIJIIJIL() {
        this.a.closeSDK();
    }

    @Override // X.InterfaceC1417570msq
    public final String LJJJJZI() {
        return this.a.getSDKVersion();
    }

    @Override // X.InterfaceC1417570msq
    public final String getBioType() {
        return this.a.getBioType();
    }

    @Override // X.InterfaceC1417570msq
    public final void LJIIIIZZ() {
        this.a.setFaceLive(new TTCJPayDoFaceLive() { // from class: X.12JL
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive
            public final void doFaceLive(Activity activity, Map map, TTCJPayDoFaceLive.TTCJPayFaceLiveCallback tTCJPayFaceLiveCallback) {
                if (tTCJPayFaceLiveCallback != null) {
                    ((C12JM) C1486680ogJ.LIZ(C12JM.class)).qz(activity, tTCJPayFaceLiveCallback.faceGuideBg(), tTCJPayFaceLiveCallback.titleIcon(), new HashMap(map), new C12JN(tTCJPayFaceLiveCallback), new C19585811dF(tTCJPayFaceLiveCallback));
                }
            }
        });
    }

    @Override // X.InterfaceC1417570msq
    public final void LJJJZ() {
        this.a.setH5NotificationCallback(new IH5NotificationCallback() { // from class: X.0mun
            @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5NotificationCallback
            public final void onNotification(String str, String str2) {
                C1410980miD c1410980miD = this.LIZ.c;
                c1410980miD.LIZ = str;
                c1410980miD.LIZIZ = str2;
            }
        });
    }

    @Override // X.InterfaceC1417570msq
    public final void releaseAll() {
        TTCJPayUtils tTCJPayUtils = this.a;
        tTCJPayUtils.setRiskInfoParams(C1420720mxv.LIZIZ());
        tTCJPayUtils.releaseAll();
    }

    @Override // X.InterfaceC1417570msq
    public final void LJJLIIIJILLIZJL(C21168417lv c21168417lv) {
        this.a.setObserver(new C1418770mum(c21168417lv));
    }

    public static Map LJJLIIIJLLLLLLLZ(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap2.put(key, entry2.getValue());
        }
        return MapsKt__MapsKt.toMutableMap(linkedHashMap2);
    }

    @Override // X.InterfaceC1417570msq
    public final void LJJLIIIIJ(int i, Map map) {
        TTCJPayUtils tTCJPayUtils = this.a;
        tTCJPayUtils.setRiskInfoParams(C1420720mxv.LIZIZ());
        tTCJPayUtils.setLoginToken(map);
        tTCJPayUtils.updateLoginStatus(i);
    }

    @Override // X.InterfaceC1417570msq
    public final void LJJJIL(Context context, String str) {
        if (str == null) {
            return;
        }
        TTCJPayUtils tTCJPayUtils = this.a;
        tTCJPayUtils.setContext(context);
        tTCJPayUtils.setAid(this.b);
        tTCJPayUtils.setDid(AppLog.getServerDeviceId());
        tTCJPayUtils.setRiskInfoParams(C1420720mxv.LIZIZ());
        tTCJPayUtils.setLoginToken(C1420720mxv.LIZ());
        tTCJPayUtils.setObserver(new C1418770mum(null));
        tTCJPayUtils.openH5ByScheme(str);
    }

    @Override // X.InterfaceC1417570msq
    public final ITTCJPayComponent LJJJI(IPayLifecycle iPayLifecycle, IHostApi iHostApi) {
        C21168417lv c21168417lv = new C21168417lv(iHostApi.getContext(), new C21171117mM(new InterfaceC21187917p4() { // from class: X.12fZ
            @Override // X.InterfaceC21187917p4
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC21187917p4
            public final void LIZIZ(C21182417oB c21182417oB) {
            }
        }), new C21167917lq().LIZ());
        TTCJPayUtils tTCJPayUtils = this.a;
        tTCJPayUtils.setContext(iHostApi.getContext());
        tTCJPayUtils.setRiskInfoParams(C1420720mxv.LIZIZ());
        tTCJPayUtils.setAid(this.b);
        tTCJPayUtils.setObserver(new C1418770mum(c21168417lv));
        tTCJPayUtils.setDid(AppLog.getServerDeviceId());
        tTCJPayUtils.setLoginToken(C1420720mxv.LIZ());
        ITTCJPayComponent payComponent = tTCJPayUtils.getPayComponent(iPayLifecycle);
        if (payComponent != null) {
            payComponent.setHostApi(iHostApi);
            return payComponent;
        }
        return null;
    }

    @Override // X.InterfaceC1417570msq
    public final void LJJIJL(Activity activity, C1414650mo8 c1414650mo8, C1414670moA authVerifyCallback) {
        DialogFragment dialogFragment;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(authVerifyCallback, "authVerifyCallback");
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("VerifyAuthDialog");
        String str4 = null;
        if (fragmentFindFragmentByTag == null) {
            C1435010nKy c1435010nKy = VerifyAuthDialog.Companion;
            if (c1414650mo8 != null) {
                str = c1414650mo8.LIZ;
                str2 = c1414650mo8.LIZIZ;
                str3 = c1414650mo8.LIZJ;
                str4 = c1414650mo8.LIZLLL;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            c1435010nKy.getClass();
            VerifyAuthDialog verifyAuthDialog = new VerifyAuthDialog();
            Bundle bundle = new Bundle();
            bundle.putString("keyName", str);
            bundle.putString("keyId", str2);
            bundle.putString("keyMerchantId", str3);
            bundle.putString("keyAppid", str4);
            verifyAuthDialog.setArguments(bundle);
            verifyAuthDialog.setOnAuthVerifyCallback(authVerifyCallback);
            verifyAuthDialog.show(fragmentActivity.getSupportFragmentManager(), "VerifyAuthDialog");
            return;
        }
        if (!(fragmentFindFragmentByTag instanceof VerifyAuthDialog) || (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) == null) {
            return;
        }
        Dialog dialog = dialogFragment.getDialog();
        if (dialog != null && dialog.isShowing() && !dialogFragment.isRemoving()) {
            return;
        }
        dialogFragment.show(fragmentActivity.getSupportFragmentManager(), "VerifyAuthDialog");
    }

    @Override // X.InterfaceC1417570msq
    public final void authAlipay(Activity activity, String authInfo, boolean z, TTCJPayAlipayAuthCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(authInfo, "authInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a.authAlipay(activity, authInfo, z, callback);
    }

    @Override // X.InterfaceC1417570msq
    public final void LJIIJ(Context context, String str, String str2, String str3, String str4) {
        TTCJPayUtils tTCJPayUtils = this.a;
        tTCJPayUtils.setContext(context);
        tTCJPayUtils.preLoadCheckoutCounterDataForH5(str, str2, str3, null, str4);
    }

    @Override // X.InterfaceC1417570msq
    public final void LJIIZILJ(Context context, String str, String str2, String str3, String str4) {
        TTCJPayUtils tTCJPayUtils = this.a;
        tTCJPayUtils.setContext(context);
        tTCJPayUtils.setAid(this.b);
        tTCJPayUtils.setDid(AppLog.getServerDeviceId());
        tTCJPayUtils.setRiskInfoParams(C1420720mxv.LIZIZ());
        tTCJPayUtils.setLoginToken(C1420720mxv.LIZ());
        tTCJPayUtils.openH5(str, str2, str3, str4);
    }

    @Override // X.InterfaceC1417570msq
    public final void LJJIJLIJ(Activity activity, C21168417lv c21168417lv, Map map, Map map2, int i) {
        TTCJPayUtils tTCJPayUtils = this.a;
        tTCJPayUtils.setContext(activity);
        tTCJPayUtils.setRiskInfoParams(C1420720mxv.LIZIZ());
        tTCJPayUtils.setAid(this.b);
        tTCJPayUtils.setDid(AppLog.getServerDeviceId());
        tTCJPayUtils.setRequestParams(map2);
        tTCJPayUtils.setObserver(new C1418770mum(c21168417lv));
        tTCJPayUtils.setLoginToken(map);
        tTCJPayUtils.setScreenOrientationType(3);
        tTCJPayUtils.fastPay(i);
    }

    @Override // X.InterfaceC1417570msq
    public final void LJJLIIIJL(Activity activity, String str, String str2, String str3, final C1417580msr c1417580msr) {
        TTCJPayUtils tTCJPayUtils = this.a;
        tTCJPayUtils.setContext(activity);
        tTCJPayUtils.setRiskInfoParams(C1420720mxv.LIZIZ());
        tTCJPayUtils.setDid(AppLog.getServerDeviceId());
        tTCJPayUtils.setLoginToken(C1420720mxv.LIZ());
        tTCJPayUtils.setAid(this.b);
        tTCJPayUtils.setMerchantId(str);
        tTCJPayUtils.setAppId(str2);
        tTCJPayUtils.openRealNameSetPassword(activity, str, str2, str3, new TTCJPayRealNamePasswordCallback() { // from class: X.12fW
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayRealNamePasswordCallback
            public final void onSetPasswordResult(TTCJPayRealNamePasswordCallback.PasswordResult passwordResult) {
                InterfaceC19854912fY interfaceC19854912fY = c1417580msr;
                if (passwordResult != null) {
                    int i = C19854812fX.LIZIZ[passwordResult.ordinal()];
                    if (i != 1) {
                        if (i == 2 && interfaceC19854912fY != null) {
                            interfaceC19854912fY.onCancel();
                            return;
                        }
                        return;
                    }
                    if (interfaceC19854912fY == null) {
                        return;
                    }
                    interfaceC19854912fY.onSuccess();
                }
            }
        });
    }

    @Override // X.InterfaceC1417570msq
    public final void LJIILL(Context context, String str, int i, boolean z, String str2, Uri uri) {
        String str3 = str2;
        if (str == null || uri == null) {
            return;
        }
        TTCJPayUtils tTCJPayUtils = this.a;
        tTCJPayUtils.setContext(context);
        tTCJPayUtils.setAid(this.b);
        tTCJPayUtils.setDid(AppLog.getServerDeviceId());
        tTCJPayUtils.setLoginToken(C1420720mxv.LIZ());
        tTCJPayUtils.setRiskInfoParams(C1420720mxv.LIZIZ());
        if (str3 == null) {
            str3 = "";
        }
        tTCJPayUtils.openH5ModalView(context, str, i, z, str3, 1, uri);
    }

    @Override // X.InterfaceC1417570msq
    public final void LJJIFFI(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, int i, String str2, C1417860mtJ c1417860mtJ) {
        TTCJPayUtils tTCJPayUtils = this.a;
        tTCJPayUtils.setContext(context);
        tTCJPayUtils.setRiskInfoParams(C1420720mxv.LIZIZ());
        tTCJPayUtils.setLoginToken(C1420720mxv.LIZ());
        tTCJPayUtils.setObserver(new C1418770mum(c1417860mtJ));
        tTCJPayUtils.openH5CashDesk(str, jSONObject, jSONObject2, i, str2);
    }

    @Override // X.InterfaceC1417570msq
    public final void LJJLIIIJ(Activity activity, C21168417lv c21168417lv, Map map, Map map2, boolean z, boolean z2, JSONObject jSONObject) {
        TTCJPayUtils tTCJPayUtils = this.a;
        tTCJPayUtils.setContext(activity);
        tTCJPayUtils.setRiskInfoParams(C1420720mxv.LIZIZ());
        tTCJPayUtils.setAid(this.b);
        tTCJPayUtils.setDid(AppLog.getServerDeviceId());
        tTCJPayUtils.setNeedLoading(z2);
        tTCJPayUtils.setIsTransCheckoutCounterActivityWhenLoading(z);
        tTCJPayUtils.setRequestParams(map2);
        tTCJPayUtils.setObserver(new C1418770mum(c21168417lv));
        tTCJPayUtils.setLoginToken(map);
        tTCJPayUtils.setScreenOrientationType(3);
        if (jSONObject != null) {
            tTCJPayUtils.setTrackInfo(jSONObject);
        }
        tTCJPayUtils.execute();
    }

    @Override // X.InterfaceC1417570msq
    public final void LJJIIZI(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, final InterfaceC1414690moC interfaceC1414690moC) {
        if (activity != null && str != null && str2 != null && str3 != null && str4 != null && str5 != null && str6 != null) {
            TTCJPayUtils tTCJPayUtils = this.a;
            tTCJPayUtils.setContext(activity);
            tTCJPayUtils.setRiskInfoParams(C1420720mxv.LIZIZ());
            tTCJPayUtils.setLoginToken(C1420720mxv.LIZ());
            tTCJPayUtils.setObserver(new C1418770mum(null));
            tTCJPayUtils.openRealNameAuth(activity, str, str2, str3, str4, str5, str6, new TTCJPayRealNameAuthCallback() { // from class: X.12fV
                /* JADX WARN: Removed duplicated region for block: B:13:0x0011 A[PHI: r0
                  0x0011: PHI (r0v2 int) = (r0v1 int), (r0v3 int) binds: [B:10:0x000c, B:12:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayRealNameAuthCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onAuthResult(com.android.ttcjpaysdk.ttcjpayapi.TTCJPayRealNameAuthCallback.AuthResult r5) {
                    /*
                        r4 = this;
                        X.0moC r3 = r1
                        if (r5 != 0) goto L1a
                        r2 = -1
                    L5:
                        r1 = 1
                        if (r2 == r1) goto L18
                        r0 = 2
                        if (r2 == r0) goto L12
                        r1 = 3
                        if (r2 == r1) goto L11
                        r0 = 4
                        if (r2 == r0) goto L12
                    L11:
                        r1 = r0
                    L12:
                        if (r3 == 0) goto L17
                        r3.onCallResult(r1)
                    L17:
                        return
                    L18:
                        r1 = 0
                        goto L12
                    L1a:
                        int[] r1 = X.C19854812fX.LIZ
                        int r0 = r5.ordinal()
                        r2 = r1[r0]
                        goto L5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19854612fV.onAuthResult(com.android.ttcjpaysdk.ttcjpayapi.TTCJPayRealNameAuthCallback$AuthResult):void");
                }
            });
        }
    }

    @Override // X.InterfaceC1417570msq
    public final void LJIILJJIL(Context context, String str, String str2, Map map, String str3, Map map2, Map map3, C1417870mtK c1417870mtK) {
        Map<String, String> mapLJJLIIIJLLLLLLLZ;
        Map<String, String> mapLJJLIIIJLLLLLLLZ2;
        Pair pair;
        TTCJPayUtils tTCJPayUtils = this.a;
        tTCJPayUtils.setContext(context);
        tTCJPayUtils.setAid(str);
        tTCJPayUtils.setDid(str2);
        Map<String, String> map4 = null;
        if (map != null) {
            mapLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ(map);
        } else {
            mapLJJLIIIJLLLLLLLZ = null;
        }
        tTCJPayUtils.setRiskInfoParams(mapLJJLIIIJLLLLLLLZ);
        if (str3 == null) {
            str3 = "";
        }
        tTCJPayUtils.setTitleStr(str3);
        tTCJPayUtils.setObserver(new C1418770mum(c1417870mtK));
        if (map2 != null) {
            mapLJJLIIIJLLLLLLLZ2 = LJJLIIIJLLLLLLLZ(map2);
        } else {
            mapLJJLIIIJLLLLLLLZ2 = null;
        }
        tTCJPayUtils.setRequestParams(mapLJJLIIIJLLLLLLLZ2);
        if (map3 != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map3.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && value != null && (pair = TuplesKt.to(key, value)) != null) {
                    arrayList.add(pair);
                }
            }
            map4 = MapsKt__MapsKt.toMap(arrayList);
        }
        tTCJPayUtils.setLoginToken(map4);
        tTCJPayUtils.execute();
    }

    @Override // X.InterfaceC1417570msq
    public final void LJIILLIIL(Context context, Map riskInfo, Map loginInfo, String sdkInfo, int i, String subway, String ext, String referer, String aid, final C1418450muG ttPayCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(riskInfo, "riskInfo");
        Intrinsics.checkNotNullParameter(loginInfo, "loginInfo");
        Intrinsics.checkNotNullParameter(sdkInfo, "sdkInfo");
        Intrinsics.checkNotNullParameter(subway, "subway");
        Intrinsics.checkNotNullParameter(ext, "ext");
        Intrinsics.checkNotNullParameter(referer, "referer");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(ttPayCallBack, "ttPayCallBack");
        TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
        companion.setContext(context);
        companion.setAid(aid);
        companion.setDid(DeviceRegisterManager.getDeviceId());
        companion.setRiskInfoParams(riskInfo);
        companion.setLoginToken(loginInfo);
        companion.setObserver(new TTCJPayObserver() { // from class: X.17m0
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onMonitor(String str, int i2, JSONObject jSONObject) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onPayCallback(TTCJPayResult tTCJPayResult) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onWebViewInit(WeakReference<WebView> weakReference) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onEvent(String str, Map<String, String> map) {
                String str2;
                HashMap map2 = new HashMap();
                map2.put("recharge_style", "use_ttpay");
                map2.put("status_msg", "cj_on_callevent");
                if (str != null) {
                    map2.put("action", str);
                }
                C936910aNa.LJII("ttlive_wallet_cj_on_callevent", 0, map2);
                C20878916gK.LJFF("wallet_pay_alog_tag", map2);
                HashMap map3 = new HashMap();
                map3.put("charge_reason", "ttpay");
                if (TextUtils.equals(str, "wallet_cashier_confirm_click")) {
                    if (map == null || (str2 = map.get("method")) == null) {
                        str2 = "";
                    }
                    String strLJ = C21169117m2.LJ(str2);
                    Intrinsics.checkNotNullExpressionValue(strLJ, "transferCJPayMethod2Webcast(...)");
                    map3.put("pay_method", strLJ);
                    C21063217Nz.LIZ("livesdk_recharge_pay", map3);
                } else if (TextUtils.equals(str, "wallet_cashier_imp")) {
                    C21063217Nz.LIZ("livesdk_check_out_show", map3);
                }
                if (str == null) {
                    str = "";
                }
                if (map == null) {
                    map = MapsKt__MapsKt.emptyMap();
                }
                C21063217Nz.LIZIZ(str, map);
            }
        });
        companion.pay(sdkInfo, i, subway, referer, ext, new IH5PayCallback() { // from class: X.12fU
            @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
            public final void onResult(int i2, String str) {
                ttPayCallBack.LIZ(i2, str);
                TTCJPayUtils.Companion.getInstance().releaseAll();
            }
        });
    }
}
