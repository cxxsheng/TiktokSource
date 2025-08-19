package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sync.interfaze.ISyncClient;
import com.bytedance.sync.interfaze.OnDataUpdateListener;
import com.bytedance.sync.v4.notify.MsgNotifierV4;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14aZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class RunnableC20333614aZ implements Runnable {
    public final /* synthetic */ C20334514ai a;
    public final /* synthetic */ MsgNotifierV4 b;
    public final /* synthetic */ ISyncClient.Data c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object[] e;

    public /* synthetic */ RunnableC20333614aZ(C20334514ai c20334514ai, MsgNotifierV4 msgNotifierV4, ISyncClient.Data data, int i, Object[] objArr) {
        this.a = c20334514ai;
        this.b = msgNotifierV4;
        this.c = data;
        this.d = i;
        this.e = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        boolean z;
        RuntimeException runtimeException;
        C20334514ai c20334514ai = this.a;
        MsgNotifierV4 this$0 = this.b;
        ISyncClient.Data data = this.c;
        int i = this.d;
        Object[] listeners = this.e;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(data, "$data");
        Intrinsics.checkNotNullParameter(listeners, "$listeners");
        if (c20334514ai == null) {
            C20332614aP.LIZIZ(Intrinsics.stringPlus(this$0.c, "asyncNotify syncLog is null !!!"));
            return;
        }
        long j = c20334514ai.LJI;
        this$0.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("time_consuming", System.currentTimeMillis() - data.LIZLLL);
        jSONObject.put("submit_cnt", i);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("business", j);
        jSONObject2.put("pipeline", "submit");
        C20331914aI.LIZ("sync_sdk_pipeline", jSONObject2, jSONObject, null);
        int i2 = 0;
        this$0.LJ(0, CollectionsKt__CollectionsJVMKt.listOf(c20334514ai));
        long j2 = c20334514ai.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this$0.c);
        sb.append("notify ->>>>>> business=");
        sb.append(j2);
        sb.append(", data=");
        sb.append(data);
        sb.append(" to ");
        sb.append(listeners);
        C20332614aP.LIZJ(StringBuilderCache.release(sb));
        int length = listeners.length;
        while (i2 < length) {
            Object obj = listeners[i2];
            i2++;
            try {
                ((OnDataUpdateListener) obj).onDataUpdate(data);
            } finally {
                if (!z) {
                }
            }
        }
    }
}
