package X;

import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0xGB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1816440xGB<T> implements INetworkCallBack<T> {
    public final boolean LIZ;
    public final boolean LIZIZ = true;

    public abstract C1816450xGC LIZ();

    public AbstractC1816440xGB(boolean z) {
        this.LIZ = z;
    }

    @Override // com.bytedance.android.xferrari.network.INetworkCallBack
    public void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        if ((!StringsKt__StringsKt.isBlank(errorData.LIZJ)) && this.LIZ) {
            XrToast xrToast = XrToast.a;
            String str = errorData.LIZJ;
            ToastType toastType = ToastType.TYPE_NORMAL;
            xrToast.getClass();
            XrToast.LIZJ(null, str, toastType, null);
        }
        if (this.LIZIZ) {
            C1817730xIG.LIZ(Boolean.FALSE, String.valueOf(errorData.LIZ), String.valueOf(errorData.LIZLLL), LIZ().LIZ, Integer.valueOf((int) (System.currentTimeMillis() - LIZ().LIZIZ)), LIZ().LIZJ, null, 192);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    @Override // com.bytedance.android.xferrari.network.INetworkCallBack
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSuccess(T r15, java.util.List<? extends com.bytedance.android.xferrari.network.XQNameValuePair> r16) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof com.bytedance.android.xr.xrsdk_api.model.AggregatedCommonResult
            if (r0 == 0) goto L54
            com.bytedance.android.xr.xrsdk_api.model.AggregatedCommonResult r15 = (com.bytedance.android.xr.xrsdk_api.model.AggregatedCommonResult) r15
            java.lang.Object r1 = r15.getData()
            boolean r0 = r1 instanceof com.bytedance.android.xr.xrsdk_api.model.ColdStartAggregatedResponse
            if (r0 == 0) goto L54
            com.bytedance.android.xr.xrsdk_api.model.ColdStartAggregatedResponse r1 = (com.bytedance.android.xr.xrsdk_api.model.ColdStartAggregatedResponse) r1
            com.bytedance.android.xferrari.network.ResultData r0 = r1.getUserSettings()
            if (r0 == 0) goto L54
            java.lang.Object r5 = r0.getData()
            com.bytedance.android.xr.xrsdk_api.model.XrPullUserSettingData r5 = (com.bytedance.android.xr.xrsdk_api.model.XrPullUserSettingData) r5
        L1c:
            boolean r0 = r14.LIZIZ
            if (r0 == 0) goto L50
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r7 = 0
            X.0xGC r0 = r14.LIZ()
            java.lang.String r9 = r0.LIZ
            long r1 = java.lang.System.currentTimeMillis()
            X.0xGC r0 = r14.LIZ()
            long r3 = r0.LIZIZ
            long r1 = r1 - r3
            int r0 = (int) r1
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            X.0xGC r0 = r14.LIZ()
            java.lang.String r11 = r0.LIZJ
            if (r5 == 0) goto L51
            boolean r1 = r5.hideVideoCallEntrance()
            r0 = 1
            if (r1 != r0) goto L51
            java.lang.String r12 = "1"
        L4a:
            r13 = 134(0x86, float:1.88E-43)
            r8 = r7
            X.C1817730xIG.LIZ(r6, r7, r8, r9, r10, r11, r12, r13)
        L50:
            return
        L51:
            java.lang.String r12 = "0"
            goto L4a
        L54:
            r5 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1816440xGB.onSuccess(java.lang.Object, java.util.List):void");
    }
}
