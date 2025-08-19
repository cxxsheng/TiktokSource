package X;

import android.content.Context;
import com.bytedance.sdk.account.api.ICommonRequestApi;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.account.TTAccountInit;
import java.util.Map;

/* renamed from: X.0VOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801230VOk implements ICommonRequestApi {
    public static volatile C801230VOk LIZIZ;
    public final Context LIZ = TTAccountInit.getConfig().getApplicationContext();

    public static ICommonRequestApi LJIIIIZZ() {
        if (LIZIZ == null) {
            synchronized (C801230VOk.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C801230VOk();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.sdk.account.api.ICommonRequestApi
    public final void LIZIZ(String str, Map<String, String> map, AbsApiCall<CommonRequestResponse> absApiCall) {
        LIZ(str, null, map, absApiCall);
    }

    @Override // com.bytedance.sdk.account.api.ICommonRequestApi
    public final void LJFF(String str, Map map, C0VPR c0vpr) {
        LIZJ(str, null, map, c0vpr);
    }

    @Override // com.bytedance.sdk.account.api.ICommonRequestApi
    public final void LJI(String str, Map<String, String> map, AbsApiCall<CommonRequestResponse> absApiCall) {
        LJ(str, null, map, absApiCall);
    }

    @Override // com.bytedance.sdk.account.api.ICommonRequestApi
    public final void LJII(String str, Map<String, String> map, AbsApiCall<CommonRequestResponse> absApiCall) {
        LIZLLL(str, null, map, absApiCall);
    }

    @Override // com.bytedance.sdk.account.api.ICommonRequestApi
    public final void LIZJ(String str, Map<String, String> map, Map<String, String> map2, AbsApiCall<CommonRequestResponse> absApiCall) {
        new C801220VOj(this.LIZ, C801220VOj.LJIILJJIL(str, true, map, map2), absApiCall).LJIIJJI();
    }

    @Override // com.bytedance.sdk.account.api.ICommonRequestApi
    public final void LIZLLL(String str, Map<String, String> map, Map<String, String> map2, AbsApiCall<CommonRequestResponse> absApiCall) {
        new C801220VOj(this.LIZ, C801220VOj.LJIILJJIL(str, false, map, map2), absApiCall).LJIIJJI();
    }

    @Override // com.bytedance.sdk.account.api.ICommonRequestApi
    public final void LIZ(String str, Map<String, String> map, Map<String, String> map2, AbsApiCall<CommonRequestResponse> absApiCall) {
        new C801220VOj(this.LIZ, C801220VOj.LJIILJJIL(C0VT7.LIZ(str), false, map, map2), absApiCall).LJIIJJI();
    }

    @Override // com.bytedance.sdk.account.api.ICommonRequestApi
    public final void LJ(String str, Map<String, String> map, Map<String, String> map2, AbsApiCall<CommonRequestResponse> absApiCall) {
        new C801220VOj(this.LIZ, C801220VOj.LJIILJJIL(C0VT7.LIZ(str), true, map, map2), absApiCall).LJIIJJI();
    }

    @Override // com.bytedance.sdk.account.api.ICommonRequestApi
    public final void doCommonGetRequestWithUrlWithCache(String str, Map<String, String> map, long j, AbsApiCall<CommonRequestResponse> absApiCall) {
        Context context = this.LIZ;
        if (!C801220VOj.LJIILL(C437160GyN.LIZJ(str), map, absApiCall)) {
            C801210VOi c801210VOiLJIILJJIL = C801220VOj.LJIILJJIL(str, true, null, map);
            c801210VOiLJIILJJIL.LJ = j;
            new C801220VOj(context, c801210VOiLJIILJJIL, absApiCall).LJIIJJI();
        }
    }

    @Override // com.bytedance.sdk.account.api.ICommonRequestApi
    public final void doCommonPostRequestUrlWithCache(String str, Map<String, String> map, long j, AbsApiCall<CommonRequestResponse> absApiCall) {
        Context context = this.LIZ;
        if (!C801220VOj.LJIILL(C437160GyN.LIZJ(str), map, absApiCall)) {
            C801210VOi c801210VOiLJIILJJIL = C801220VOj.LJIILJJIL(str, false, null, map);
            c801210VOiLJIILJJIL.LJ = j;
            new C801220VOj(context, c801210VOiLJIILJJIL, absApiCall).LJIIJJI();
        }
    }
}
