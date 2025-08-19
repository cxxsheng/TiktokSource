package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.creativex.mediaimport.view.internal.viewmodel.MediaSelectFolderListViewModel;
import com.bytedance.creativex.mediaimport.view.internal.viewmodel.MediaSelectListViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568050M9o implements InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> {
    public final LifecycleOwner LIZ;
    public final C0M9D LIZIZ;
    public final Function1<InterfaceC568000M9j, C567520M7n> LIZJ;
    public final InterfaceC546960LQl LIZLLL;
    public final InterfaceC568410MAy LJ;
    public final InterfaceC567940M9d<IFolderItem> LJFF;
    public final InterfaceC568420MAz<InterfaceC568000M9j> LJI;
    public final InterfaceC568440MBb<C0M99> LJII;
    public final C568080M9r LJIIIIZZ;
    public final Map<InterfaceC546960LQl, InterfaceC567960M9f<InterfaceC568000M9j>> LJIIIZ;
    public final Lazy LJIIJ;

    @Override // X.InterfaceC568100M9t
    public final InterfaceC568420MAz<InterfaceC568000M9j> LIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC568100M9t
    public final InterfaceC567940M9d<IFolderItem> LIZLLL() {
        return this.LJFF;
    }

    @Override // X.InterfaceC568100M9t
    public final InterfaceC568440MBb<C0M99> LJ() {
        return this.LJII;
    }

    @Override // X.InterfaceC568100M9t
    public final InterfaceC568410MAy LJFF() {
        return this.LJ;
    }

    @Override // X.InterfaceC568100M9t
    public final void LJLIL() {
        InterfaceC567940M9d<IFolderItem> interfaceC567940M9d = this.LJFF;
        if (interfaceC567940M9d != null) {
            interfaceC567940M9d.LJLIL();
        }
    }

    @Override // X.InterfaceC568100M9t
    public final InterfaceC568570MBo LIZJ() {
        return (InterfaceC568570MBo) this.LJIIJ.getValue();
    }

    @Override // X.InterfaceC568100M9t
    public final InterfaceC567960M9f<InterfaceC568000M9j> LIZIZ(InterfaceC546960LQl categoryType) {
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LJIIIZ;
        Object mediaSelectListViewModel = linkedHashMap.get(categoryType);
        if (mediaSelectListViewModel == null) {
            InterfaceC567940M9d<IFolderItem> interfaceC567940M9d = this.LJFF;
            if (interfaceC567940M9d != null) {
                mediaSelectListViewModel = new MediaSelectListViewModel(this.LIZ, categoryType, interfaceC567940M9d);
            } else {
                mediaSelectListViewModel = null;
            }
            linkedHashMap.put(categoryType, mediaSelectListViewModel);
        }
        return (InterfaceC567960M9f) mediaSelectListViewModel;
    }

    public C568050M9o(final LifecycleOwner lifecycleOwner, C0M9D mediaRepository, Function1 folderKeyProvider, C547010LQq c547010LQq, Function1 function1, int i) {
        BuiltInMaterialType categoryType;
        C568010M9k c568010M9k;
        MediaSelectFolderListViewModel mediaSelectFolderListViewModel;
        C568060M9p c568060M9p;
        if ((i & 8) != 0) {
            categoryType = BuiltInMaterialType.ALL;
        } else {
            categoryType = null;
        }
        if ((i & 16) != 0) {
            c568010M9k = new C568010M9k(lifecycleOwner, mediaRepository);
        } else {
            c568010M9k = null;
        }
        if ((i & 32) != 0) {
            mediaSelectFolderListViewModel = new MediaSelectFolderListViewModel(lifecycleOwner, mediaRepository);
        } else {
            mediaSelectFolderListViewModel = null;
        }
        c547010LQq = (i & 64) != 0 ? new C547010LQq(lifecycleOwner) { // from class: X.0LQc
            @Override // X.C547010LQq, com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner2, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(lifecycleOwner);
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            }

            @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel
            public final List<InterfaceC568000M9j> bl1(int i2, int i3) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(dl1().subList(Math.min(i2, i3), Math.max(i2, i3) + 1));
                return arrayList;
            }

            @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel
            public final List<InterfaceC568000M9j> al1(boolean z, InterfaceC568000M9j data, Function2<? super Pair<? extends InterfaceC568000M9j, Integer>, ? super Integer, Unit> addWithPosition) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(addWithPosition, "addWithPosition");
                ArrayList arrayList = new ArrayList();
                if (z) {
                    arrayList.add(data);
                    addWithPosition.invoke(TuplesKt.to(data, -1), -1);
                } else {
                    Integer numValueOf = Integer.valueOf(fl1().mg(data));
                    if (numValueOf.intValue() >= 0 && 1 != 0) {
                        int iIntValue = numValueOf.intValue();
                        arrayList.addAll(dl1().subList(iIntValue, dl1().size()));
                        addWithPosition.invoke(null, Integer.valueOf(iIntValue));
                        return arrayList;
                    }
                }
                return arrayList;
            }
        } : c547010LQq;
        if ((i & 128) != 0) {
            c568060M9p = new C568060M9p();
        } else {
            c568060M9p = null;
        }
        function1 = (i & 256) != 0 ? null : function1;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mediaRepository, "mediaRepository");
        Intrinsics.checkNotNullParameter(folderKeyProvider, "folderKeyProvider");
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = mediaRepository;
        this.LIZJ = folderKeyProvider;
        this.LIZLLL = categoryType;
        this.LJ = c568010M9k;
        this.LJFF = mediaSelectFolderListViewModel;
        this.LJI = c547010LQq;
        this.LJII = c568060M9p;
        C568080M9r c568080M9r = new C568080M9r(null);
        this.LJIIIIZZ = c568080M9r;
        if (function1 != null) {
            function1.invoke(c568080M9r);
        }
        this.LJIIIZ = new LinkedHashMap();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 31));
    }
}
