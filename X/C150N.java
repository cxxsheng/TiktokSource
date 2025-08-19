package X;

import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.DoActionManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.150N, reason: invalid class name */
/* loaded from: classes37.dex */
public class C150N implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ JSONObject a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ JSONObject e;
    public final /* synthetic */ IDoActionRequestCallback f;
    public final /* synthetic */ String g;
    public final /* synthetic */ DoActionManager h;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096 A[Catch: all -> 0x0191, TryCatch #0 {all -> 0x0191, blocks: (B:15:0x0066, B:23:0x007e, B:25:0x0087, B:27:0x008d, B:28:0x008f, B:30:0x0096, B:31:0x009b, B:33:0x009f, B:34:0x00a4, B:36:0x00a8, B:37:0x00c6, B:39:0x00f8, B:41:0x00fe, B:43:0x0113, B:45:0x0119, B:47:0x0126, B:50:0x013f, B:52:0x014c, B:55:0x0156, B:57:0x015a, B:59:0x015e, B:60:0x0163, B:62:0x017a, B:42:0x0109, B:20:0x0076, B:22:0x007c), top: B:67:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f A[Catch: all -> 0x0191, TryCatch #0 {all -> 0x0191, blocks: (B:15:0x0066, B:23:0x007e, B:25:0x0087, B:27:0x008d, B:28:0x008f, B:30:0x0096, B:31:0x009b, B:33:0x009f, B:34:0x00a4, B:36:0x00a8, B:37:0x00c6, B:39:0x00f8, B:41:0x00fe, B:43:0x0113, B:45:0x0119, B:47:0x0126, B:50:0x013f, B:52:0x014c, B:55:0x0156, B:57:0x015a, B:59:0x015e, B:60:0x0163, B:62:0x017a, B:42:0x0109, B:20:0x0076, B:22:0x007c), top: B:67:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8 A[Catch: all -> 0x0191, TryCatch #0 {all -> 0x0191, blocks: (B:15:0x0066, B:23:0x007e, B:25:0x0087, B:27:0x008d, B:28:0x008f, B:30:0x0096, B:31:0x009b, B:33:0x009f, B:34:0x00a4, B:36:0x00a8, B:37:0x00c6, B:39:0x00f8, B:41:0x00fe, B:43:0x0113, B:45:0x0119, B:47:0x0126, B:50:0x013f, B:52:0x014c, B:55:0x0156, B:57:0x015a, B:59:0x015e, B:60:0x0163, B:62:0x017a, B:42:0x0109, B:20:0x0076, B:22:0x007c), top: B:67:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0109 A[Catch: all -> 0x0191, TryCatch #0 {all -> 0x0191, blocks: (B:15:0x0066, B:23:0x007e, B:25:0x0087, B:27:0x008d, B:28:0x008f, B:30:0x0096, B:31:0x009b, B:33:0x009f, B:34:0x00a4, B:36:0x00a8, B:37:0x00c6, B:39:0x00f8, B:41:0x00fe, B:43:0x0113, B:45:0x0119, B:47:0x0126, B:50:0x013f, B:52:0x014c, B:55:0x0156, B:57:0x015a, B:59:0x015e, B:60:0x0163, B:62:0x017a, B:42:0x0109, B:20:0x0076, B:22:0x007c), top: B:67:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0119 A[Catch: all -> 0x0191, TryCatch #0 {all -> 0x0191, blocks: (B:15:0x0066, B:23:0x007e, B:25:0x0087, B:27:0x008d, B:28:0x008f, B:30:0x0096, B:31:0x009b, B:33:0x009f, B:34:0x00a4, B:36:0x00a8, B:37:0x00c6, B:39:0x00f8, B:41:0x00fe, B:43:0x0113, B:45:0x0119, B:47:0x0126, B:50:0x013f, B:52:0x014c, B:55:0x0156, B:57:0x015a, B:59:0x015e, B:60:0x0163, B:62:0x017a, B:42:0x0109, B:20:0x0076, B:22:0x007c), top: B:67:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0126 A[Catch: all -> 0x0191, TryCatch #0 {all -> 0x0191, blocks: (B:15:0x0066, B:23:0x007e, B:25:0x0087, B:27:0x008d, B:28:0x008f, B:30:0x0096, B:31:0x009b, B:33:0x009f, B:34:0x00a4, B:36:0x00a8, B:37:0x00c6, B:39:0x00f8, B:41:0x00fe, B:43:0x0113, B:45:0x0119, B:47:0x0126, B:50:0x013f, B:52:0x014c, B:55:0x0156, B:57:0x015a, B:59:0x015e, B:60:0x0163, B:62:0x017a, B:42:0x0109, B:20:0x0076, B:22:0x007c), top: B:67:0x0066 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C150N.run():void");
    }

    public C150N(DoActionManager doActionManager, JSONObject jSONObject, String str, String str2, String str3, JSONObject jSONObject2, IDoActionRequestCallback iDoActionRequestCallback, String str4) {
        this.h = doActionManager;
        this.a = jSONObject;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = jSONObject2;
        this.f = iDoActionRequestCallback;
        this.g = str4;
    }
}
