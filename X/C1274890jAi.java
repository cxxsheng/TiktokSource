package X;

import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.perfcollector.ScalpelBigJankPerfCollector;
import com.bytedance.scalpel.bigjank.IBigJankApi;
import com.bytedance.scalpel.protos.BigJankMsg;
import com.bytedance.scalpel.protos.MethodStack;
import com.bytedance.scalpel.protos.PerfData;
import com.bytedance.scalpel.protos.PerfDataRequest;
import com.bytedance.scalpel.protos.PerformanceInfo;
import com.bytedance.scalpel.protos.TimeInfo;
import com.bytedance.scalpel.protos.TimeStampRange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jAi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274890jAi {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(long j, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf((int) (((Number) it.next()).longValue() - j)));
        }
        return arrayList;
    }

    public static void LIZIZ(C1274840jAd c1274840jAd, String str, long j) {
        BigJankMsg.Builder builder = new BigJankMsg.Builder();
        builder.method_mapping = str;
        ArrayList arrayList = new ArrayList();
        C1274830jAc[] c1274830jAcArr = c1274840jAd.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(c1274830jAcArr, "bigJank.bigJankInfos");
        int length = c1274830jAcArr.length;
        int i = 0;
        while (i < length) {
            C1274830jAc c1274830jAc = c1274830jAcArr[i];
            i++;
            BigJankMsg.MessageDispatch.Builder builder2 = new BigJankMsg.MessageDispatch.Builder();
            if (C1273940j9B.LIZ().LIZ != null) {
                C1273180j7x c1273180j7x = C1273940j9B.LIZ().LIZ;
                Intrinsics.checkNotNull(c1273180j7x);
                builder2.interval_time = Long.valueOf(c1273180j7x.LIZIZ);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator<long[]> it = c1274830jAc.LIZ.iterator();
            while (it.hasNext()) {
                long[] stack = it.next();
                MethodStack.Builder builder3 = new MethodStack.Builder();
                builder3.time = Long.valueOf(c1274830jAc.LJFF);
                Intrinsics.checkNotNullExpressionValue(stack, "stack");
                ArrayList arrayList3 = new ArrayList(stack.length);
                int length2 = stack.length;
                int i2 = 0;
                while (i2 < length2) {
                    long j2 = stack[i2];
                    i2++;
                    arrayList3.add(Long.valueOf(j2));
                }
                builder3.ids = arrayList3;
                MethodStack methodStackBuild = builder3.build();
                Intrinsics.checkNotNullExpressionValue(methodStackBuild, "Builder().apply {\n                         time = bigJankInfo.startTimeStamp\n                         ids = longArray2List(stack)\n                     }.build()");
                arrayList2.add(methodStackBuild);
            }
            builder2.isBackGround = Boolean.valueOf(c1274830jAc.LJIIJ);
            builder2.stacks = arrayList2;
            C1273370j8G.LIZ.getClass();
            if (C1273370j8G.LIZ() != null) {
                builder2.scene = c1274830jAc.LJIIIZ;
            }
            PerformanceInfo.Builder builder4 = new PerformanceInfo.Builder();
            builder4.binder_info_list = c1274830jAc.LIZIZ;
            builder4.io_info_list = c1274830jAc.LJ;
            builder4.gc_record_list = c1274830jAc.LIZJ;
            builder4.lock_info_list = c1274830jAc.LIZLLL;
            builder2.performance_info = builder4.build();
            TimeStampRange.Builder builder5 = new TimeStampRange.Builder();
            builder5.start_timestamp = Long.valueOf(c1274830jAc.LJFF);
            builder5.end_timestamp = Long.valueOf(c1274830jAc.LJI);
            builder2.time_stamp_range = builder5.build();
            TimeInfo.Builder builder6 = new TimeInfo.Builder();
            builder6.start_cpu_time = Long.valueOf(c1274830jAc.LJII);
            builder6.end_cpu_time = Long.valueOf(c1274830jAc.LJIIIIZZ);
            builder6.start_wall_time = Long.valueOf(c1274830jAc.LJFF);
            builder6.end_wall_time = Long.valueOf(c1274830jAc.LJI);
            long j3 = c1274830jAc.LJII;
            ArrayList<Long> arrayList4 = c1274830jAc.LJIIJJI;
            Intrinsics.checkNotNullExpressionValue(arrayList4, "bigJankInfo.cpuTimes");
            builder6.cpu_times = LIZ(j3, arrayList4);
            long j4 = c1274830jAc.LJFF;
            ArrayList<Long> arrayList5 = c1274830jAc.LJIIL;
            Intrinsics.checkNotNullExpressionValue(arrayList5, "bigJankInfo.wallTimes");
            builder6.wall_times = LIZ(j4, arrayList5);
            builder2.time_info = builder6.build();
            BigJankMsg.MessageDispatch messageDispatchBuild = builder2.build();
            Intrinsics.checkNotNullExpressionValue(messageDispatchBuild, "_msgDispatchBuilder.build()");
            arrayList.add(messageDispatchBuild);
        }
        builder.big_jank_msg = arrayList;
        long jCurrentTimeMillis = System.currentTimeMillis();
        BigJankMsg bigJankMsg = builder.build();
        ScalpelBigJankPerfCollector scalpelBigJankPerfCollector = ScalpelBigJankPerfCollector.LIZIZ;
        if (scalpelBigJankPerfCollector.LIZ) {
            PerfInfoType perfInfoType = PerfInfoType.TypeBigJank;
            Intrinsics.checkNotNullExpressionValue(bigJankMsg, "bigJankMsg");
            scalpelBigJankPerfCollector.LIZ(jCurrentTimeMillis, perfInfoType, bigJankMsg);
            return;
        }
        PerfDataRequest.Builder builder7 = new PerfDataRequest.Builder();
        builder7.build_time = Long.valueOf(j);
        List<PerfData> list = builder7.datas;
        PerfData.Builder builder8 = new PerfData.Builder();
        builder8.timestamp = Long.valueOf(jCurrentTimeMillis);
        builder8.data_type = Integer.valueOf(PerfInfoType.TypeBigJank.getValue());
        InterfaceC1273900j97 interfaceC1273900j97 = C1272820j7N.LIZ;
        if (interfaceC1273900j97 != null) {
            byte[] bArrEncode = bigJankMsg.encode();
            Intrinsics.checkNotNullExpressionValue(bArrEncode, "bigJankMsg.encode()");
            builder8.data = interfaceC1273900j97.LIZJ(bArrEncode);
        }
        list.add(builder8.build());
        IBigJankApi.Companion companion = IBigJankApi.LIZ;
        final PerfDataRequest perfDataRequestBuild = builder7.build();
        Intrinsics.checkNotNullExpressionValue(perfDataRequestBuild, "build()");
        InterfaceC1274990jAs interfaceC1274990jAs = new InterfaceC1274990jAs(perfDataRequestBuild) { // from class: X.0jAm
            public final C1273200j7z LIZ;

            @Override // X.InterfaceC1274990jAs
            public final void LIZ(C1273200j7z response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC1274990jAs
            public final void onError(String str2) {
            }

            @Override // X.InterfaceC1274990jAs
            public final C1273200j7z getRequestData() {
                return this.LIZ;
            }

            {
                Intrinsics.checkNotNullParameter(perfDataRequestBuild, "data");
                C1273200j7z c1273200j7z = new C1273200j7z();
                c1273200j7z.LIZ = perfDataRequestBuild.encode();
                this.LIZ = c1273200j7z;
            }
        };
        companion.getClass();
        C1274940jAn.LIZ(new ALambdaS858S0100000_27(interfaceC1274990jAs, 34));
    }

    @JvmStatic
    public static final byte[] LIZJ(List<? extends List<Long>> stacks, List<Integer> wallTimes, List<Integer> cpuTimes, long j, long j2, long j3, long j4, List<String> mapping, long j5, long j6, boolean z) {
        Intrinsics.checkNotNullParameter(stacks, "stacks");
        Intrinsics.checkNotNullParameter(wallTimes, "wallTimes");
        Intrinsics.checkNotNullParameter(cpuTimes, "cpuTimes");
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        BigJankMsg.Builder builder = new BigJankMsg.Builder();
        builder.method_mapping = CollectionsKt___CollectionsKt.joinToString$default(mapping, "\n", null, null, 0, null, null, 62, null);
        ArrayList arrayList = new ArrayList();
        BigJankMsg.MessageDispatch.Builder builder2 = new BigJankMsg.MessageDispatch.Builder();
        builder2.interval_time = Long.valueOf(j5);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) stacks).iterator();
        while (it.hasNext()) {
            List<Long> list = (List) it.next();
            MethodStack.Builder builder3 = new MethodStack.Builder();
            builder3.time = Long.valueOf(j);
            builder3.ids = list;
            MethodStack methodStackBuild = builder3.build();
            Intrinsics.checkNotNullExpressionValue(methodStackBuild, "Builder().apply {\n                time = msgStartTime\n                ids = stack\n            }.build()");
            arrayList2.add(methodStackBuild);
        }
        builder2.isBackGround = Boolean.valueOf(z);
        builder2.stacks = arrayList2;
        C1273370j8G.LIZ.getClass();
        C1273400j8J c1273400j8JLIZ = C1273370j8G.LIZ();
        if (c1273400j8JLIZ != null) {
            builder2.scene = c1273400j8JLIZ.LIZIZ();
        }
        builder2.performance_info = new PerformanceInfo.Builder().build();
        TimeStampRange.Builder builder4 = new TimeStampRange.Builder();
        builder4.start_timestamp = Long.valueOf(j);
        builder4.end_timestamp = Long.valueOf(j3);
        builder2.time_stamp_range = builder4.build();
        TimeInfo.Builder builder5 = new TimeInfo.Builder();
        builder5.start_cpu_time = Long.valueOf(j2);
        builder5.end_cpu_time = Long.valueOf(j4);
        builder5.start_wall_time = Long.valueOf(j);
        builder5.end_wall_time = Long.valueOf(j3);
        builder5.cpu_times = cpuTimes;
        builder5.wall_times = wallTimes;
        builder2.time_info = builder5.build();
        BigJankMsg.MessageDispatch messageDispatchBuild = builder2.build();
        Intrinsics.checkNotNullExpressionValue(messageDispatchBuild, "msgBuilder.build()");
        arrayList.add(messageDispatchBuild);
        builder.big_jank_msg = arrayList;
        BigJankMsg bigJankMsgBuild = builder.build();
        long jCurrentTimeMillis = System.currentTimeMillis();
        PerfDataRequest.Builder builder6 = new PerfDataRequest.Builder();
        builder6.build_time = Long.valueOf(j6);
        List<PerfData> list2 = builder6.datas;
        PerfData.Builder builder7 = new PerfData.Builder();
        builder7.timestamp = Long.valueOf(jCurrentTimeMillis);
        builder7.data_type = Integer.valueOf(PerfInfoType.TypeBigJank.getValue());
        InterfaceC1273900j97 interfaceC1273900j97 = C1272820j7N.LIZ;
        if (interfaceC1273900j97 != null) {
            byte[] bArrEncode = bigJankMsgBuild.encode();
            Intrinsics.checkNotNullExpressionValue(bArrEncode, "bigJankMsg.encode()");
            builder7.data = interfaceC1273900j97.LIZJ(bArrEncode);
        }
        list2.add(builder7.build());
        byte[] bArrEncode2 = builder6.build().encode();
        Intrinsics.checkNotNullExpressionValue(bArrEncode2, "Builder().apply {\n            build_time = buildTime\n            datas.add(\n                PerfData.Builder().apply {\n                    timestamp = curTime\n                    data_type = PerfInfoType.TypeBigJank.value\n                    ScalpelServiceManager.apmService?.let {\n                        data = it.byteToByteString(bigJankMsg.encode())\n                    }\n                }.build()\n            )\n        }.build().encode()");
        return bArrEncode2;
    }
}
