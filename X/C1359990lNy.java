package X;

import Y.AObjectS166S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.IGenericEffectCategoryListViewModel;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lNy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359990lNy extends HumbleViewModel implements IGenericEffectCategoryListViewModel {
    public final LifecycleOwner a;
    public final IGenericEffectDataManager b;
    public int c;
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData e;
    public final MutableLiveData<CommonUiState> f;
    public final MutableLiveData g;
    public final MutableLiveData<List<GenericEffectCategoryModel>> h;
    public final MediatorLiveData i;

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.IGenericEffectCategoryListViewModel
    public final MutableLiveData Ef() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.IGenericEffectCategoryListViewModel
    public final LiveData<CommonUiState> LJIILIIL() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.IGenericEffectCategoryListViewModel
    public final int Oa() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.IGenericEffectCategoryListViewModel
    public final MediatorLiveData getCategoryList() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.IGenericEffectCategoryListViewModel
    public final void g3() {
        System.currentTimeMillis();
        this.b.LIZIZ().LJ(true, false).observe(this.a, new AObjectS166S0100000_29(this, 210));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yk1() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r8.b
            com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource r0 = r0.LIZIZ()
            java.util.List r5 = r0.getCategoryList()
            if (r5 == 0) goto L93
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r8.b
            java.util.List r7 = r0.getCategoryList()
            r4 = 0
            if (r7 == 0) goto L8a
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r2 = r8.b
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource r0 = r2.LIZIZ()
            X.0G4x r0 = r0.LIZIZ()
            if (r0 == 0) goto L82
            java.util.Map r1 = r0.LIZLLL()
            if (r1 == 0) goto L82
            java.util.ArrayList r6 = new java.util.ArrayList
            int r0 = r1.size()
            r6.<init>(r0)
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r1 = r0.iterator()
        L3d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r1.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            r6.add(r0)
            goto L3d
        L51:
            java.util.List r0 = r2.getCategoryList()
            if (r0 == 0) goto L82
            java.util.Iterator r2 = r0.iterator()
            r3 = 0
        L5c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L82
            java.lang.Object r0 = r2.next()
            int r1 = r3 + 1
            if (r3 >= 0) goto L6d
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L6d:
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel r0 = (com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel) r0
            java.lang.Long r0 = r0.getId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = r6.contains(r0)
            if (r0 != 0) goto L80
            if (r3 < 0) goto L8a
            goto L83
        L80:
            r3 = r1
            goto L5c
        L82:
            r3 = 0
        L83:
            int r0 = r7.size()
            if (r3 >= r0) goto L8a
            r4 = r3
        L8a:
            r8.c = r4
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r8.d
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        L93:
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel>> r0 = r8.h
            r0.setValue(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1359990lNy.Yk1():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1359990lNy(LifecycleOwner lifecycleOwner, IGenericEffectDataManager stickerDataManager) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        this.a = lifecycleOwner;
        this.b = stickerDataManager;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        this.e = mutableLiveData;
        MutableLiveData<CommonUiState> mutableLiveData2 = new MutableLiveData<>();
        this.f = mutableLiveData2;
        this.g = mutableLiveData2;
        MutableLiveData<List<GenericEffectCategoryModel>> mutableLiveData3 = new MutableLiveData<>();
        this.h = mutableLiveData3;
        this.i = C23624097j.LIZ(mutableLiveData3);
        C2314321Fbf.LIZIZ.LJ().LIZ();
        Yk1();
    }
}
