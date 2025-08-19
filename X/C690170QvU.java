package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.ToolLowEndOptimizeStateDispatch;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS77S0100100_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690170QvU {
    public static final Set<String> LIZ = new LinkedHashSet();
    public static long LIZIZ;

    public static final void LIZJ() {
        List<InterfaceC690160QvT> list = C690140QvR.LIZ;
        C690140QvR.LIZLLL(ScheduleType.ACTIVITY_DESTROY);
        C690140QvR.LIZ.clear();
        ((LinkedHashMap) C690140QvR.LIZJ).clear();
        C690140QvR.LIZIZ = ScheduleType.DEFAULT;
        C690140QvR.LIZLLL = null;
        LIZ.clear();
    }

    public static final void LIZIZ(C690190QvW c690190QvW) {
        String str;
        String str2;
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchOnActivityDestroyed,ab=");
        sb.append(ToolLowEndOptimizeStateDispatch.LIZ());
        sb.append(" sceneTag=");
        sb.append(c690190QvW);
        sb.append(':');
        if (c690190QvW != null) {
            str = c690190QvW.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(",loadSceneTag=");
        sb.append(C690140QvR.LIZLLL);
        sb.append(':');
        C690190QvW c690190QvW2 = C690140QvR.LIZLLL;
        if (c690190QvW2 != null) {
            str2 = c690190QvW2.LIZ;
        } else {
            str2 = null;
        }
        sb.append(str2);
        ToolsLogUtil.i(c1339120kqJ, "RecordLoadStrategy", StringBuilderCache.release(sb));
        if (ToolLowEndOptimizeStateDispatch.LIZ() && c690190QvW != null && !Intrinsics.areEqual(c690190QvW, C690140QvR.LIZLLL)) {
            return;
        }
        C690140QvR.LIZJ(ScheduleType.ACTIVITY_DESTROY);
        C690140QvR.LIZ.clear();
        ((LinkedHashMap) C690140QvR.LIZJ).clear();
        C690140QvR.LIZIZ = ScheduleType.DEFAULT;
        C690140QvR.LIZLLL = null;
        LIZ.clear();
    }

    public static final MediatorLiveData LJFF(LiveData liveData, MutableLiveData stream) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(stream, "stream");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new C0GZE(new ALambdaS477S0200000_4(stream, (LiveData<Object>) mediatorLiveData, (MediatorLiveData<Pair<Object, Object>>) 18)));
        mediatorLiveData.addSource(stream, new C0GZE(new ALambdaS477S0200000_4(liveData, (LiveData<Object>) mediatorLiveData, (MediatorLiveData<Pair<Object, Object>>) 19)));
        return mediatorLiveData;
    }

    public static final <T extends InterfaceC383470Ety> void LJ(InterfaceC680210QfQ interfaceC680210QfQ, Class<T> clazz, Function1<? super T, Unit> onReady) {
        Intrinsics.checkNotNullParameter(interfaceC680210QfQ, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        ObjectContainerExtensionsKt.LIZIZ(interfaceC680210QfQ.getDiContainer(), clazz, onReady);
    }

    public static final void LIZ(EventMapBuilder eventMapBuilder, C690180QvV firstFrameData, long j) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(firstFrameData, "firstFrameData");
        if (j > 0) {
            long j2 = firstFrameData.LIZLLL;
            if (j2 > 0 && j2 != firstFrameData.LIZJ && j2 > j) {
                eventMapBuilder.appendParam("ui_frame_done_duration", j2 - j);
                AVPerformance aVPerformance = AVPerformance.a;
                AVPerformance.LIZLLL("tool_performance_record_first_frame", new ALambdaS77S0100100_16(firstFrameData, j, 0));
            }
        }
    }

    public static final void LIZLLL(final String scene, final EditReportModel editReportModel, final String str, final long j, final long j2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Set<String> set = LIZ;
        if (!set.contains(scene)) {
            if (set.contains("first_camera_frame") && set.contains("first_effect_frame") && (set.contains("first_ui_frame") || set.contains("record_ui_end"))) {
                return;
            }
            set.add(scene);
            CreativeMonitorExperiment.LJII("tool_performance_record_components_init", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.dsl.AlsDSLRecordKt$mobRecordInitialize$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String shootWay;
                    String enterFrom;
                    String enterMethod;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam(Scene.SCENE_SERVICE, scene);
                    EditReportModel editReportModel2 = editReportModel;
                    String str2 = "";
                    if (editReportModel2 == null || (shootWay = editReportModel2.getShootWay()) == null) {
                        shootWay = "";
                    }
                    creativeMobEvent.appendParam("shoot_way", shootWay);
                    String str3 = str;
                    if (str3 == null) {
                        str3 = "";
                    }
                    creativeMobEvent.appendParam("creation_id", str3);
                    EditReportModel editReportModel3 = editReportModel;
                    if (editReportModel3 == null || (enterFrom = editReportModel3.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    creativeMobEvent.appendParam("enter_from", enterFrom);
                    EditReportModel editReportModel4 = editReportModel;
                    if (editReportModel4 != null && (enterMethod = editReportModel4.getEnterMethod()) != null) {
                        str2 = enterMethod;
                    }
                    creativeMobEvent.appendParam("enter_method", str2);
                    long j3 = j;
                    if (j3 > 0) {
                        long j4 = j2;
                        if (j4 > 0 && j4 > j3) {
                            creativeMobEvent.appendParam("duration", j4 - j3);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
