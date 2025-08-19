package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.core.api.IEventTask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.api.IUploadCallback;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.task.request.RefreshTaskApi;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS93S1300000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ejc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104330ejc {
    public static void LIZ(IEventTask task, Map map) {
        C1104680ekB c1104680ekBLJI;
        C1104920ekZ mModel;
        C1104680ekB c1104680ekBLJI2;
        InterfaceC1104310eja c1104320ejb;
        C1104680ekB c1104680ekBLJI3;
        C1104920ekZ mModel2;
        C1104680ekB c1104680ekBLJI4;
        Intrinsics.checkNotNullParameter(task, "task");
        C1104920ekZ mModel3 = task.getMModel();
        if (mModel3 != null && (c1104680ekBLJI3 = mModel3.LJI()) != null && c1104680ekBLJI3.LIZIZ() == 1 && (mModel2 = task.getMModel()) != null && (c1104680ekBLJI4 = mModel2.LJI()) != null && c1104680ekBLJI4.LIZLLL() == 0) {
            c1104320ejb = new InterfaceC1104310eja() { // from class: X.0ejZ
                @Override // X.InterfaceC1104310eja
                public final void LIZ(final IEventTask task2, Map<String, ? extends Object> map2) {
                    String strLJIIJ;
                    Intrinsics.checkNotNullParameter(task2, "task");
                    ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
                    if (iTaskServiceLJJII != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C1104920ekZ mModel4 = task2.getMModel();
                        if (mModel4 != null) {
                            strLJIIJ = mModel4.LJIIJ();
                        } else {
                            strLJIIJ = null;
                        }
                        linkedHashMap.put("token", strLJIIJ);
                        iTaskServiceLJJII.LJJIFFI(linkedHashMap, new IUploadCallback() { // from class: X.0ejY
                            @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
                            public final void LIZ(Integer num, List list, List list2, boolean z) {
                                String str;
                                getClass();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("task submit ");
                                if (z) {
                                    str = "success";
                                } else {
                                    str = "fail";
                                }
                                sb.append(str);
                                ALog.i("UploadToServerAction", StringBuilderCache.release(sb));
                                if (z) {
                                    RefreshTaskApi.LIZ("do_action");
                                    if (list2 != null && !list2.isEmpty()) {
                                        C1105170eky c1105170eky = (C1105170eky) list2.get(0);
                                        String strLIZLLL = c1105170eky.LIZLLL();
                                        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
                                        ALambdaS93S1300000_25 aLambdaS93S1300000_25 = new ALambdaS93S1300000_25(strLIZLLL, this.LIZ, task2, c1105170eky, 4);
                                        threadPoolUtils.getClass();
                                        ThreadPoolUtils.LJ(aLambdaS93S1300000_25);
                                    }
                                    if (list != null && (!list.isEmpty())) {
                                        String str2 = (String) list.get(0);
                                        getClass();
                                        ALog.i("UploadToServerAction", "schema not empty, open schema");
                                        SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), str2).open();
                                    }
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
                            public final void uploadTaskResult2(boolean z, List<String> list, List<C1105170eky> list2, Integer num, String str) {
                                IUploadCallback.DefaultImpls.uploadTaskResult2(this, z, list, list2, num, str);
                            }
                        }, "https://activity-ag.awemeughun.com", "/aweme/ug/task/do_action");
                    }
                }
            };
        } else {
            C1104920ekZ mModel4 = task.getMModel();
            if (mModel4 != null && (c1104680ekBLJI = mModel4.LJI()) != null && c1104680ekBLJI.LIZIZ() == 2 && (mModel = task.getMModel()) != null && (c1104680ekBLJI2 = mModel.LJI()) != null && c1104680ekBLJI2.LIZLLL() == 1) {
                c1104320ejb = new C1104320ejb();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("task ");
                C1104920ekZ mModel5 = task.getMModel();
                String strLJIIIIZZ = null;
                if (mModel5 != null) {
                    strLJIIIIZZ = mModel5.LJIIIIZZ();
                }
                sb.append(strLJIIIIZZ);
                sb.append(" finish");
                ALog.i("TaskFinishTemplateManager", StringBuilderCache.release(sb));
                return;
            }
        }
        c1104320ejb.LIZ(task, map);
    }
}
