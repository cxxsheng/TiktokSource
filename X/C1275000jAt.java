package X;

import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.datastore.MethodStackType;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.scalpel.bigjank.IHighFreqRefreshApi;
import com.bytedance.scalpel.protos.CustomInfo;
import com.bytedance.scalpel.protos.HighFreqRefresh;
import com.bytedance.scalpel.protos.MethodStack;
import com.bytedance.scalpel.protos.PerfData;
import com.bytedance.scalpel.protos.PerfDataRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* renamed from: X.0jAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275000jAt {
    @JvmStatic
    public static final void LIZ(C1275010jAu issueInfo) {
        Intrinsics.checkNotNullParameter(issueInfo, "issueInfo");
        long jCurrentTimeMillis = System.currentTimeMillis();
        HighFreqRefresh.Builder builder = new HighFreqRefresh.Builder();
        builder.report_time = Long.valueOf(jCurrentTimeMillis);
        builder.refresh_type = Integer.valueOf(issueInfo.LIZ.getValue());
        MethodStack.Builder builder2 = new MethodStack.Builder();
        builder2.time = Long.valueOf(jCurrentTimeMillis);
        builder2.thread_name = "main";
        builder2.stack_type = Integer.valueOf(MethodStackType.PrimitiveType.getValue());
        builder2.methods = issueInfo.LIZIZ;
        builder.stack_trace = builder2.build();
        builder.target_view = issueInfo.LIZJ;
        builder.target_res_id = Integer.valueOf(issueInfo.LIZLLL);
        builder.container_view = issueInfo.LJ;
        builder.container_res_id = Integer.valueOf(issueInfo.LJFF);
        builder.invoke_count = 1;
        builder.is_shown = Boolean.valueOf(issueInfo.LJII);
        builder.is_in_layout = Boolean.valueOf(issueInfo.LJIIIIZZ);
        builder.background = Boolean.valueOf(issueInfo.LJIIIZ);
        builder.context = issueInfo.LJIIJ;
        builder.page = issueInfo.LJIIJJI;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : issueInfo.LJIIL.entrySet()) {
            CustomInfo.Builder builder3 = new CustomInfo.Builder();
            builder3.title = entry.getKey();
            builder3.body = entry.getValue();
            arrayList.add(builder3.build());
        }
        builder.custom_list = arrayList;
        PerfDataRequest.Builder builder4 = new PerfDataRequest.Builder();
        builder4.build_time = Long.valueOf(SAppContext.LIZ.LIZLLL());
        List<PerfData> list = builder4.datas;
        PerfData.Builder builder5 = new PerfData.Builder();
        builder5.timestamp = Long.valueOf(jCurrentTimeMillis);
        builder5.data_type = Integer.valueOf(PerfInfoType.TypeHighFreqRefresh.getValue());
        ByteString.Companion companion = ByteString.Companion;
        byte[] bArrEncode = builder.build().encode();
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "refreshBuilder.build().encode()");
        builder5.data = ByteString.Companion.of$default(companion, bArrEncode, 0, 0, 3, null);
        list.add(builder5.build());
        PerfDataRequest perfDataRequest = builder4.build();
        IHighFreqRefreshApi.Companion companion2 = IHighFreqRefreshApi.LIZ;
        Intrinsics.checkNotNullExpressionValue(perfDataRequest, "perfDataRequest");
        C1274920jAl c1274920jAl = new C1274920jAl(perfDataRequest, null);
        companion2.getClass();
        C1274940jAn.LIZ(new ALambdaS858S0100000_27((InterfaceC1274990jAs) c1274920jAl, 35));
    }
}
