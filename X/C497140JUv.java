package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C497140JUv extends AbsNetRequester {
    public void check_GetSupportFormat_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader, C497170JUy postData) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_GetSupportFormat_ResultValidOrThrow(C0JV0 data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader, C497170JUy postData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public final void requestGetSupportFormat(final C0JV1 params, final RequestCallback<C0JV0> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("getSupportFormat");
        stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0JUw
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0072 A[Catch: all -> 0x0158, LOOP:0: B:14:0x006c->B:16:0x0072, LOOP_END, TryCatch #1 {all -> 0x0158, blocks: (B:3:0x0005, B:6:0x001f, B:11:0x003d, B:12:0x0052, B:13:0x0053, B:14:0x006c, B:16:0x0072, B:17:0x0088, B:19:0x00e0, B:21:0x00f1, B:22:0x011f, B:23:0x0139, B:26:0x0146, B:7:0x0030), top: B:36:0x0005 }] */
            /* JADX WARN: Removed duplicated region for block: B:19:0x00e0 A[Catch: all -> 0x0158, TryCatch #1 {all -> 0x0158, blocks: (B:3:0x0005, B:6:0x001f, B:11:0x003d, B:12:0x0052, B:13:0x0053, B:14:0x006c, B:16:0x0072, B:17:0x0088, B:19:0x00e0, B:21:0x00f1, B:22:0x011f, B:23:0x0139, B:26:0x0146, B:7:0x0030), top: B:36:0x0005 }] */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0139 A[Catch: all -> 0x0158, TryCatch #1 {all -> 0x0158, blocks: (B:3:0x0005, B:6:0x001f, B:11:0x003d, B:12:0x0052, B:13:0x0053, B:14:0x006c, B:16:0x0072, B:17:0x0088, B:19:0x00e0, B:21:0x00f1, B:22:0x011f, B:23:0x0139, B:26:0x0146, B:7:0x0030), top: B:36:0x0005 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 397
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC497150JUw.run():void");
            }
        };
        BdpTask.Builder builderBuildTask = buildTask("getSupportFormat");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }
}
