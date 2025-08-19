package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.ThreadMode;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskTrigger;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0bTT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979000bTT {
    public C979000bTT(C979050bTY manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AbstractC978980bTR LIZ(C979040bTX context, AtomicTaskStruct atomicTaskStruct) {
        T tLIZ;
        AtomicTaskProvider atomicTaskProvider;
        List<String> triggerSource;
        C0UY5 triggerCombination;
        String triggerType;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(atomicTaskStruct, "atomicTaskStruct");
        AtomicTaskProvider[] atomicTaskProviderArrValues = AtomicTaskProvider.values();
        int length = atomicTaskProviderArrValues.length;
        boolean z = false;
        int i = 0;
        while (true) {
            tLIZ = 0;
            triggerSource = null;
            if (i < length) {
                atomicTaskProvider = atomicTaskProviderArrValues[i];
                if (Intrinsics.areEqual(atomicTaskProvider.getTaskId(), atomicTaskStruct.getTaskId())) {
                    break;
                }
                i++;
            } else {
                atomicTaskProvider = null;
                break;
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (atomicTaskProvider != null) {
            try {
                Object objNewInstance = atomicTaskProvider.getTaskBuilderClassName().getConstructor(new Class[0]).newInstance(new Object[0]);
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.basicmodule.task.AtomicTaskBuilder<*>");
                AbstractC978990bTS abstractC978990bTS = (AbstractC978990bTS) objNewInstance;
                String uniqueKey = atomicTaskStruct.getUniqueKey();
                if (uniqueKey != null) {
                    abstractC978990bTS.LIZ = uniqueKey;
                } else {
                    abstractC978990bTS.getClass();
                }
                String taskType = atomicTaskStruct.getTaskType();
                if (taskType != null) {
                    abstractC978990bTS.LIZIZ = taskType;
                }
                AtomicTaskTrigger trigger = atomicTaskStruct.getTrigger();
                if (trigger != null && (triggerType = trigger.getTriggerType()) != null) {
                    TriggerType[] triggerTypeArrValues = TriggerType.values();
                    int length2 = triggerTypeArrValues.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length2) {
                            TriggerType triggerType2 = triggerTypeArrValues[i2];
                            if (TextUtils.equals(triggerType2.getTrigger(), triggerType)) {
                                abstractC978990bTS.LIZJ = triggerType2;
                                break;
                            }
                            i2++;
                        } else {
                            TriggerType triggerType3 = TriggerType.Undefined;
                            abstractC978990bTS.getClass();
                            Intrinsics.checkNotNullParameter(triggerType3, "<set-?>");
                            abstractC978990bTS.LIZJ = triggerType3;
                            break;
                        }
                    }
                }
                AtomicTaskTrigger trigger2 = atomicTaskStruct.getTrigger();
                if (trigger2 != null) {
                    triggerSource = trigger2.getTriggerSource();
                }
                if (triggerSource != null && !triggerSource.isEmpty()) {
                    Intrinsics.checkNotNullParameter(triggerSource, "<set-?>");
                    abstractC978990bTS.LJ = triggerSource;
                }
                AtomicTaskTrigger trigger3 = atomicTaskStruct.getTrigger();
                if (trigger3 != null && (triggerCombination = trigger3.getTriggerCombination()) != null) {
                    abstractC978990bTS.LIZLLL = triggerCombination;
                }
                AtomicTaskTrigger destroyTrigger = atomicTaskStruct.getDestroyTrigger();
                if (destroyTrigger != null) {
                    abstractC978990bTS.LJFF = destroyTrigger;
                }
                Float priority = atomicTaskStruct.getPriority();
                if (priority != null) {
                    abstractC978990bTS.LJ(priority.floatValue());
                }
                Integer threadMode = atomicTaskStruct.getThreadMode();
                if (threadMode != null) {
                    threadMode.intValue();
                    ThreadMode[] threadModeArrValues = ThreadMode.values();
                    int length3 = threadModeArrValues.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length3) {
                            break;
                        }
                        ThreadMode threadMode2 = threadModeArrValues[i3];
                        if (threadMode2.getMode() == threadMode.intValue()) {
                            abstractC978990bTS.LJIIIZ = threadMode2;
                            break;
                        }
                        i3++;
                    }
                }
                Float taskDelay = atomicTaskStruct.getTaskDelay();
                if (taskDelay != null) {
                    float fFloatValue = taskDelay.floatValue();
                    if (fFloatValue > 0.0f) {
                        abstractC978990bTS.LJIIIIZZ = fFloatValue;
                    }
                }
                Integer numIsLoopTask = atomicTaskStruct.isLoopTask();
                if (numIsLoopTask != null) {
                    if (numIsLoopTask.intValue() == 1) {
                        z = true;
                    }
                    abstractC978990bTS.LJI = z;
                }
                List<C781440UeJ> taskRunLogicConfig = atomicTaskStruct.getTaskRunLogicConfig();
                C0UY6 taskRunCheckConfig = atomicTaskStruct.getTaskRunCheckConfig();
                if (taskRunLogicConfig != null) {
                    abstractC978990bTS.LJII = taskRunLogicConfig;
                } else if (taskRunCheckConfig != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new C781440UeJ(taskRunCheckConfig.LIZIZ(), "SKIP"));
                    arrayList.add(new C781440UeJ(taskRunCheckConfig.LIZ(), "DISCARD"));
                    abstractC978990bTS.LJII = arrayList;
                }
                abstractC978990bTS.LIZLLL(atomicTaskStruct);
                tLIZ = abstractC978990bTS.LIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.ta.ato3", "cta", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        objectRef.element = tLIZ;
        Result.m1866constructorimpl(Unit.INSTANCE);
        return (AbstractC978980bTR) objectRef.element;
    }
}
