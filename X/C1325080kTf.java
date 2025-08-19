package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.material.api.IMaterialListApi;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325080kTf extends AbstractC1325470kUI<C409730FvE> {
    public C1325080kTf() {
        super(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<MaterialStruct> getItems() {
        C409730FvE c409730FvE = (C409730FvE) this.mData;
        if (c409730FvE != null) {
            return c409730FvE.LIZIZ();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        C409730FvE c409730FvE = (C409730FvE) this.mData;
        if (c409730FvE != null) {
            return Intrinsics.areEqual(c409730FvE.LIZ(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.AbstractC1325470kUI
    public final boolean LJIIJJI(Object obj) {
        return obj instanceof C1325100kTh;
    }

    @Override // X.AbstractC1325470kUI
    public final C409730FvE LJIILL(C1325110kTi originParam) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(originParam, "originParam");
        C1325100kTh c1325100kTh = (C1325100kTh) originParam;
        C1325090kTg c1325090kTg = IMaterialListApi.LIZ;
        String cutSameSdkVersion = c1325100kTh.LIZ;
        String searchName = c1325100kTh.LJ;
        int i = c1325100kTh.LIZJ;
        c1325090kTg.getClass();
        Intrinsics.checkNotNullParameter(cutSameSdkVersion, "cutSameSdkVersion");
        Intrinsics.checkNotNullParameter(searchName, "searchName");
        C409730FvE c409730FvE = C1325090kTg.LIZIZ.getMaterialSearchList(cutSameSdkVersion, searchName, i).get();
        Intrinsics.checkNotNullExpressionValue(c409730FvE, "get(...)");
        return c409730FvE;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [T, X.0FvE] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        ArrayList arrayList;
        ?? r6 = (C409730FvE) obj;
        if (r6 != 0) {
            List<MaterialStruct> listLIZIZ = r6.LIZIZ();
            if (listLIZIZ != null) {
                for (MaterialStruct materialStruct : listLIZIZ) {
                    materialStruct.LJIILLIIL(Long.valueOf(this.a));
                    materialStruct.j = 1;
                }
            }
            StringBuilder sb = new StringBuilder("get response with data: ");
            List<MaterialStruct> listLIZIZ2 = r6.LIZIZ();
            if (listLIZIZ2 != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ2, 10));
                Iterator<T> it = listLIZIZ2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MaterialStruct) it.next()).LJFF());
                }
            } else {
                arrayList = null;
            }
            sb.append(arrayList);
            CrashlyticsWrapper.log(4, "BaseMaterialSearchModel", sb.toString());
            if (this.mListQueryType == 1) {
                this.mData = r6;
            }
        }
    }
}
