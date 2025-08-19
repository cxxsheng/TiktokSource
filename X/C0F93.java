package X;

import Y.AObjectS21S1000000_8;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.ab.CommonSubscribeOptimizeConfig;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.CommonSubscribeManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTask;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.BaseResponse;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubcategorySubscribeInfo;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeChannel;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribePop;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0F93, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F93 extends AbstractC389560F9b {
    public final boolean c;
    public final MutableStateFlow<Subcategory> d;
    public final StateFlow<Subcategory> e;
    public final MutableStateFlow<SubscribeChannel> f;
    public final StateFlow<SubscribeChannel> g;
    public final C0F92 h;

    public final void el1() {
        CommonSubscribePanelTask commonSubscribePanelTask;
        CommonSubscribePanelTask commonSubscribePanelTask2 = this.b.LIZJ;
        if ((commonSubscribePanelTask2 != null && !commonSubscribePanelTask2.LIZIZ()) || ((commonSubscribePanelTask = this.b.LIZJ) != null && commonSubscribePanelTask.LIZJ())) {
            C2219741BnV.LIZJ(new C784560UjL("网络错误，请重试", 30));
        }
    }

    public final void bl1() {
        ServiceAccount serviceAccount;
        Subcategory subcategory;
        ArrayList<SubscribeChannel> arrayList;
        SubscribeChannel subscribeChannel;
        ArrayList<Subcategory> arrayList2;
        final C0F92 c0f92 = this.h;
        if (c0f92 != null) {
            SubscribePop subscribePop = c0f92.LIZIZ.b.LIZ;
            if (subscribePop != null && (serviceAccount = subscribePop.LIZ) != null) {
                ArrayList arrayList3 = new ArrayList();
                ArrayList<Subcategory> arrayList4 = serviceAccount.LIZLLL;
                if (arrayList4 != null) {
                    C0F93 c0f93 = c0f92.LIZIZ;
                    Iterator<Subcategory> it = arrayList4.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        Subcategory next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Subcategory subcategory2 = next;
                        ServiceAccount serviceAccount2 = c0f93.b.LIZIZ;
                        if (serviceAccount2 != null && (arrayList2 = serviceAccount2.LIZLLL) != null) {
                            subcategory = (Subcategory) CollectionsKt___CollectionsKt.getOrNull(arrayList2, i);
                        } else {
                            subcategory = null;
                        }
                        ArrayList<SubscribeChannel> arrayList5 = subcategory2.LJFF;
                        if (arrayList5 != null) {
                            Iterator<SubscribeChannel> it2 = arrayList5.iterator();
                            int i3 = 0;
                            while (it2.hasNext()) {
                                SubscribeChannel next2 = it2.next();
                                int i4 = i3 + 1;
                                if (i3 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                SubscribeChannel subscribeChannel2 = next2;
                                if (subcategory == null || (arrayList = subcategory.LJFF) == null || (subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(arrayList, i3)) == null || subscribeChannel2.LIZLLL != subscribeChannel.LIZLLL) {
                                    arrayList3.add(new SubcategorySubscribeInfo(subcategory2.LIZ, subcategory2.LIZIZ, subscribeChannel2.LIZ, subscribeChannel2.LIZLLL));
                                }
                                i3 = i4;
                            }
                        }
                        i = i2;
                    }
                }
                if (arrayList3.isEmpty()) {
                    c0f92.LIZIZ(null);
                    return;
                }
                final String strLIZLLL = CommonSubscribeManager.LIZLLL();
                CommonSubscribePanelTask commonSubscribePanelTask = c0f92.LIZIZ.b.LIZJ;
                if (commonSubscribePanelTask != null) {
                    commonSubscribePanelTask.LJ(new AObjectS21S1000000_8(strLIZLLL, 4));
                }
                final SubscribeSetRequest subscribeSetRequest = new SubscribeSetRequest((Integer) null, (Integer) null, serviceAccount.LIZ, arrayList3, 6);
                C0F9T.LIZ(subscribeSetRequest, new InterfaceC389700F9p<BaseResponse>() { // from class: X.0F96
                    @Override // X.InterfaceC389700F9p
                    public final void onFailure(Throwable th) {
                        CommonSubscribeManager.LIZJ(strLIZLLL);
                        c0f92.LIZ();
                    }

                    @Override // X.InterfaceC389700F9p
                    public final void onSuccess(BaseResponse baseResponse) {
                        BaseResponse baseResponse2 = baseResponse;
                        CommonSubscribeManager.LIZJ(strLIZLLL);
                        if (baseResponse2 != null && baseResponse2.LIZ == 0) {
                            c0f92.LIZIZ(subscribeSetRequest);
                        } else {
                            c0f92.LIZ();
                        }
                    }
                });
                return;
            }
            return;
        }
        if (this.c) {
            cl1(SubscribeStatus.SUB, "click_positive_btn");
        } else {
            al1("click_positive_btn");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0F93(C389600F9f panelParams) {
        Subcategory subcategory;
        Object objFirstOrNull;
        Object objFirstOrNull2;
        ArrayList<SubscribeChannel> arrayList;
        ServiceAccount serviceAccount;
        ArrayList<Subcategory> arrayList2;
        ServiceAccount serviceAccount2;
        ArrayList<Subcategory> arrayList3;
        super(panelParams);
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        SubscribePop subscribePop = panelParams.LIZ;
        C0F92 c0f92 = null;
        if (subscribePop != null && (serviceAccount2 = subscribePop.LIZ) != null && (arrayList3 = serviceAccount2.LIZLLL) != null) {
            subcategory = (Subcategory) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList3);
        } else {
            subcategory = null;
        }
        boolean z = !C389380F8j.LJFF(subcategory);
        this.c = z;
        SubscribePop subscribePop2 = panelParams.LIZ;
        if (subscribePop2 != null && (serviceAccount = subscribePop2.LIZ) != null && (arrayList2 = serviceAccount.LIZLLL) != null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) arrayList2);
        } else {
            objFirstOrNull = null;
        }
        MutableStateFlow<Subcategory> MutableStateFlow = StateFlowKt.MutableStateFlow(objFirstOrNull);
        this.d = MutableStateFlow;
        this.e = FlowKt.asStateFlow(MutableStateFlow);
        Subcategory value = MutableStateFlow.getValue();
        if (value != null && (arrayList = value.LJFF) != null) {
            objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) arrayList);
        } else {
            objFirstOrNull2 = null;
        }
        MutableStateFlow<SubscribeChannel> MutableStateFlow2 = StateFlowKt.MutableStateFlow(objFirstOrNull2);
        this.f = MutableStateFlow2;
        this.g = FlowKt.asStateFlow(MutableStateFlow2);
        if (((CommonSubscribeOptimizeConfig.Config) CommonSubscribeOptimizeConfig.LIZIZ.getValue()).LIZ && !z) {
            c0f92 = new C0F92(this);
        }
        this.h = c0f92;
    }

    public final void dl1(boolean z) {
        SubscribePop subscribePop;
        ServiceAccount serviceAccount;
        ArrayList<Subcategory> arrayList;
        Subcategory subcategory;
        SubscribeStatus subscribeStatus;
        C0F92 c0f92 = this.h;
        if (c0f92 != null && (subscribePop = c0f92.LIZIZ.b.LIZ) != null && (serviceAccount = subscribePop.LIZ) != null && (arrayList = serviceAccount.LIZLLL) != null && (subcategory = (Subcategory) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList)) != null) {
            if (z) {
                subscribeStatus = SubscribeStatus.SUB;
            } else {
                subscribeStatus = SubscribeStatus.UN_SUB;
            }
            ArrayList<SubscribeChannel> arrayList2 = subcategory.LJFF;
            if (arrayList2 != null) {
                Iterator<SubscribeChannel> it = arrayList2.iterator();
                while (it.hasNext()) {
                    it.next().LIZLLL = subscribeStatus.getValue();
                }
            }
            c0f92.LIZ.setValue(Boolean.valueOf(z));
        }
    }

    public final void cl1(final SubscribeStatus subscribeStatus, final String str) {
        ServiceAccount serviceAccount;
        Subcategory subcategory;
        ArrayList<SubscribeChannel> arrayList;
        SubscribeChannel subscribeChannel;
        SubscribePop subscribePop = this.b.LIZ;
        if (subscribePop != null && (serviceAccount = subscribePop.LIZ) != null) {
            ArrayList<Subcategory> arrayList2 = serviceAccount.LIZLLL;
            if (arrayList2 != null && (subcategory = (Subcategory) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2)) != null && (arrayList = subcategory.LJFF) != null && (subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList)) != null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new SubcategorySubscribeInfo(subcategory.LIZ, subcategory.LIZIZ, subscribeChannel.LIZ, subscribeStatus.getValue()));
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    final String strLIZLLL = CommonSubscribeManager.LIZLLL();
                    CommonSubscribePanelTask commonSubscribePanelTask = this.b.LIZJ;
                    if (commonSubscribePanelTask != null) {
                        commonSubscribePanelTask.LJ(new AObjectS21S1000000_8(strLIZLLL, 3));
                    }
                    final SubscribeSetRequest subscribeSetRequest = new SubscribeSetRequest((Integer) null, (Integer) null, serviceAccount.LIZ, arrayList3, 6);
                    C0F9T.LIZ(subscribeSetRequest, new InterfaceC389700F9p<BaseResponse>() { // from class: X.0F94
                        @Override // X.InterfaceC389700F9p
                        public final void onFailure(Throwable th) {
                            CommonSubscribeManager.LIZJ(strLIZLLL);
                            this.el1();
                        }

                        @Override // X.InterfaceC389700F9p
                        public final void onSuccess(BaseResponse baseResponse) {
                            CommonSubscribePanelTask commonSubscribePanelTask2;
                            String str2;
                            ServiceAccount serviceAccount2;
                            ArrayList<Subcategory> arrayList4;
                            Subcategory subcategory2;
                            ArrayList<SubscribeChannel> arrayList5;
                            SubscribeChannel subscribeChannel2;
                            BaseResponse baseResponse2 = baseResponse;
                            CommonSubscribeManager.LIZJ(strLIZLLL);
                            boolean z = true;
                            if (baseResponse2 != null && baseResponse2.LIZ == 0) {
                                C0F93 c0f93 = this;
                                SubscribeSetRequest subscribeSetRequest2 = subscribeSetRequest;
                                SubscribeStatus subscribeStatus2 = subscribeStatus;
                                String str3 = str;
                                CommonSubscribePanelTask commonSubscribePanelTask3 = c0f93.b.LIZJ;
                                if ((commonSubscribePanelTask3 == null || commonSubscribePanelTask3.LIZIZ()) && ((commonSubscribePanelTask2 = c0f93.b.LIZJ) == null || !commonSubscribePanelTask2.LIZJ())) {
                                    z = false;
                                }
                                SubscribePop subscribePop2 = c0f93.b.LIZ;
                                if (subscribePop2 != null && (serviceAccount2 = subscribePop2.LIZ) != null && (arrayList4 = serviceAccount2.LIZLLL) != null && (subcategory2 = (Subcategory) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList4)) != null && (arrayList5 = subcategory2.LJFF) != null && (subscribeChannel2 = (SubscribeChannel) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList5)) != null) {
                                    subscribeChannel2.LIZLLL = subscribeStatus2.getValue();
                                }
                                c0f93.Zk1(subscribeSetRequest2);
                                c0f93.al1(str3);
                                if (z) {
                                    if (C389380F8j.LJII(Integer.valueOf(subscribeStatus2.getValue()))) {
                                        str2 = "订阅成功";
                                    } else {
                                        str2 = "取消订阅成功";
                                    }
                                    C2219741BnV.LIZJ(new C784560UjL(str2, 30));
                                    return;
                                }
                                return;
                            }
                            this.el1();
                        }
                    });
                    return;
                }
            }
            el1();
        }
    }
}
