package X;

import com.ss.android.ugc.aweme.material.api.IMaterialListApi;
import com.ss.android.ugc.aweme.material.model.MaterialListResponse;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325120kTj extends AbstractC1325470kUI<MaterialListResponse> {
    public final int c;
    public long d;

    public C1325120kTj() {
        super(0, 0);
        this.c = 10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<MaterialStruct> getItems() {
        MaterialListResponse materialListResponse = (MaterialListResponse) this.mData;
        if (materialListResponse != null) {
            return materialListResponse.nw();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        MaterialListResponse materialListResponse = (MaterialListResponse) this.mData;
        if (materialListResponse != null) {
            return Intrinsics.areEqual(materialListResponse.getHasMore(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.AbstractC1325470kUI
    public final boolean LJIIJJI(Object obj) {
        return obj instanceof C1325160kTn;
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
    public final MaterialListResponse LJIILL(C1325110kTi originParam) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(originParam, "originParam");
        C1325160kTn c1325160kTn = (C1325160kTn) originParam;
        C1325090kTg c1325090kTg = IMaterialListApi.LIZ;
        String cutSameSdkVersion = c1325160kTn.LIZ;
        long j = c1325160kTn.LJ;
        int i = c1325160kTn.LJFF;
        boolean z = c1325160kTn.LIZIZ;
        int i2 = c1325160kTn.LIZJ;
        int i3 = c1325160kTn.LIZLLL;
        c1325090kTg.getClass();
        Intrinsics.checkNotNullParameter(cutSameSdkVersion, "cutSameSdkVersion");
        MaterialListResponse materialListResponse = C1325090kTg.LIZIZ.getMaterialList(cutSameSdkVersion, j, i, z, i2, i3).get();
        Intrinsics.checkNotNullExpressionValue(materialListResponse, "get(...)");
        return materialListResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e1  */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, com.ss.android.ugc.aweme.material.model.MaterialListResponse] */
    @Override // X.C0G80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1325120kTj.handleData(java.lang.Object):void");
    }
}
