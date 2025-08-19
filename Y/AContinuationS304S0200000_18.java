package Y;

import X.C0T61;
import X.C0TU3;
import X.C0TU5;
import X.C0TU6;
import X.C0TU7;
import X.C0TUA;
import X.C0TUQ;
import X.C0TUR;
import X.C751600TTn;
import X.C751610TTo;
import X.C751680TTv;
import X.C751690TTw;
import X.C751720TTz;
import X.InterfaceC744940T3x;
import X.InterfaceC762770TpI;
import X.InterfaceC765900TuL;
import androidx.core.view.MotionEventCompat;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.OriginFramesUploader;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$5;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniOriginFramesUploader;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.extract.infini.InfiniBaseExtractor;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creation.publish.CustomizedPublishMob;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AContinuationS304S0200000_18 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object then$11(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        C0TU5.LJIIIIZZ((C0TU5) aContinuationS304S0200000_18.l0, (C0TUA) aContinuationS304S0200000_18.l1, task);
        return null;
    }

    public static final Object then$13(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        C751690TTw.LJIIIIZZ((C751690TTw) aContinuationS304S0200000_18.l0, (C0TUA) aContinuationS304S0200000_18.l1, task);
        return null;
    }

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            case 11:
                return then$11(this, task);
            case 12:
                return then$12(this, task);
            case 13:
                return then$13(this, task);
            case 14:
                return then$14(this, task);
            case 15:
                return then$15(this, task);
            case 16:
                return then$16(this, task);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return then$17(this, task);
            case 18:
                return then$18(this, task);
            case 19:
                return then$19(this, task);
            case 20:
                return then$20(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        OriginFramesUploader originFramesUploader = (OriginFramesUploader) aContinuationS304S0200000_18.l0;
        Object obj = aContinuationS304S0200000_18.l1;
        originFramesUploader.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Task.call(new ACallableS113S0200000_18(taskCompletionSource, obj, 6));
        return taskCompletionSource.getTask();
    }

    public static final Object then$10(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        ((C0TUA) aContinuationS304S0200000_18.l0).LIZ(task.isCompleted());
        ((C0TUQ) aContinuationS304S0200000_18.l1).LJII();
        ((C0TUQ) aContinuationS304S0200000_18.l1).LJFF();
        return Unit.INSTANCE;
    }

    public static final Object then$12(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ((C0TUA) aContinuationS304S0200000_18.l0).LIZ(task.isCompleted());
        ((C751720TTz) aContinuationS304S0200000_18.l1).LJII();
        ((C751720TTz) aContinuationS304S0200000_18.l1).LJFF();
        return null;
    }

    public static final Object then$14(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        ((C0TUA) aContinuationS304S0200000_18.l0).LIZ(task.isCompleted());
        ((InfiniBaseExtractor) aContinuationS304S0200000_18.l1).LJII();
        ((InfiniBaseExtractor) aContinuationS304S0200000_18.l1).LJFF();
        return null;
    }

    public static final Object then$15(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        ((C0TUA) aContinuationS304S0200000_18.l0).LIZ(task.isCompleted());
        ((C0TUR) aContinuationS304S0200000_18.l1).LJII();
        ((C0TUR) aContinuationS304S0200000_18.l1).LJFF();
        return Unit.INSTANCE;
    }

    public static final Object then$16(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        ((C0TUA) aContinuationS304S0200000_18.l0).LIZ(task.isCompleted());
        ((C0TU3) aContinuationS304S0200000_18.l1).LJII();
        ((C0TU3) aContinuationS304S0200000_18.l1).LJFF();
        return null;
    }

    public static final Object then$17(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        ((C0TUA) aContinuationS304S0200000_18.l0).LIZ(task.isCompleted());
        ((C751680TTv) aContinuationS304S0200000_18.l1).LJII();
        ((C751680TTv) aContinuationS304S0200000_18.l1).LJFF();
        return Unit.INSTANCE;
    }

    public static final Object then$18(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        ((C0TUA) aContinuationS304S0200000_18.l0).LIZ(task.isCompleted());
        ((C0TU7) aContinuationS304S0200000_18.l1).LJII();
        ((C0TU7) aContinuationS304S0200000_18.l1).LJFF();
        return null;
    }

    public static final Object then$19(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        ((C0TUA) aContinuationS304S0200000_18.l0).LIZ(task.isCompleted());
        ((C0TU6) aContinuationS304S0200000_18.l1).LJII();
        ((C0TU6) aContinuationS304S0200000_18.l1).LJFF();
        return null;
    }

    public static final Object then$5(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        OriginFramesUploader originFramesUploader = (OriginFramesUploader) aContinuationS304S0200000_18.l0;
        Object obj = aContinuationS304S0200000_18.l1;
        originFramesUploader.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Task.call(new ACallableS113S0200000_18(taskCompletionSource, obj, 5));
        return taskCompletionSource.getTask();
    }

    public static final Object then$6(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        OriginFramesUploader originFramesUploader = (OriginFramesUploader) aContinuationS304S0200000_18.l0;
        Object obj = aContinuationS304S0200000_18.l1;
        originFramesUploader.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Task.call(new ACallableS113S0200000_18(taskCompletionSource, obj, 8));
        return taskCompletionSource.getTask();
    }

    public static final Object then$8(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        ((C0TUA) aContinuationS304S0200000_18.l0).LIZ(task.isCompleted());
        ((C751610TTo) aContinuationS304S0200000_18.l1).LJII();
        ((C751610TTo) aContinuationS304S0200000_18.l1).LJFF();
        return Unit.INSTANCE;
    }

    public static final Object then$9(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        ((C0TUA) aContinuationS304S0200000_18.l0).LIZ(task.isCompleted());
        ((C751600TTn) aContinuationS304S0200000_18.l1).LJII();
        ((C751600TTn) aContinuationS304S0200000_18.l1).LJFF();
        return null;
    }

    public static final Object then$2(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        InfiniOriginFramesUploader infiniOriginFramesUploader = (InfiniOriginFramesUploader) aContinuationS304S0200000_18.l0;
        CreationData creationData = (CreationData) aContinuationS304S0200000_18.l1;
        infiniOriginFramesUploader.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Task.call(new ACallableS113S0200000_18(taskCompletionSource, creationData, 2));
        Task task2 = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task2, "getTask(...)");
        return task2;
    }

    public static final Object then$3(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        InfiniOriginFramesUploader infiniOriginFramesUploader = (InfiniOriginFramesUploader) aContinuationS304S0200000_18.l0;
        CreationData creationData = (CreationData) aContinuationS304S0200000_18.l1;
        infiniOriginFramesUploader.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Task.call(new ACallableS113S0200000_18(taskCompletionSource, creationData, 3));
        Task task2 = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task2, "getTask(...)");
        return task2;
    }

    public static final Object then$1(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        if (task.isFaulted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("slides_upload_task_tag failed api:");
            sb.append(task.getError().getMessage());
            UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(task.getError());
        }
        InfiniOriginFramesUploader infiniOriginFramesUploader = (InfiniOriginFramesUploader) aContinuationS304S0200000_18.l0;
        AwemeDraft awemeDraft = (AwemeDraft) aContinuationS304S0200000_18.l1;
        infiniOriginFramesUploader.getClass();
        if (!AsyncCompileController.LIZIZ(awemeDraft, "remove after upload frame")) {
            ThreadExtensionKt.LIZIZ(new ALambdaS543S0200000_18(awemeDraft, "remove after upload frame", 8));
        }
        UploadFrameMonitorHelper.LIZJ("slides_upload_task_tagOriginFramesUploader uploadFrames task is finished", false);
        return Boolean.FALSE;
    }

    public static final Object then$20(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        Collection collection;
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.isCancelled() && !task.isFaulted() && (collection = (Collection) task.getResult()) != null && !collection.isEmpty()) {
            ((Map) aContinuationS304S0200000_18.l1).put("bach_smart_soundtrack", ((List) task.getResult()).get(0));
            ((Map) aContinuationS304S0200000_18.l1).put("bach_hashtag", ((List) task.getResult()).get(1));
            ((InterfaceC765900TuL) aContinuationS304S0200000_18.l0).LIZ((Map) aContinuationS304S0200000_18.l1);
        } else {
            ((InterfaceC765900TuL) aContinuationS304S0200000_18.l0).onFailed();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$7(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        Collection collection;
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.isCancelled() && !task.isFaulted() && (collection = (Collection) task.getResult()) != null && !collection.isEmpty()) {
            ((Map) aContinuationS304S0200000_18.l1).put("bach_smart_soundtrack", ((List) task.getResult()).get(0));
            ((Map) aContinuationS304S0200000_18.l1).put("bach_hashtag", ((List) task.getResult()).get(1));
            ((InterfaceC762770TpI) aContinuationS304S0200000_18.l0).LIZ((Map) aContinuationS304S0200000_18.l1);
        } else {
            ((InterfaceC762770TpI) aContinuationS304S0200000_18.l0).onFailed();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$4(AContinuationS304S0200000_18 aContinuationS304S0200000_18, Task task) {
        PublishComposer publish;
        Map<String, CustomizedPublishMob> customizedPublishMob;
        CustomizedPublishMob customizedPublishMob2;
        Map<String, String> additionalMobParams;
        Map<String, String> mapBuilder = ((EventMapBuilder) aContinuationS304S0200000_18.l0).builder();
        Creation creationSr = ((InterfaceC744940T3x) aContinuationS304S0200000_18.l1).sr();
        if (creationSr != null && (publish = creationSr.getPublish()) != null && (customizedPublishMob = publish.getCustomizedPublishMob()) != null && (customizedPublishMob2 = customizedPublishMob.get("publish")) != null && (additionalMobParams = customizedPublishMob2.getAdditionalMobParams()) != null) {
            EventMapBuilder eventMapBuilder = (EventMapBuilder) aContinuationS304S0200000_18.l0;
            for (Map.Entry<String, String> entry : additionalMobParams.entrySet()) {
                if (!mapBuilder.containsKey(entry.getKey())) {
                    eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
                }
            }
        }
        String strLJJLI = MobUtilsKt.LJJLI(((InterfaceC744940T3x) aContinuationS304S0200000_18.l1).getEditReportModel().getShootWay());
        TrackExtKt$asTrackingContext$5 trackExtKt$asTrackingContext$5LJFF = C0T61.LJFF((InterfaceC744940T3x) aContinuationS304S0200000_18.l1);
        final EventMapBuilder eventMapBuilder2 = (EventMapBuilder) aContinuationS304S0200000_18.l0;
        CreativeMonitorExperiment.LJFF(strLJJLI, trackExtKt$asTrackingContext$5LJFF, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.mob.PublishMob$mobPublish$68$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder3) {
                EventMapBuilder creativeMobEvent = eventMapBuilder3;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilder2.builder());
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public AContinuationS304S0200000_18(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
