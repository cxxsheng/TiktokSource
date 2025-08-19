package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiStreamViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hMJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205200hMJ implements InterfaceC1210430hUk {
    public final InterfaceC1203340hJJ LIZ;
    public final Map<String, List<InterfaceC1205250hMO>> LIZIZ;

    public C1205200hMJ(SearchAiStreamControlManageVM searchAiStreamControlManageVM, C1205140hMD c1205140hMD) {
        SearchAiStreamViewModel searchAiStreamViewModelDl1;
        this.LIZ = c1205140hMD;
        if (searchAiStreamControlManageVM != null && (searchAiStreamViewModelDl1 = searchAiStreamControlManageVM.dl1()) != null) {
            searchAiStreamViewModelDl1.c = new ALambdaS963S0100000_26(this, 42);
        }
        this.LIZIZ = new LinkedHashMap();
    }

    @Override // X.InterfaceC1210430hUk
    public final void LIZ(String parentSearchId, InterfaceC1205250hMO listener) {
        Intrinsics.checkNotNullParameter(parentSearchId, "parentSearchId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        List list = (List) ((LinkedHashMap) this.LIZIZ).get(parentSearchId);
        if (list != null) {
            list.remove(listener);
        }
    }

    @Override // X.InterfaceC1210430hUk
    public final void LIZIZ(String parentSearchId, InterfaceC1205250hMO listener) {
        Intrinsics.checkNotNullParameter(parentSearchId, "parentSearchId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZIZ;
        Object arrayList = linkedHashMap.get(parentSearchId);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(parentSearchId, arrayList);
        }
        ((List) arrayList).add(listener);
    }
}
