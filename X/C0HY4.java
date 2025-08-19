package X;

import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.trace.PushTraceSceneType;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0HY4, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HY4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ JSONObject a;
    public final /* synthetic */ C0HLE b;

    @Override // java.lang.Runnable
    public final void run() {
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HXx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PushServiceManager.get().getPushTraceExternalService().getTraceScene(PushTraceSceneType.ALLIANCE_WAKEUP).enterNode("alliance_finish_wakeup_delay", "完成延迟，开始真正执行拉活动作", this.a.a);
                this.a.b.b.LIZJ();
            }
        });
    }

    public C0HY4(C0HLE c0hle, JSONObject jSONObject) {
        this.b = c0hle;
        this.a = jSONObject;
    }
}
