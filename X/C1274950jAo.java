package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.libcore.business.network.IBusinessDataReportApi;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.protos.LogInfo;
import com.bytedance.scalpel.protos.PerfData;
import com.bytedance.scalpel.protos.PerfDataRequest;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import okio.ByteString;

/* renamed from: X.0jAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274950jAo {
    public static void LIZJ(LogInfo.Builder builder, C1273080j7n c1273080j7n) {
        PerfDataRequest.Builder builder2 = new PerfDataRequest.Builder();
        builder2.build_time = Long.valueOf(SAppContext.LIZ.LIZLLL());
        PerfData.Builder builder3 = new PerfData.Builder();
        builder3.data = ByteString.of(builder.build().encode());
        builder3.data_type = Integer.valueOf(PerfInfoType.TypeLogInfo.getValue());
        builder3.timestamp = Long.valueOf(System.currentTimeMillis());
        builder2.datas.add(builder3.build());
        C1274920jAl c1274920jAl = new C1274920jAl(builder2.build(), c1273080j7n);
        IBusinessDataReportApi.LIZ.getClass();
        C1274940jAn.LIZ(new ALambdaS858S0100000_27((InterfaceC1274990jAs) c1274920jAl, 29));
    }

    public static void LIZ(String str, C1263380is9 c1263380is9, int i) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = c1263380is9.LIZ.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        LIZIZ(str, sb.toString(), i, false, null);
    }

    public static void LIZIZ(String str, String str2, int i, boolean z, C1273080j7n c1273080j7n) {
        if (str2 != null) {
            try {
                if (str2.length() != 0) {
                    LogInfo.Builder builder = new LogInfo.Builder();
                    builder.key = str;
                    builder.part_index = 0;
                    builder.part_size = 1;
                    builder.log = str2;
                    builder.from_record = Integer.valueOf(z ? 1 : 0);
                    builder.log_type = Integer.valueOf(i);
                    LIZJ(builder, c1273080j7n);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lib.bu.n.BusinessLogReport", "r", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
