package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.browser.jsbridge.base.OpenRechargeDialogResultModel;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17qI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21195517qI extends AbstractC1411650mjI<C21195917qM, OpenRechargeDialogResultModel> {
    public boolean a;
    public WeakReference<Context> c;
    public String b = "";
    public final C21195717qK d = new InterfaceC21151817jF() { // from class: X.17qK
        @Override // X.InterfaceC21151817jF
        public final /* synthetic */ void LIZ() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [X.17qQ] */
        /* JADX WARN: Type inference failed for: r1v2, types: [X.17qQ] */
        @Override // X.InterfaceC21151817jF
        public final void LIZIZ(int i, int i2, long j) {
            C21195517qI c21195517qI;
            WeakReference<Context> weakReference;
            Context context;
            C21195517qI c21195517qI2 = this.LIZ;
            if (c21195517qI2.a) {
                if (c21195517qI2.b.length() > 0 && (weakReference = (c21195517qI = this.LIZ).c) != null && (context = weakReference.get()) != null) {
                    ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(context, c21195517qI.b);
                    return;
                }
                return;
            }
            if (i == 1) {
                OpenRechargeDialogResultModel openRechargeDialogResultModel = new OpenRechargeDialogResultModel();
                ?? r1 = new Object() { // from class: X.17qQ

                    @SerializedName("recharge_code")
                    public String LIZ;

                    @SerializedName("diamond_balance")
                    public Number LIZIZ;

                    public final void LIZ(Number number) {
                        this.LIZIZ = number;
                    }

                    public final void LIZIZ(String str) {
                        this.LIZ = str;
                    }
                };
                r1.LIZIZ(ProfileManager.VERSION);
                r1.LIZ(Long.valueOf(j));
                openRechargeDialogResultModel.LIZ(r1);
                c21195517qI2.finishWithResult(openRechargeDialogResultModel);
                return;
            }
            OpenRechargeDialogResultModel openRechargeDialogResultModel2 = new OpenRechargeDialogResultModel();
            ?? r12 = new Object() { // from class: X.17qQ

                @SerializedName("recharge_code")
                public String LIZ;

                @SerializedName("diamond_balance")
                public Number LIZIZ;

                public final void LIZ(Number number) {
                    this.LIZIZ = number;
                }

                public final void LIZIZ(String str) {
                    this.LIZ = str;
                }
            };
            r12.LIZIZ("0");
            openRechargeDialogResultModel2.LIZ(r12);
            c21195517qI2.finishWithResult(openRechargeDialogResultModel2);
        }
    };

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        this.a = true;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Context context2;
        boolean z;
        int iIntValue;
        int iIntValue2;
        long jIntValue;
        Context context3;
        String path;
        long j;
        long j2;
        String url;
        C21195917qM params = (C21195917qM) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZJ = params.LIZJ();
        String str = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        this.b = strLIZJ;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1636450sZs interfaceC1636450sZs = (InterfaceC1636450sZs) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1636450sZs == null || (context2 = interfaceC1636450sZs.getContext()) == null) {
            context2 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        }
        this.c = new WeakReference<>(context2);
        int iIntValue3 = 0;
        if (C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class) != null) {
            z = true;
        } else {
            z = false;
        }
        String strLJII = params.LJII();
        if (strLJII == null) {
            strLJII = "";
        }
        Integer numLJIIIIZZ = params.LJIIIIZZ();
        int iIntValue4 = -1;
        if (numLJIIIIZZ != null) {
            iIntValue = numLJIIIIZZ.intValue();
        } else {
            iIntValue = -1;
        }
        Integer numLIZIZ = params.LIZIZ();
        if (numLIZIZ != null) {
            iIntValue2 = numLIZIZ.intValue();
        } else {
            iIntValue2 = -1;
        }
        String strLIZLLL = params.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        Integer numLJFF = params.LJFF();
        if (numLJFF != null) {
            jIntValue = numLJFF.intValue();
        } else {
            jIntValue = 0;
        }
        Integer numLIZ = params.LIZ();
        if (numLIZ != null) {
            iIntValue4 = numLIZ.intValue();
        }
        String strLJ = params.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        Integer numLJI = params.LJI();
        if (numLJI != null) {
            iIntValue3 = numLJI.intValue();
        }
        C21155217jn c21155217jn = new C21155217jn(z, strLIZLLL, strLJII, jIntValue, false, iIntValue2, iIntValue, null, null, null, new C21181417o1(iIntValue4, strLJ, iIntValue3), null, null, 31632);
        IRechargeService iRechargeService = (IRechargeService) C1486800ogV.LIZ(IRechargeService.class);
        WeakReference<Context> weakReference = this.c;
        if (weakReference != null) {
            context3 = weakReference.get();
        } else {
            context3 = null;
        }
        iRechargeService.showRechargeDialogFragment(context3, c21155217jn, this.d);
        CallContext callContext = getCallContext();
        if (callContext == null || (url = callContext.getUrl()) == null || (path = Uri.parse(url).getPath()) == null) {
            path = "";
        }
        String str2 = c21155217jn.LIZJ;
        String str3 = c21155217jn.LIZIZ;
        long j3 = c21155217jn.LIZLLL;
        C21150017ix c21150017ix = c21155217jn.LJIIIZ;
        if (c21150017ix != null) {
            j = c21150017ix.LJ;
            j2 = c21150017ix.LIZJ;
        } else {
            j = -1;
            j2 = -1;
        }
        int i = c21155217jn.LJFF;
        String str4 = c21155217jn.LJIIJJI;
        if (str4 != null) {
            str = str4;
        }
        C21155417jp.LJIILIIL("OpenRechargeDialogMethod", str2, "", str3, j3, j, j2, i, str, path, null, 3072);
    }
}
