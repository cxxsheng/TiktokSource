package X;

import Y.AObjectS299S0100000_8;
import Y.AObjectS490S0100000_8;
import Y.AObjectS79S0400000_8;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.ab.CommonSubscribeOptimizeConfig;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTask;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeChannel;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribePop;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0F9A, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F9A extends AbstractC389560F9b {
    public final boolean c;
    public final ParcelableSnapshotMutableState d;
    public final Map<String, AnonymousClass0974<Boolean>> e;

    public final void dl1() {
        CommonSubscribePanelTask commonSubscribePanelTask;
        CommonSubscribePanelTask commonSubscribePanelTask2 = this.b.LIZJ;
        if ((commonSubscribePanelTask2 != null && !commonSubscribePanelTask2.LIZIZ()) || ((commonSubscribePanelTask = this.b.LIZJ) != null && commonSubscribePanelTask.LIZJ())) {
            C2219741BnV.LIZJ(new C784560UjL("网络错误，请重试", 30));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map<java.lang.String, X.0974<java.lang.Boolean>>] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public C0F9A(C389600F9f panelParams) {
        boolean z;
        ?? EmptyMap;
        SubscribePop subscribePop;
        ServiceAccount serviceAccount;
        ArrayList<Subcategory> arrayList;
        ArrayList<SubscribeChannel> arrayList2;
        ServiceAccount serviceAccount2;
        ArrayList<Subcategory> arrayList3;
        ArrayList<Subcategory> arrayList4;
        super(panelParams);
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        ServiceAccount serviceAccount3 = panelParams.LIZIZ;
        if (serviceAccount3 != null && (arrayList4 = serviceAccount3.LIZLLL) != null) {
            if (!arrayList4.isEmpty()) {
                Iterator<Subcategory> it = arrayList4.iterator();
                while (it.hasNext()) {
                    if (!(!C389380F8j.LJFF(it.next()))) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
        } else {
            z = false;
            break;
        }
        this.c = z;
        Boolean boolValueOf = Boolean.valueOf(!z);
        C388910F6o.LJIILIIL();
        this.d = C388910F6o.LJ(boolValueOf, C385960Exz.LIZ);
        SubscribePop subscribePop2 = panelParams.LIZ;
        if (subscribePop2 != null && (serviceAccount2 = subscribePop2.LIZ) != null && (arrayList3 = serviceAccount2.LIZLLL) != null) {
            EmptyMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10)), 16));
            Iterator<Subcategory> it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Subcategory next = it2.next();
                String str = next.LIZ;
                Boolean boolValueOf2 = Boolean.valueOf(C389380F8j.LJFF(next));
                C388910F6o.LJIILIIL();
                Pair pair = TuplesKt.to(str, C388910F6o.LJ(boolValueOf2, C385960Exz.LIZ));
                EmptyMap.put(pair.getFirst(), pair.getSecond());
            }
        } else {
            EmptyMap = MapsKt__MapsKt.emptyMap();
        }
        this.e = EmptyMap;
        if (((CommonSubscribeOptimizeConfig.Config) CommonSubscribeOptimizeConfig.LIZIZ.getValue()).LIZ && (subscribePop = panelParams.LIZ) != null && (serviceAccount = subscribePop.LIZ) != null && (arrayList = serviceAccount.LIZLLL) != null) {
            Iterator<Subcategory> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Subcategory next2 = it3.next();
                if (!C389380F8j.LJFF(next2) && (arrayList2 = next2.LJFF) != null && !arrayList2.isEmpty()) {
                    Iterator<SubscribeChannel> it4 = arrayList2.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        } else if (C389380F8j.LJII(Integer.valueOf(it4.next().LJ))) {
                            cl1(next2.LIZ, true);
                            break;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    public final void bl1(final Triple<Boolean, String, Integer> triple) {
        Integer numLJJIIJZLJL;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        AObjectS490S0100000_8 aObjectS490S0100000_8 = new AObjectS490S0100000_8(objectRef, 15);
        CommonSubscribePanelTask commonSubscribePanelTask = this.b.LIZJ;
        if (commonSubscribePanelTask != null) {
            commonSubscribePanelTask.LJ(new AObjectS299S0100000_8(aObjectS490S0100000_8, 19));
        }
        try {
            Boolean bool = Boolean.TRUE;
            C388910F6o.LJIILIIL();
            final ParcelableSnapshotMutableState parcelableSnapshotMutableStateLJ = C388910F6o.LJ(bool, C385960Exz.LIZ);
            C0FTJ c0ftj = new C0FTJ(12, 12, 12);
            ICommonSubscribePlatformService iCommonSubscribePlatformService = (ICommonSubscribePlatformService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePlatformService.class));
            if (iCommonSubscribePlatformService != null) {
                numLJJIIJZLJL = iCommonSubscribePlatformService.LJJIIJZLJL();
            } else {
                numLJJIIJZLJL = null;
            }
            C0FTL c0ftl = new C0FTL("60%", null, c0ftj, null, false, 0, new C1EDX() { // from class: X.0F9E
                @Override // X.C1EDX
                public final Function0<Boolean> LIZ() {
                    return null;
                }

                @Override // X.C1EDX
                public final Function0<Unit> LIZIZ() {
                    return null;
                }

                @Override // X.C1EDX
                public final void onHide() {
                    String str;
                    CommonSubscribePanelTask commonSubscribePanelTask2 = this.b.LIZJ;
                    Integer numValueOf = null;
                    if (commonSubscribePanelTask2 != null) {
                        commonSubscribePanelTask2.LIZ(null, null);
                    }
                    C389600F9f c389600F9f = this.b;
                    CommonSubscribePanelTask commonSubscribePanelTask3 = c389600F9f.LIZJ;
                    if (commonSubscribePanelTask3 != null) {
                        str = commonSubscribePanelTask3.LIZ;
                    } else {
                        str = null;
                    }
                    SubscribePop subscribePop = c389600F9f.LIZ;
                    if (subscribePop != null) {
                        numValueOf = Integer.valueOf(subscribePop.LIZJ);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C0F9M.LIZIZ(str, "pop_id", linkedHashMap);
                    C0F9M.LIZIZ(numValueOf, "pop_type", linkedHashMap);
                    C0F9M.LIZ("subscribe_result_pop_close", linkedHashMap);
                }

                @Override // X.C1EDX
                public final void onShow() {
                    String str;
                    Triple<Boolean, String, Integer> triple2 = triple;
                    if (triple2 != null) {
                        String popId = triple2.getSecond();
                        int iIntValue = triple2.getThird().intValue() + 1;
                        Lazy lazy = C384380EvR.LIZ;
                        Intrinsics.checkNotNullParameter(popId, "popId");
                        C0F9P c0f9p = (C0F9P) C384380EvR.LIZ.getValue();
                        String strLIZ = C971180bGr.LIZIZ.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(popId);
                        sb.append("_show_count_of_");
                        sb.append(strLIZ);
                        c0f9p.LIZ(StringBuilderCache.release(sb), iIntValue);
                    }
                    C389600F9f c389600F9f = this.b;
                    CommonSubscribePanelTask commonSubscribePanelTask2 = c389600F9f.LIZJ;
                    Integer numValueOf = null;
                    if (commonSubscribePanelTask2 != null) {
                        str = commonSubscribePanelTask2.LIZ;
                    } else {
                        str = null;
                    }
                    SubscribePop subscribePop = c389600F9f.LIZ;
                    if (subscribePop != null) {
                        numValueOf = Integer.valueOf(subscribePop.LIZJ);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C0F9M.LIZIZ(str, "pop_id", linkedHashMap);
                    C0F9M.LIZIZ(numValueOf, "pop_type", linkedHashMap);
                    C0F9M.LIZ("subscribe_result_pop_show", linkedHashMap);
                }
            }, new C0FTX(bool, bool, numLJJIIJZLJL, Boolean.valueOf(this.b.LIZLLL), null, 16), 14330);
            objectRef.element = C2219741BnV.LIZIZ(new ComposableLambdaImpl(545755705, new AObjectS79S0400000_8(this, aObjectS490S0100000_8, parcelableSnapshotMutableStateLJ, c0ftl, 0), true), c0ftl);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.km.touch_infra.commonsubscibe.business_layer.vie1.pa.im.NoticePopPanelViewModel", "showSubscribeSuccessPanel", "java/lang/Exception", ProfileManager.VERSION);
            CommonSubscribePanelTask commonSubscribePanelTask2 = this.b.LIZJ;
            if (commonSubscribePanelTask2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SuccessPanel: ");
                sb.append(e.getMessage());
                commonSubscribePanelTask2.LIZ(0, StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void el1(com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest r13) {
        /*
            r12 = this;
            X.0F9f r0 = r12.b
            com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTask r0 = r0.LIZJ
            r1 = 1
            if (r0 == 0) goto L8d
            boolean r0 = r0.LIZIZ()
            if (r0 != 0) goto L8d
        Ld:
            r6 = 1
        Le:
            r12.Zk1(r13)
            kotlin.Lazy r1 = com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.ab.CommonSubscribeOptimizeConfig.LIZIZ
            java.lang.Object r0 = r1.getValue()
            com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.ab.CommonSubscribeOptimizeConfig$Config r0 = (com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.ab.CommonSubscribeOptimizeConfig.Config) r0
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r1.getValue()
            com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.ab.CommonSubscribeOptimizeConfig$Config r0 = (com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.ab.CommonSubscribeOptimizeConfig.Config) r0
            int r5 = r0.LIZIZ
        L25:
            r7 = 0
            if (r5 <= 0) goto L88
            X.0F9f r0 = r12.b
            com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTask r0 = r0.LIZJ
            if (r0 == 0) goto L88
            java.lang.String r4 = r0.LIZ
            if (r4 == 0) goto L88
            kotlin.Lazy r0 = X.C384380EvR.LIZ
            kotlin.Lazy r0 = X.C384380EvR.LIZ
            java.lang.Object r3 = r0.getValue()
            X.0F9P r3 = (X.C0F9P) r3
            X.0bGr r0 = X.C971180bGr.LIZIZ
            java.lang.String r2 = r0.LIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = "_show_count_of_"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            int r2 = r3.getInt(r0)
            if (r2 >= r5) goto L86
            r0 = 1
        L5c:
            kotlin.Triple r3 = new kotlin.Triple
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r3.<init>(r1, r4, r0)
            java.lang.Object r0 = r3.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L89
            r0 = 1
        L76:
            r0 = r0 ^ 1
            X.0F9f r1 = r12.b
            r0 = r0 ^ 1
            r1.LJII = r0
            java.lang.String r0 = "click_positive_btn"
            r12.al1(r0)
            if (r6 != 0) goto L9e
            return
        L86:
            r0 = 0
            goto L5c
        L88:
            r3 = r7
        L89:
            r0 = 0
            goto L76
        L8b:
            r5 = 0
            goto L25
        L8d:
            X.0F9f r0 = r12.b
            com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTask r0 = r0.LIZJ
            if (r0 == 0) goto L9b
            boolean r0 = r0.LIZJ()
            if (r0 != r1) goto L9b
            goto Ld
        L9b:
            r6 = 0
            goto Le
        L9e:
            if (r3 == 0) goto Lb9
            java.lang.Object r0 = r3.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lb9
            X.0UjL r2 = new X.0UjL
            java.lang.String r1 = "设置成功"
            r0 = 30
            r2.<init>(r1, r0)
            X.C2219741BnV.LIZJ(r2)
            return
        Lb9:
            java.lang.Class<com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService> r0 = com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            X.02oj r0 = X.C808090VgC.LIZ(r0)
            com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService r0 = (com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService) r0
            if (r0 == 0) goto Lce
            r0.LJIIJ()
            r12.bl1(r3)
            return
        Lce:
            kotlinx.coroutines.CoroutineScope r6 = androidx.lifecycle.ViewModelKt.getViewModelScope(r12)
            com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.viewmodel.panel.impl.NoticePopPanelViewModel$showSubscribeSuccessUI$1 r9 = new com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.viewmodel.panel.impl.NoticePopPanelViewModel$showSubscribeSuccessUI$1
            r9.<init>(r12, r3, r7)
            r10 = 3
            r8 = r7
            r11 = r7
            kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0F9A.el1(com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest):void");
    }

    public final void cl1(String str, boolean z) {
        ServiceAccount serviceAccount;
        ArrayList<Subcategory> arrayList;
        Subcategory next;
        SubscribeStatus subscribeStatus;
        boolean z2;
        ServiceAccount serviceAccount2;
        ArrayList<Subcategory> arrayList2;
        SubscribePop subscribePop = this.b.LIZ;
        if (subscribePop != null && (serviceAccount = subscribePop.LIZ) != null && (arrayList = serviceAccount.LIZLLL) != null) {
            Iterator<Subcategory> it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.LIZ, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Subcategory subcategory = next;
            if (subcategory != null) {
                if (z) {
                    subscribeStatus = SubscribeStatus.SUB;
                } else {
                    subscribeStatus = SubscribeStatus.UN_SUB;
                }
                ArrayList<SubscribeChannel> arrayList3 = subcategory.LJFF;
                if (arrayList3 != null) {
                    Iterator<SubscribeChannel> it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZLLL = subscribeStatus.getValue();
                    }
                }
                AnonymousClass0974<Boolean> anonymousClass0974 = this.e.get(str);
                if (anonymousClass0974 != null) {
                    anonymousClass0974.setValue(Boolean.valueOf(z));
                }
                if (this.c) {
                    SubscribePop subscribePop2 = this.b.LIZ;
                    if (subscribePop2 != null && (serviceAccount2 = subscribePop2.LIZ) != null && (arrayList2 = serviceAccount2.LIZLLL) != null && !arrayList2.isEmpty()) {
                        Iterator<Subcategory> it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            if (C389380F8j.LJFF(it3.next())) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    this.d.setValue(Boolean.valueOf(z2));
                }
            }
        }
    }
}
