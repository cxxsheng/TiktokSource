package X;

import Y.AObjectS83S0101000_8;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTask;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeChannel;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribePop;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0F91, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F91 extends AbstractC389560F9b {
    public final boolean c;
    public final ParcelableSnapshotMutableState d;
    public final MutableStateFlow<Subcategory> e;
    public final StateFlow<Subcategory> f;
    public final C388670F5q g;
    public final C388670F5q h;

    public final void cl1() {
        CommonSubscribePanelTask commonSubscribePanelTask;
        CommonSubscribePanelTask commonSubscribePanelTask2 = this.b.LIZJ;
        if ((commonSubscribePanelTask2 != null && !commonSubscribePanelTask2.LIZIZ()) || ((commonSubscribePanelTask = this.b.LIZJ) != null && commonSubscribePanelTask.LIZJ())) {
            C2219741BnV.LIZJ(new C784560UjL("网络错误，请重试", 30));
        }
    }

    public final void el1() {
        ArrayList<SubscribeChannel> arrayList;
        AnonymousClass0974<Boolean> anonymousClass0974;
        AnonymousClass0974<Boolean> anonymousClass09742;
        AnonymousClass0974<Boolean> anonymousClass09743;
        AnonymousClass0974<Boolean> anonymousClass09744;
        AnonymousClass0974<Boolean> anonymousClass09745;
        AnonymousClass0974<Boolean> anonymousClass09746;
        Subcategory value = this.f.getValue();
        if (value != null && (arrayList = value.LJFF) != null) {
            C388670F5q c388670F5q = this.g;
            if (c388670F5q != null && (anonymousClass09746 = c388670F5q.LIZJ) != null) {
                anonymousClass09746.setValue(Boolean.valueOf(C389380F8j.LJI((SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0))));
            }
            C388670F5q c388670F5q2 = this.h;
            if (c388670F5q2 != null && (anonymousClass09745 = c388670F5q2.LIZJ) != null) {
                anonymousClass09745.setValue(Boolean.valueOf(C389380F8j.LJI((SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1))));
            }
            Subcategory value2 = this.f.getValue();
            if (value2 != null && value2.LJ) {
                C388670F5q c388670F5q3 = this.h;
                if (c388670F5q3 != null && (anonymousClass09742 = c388670F5q3.LIZJ) != null && anonymousClass09742.getValue().booleanValue()) {
                    C388670F5q c388670F5q4 = this.g;
                    if (c388670F5q4 != null && (anonymousClass09744 = c388670F5q4.LIZLLL) != null) {
                        anonymousClass09744.setValue(Boolean.FALSE);
                    }
                    C388670F5q c388670F5q5 = this.g;
                    if (c388670F5q5 != null && (anonymousClass09743 = c388670F5q5.LIZJ) != null) {
                        anonymousClass09743.setValue(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                C388670F5q c388670F5q6 = this.g;
                if (c388670F5q6 == null || (anonymousClass0974 = c388670F5q6.LIZLLL) == null) {
                    return;
                }
                anonymousClass0974.setValue(Boolean.TRUE);
            }
        }
    }

    public final void dl1(SubscribeSetRequest subscribeSetRequest) {
        CommonSubscribePanelTask commonSubscribePanelTask;
        CommonSubscribePanelTask commonSubscribePanelTask2 = this.b.LIZJ;
        boolean z = true;
        if ((commonSubscribePanelTask2 == null || commonSubscribePanelTask2.LIZIZ()) && ((commonSubscribePanelTask = this.b.LIZJ) == null || !commonSubscribePanelTask.LIZJ())) {
            z = false;
        }
        Zk1(subscribeSetRequest);
        al1("click_positive_btn");
        if (!z) {
            return;
        }
        C2219741BnV.LIZJ(new C784560UjL("设置成功", 30));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0F91(C389600F9f panelParams) {
        boolean zLJFF;
        Object objFirstOrNull;
        ServiceAccount serviceAccount;
        ArrayList<Subcategory> arrayList;
        ServiceAccount serviceAccount2;
        ArrayList<Subcategory> arrayList2;
        Subcategory subcategory;
        super(panelParams);
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        SubscribePop subscribePop = panelParams.LIZ;
        if (subscribePop != null && (serviceAccount2 = subscribePop.LIZ) != null && (arrayList2 = serviceAccount2.LIZLLL) != null && (subcategory = (Subcategory) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2)) != null) {
            zLJFF = C389380F8j.LJFF(subcategory);
        } else {
            zLJFF = false;
        }
        boolean z = !zLJFF;
        this.c = z;
        Boolean boolValueOf = Boolean.valueOf(!z);
        C388910F6o.LJIILIIL();
        this.d = C388910F6o.LJ(boolValueOf, C385960Exz.LIZ);
        SubscribePop subscribePop2 = panelParams.LIZ;
        if (subscribePop2 != null && (serviceAccount = subscribePop2.LIZ) != null && (arrayList = serviceAccount.LIZLLL) != null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) arrayList);
        } else {
            objFirstOrNull = null;
        }
        MutableStateFlow<Subcategory> MutableStateFlow = StateFlowKt.MutableStateFlow(objFirstOrNull);
        this.e = MutableStateFlow;
        this.f = FlowKt.asStateFlow(MutableStateFlow);
        this.g = bl1(0);
        this.h = bl1(1);
        el1();
    }

    public final C388670F5q bl1(int i) {
        ArrayList<SubscribeChannel> arrayList;
        SubscribeChannel subscribeChannel;
        Subcategory value = this.f.getValue();
        if (value != null && (arrayList = value.LJFF) != null && (subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(arrayList, i)) != null) {
            String str = subscribeChannel.LIZJ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = subscribeChannel.LIZIZ;
            if (str3 != null) {
                str2 = str3;
            }
            Boolean boolValueOf = Boolean.valueOf(C389380F8j.LJI(subscribeChannel));
            C388910F6o.LJIILIIL();
            ParcelableSnapshotMutableState parcelableSnapshotMutableStateLJ = C388910F6o.LJ(boolValueOf, C385960Exz.LIZ);
            Boolean bool = Boolean.TRUE;
            C388910F6o.LJIILIIL();
            return new C388670F5q(str, str2, parcelableSnapshotMutableStateLJ, C388910F6o.LJ(bool, C385960Exz.LIZ), new AObjectS83S0101000_8(this, i, 1));
        }
        return null;
    }
}
