package com.bytedance.android.live.effect.sticker.viewmodel;

import X.AbstractC1432810nHQ;
import X.C1427530n8u;
import X.C1431410nFA;
import X.C1431490nFI;
import X.C1432410nGm;
import X.C1432560nH1;
import X.C1432760nHL;
import X.C1434660nKP;
import X.C1606420rnR;
import X.C951570alE;
import X.InterfaceC1432230nGU;
import X.InterfaceC1432340nGf;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerLoadingStatus;
import com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.effect.model.CategoryInfoModelList;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes25.dex */
public final class StickerDataViewModel extends AbstractC1432810nHQ {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final LiveEffectContextFactoryDelegate$Type c;
    public final LiveEffectScene d;
    public final String e;
    public final C1431490nFI f;
    public final List<LiveStickerDialog.Companion.SpecialTabType> g;
    public final boolean h;
    public C1427530n8u i;
    public InsertStickerInfo j;
    public final MutableLiveData<List<EffectCategoryModel>> k;
    public final MutableLiveData<StickerLoadingStatus> l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f5787m;
    public final MutableLiveData<List<Sticker>> n;
    public final MutableLiveData<List<Sticker>> o;
    public final C1432560nH1<String, CategoryInfoModelList> p;
    public final C1432560nH1<String, List<Sticker>> q;
    public final C1432560nH1<String, StickerLoadingStatus> r;
    public final C1432760nHL<C1427530n8u> s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5788t;
    public final Lazy u;

    public final InterfaceC1432230nGU fl1() {
        return (InterfaceC1432230nGU) this.f5788t.getValue();
    }

    public final InterfaceC1432340nGf gl1() {
        return (InterfaceC1432340nGf) this.u.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerDataViewModel.class, "panelExtraInfo", "getPanelExtraInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        v = new KProperty[]{propertyReference1Impl};
    }

    public final void bl1() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new StickerDataViewModel$fetchCampaignStickerListFromCacheAndUpdate$1(this, null), 3, null);
    }

    public final EffectCategoryModel cl1() {
        int iIntValue;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        StickerDialogUIViewModel stickerDialogUIViewModel = (StickerDialogUIViewModel) C1431410nFA.LIZ(this.d, StickerDialogUIViewModel.class);
        if (stickerDialogUIViewModel != null && (mutableLiveData = stickerDialogUIViewModel.q) != null && (value = mutableLiveData.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        return el1(iIntValue);
    }

    public final EffectCategoryModel dl1() {
        int iIntValue;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        StickerDialogUIViewModel stickerDialogUIViewModel = (StickerDialogUIViewModel) C1431410nFA.LIZ(this.d, StickerDialogUIViewModel.class);
        if (stickerDialogUIViewModel != null && (mutableLiveData = stickerDialogUIViewModel.p) != null && (value = mutableLiveData.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        return hl1(iIntValue);
    }

    public final EffectCategoryModel hl1(int i) {
        List<EffectCategoryModel> value = this.k.getValue();
        if (value != null) {
            return (EffectCategoryModel) CollectionsKt___CollectionsKt.getOrNull(value, i);
        }
        return null;
    }

    public final EffectCategoryModel el1(int i) {
        String key;
        CategoryInfoModelList categoryInfoModelListLIZ;
        List<EffectCategoryModel> categoryList;
        EffectCategoryModel effectCategoryModelDl1 = dl1();
        if (effectCategoryModelDl1 == null || (key = effectCategoryModelDl1.getKey()) == null || (categoryInfoModelListLIZ = this.p.LIZ(key)) == null || (categoryList = categoryInfoModelListLIZ.getCategoryList()) == null) {
            return null;
        }
        return (EffectCategoryModel) CollectionsKt___CollectionsKt.getOrNull(categoryList, i);
    }

    public final List<Sticker> Zk1(List<? extends Effect> list) {
        Sticker stickerLIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Effect effect : list) {
            if (LiveEffectSettings.LIVE_EFFECT_FIX_STICKER_CONVERT_WITH_PANEL.getValue().booleanValue()) {
                stickerLIZIZ = C1434660nKP.LIZLLL(effect, this.e);
            } else {
                stickerLIZIZ = C1434660nKP.LIZIZ(effect);
                stickerLIZIZ.setStickerPanel(this.e);
            }
            arrayList.add(stickerLIZIZ);
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public final void jl1(Sticker sticker, boolean z) {
        gl1().I4(z, this.e, sticker);
        EffectCategoryResponse effectCategoryResponseM4 = gl1().M4(this.e);
        if (effectCategoryResponseM4 == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new StickerDataViewModel$updateStickerFavoriteStatus$1$1(this, effectCategoryResponseM4, null), 3, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        r0 = r8.j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005c, code lost:
    
        if (r0 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005e, code lost:
    
        r3 = r0.getSticker();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0062, code lost:
    
        if (r3 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0064, code lost:
    
        return r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.android.livesdkapi.depend.model.Sticker> al1(java.lang.String r9, java.util.List<com.bytedance.android.livesdkapi.depend.model.Sticker> r10) {
        /*
            r8 = this;
            java.lang.String r0 = "tabKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "stickerList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo r0 = r8.j
            r2 = 0
            if (r0 == 0) goto L72
            java.lang.String r0 = r0.getInsertTabKey()
        L13:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            r1 = 1
            r5 = 0
            if (r0 == 0) goto L65
            com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo r0 = r8.j
            if (r0 == 0) goto L65
            java.lang.String r0 = r0.LJII
            if (r0 == 0) goto L65
            int r0 = r0.length()
            if (r0 != 0) goto L65
        L29:
            com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo r0 = r8.j
            if (r0 == 0) goto L84
            boolean r0 = r0.LJ
            if (r0 != r1) goto L84
            com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo r0 = r8.j
            if (r0 == 0) goto L83
            com.bytedance.android.livesdkapi.depend.model.Sticker r0 = r0.getSticker()
            if (r0 == 0) goto L83
            long r6 = r0.getId()
            java.util.Iterator r4 = r10.iterator()
        L43:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L5a
            java.lang.Object r3 = r4.next()
            r0 = r3
            com.bytedance.android.livesdkapi.depend.model.Sticker r0 = (com.bytedance.android.livesdkapi.depend.model.Sticker) r0
            long r1 = r0.getId()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L43
            if (r3 != 0) goto L74
        L5a:
            com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo r0 = r8.j
            if (r0 == 0) goto L64
            com.bytedance.android.livesdkapi.depend.model.Sticker r3 = r0.getSticker()
            if (r3 != 0) goto L74
        L64:
            return r10
        L65:
            com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo r0 = r8.j
            if (r0 == 0) goto L6b
            java.lang.String r2 = r0.LJII
        L6b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r2)
            if (r0 == 0) goto L84
            goto L29
        L72:
            r0 = r2
            goto L13
        L74:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.addAll(r10)
            r0.remove(r3)
            r0.add(r5, r3)
            return r0
        L83:
            return r10
        L84:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel.al1(java.lang.String, java.util.List):java.util.List");
    }

    public static int il1(String str, List list, boolean z) {
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((EffectCategoryModel) it.next()).getKey(), str)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (z && i < 0) {
            return 0;
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StickerDataViewModel(LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, String panel, C1431490nFI dataConfig, List<? extends LiveStickerDialog.Companion.SpecialTabType> specialTabList, boolean z, C1427530n8u c1427530n8u, InsertStickerInfo insertStickerInfo) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(dataConfig, "dataConfig");
        Intrinsics.checkNotNullParameter(specialTabList, "specialTabList");
        this.c = type;
        this.d = scene;
        this.e = panel;
        this.f = dataConfig;
        this.g = specialTabList;
        this.h = z;
        this.i = c1427530n8u;
        this.j = insertStickerInfo;
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f5787m = C1606420rnR.LIZ(this, new C1432410nGm(0), AFLambdaS390S0000000_32.get$arr$(332));
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new C1432560nH1<>();
        this.q = new C1432560nH1<>();
        this.r = new C1432560nH1<>();
        this.s = new C1432760nHL<>();
        this.f5788t = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 558));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 559));
    }
}
