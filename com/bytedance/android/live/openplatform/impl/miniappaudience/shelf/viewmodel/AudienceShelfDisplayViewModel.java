package com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.viewmodel;

import X.AbstractC1443570nYm;
import X.C1469280oEF;
import X.C1469750oF0;
import X.C1469760oF1;
import X.C1470000oFP;
import X.C1470010oFQ;
import X.C1470830oGk;
import X.C1470890oGq;
import X.C1621630sBy;
import X.C23532093v;
import X.InterfaceC1162704Zy;
import X.InterfaceC1470050oFU;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAudienceServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel.CommonShelfDisplayViewModel;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudienceShelfDisplayViewModel extends CommonShelfDisplayViewModel<C1470890oGq> {
    public InterfaceC1470050oFU f;
    public boolean g;
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public C23532093v i;

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel.CommonShelfDisplayViewModel
    public final String al1() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a85e);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    public AudienceShelfDisplayViewModel() {
        OpenPlatformAudienceServiceImpl.Companion.getClass();
        C1469280oEF c1469280oEF = (C1469280oEF) OpenPlatformAudienceServiceImpl.diComponent;
        c1469280oEF.getClass();
        InterfaceC1470050oFU interfaceC1470050oFU = c1469280oEF.LIZ.LIZLLL.get();
        Intrinsics.checkNotNullParameter(interfaceC1470050oFU, "<set-?>");
        this.f = interfaceC1470050oFU;
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel.CommonShelfDisplayViewModel
    public final void cl1() {
        InterfaceC1470050oFU interfaceC1470050oFU = this.f;
        if (interfaceC1470050oFU == null) {
            Intrinsics.throwUninitializedPropertyAccessException("miniAppAudienceService");
            interfaceC1470050oFU = null;
        }
        OpenPlatformContext openPlatformContextLIZ = interfaceC1470050oFU.LIZ();
        if (openPlatformContextLIZ != null) {
            ((AudienceLaunchContextService) openPlatformContextLIZ.LIZIZ(AudienceLaunchContextService.class)).openMiniApp(MountedMiniAppSource.ShelfPageLinkCast, MapsKt__MapsKt.emptyMap());
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel.CommonShelfDisplayViewModel
    public final void initData() {
        C23532093v value;
        InterfaceC1162704Zy<C1470000oFP> interfaceC1162704ZyBl1;
        Observable<AbstractC1443570nYm<C1470000oFP>> observableOnValueChanged;
        Observable<R> map;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy<C23532093v> interfaceC1162704ZyAl1;
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyAl1 = c1469760oF1LIZ.al1()) != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        this.i = value;
        super.initData();
        C1469760oF1 c1469760oF1LIZ2 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ2 != null && (interfaceC1162704ZyBl1 = c1469760oF1LIZ2.bl1()) != null && (observableOnValueChanged = interfaceC1162704ZyBl1.onValueChanged()) != null) {
            final AFLambdaS388S0000000_30 aFLambdaS388S0000000_30 = AFLambdaS388S0000000_30.get$arr$(228);
            Observable<AbstractC1443570nYm<C1470000oFP>> observableFilter = observableOnValueChanged.filter(new Predicate(aFLambdaS388S0000000_30) { // from class: X.0oGr
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS388S0000000_30, "function");
                    this.a = aFLambdaS388S0000000_30;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (observableFilter != null && (map = observableFilter.map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(229), 33))) != 0 && (disposableSubscribe = map.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 957), 416))) != null) {
                Yk1(disposableSubscribe);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac A[EDGE_INSN: B:36:0x00ac->B:37:0x00ad BREAK  A[LOOP:2: B:49:0x00e5->B:64:0x0134]] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel.CommonShelfDisplayViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bl1(com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r37) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.viewmodel.AudienceShelfDisplayViewModel.bl1(com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo):void");
    }

    public static void dl1(AudienceShelfDisplayViewModel audienceShelfDisplayViewModel, List list, C1470000oFP c1470000oFP, int i) {
        C1470010oFQ c1470010oFQ;
        Map<Long, C1470010oFQ> mapLIZ;
        InterfaceC1162704Zy<C1470000oFP> interfaceC1162704ZyBl1;
        if ((i & 1) != 0 && (list = (List) audienceShelfDisplayViewModel.c.getValue()) == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((i & 2) != 0) {
            C1469760oF1.j.getClass();
            C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
            if (c1469760oF1LIZ != null && (interfaceC1162704ZyBl1 = c1469760oF1LIZ.bl1()) != null) {
                c1470000oFP = interfaceC1162704ZyBl1.getValue();
            } else {
                c1470000oFP = null;
            }
        }
        audienceShelfDisplayViewModel.getClass();
        if (!list.isEmpty()) {
            MutableLiveData<List<Object>> mutableLiveData = audienceShelfDisplayViewModel.d;
            C1470890oGq c1470890oGq = new C1470890oGq(list, c1470000oFP);
            ArrayList arrayList = new ArrayList();
            C23532093v c23532093v = audienceShelfDisplayViewModel.i;
            if (c23532093v != null) {
                arrayList.add(c23532093v);
            }
            arrayList.addAll(audienceShelfDisplayViewModel.Zk1(c1470890oGq));
            List<ShelfCardInfo> list2 = c1470890oGq.LIZ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (ShelfCardInfo shelfCardInfo : list2) {
                C1470000oFP c1470000oFP2 = c1470890oGq.LIZIZ;
                if (c1470000oFP2 != null && (mapLIZ = c1470000oFP2.LIZ()) != null) {
                    c1470010oFQ = mapLIZ.get(Long.valueOf(shelfCardInfo.getCardId()));
                } else {
                    c1470010oFQ = null;
                }
                arrayList2.add(new C1470830oGk(shelfCardInfo, c1470010oFQ));
            }
            arrayList.addAll(arrayList2);
            mutableLiveData.setValue(arrayList);
        }
    }
}
