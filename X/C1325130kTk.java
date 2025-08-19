package X;

import com.ss.android.ugc.aweme.material.api.IMaterialListApi;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325130kTk extends AbstractC1325470kUI<C409710FvC> {
    public final int c;
    public long d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<MaterialStruct> getItems() {
        C409710FvC c409710FvC = (C409710FvC) this.mData;
        if (c409710FvC != null) {
            return c409710FvC.LIZJ();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 == 0 || ((C409710FvC) t2).LIZIZ() != 1) {
            return false;
        }
        return true;
    }

    public C1325130kTk() {
        super(0, 0);
        this.c = 20;
        addNotifyListener(new InterfaceC410620Fwf() { // from class: X.0kTo
            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
            }

            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
            }
        });
    }

    @Override // X.AbstractC1325470kUI
    public final boolean LJIIJJI(Object obj) {
        return obj instanceof C1325150kTm;
    }

    @Override // X.AbstractC1325470kUI
    public final void LJIILIIL(C1325110kTi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.mListQueryType == 1) {
            this.d = 0L;
        }
        super.LJIILIIL(params);
    }

    @Override // X.AbstractC1325470kUI
    public final C409710FvC LJIILL(C1325110kTi param) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(param, "param");
        C1325150kTm c1325150kTm = (C1325150kTm) param;
        if (this.mListQueryType == 1) {
            this.d = 0L;
            c1325150kTm.LJ = 0L;
        }
        C1325090kTg c1325090kTg = IMaterialListApi.LIZ;
        String cutSameSdkVersion = c1325150kTm.LIZ;
        long j = c1325150kTm.LJ;
        int i = c1325150kTm.LJFF;
        String userId = c1325150kTm.LJI;
        String secUserId = c1325150kTm.LJII;
        c1325090kTg.getClass();
        Intrinsics.checkNotNullParameter(cutSameSdkVersion, "cutSameSdkVersion");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        C409710FvC c409710FvC = C1325090kTg.LIZIZ.getTemplateList(cutSameSdkVersion, j, i, userId, secUserId).get();
        Intrinsics.checkNotNullExpressionValue(c409710FvC, "get(...)");
        return c409710FvC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d3  */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, X.0FvC] */
    @Override // X.C0G80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1325130kTk.handleData(java.lang.Object):void");
    }

    public final C1325150kTm LJIIZILJ(String str, String str2) {
        String str3 = str;
        String strLIZIZ = C1324910kTO.LIZIZ();
        long j = this.d;
        int i = this.c;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        if (str2 != null) {
            str4 = str2;
        }
        return new C1325150kTm(strLIZIZ, j, i, str3, str4);
    }
}
