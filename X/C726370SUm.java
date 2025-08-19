package X;

import com.ss.ugc.android.editor.base.resource.ResourceItem;
import com.ss.ugc.android.editor.components.base.resourceview.ResourceListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726370SUm implements InterfaceC2318311Fi6<ResourceItem> {
    public final /* synthetic */ ResourceListView LIZ;
    public final /* synthetic */ long LIZIZ;

    @Override // X.InterfaceC2318311Fi6
    public final void onStart() {
        this.LIZ.LJFF();
    }

    @Override // X.InterfaceC2318311Fi6
    public final void LIZ(C0SV4 exceptionResult) {
        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
        C0SV8 c0sv8 = this.LIZ.i;
        if (c0sv8 != null) {
            c0sv8.LIZIZ(false, System.currentTimeMillis() - this.LIZIZ, exceptionResult.LIZ, Integer.valueOf(exceptionResult.LIZIZ));
        }
        this.LIZ.LIZJ();
        this.LIZ.LJ();
    }

    @Override // X.InterfaceC2318311Fi6
    public final void onSuccess(List<? extends ResourceItem> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        C0SV8 c0sv8 = this.LIZ.i;
        if (c0sv8 != null) {
            c0sv8.LIZIZ(true, System.currentTimeMillis() - this.LIZIZ, null, null);
        }
        this.LIZ.LIZJ();
        ResourceListView resourceListView = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
        Iterator<T> it = dataList.iterator();
        while (it.hasNext()) {
            arrayList.add(new C0SV0((ResourceItem) it.next(), 14));
        }
        resourceListView.setupList(arrayList);
        C0SVA c0sva = this.LIZ.g;
        if (c0sva != null) {
            c0sva.LIZ();
        }
    }

    public C726370SUm(ResourceListView resourceListView, long j) {
        this.LIZ = resourceListView;
        this.LIZIZ = j;
    }
}
