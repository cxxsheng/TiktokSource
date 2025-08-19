package X;

import Y.AObjectS122S0000000_29;
import android.app.Activity;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api.EcAssetListApi$LoadStatus;
import com.ss.android.ugc.aweme.memories.data.IThumbnailFling;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0m5B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386780m5B extends LogicComponent<InterfaceC1387110m5i> implements InterfaceC1387110m5i, InterfaceC680210QfQ, InterfaceC1386740m57 {
    public static final String i = Reflection.getOrCreateKotlinClass(C1386780m5B.class).getSimpleName();
    public final ObjectContainer a;
    public final C1386780m5B b;
    public EcAssetListApi$LoadStatus c;
    public final AObjectS122S0000000_29 d;
    public final C694510R5y<List<Memento>> e;
    public final C694510R5y<List<Memento>> f;
    public final C694510R5y<EcAssetListApi$LoadStatus> g;
    public final C694510R5y h;

    @Override // X.InterfaceC1386730m56
    public final void LJJJJJL(Memento memento) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLFII() {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLLLIIIILLL(String str) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLZIL(int i2, int i3) {
    }

    @Override // X.InterfaceC1386740m57
    public final void m(int i2, int i3, Pair curAwemePos) {
        Intrinsics.checkNotNullParameter(curAwemePos, "curAwemePos");
    }

    @Override // X.InterfaceC1387110m5i
    public final C694510R5y D6() {
        return this.f;
    }

    @Override // X.InterfaceC1387110m5i
    public final C694510R5y Id() {
        return this.e;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1387110m5i
    public final C694510R5y kY0() {
        return this.h;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        MemoriesDataCenter.LJ(this);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        MemoriesDataCenter.LJIIIIZZ(this);
    }

    @Override // X.InterfaceC1386750m58
    public final void b() {
        List<Aweme> list = MemoriesDataCenter.LIZ;
        List<Memento> listLIZLLL = MemoriesDataCenter.LIZLLL(this.d);
        if (listLIZLLL.isEmpty()) {
            s0(EcAssetListApi$LoadStatus.EMPTY);
        } else {
            s0(EcAssetListApi$LoadStatus.SUCCESS);
            this.e.LJI(listLIZLLL);
        }
    }

    @Override // X.InterfaceC1387110m5i
    public final boolean hasMore() {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService().hasMore();
    }

    public final void s0(EcAssetListApi$LoadStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.c = status;
        this.g.LJI(status);
    }

    public C1386780m5B(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        diContainer.LJII(null, Activity.class);
        this.c = EcAssetListApi$LoadStatus.LOADING;
        this.d = new AObjectS122S0000000_29(2);
        this.e = new C694510R5y<>();
        this.f = new C694510R5y<>();
        C694510R5y<EcAssetListApi$LoadStatus> c694510R5y = new C694510R5y<>();
        this.g = c694510R5y;
        this.h = c694510R5y;
    }

    @Override // X.InterfaceC1387110m5i
    public final void Jj1(final InterfaceC1386830m5G interfaceC1386830m5G) {
        List<Aweme> list = MemoriesDataCenter.LIZ;
        List<Memento> listLIZLLL = MemoriesDataCenter.LIZLLL(this.d);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(" fetchData: start MemoriesDataCenter.getMementos() = ");
        sb.append(listLIZLLL);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        if (!listLIZLLL.isEmpty()) {
            s0(EcAssetListApi$LoadStatus.SUCCESS);
            this.e.LJI(listLIZLLL);
        } else {
            s0(EcAssetListApi$LoadStatus.LOADING);
            IMemoriesDataService.DefaultImpls.fetchMemories$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService(), 0, new WeakReference(new IMemoryLoadCallback() { // from class: X.0m5E
                @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                public final void onResult(List<? extends Memory> memories) {
                    Intrinsics.checkNotNullParameter(memories, "memories");
                }

                @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                public final void onEmpty() {
                    InterfaceC1386830m5G interfaceC1386830m5G2 = interfaceC1386830m5G;
                    if (interfaceC1386830m5G2 != null) {
                        interfaceC1386830m5G2.onEmpty();
                    }
                }

                @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.getClass();
                    this.s0(EcAssetListApi$LoadStatus.FAILED);
                    InterfaceC1386830m5G interfaceC1386830m5G2 = interfaceC1386830m5G;
                    if (interfaceC1386830m5G2 != null) {
                        interfaceC1386830m5G2.onError(e);
                    }
                }
            }), 1, (Object) null);
        }
    }

    @Override // X.InterfaceC1386750m58
    public final void LLLLZ(List<Memento> appendList) {
        Intrinsics.checkNotNullParameter(appendList, "appendList");
        AObjectS122S0000000_29 aObjectS122S0000000_29 = this.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : appendList) {
            if (((Boolean) aObjectS122S0000000_29.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        List<Memento> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        if (mutableList.isEmpty()) {
            s0(EcAssetListApi$LoadStatus.LOADING_MORE_EMPTY);
        } else {
            s0(EcAssetListApi$LoadStatus.LOADING_MORE_SUCCESS);
            this.f.LJI(mutableList);
        }
    }

    @Override // X.InterfaceC1387110m5i
    public final void Pe1(final InterfaceC1386830m5G interfaceC1386830m5G) {
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus = this.c;
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus2 = EcAssetListApi$LoadStatus.LOADING_MORE;
        if (ecAssetListApi$LoadStatus == ecAssetListApi$LoadStatus2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(" loadMore: is loading more return");
            C501180JeL.LIZ(StringBuilderCache.release(sb));
            return;
        }
        if (!hasMore()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i);
            sb2.append(" loadMore: has no more return");
            C501180JeL.LIZ(StringBuilderCache.release(sb2));
            s0(EcAssetListApi$LoadStatus.LOADING_MORE_EMPTY);
            if (interfaceC1386830m5G != null) {
                interfaceC1386830m5G.onEmpty();
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(i);
        sb3.append(" loadMore: start");
        C501180JeL.LIZ(StringBuilderCache.release(sb3));
        s0(ecAssetListApi$LoadStatus2);
        IMemoriesDataService.DefaultImpls.loadMoreMemories$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService(), 0, new WeakReference(new IMemoryLoadCallback() { // from class: X.0m5D
            @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
            public final void onResult(List<? extends Memory> memories) {
                Intrinsics.checkNotNullParameter(memories, "memories");
            }

            @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
            public final void onEmpty() {
                InterfaceC1386830m5G interfaceC1386830m5G2 = interfaceC1386830m5G;
                if (interfaceC1386830m5G2 != null) {
                    interfaceC1386830m5G2.onEmpty();
                }
            }

            @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.s0(EcAssetListApi$LoadStatus.LOADING_MORE_FAILED);
                InterfaceC1386830m5G interfaceC1386830m5G2 = interfaceC1386830m5G;
                if (interfaceC1386830m5G2 != null) {
                    interfaceC1386830m5G2.onError(e);
                }
            }
        }), 1, (Object) null);
    }

    @Override // X.InterfaceC1386730m56
    public final void LLJJJJ(List awemes, boolean z) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
    }

    @Override // X.InterfaceC1386750m58
    public final void LJJLIIIJJIZ(int i2, int i3) {
        List<Aweme> list = MemoriesDataCenter.LIZ;
        if (MemoriesDataCenter.LIZLLL(this.d).isEmpty()) {
            s0(EcAssetListApi$LoadStatus.EMPTY);
        }
    }

    @Override // com.ss.android.ugc.aweme.memories.data.IThumbnailFling
    public final void LJLJJL(Pair<Integer, Integer> pair, int i2, IThumbnailFling.FlingStatus flingStatus) {
        C1383300lzZ.LIZ(pair, flingStatus);
    }
}
