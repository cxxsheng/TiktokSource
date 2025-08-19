package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0GF9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GF9 {
    public static final Unit LIZ(List list, C0GNG c0gng) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2(list, c0gng, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final List<Pair<AICreationTaskInfo, AigcProcessTaskInfoResponse>> LIZIZ(List<AigcProcessTaskInfoResponse> dataList, Map<String, AICreationTaskInfo> taskInfoMap, Function1<? super AICreationTaskInfo, Boolean> function1) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(taskInfoMap, "taskInfoMap");
        C545170LJo.LIZ("[async_ai_temp_query] processQueryDataList start");
        ArrayList arrayList = new ArrayList();
        for (AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse : dataList) {
            String taskIdImpl = aigcProcessTaskInfoResponse.getTaskIdImpl();
            int iIntValue2 = 0;
            if (taskIdImpl != null && taskIdImpl.length() != 0) {
                AICreationTaskInfo aICreationTaskInfo = taskInfoMap.get(taskIdImpl);
                if (aICreationTaskInfo == null) {
                    ToolsUtilKt.LJI("[process_query_list] processQueryDataList taskInfo=null");
                } else if (function1 == null || function1.invoke(aICreationTaskInfo).booleanValue()) {
                    aICreationTaskInfo.LJIJI = aigcProcessTaskInfoResponse.getInProgressImpl() ? 1 : 0;
                    int taskStatusImpl = aigcProcessTaskInfoResponse.getTaskStatusImpl();
                    if (taskStatusImpl == AiGenerationTaskStatusEnum.AiGenerationTaskStatusRunning.getValue()) {
                        ToolsUtilKt.LJI("[process_query_list] processQueryDataList in running");
                        Integer waitMinutesImpl = aigcProcessTaskInfoResponse.getWaitMinutesImpl();
                        if (waitMinutesImpl != null) {
                            iIntValue2 = waitMinutesImpl.intValue();
                        }
                        aICreationTaskInfo.LJIILIIL = iIntValue2 * 60 * 1000;
                        aICreationTaskInfo.LJIILJJIL = aigcProcessTaskInfoResponse.getWaitTimeTipImpl();
                        aICreationTaskInfo.setTaskStatus(1);
                    } else if (taskStatusImpl != AiGenerationTaskStatusEnum.AiGenerationTaskStatusFinished.getValue() && taskStatusImpl != AiGenerationTaskStatusEnum.AiGenerationTaskGeneratedButNotReviewed.getValue()) {
                        if (taskStatusImpl == AiGenerationTaskStatusEnum.AiGenerationTaskStatusFailed.getValue()) {
                            ToolsUtilKt.LJI("[process_query_list] processQueryDataList error");
                            Integer waitMinutesImpl2 = aigcProcessTaskInfoResponse.getWaitMinutesImpl();
                            if (waitMinutesImpl2 != null) {
                                iIntValue = waitMinutesImpl2.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            aICreationTaskInfo.LJIILIIL = iIntValue * 60 * 1000;
                            aICreationTaskInfo.LJIILJJIL = aigcProcessTaskInfoResponse.getWaitTimeTipImpl();
                            aICreationTaskInfo.setTaskStatus(-1);
                            String effectIdImpl = aigcProcessTaskInfoResponse.getEffectIdImpl();
                            if (effectIdImpl != null && effectIdImpl.length() != 0) {
                                aICreationTaskInfo.LJ(effectIdImpl);
                            }
                        } else if (taskStatusImpl == AiGenerationTaskStatusEnum.AiGenerationTaskStatusDeleted.getValue()) {
                            aICreationTaskInfo.setTaskStatus(-1);
                            aICreationTaskInfo.LJFF(2, true);
                            String effectIdImpl2 = aigcProcessTaskInfoResponse.getEffectIdImpl();
                            if (effectIdImpl2 != null && effectIdImpl2.length() != 0) {
                                aICreationTaskInfo.LJ(effectIdImpl2);
                            }
                        } else if (taskStatusImpl != AiGenerationTaskStatusEnum.AiMultiPortraitTaskStatusInitiated.getValue() && taskStatusImpl != AiGenerationTaskStatusEnum.AiMultiPortraitTaskStatusExpired.getValue()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[process_query_list] processQueryDataList else ");
                            sb.append(aigcProcessTaskInfoResponse.getTaskStatusImpl());
                            ToolsUtilKt.LJI(StringBuilderCache.release(sb));
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[process_query_list] processQueryDataList other ");
                            sb2.append(aigcProcessTaskInfoResponse.getTaskStatusImpl());
                            ToolsUtilKt.LJI(StringBuilderCache.release(sb2));
                        }
                    } else {
                        ToolsUtilKt.LJI("[process_query_list] processQueryDataList generated");
                        aICreationTaskInfo.setTaskStatus(3);
                    }
                    arrayList.add(new Pair(aICreationTaskInfo, aigcProcessTaskInfoResponse));
                }
            } else {
                ToolsUtilKt.LJI("[process_query_list] processQueryDataList taskId=null");
            }
        }
        return arrayList;
    }
}
