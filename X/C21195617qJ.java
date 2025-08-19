package X;

import android.content.Context;
import com.bytedance.android.live.browser.jsbridge.base.RevenueRechargeCheckResultModel;
import com.bytedance.android.live.recharge.IRechargeService;
import com.google.gson.annotations.SerializedName;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;

/* renamed from: X.17qJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21195617qJ extends AbstractC1412170mk8<C21196017qN, RevenueRechargeCheckResultModel> {
    public boolean a;
    public WeakReference<Context> b;
    public boolean e;
    public final CompositeDisposable c = new CompositeDisposable();
    public String d = "";
    public final C21195817qL f = new InterfaceC21151817jF() { // from class: X.17qL
        @Override // X.InterfaceC21151817jF
        public final /* synthetic */ void LIZ() {
        }

        @Override // X.InterfaceC21151817jF
        public final void LIZIZ(int i, int i2, long j) {
            WeakReference<Context> weakReference;
            Context context;
            C21195617qJ c21195617qJ = this.LIZ;
            if (c21195617qJ.a) {
                if (C1419620mw9.LIZ(c21195617qJ.d) && (weakReference = this.LIZ.b) != null && (context = weakReference.get()) != null) {
                    ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(context, this.LIZ.d);
                    return;
                }
                return;
            }
            if (i == 1) {
                c21195617qJ.LJIIIIZZ(((IRechargeService) C1486800ogV.LIZ(IRechargeService.class)).rechargeCenter().getAvailableDiamonds(), true, true);
            } else {
                c21195617qJ.LJIIIIZZ(((IRechargeService) C1486800ogV.LIZ(IRechargeService.class)).rechargeCenter().getAvailableDiamonds(), false, true);
            }
        }
    };

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onDestroy() {
        this.c.clear();
        this.e = false;
        super.onDestroy();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        this.a = true;
        this.c.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0136 A[PHI: r8 r13
      0x0136: PHI (r8v12 com.google.gson.JsonObject) = (r8v6 com.google.gson.JsonObject), (r8v13 com.google.gson.JsonObject) binds: [B:72:0x0152, B:62:0x0133] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r13v5 java.lang.Integer) = (r13v0 java.lang.Integer), (r13v6 java.lang.Integer) binds: [B:72:0x0152, B:62:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013a A[PHI: r9 r13
      0x013a: PHI (r9v10 java.lang.String) = (r9v3 java.lang.String), (r9v11 java.lang.String) binds: [B:75:0x015e, B:65:0x0137] A[DONT_GENERATE, DONT_INLINE]
      0x013a: PHI (r13v4 java.lang.Integer) = (r13v1 java.lang.Integer), (r13v5 java.lang.Integer) binds: [B:75:0x015e, B:65:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0154 A[Catch: JSONException -> 0x0181, TryCatch #0 {JSONException -> 0x0181, blocks: (B:77:0x0168, B:79:0x016c, B:85:0x0179, B:86:0x017d, B:74:0x0158, B:76:0x0160, B:71:0x014c, B:73:0x0154, B:68:0x013c, B:70:0x0144), top: B:106:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0160 A[Catch: JSONException -> 0x0181, TryCatch #0 {JSONException -> 0x0181, blocks: (B:77:0x0168, B:79:0x016c, B:85:0x0179, B:86:0x017d, B:74:0x0158, B:76:0x0160, B:71:0x014c, B:73:0x0154, B:68:0x013c, B:70:0x0144), top: B:106:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016c A[Catch: JSONException -> 0x0181, TryCatch #0 {JSONException -> 0x0181, blocks: (B:77:0x0168, B:79:0x016c, B:85:0x0179, B:86:0x017d, B:74:0x0158, B:76:0x0160, B:71:0x014c, B:73:0x0154, B:68:0x013c, B:70:0x0144), top: B:106:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01de  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r35, com.bytedance.ies.web.jsbridge2.CallContext r36) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21195617qJ.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.17qP] */
    public final void LJIIIIZZ(long j, boolean z, boolean z2) {
        RevenueRechargeCheckResultModel revenueRechargeCheckResultModel = new RevenueRechargeCheckResultModel();
        revenueRechargeCheckResultModel.LIZ(RevenueRechargeCheckResultModel.Code.Success);
        ?? r1 = new Object() { // from class: X.17qP

            @SerializedName("diamond_balance")
            public Number LIZ;

            @SerializedName("result")
            public Boolean LIZIZ;

            @SerializedName("after_recharge")
            public Boolean LIZJ;

            public final void LIZ(Boolean bool) {
                this.LIZJ = bool;
            }

            public final void LIZIZ(Number number) {
                this.LIZ = number;
            }

            public final void LIZJ(Boolean bool) {
                this.LIZIZ = bool;
            }
        };
        r1.LIZIZ(Long.valueOf(j));
        r1.LIZJ(Boolean.valueOf(z));
        r1.LIZ(Boolean.valueOf(z2));
        revenueRechargeCheckResultModel.LIZIZ(r1);
        finishWithResult(revenueRechargeCheckResultModel);
    }
}
