package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.model.metrics.DbDetailStatics;
import com.bytedance.im.core.model.metrics.DbMetricStatics;
import com.bytedance.im.core.model.metrics.FixedSizeQueue;
import com.bytedance.im.core.model.metrics.SingleNetworkMetric;
import com.bytedance.im.core.model.metrics.SqlDetail;
import com.bytedance.im.core.model.metrics.TaskMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.14ru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20441114ru extends Fragment implements SceneInterface {
    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/test/test_metrics/TestMetricsDetailFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TestMetricsDetailFragment";
    }

    public final void uV(View view, List list) {
        C04F4 c04f4 = new C04F4();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sqlList:");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, "$", null, null, 0, null, null, 62, null));
        IMLog.i(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullParameter(list, "list");
        c04f4.a = list;
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn__res_0x7f0a945b)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn__res_0x7f0a945b)).setAdapter(c04f4);
        RecyclerView.Adapter adapter = ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn__res_0x7f0a945b)).getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int iIntValue;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1834, viewGroup, false);
        Bundle arguments = getArguments();
        Intrinsics.checkNotNull(arguments);
        String string = arguments.getString("tag_imsdk");
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -19795937) {
                if (iHashCode != 180589352) {
                    if (iHashCode == 1452683215 && string.equals("db_info")) {
                        C1730050v0q.LIZ().getClass();
                        DbMetricStatics dbMetricStaticsO2 = SDKManager.o.getIIMUtilService().getIMetricUtil().o2();
                        C1730050v0q.LIZ().getClass();
                        DbDetailStatics dbDetailStaticsG1 = SDKManager.o.getIIMUtilService().getIMetricUtil().G1();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("total:");
                        sb.append(dbMetricStaticsO2.LIZ);
                        sb.append(",success:");
                        sb.append(dbMetricStaticsO2.LIZJ);
                        sb.append(",fail:");
                        sb.append(dbMetricStaticsO2.LIZLLL);
                        sb.append(",wait:");
                        sb.append(dbMetricStaticsO2.LJ);
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lba)).setText(StringBuilderCache.release(sb));
                        FixedSizeQueue<SqlDetail> fixedSizeQueue = dbDetailStaticsG1.LIZ;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(fixedSizeQueue, 10));
                        fixedSizeQueue.getClass();
                        FixedSizeQueue.AnonymousClass1 anonymousClass1 = new FixedSizeQueue.AnonymousClass1(fixedSizeQueue);
                        while (anonymousClass1.hasNext()) {
                            arrayList.add(CollectionsKt__CollectionsJVMKt.listOf(String.valueOf(((SqlDetail) anonymousClass1.next()).LIZ)));
                        }
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        uV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, arrayList);
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    }
                } else if (string.equals("task_info")) {
                    C1730050v0q.LIZ().getClass();
                    FixedSizeQueue<TaskMetrics> fixedSizeQueue2 = SDKManager.o.getIIMUtilService().getTaskMetricCollect().getDetail().LIZ;
                    int size = ((ConcurrentLinkedQueue) fixedSizeQueue2.b).size();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    FixedSizeQueue.AnonymousClass1 anonymousClass12 = new FixedSizeQueue.AnonymousClass1(fixedSizeQueue2);
                    while (anonymousClass12.hasNext()) {
                        String str = ((TaskMetrics) anonymousClass12.next()).LIZJ;
                        Integer num = (Integer) linkedHashMap.get(str);
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        linkedHashMap.put(str, Integer.valueOf(iIntValue + 1));
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("submitSize:");
                    sb2.append(size);
                    sb2.append(",executorCount:");
                    sb2.append(linkedHashMap);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lba)).setText(StringBuilderCache.release(sb2));
                    ArrayList arrayList2 = new ArrayList();
                    FixedSizeQueue.AnonymousClass1 anonymousClass13 = new FixedSizeQueue.AnonymousClass1(fixedSizeQueue2);
                    while (anonymousClass13.hasNext()) {
                        Object next = anonymousClass13.next();
                        if (!Intrinsics.areEqual(((TaskMetrics) next).LIZJ, "pb_log")) {
                            arrayList2.add(next);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        TaskMetrics taskMetrics = (TaskMetrics) it.next();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("method:");
                        sb3.append(StringsKt__StringsJVMKt.replace$default(taskMetrics.LIZ, "com.bytedance.im.core", "", false, 4, (Object) null));
                        sb3.append('\n');
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("executor:");
                        sb4.append(taskMetrics.LIZJ);
                        sb4.append('\n');
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("submitThread:");
                        sb5.append(taskMetrics.LIZIZ);
                        arrayList3.add(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{StringBuilderCache.release(sb3), StringBuilderCache.release(sb4), StringBuilderCache.release(sb5)}));
                    }
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    uV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, arrayList3);
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                }
            } else if (string.equals("network_info")) {
                C1730050v0q.LIZ().getClass();
                SingleNetworkMetric singleNetworkMetricLIZ = SDKManager.o.getIIMUtilService().getIMetricUtil().X2().LIZ();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("total:");
                sb6.append(singleNetworkMetricLIZ.LIZ);
                sb6.append(",success:");
                sb6.append(singleNetworkMetricLIZ.LIZIZ);
                sb6.append(",fail:");
                sb6.append(singleNetworkMetricLIZ.LIZJ);
                sb6.append(",wait:");
                sb6.append(singleNetworkMetricLIZ.LIZLLL);
                sb6.append(",cmd:");
                sb6.append(singleNetworkMetricLIZ.LJ);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lba)).setText(StringBuilderCache.release(sb6));
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
