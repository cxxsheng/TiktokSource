package X;

import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultBroadcastSource;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultFolderItemIterator;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultGroupItemIterator;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultMaterialItemCombinedIterator;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultMaterialItemIterator;
import com.bytedance.creativex.mediaimport.repository.internal.strategy.CategoryStrategyWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567860M8v implements InterfaceC567630M7y {
    public final C0M95<InterfaceC568000M9j, C0IFC> LIZ;
    public final Map<Class<Object>, Function0<Object>> LIZIZ;
    public final Function1<C0GRD, C567770M8m> LIZJ;
    public final InterfaceC567830M8s LIZLLL;
    public final InterfaceC567760M8l LJ;
    public final InterfaceC567820M8r LJFF;
    public final Function0<C0M9W> LJI;
    public final List<C0GRD> LJII;
    public final int LJIIIIZZ;
    public final C0M9A LJIIIZ;

    @Override // X.InterfaceC567630M7y
    public final InterfaceC567640M7z<InterfaceC568000M9j> LIZJ(C0GRD sourceType) {
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        if (sourceType == BuiltInMaterialType.ALL) {
            return LJ(this.LJII);
        }
        C567770M8m c567770M8mInvoke = this.LIZJ.invoke(sourceType);
        return new DefaultMaterialItemIterator(this.LIZ.LIZ(sourceType, c567770M8mInvoke), c567770M8mInvoke);
    }

    public final DefaultBroadcastSource LIZLLL(List sourceTypes) {
        InterfaceC567640M7z<InterfaceC568000M9j> interfaceC567640M7zLJ;
        Intrinsics.checkNotNullParameter(sourceTypes, "sourceTypes");
        ArrayList arrayList = (ArrayList) sourceTypes;
        if (arrayList.size() == 1) {
            interfaceC567640M7zLJ = LIZJ((C0GRD) arrayList.get(0));
        } else {
            interfaceC567640M7zLJ = LJ(sourceTypes);
        }
        return new DefaultBroadcastSource(interfaceC567640M7zLJ, true ^ this.LIZIZ.values().isEmpty(), this.LJI.invoke());
    }

    public final DefaultMaterialItemCombinedIterator LJ(List sourceTypes) {
        Intrinsics.checkNotNullParameter(sourceTypes, "sourceTypes");
        if (!sourceTypes.contains(BuiltInMaterialType.ALL)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = sourceTypes.iterator();
            while (it.hasNext()) {
                C0GRD c0grd = (C0GRD) it.next();
                C567770M8m c567770M8mInvoke = this.LIZJ.invoke(c0grd);
                arrayList.add(this.LIZ.LIZ(c0grd, c567770M8mInvoke));
                arrayList2.add(c567770M8mInvoke);
            }
            DefaultMaterialItemCombinedIterator defaultMaterialItemCombinedIterator = new DefaultMaterialItemCombinedIterator(arrayList, arrayList2, this.LJIIIIZZ);
            C0M9A c0m9a = this.LJIIIZ;
            if (c0m9a != null) {
                defaultMaterialItemCombinedIterator.g = c0m9a;
            }
            return defaultMaterialItemCombinedIterator;
        }
        throw new RuntimeException("AlbumKit: materialSourceTypes contains AllMaterialSource when creating combined iterator");
    }

    @Override // X.InterfaceC567630M7y
    public final DefaultFolderItemIterator LIZ(Map groupStrategies) {
        InterfaceC567640M7z<InterfaceC568000M9j> interfaceC567640M7zLJ;
        Intrinsics.checkNotNullParameter(groupStrategies, "groupStrategies");
        ArrayList arrayList = new ArrayList();
        for (C0GRD c0grd : this.LJFF.LIZIZ()) {
            if (c0grd == BuiltInMaterialType.ALL) {
                for (Object obj : this.LJII) {
                    if (!arrayList.contains(obj)) {
                        arrayList.add(obj);
                    }
                }
            } else if (!arrayList.contains(c0grd)) {
                arrayList.add(c0grd);
            }
        }
        if (arrayList.size() == 1) {
            interfaceC567640M7zLJ = LIZJ((C0GRD) arrayList.get(0));
        } else {
            interfaceC567640M7zLJ = LJ(arrayList);
        }
        DefaultFolderItemIterator defaultFolderItemIterator = new DefaultFolderItemIterator(new DefaultBroadcastSource(interfaceC567640M7zLJ, true ^ this.LIZIZ.values().isEmpty(), this.LJI.invoke()), this.LIZLLL, new CategoryStrategyWrapper(groupStrategies, this.LJ), this.LJFF, this.LIZIZ);
        C0M9A c0m9a = this.LJIIIZ;
        if (c0m9a != null) {
            defaultFolderItemIterator.e = c0m9a;
        }
        return defaultFolderItemIterator;
    }

    @Override // X.InterfaceC567630M7y
    public final DefaultGroupItemIterator LIZIZ(BuiltInMaterialType sourceType, Class groupStrategy) {
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(groupStrategy, "groupStrategy");
        DefaultGroupItemIterator defaultGroupItemIterator = new DefaultGroupItemIterator(new DefaultBroadcastSource(LIZJ(sourceType), !this.LIZIZ.values().isEmpty(), this.LJI.invoke()), this.LIZLLL, groupStrategy, this.LIZIZ);
        C0M9A c0m9a = this.LJIIIZ;
        if (c0m9a != null) {
            defaultGroupItemIterator.e = c0m9a;
        }
        return defaultGroupItemIterator;
    }

    public C567860M8v(C567900M8z fetcherProvider, Map processorBuilderMap, Function1 materialRangeProvider, C567850M8u groupStrategyProvider, InterfaceC567760M8l categoryStrategy, InterfaceC567820M8r folderStrategy, Function0 broadcastSourceIndexerProvider, List sourceTypesInAllMaterialSource, int i, C0M9A c0m9a) {
        Intrinsics.checkNotNullParameter(fetcherProvider, "fetcherProvider");
        Intrinsics.checkNotNullParameter(processorBuilderMap, "processorBuilderMap");
        Intrinsics.checkNotNullParameter(materialRangeProvider, "materialRangeProvider");
        Intrinsics.checkNotNullParameter(groupStrategyProvider, "groupStrategyProvider");
        Intrinsics.checkNotNullParameter(categoryStrategy, "categoryStrategy");
        Intrinsics.checkNotNullParameter(folderStrategy, "folderStrategy");
        Intrinsics.checkNotNullParameter(broadcastSourceIndexerProvider, "broadcastSourceIndexerProvider");
        Intrinsics.checkNotNullParameter(sourceTypesInAllMaterialSource, "sourceTypesInAllMaterialSource");
        this.LIZ = fetcherProvider;
        this.LIZIZ = processorBuilderMap;
        this.LIZJ = materialRangeProvider;
        this.LIZLLL = groupStrategyProvider;
        this.LJ = categoryStrategy;
        this.LJFF = folderStrategy;
        this.LJI = broadcastSourceIndexerProvider;
        this.LJII = sourceTypesInAllMaterialSource;
        this.LJIIIIZZ = i;
        this.LJIIIZ = c0m9a;
        C568030M9m c568030M9m = C0M9X.LIZJ;
        if ((c568030M9m == null ? new C568030M9m(0) : c568030M9m).LIZ.invoke().booleanValue() && broadcastSourceIndexerProvider.invoke() == broadcastSourceIndexerProvider.invoke()) {
            "iterator indexer cannot share between different instances".toString();
            throw new IllegalArgumentException("iterator indexer cannot share between different instances");
        }
    }
}
