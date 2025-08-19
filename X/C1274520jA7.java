package X;

import com.bytedance.libcore.datastore.MethodStackType;
import com.bytedance.scalpel.protos.MethodStack;
import com.bytedance.scalpel.protos.RunnableInfo;
import com.bytedance.scalpel.protos.TimeInfo;
import com.bytedance.scalpel.protos.TimeStampRange;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jA7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274520jA7 {
    public static final RunnableInfo LIZ(C1273340j8D c1273340j8D) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(c1273340j8D, "<this>");
        long jCurrentTimeMillis = System.currentTimeMillis();
        RunnableInfo.Builder builder = new RunnableInfo.Builder();
        builder.name = c1273340j8D.LIZ;
        builder.interface_type = Integer.valueOf(c1273340j8D.LJIIJJI.getValue());
        C1273400j8J c1273400j8J = c1273340j8D.LJIIL;
        if (c1273400j8J == null || (strLIZIZ = c1273400j8J.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        builder.scene = strLIZIZ;
        builder.is_launch_stage = Boolean.valueOf(c1273340j8D.LJIILIIL);
        builder.thread_name = c1273340j8D.LIZIZ;
        TimeInfo.Builder builder2 = new TimeInfo.Builder();
        builder2.start_wall_time = Long.valueOf(c1273340j8D.LIZJ);
        builder2.end_wall_time = Long.valueOf(c1273340j8D.LIZLLL);
        builder2.start_cpu_time = Long.valueOf(c1273340j8D.LJ);
        builder2.end_cpu_time = Long.valueOf(c1273340j8D.LJFF);
        builder.time_info = builder2.build();
        TimeStampRange.Builder builder3 = new TimeStampRange.Builder();
        builder3.start_timestamp = Long.valueOf(jCurrentTimeMillis - c1273340j8D.LJII);
        builder3.end_timestamp = Long.valueOf(jCurrentTimeMillis);
        builder.time_stamp_range = builder3.build();
        builder.tag = Integer.valueOf(c1273340j8D.LJIIIIZZ);
        MethodStack.Builder builder4 = new MethodStack.Builder();
        builder4.thread_name = c1273340j8D.LIZIZ;
        builder4.stack_type = Integer.valueOf(MethodStackType.PrimitiveType.getValue());
        builder4.time = Long.valueOf(c1273340j8D.LIZJ);
        List<String> listEmptyList = c1273340j8D.LJIIJ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        builder4.methods = listEmptyList;
        builder.method_stack = builder4.build();
        RunnableInfo runnableInfoBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(runnableInfoBuild, "Builder().also { _runnableInfoBuilder ->\n        _runnableInfoBuilder.name = this.name\n//        _runnableInfoBuilder.nameIsMethod = this.isLambdaMethod\n        _runnableInfoBuilder.interface_type = subType.value\n        _runnableInfoBuilder.scene = this.scene?.toSceneString() ?: \"\"\n        _runnableInfoBuilder.is_launch_stage = this.isLaunchStage\n        _runnableInfoBuilder.thread_name = this.workThreadName\n        _runnableInfoBuilder.time_info = TimeInfo.Builder().also { _timeBuilder ->\n            _timeBuilder.start_wall_time = this.startWallTime\n            _timeBuilder.end_wall_time = this.endWallTime\n            _timeBuilder.start_cpu_time = this.startCpuTime\n            _timeBuilder.end_cpu_time = this.endCpuTime\n        }.build()\n        _runnableInfoBuilder.time_stamp_range = TimeStampRange.Builder().also { _timeStampRangeBuilder ->\n            _timeStampRangeBuilder.start_timestamp = currentTime - this.wallTimeCost\n            _timeStampRangeBuilder.end_timestamp = currentTime\n\n        }.build()\n        _runnableInfoBuilder.tag = this.tag\n        _runnableInfoBuilder.method_stack = MethodStack.Builder().also { _methodStackBuilder ->\n            _methodStackBuilder.thread_name = this.workThreadName\n            _methodStackBuilder.stack_type = MethodStackType.PrimitiveType.value\n            _methodStackBuilder.time = this.startWallTime\n            _methodStackBuilder.methods = this.stack ?: emptyList()\n        }.build()\n    }.build()");
        return runnableInfoBuild;
    }
}
