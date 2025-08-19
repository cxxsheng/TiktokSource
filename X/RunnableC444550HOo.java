package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.push.sdk.HonorPushCallback;
import com.hihonor.push.sdk.HonorPushClient;
import com.honor.HonorPushAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC444550HOo implements Runnable {
    public CallbackRunnable _d_p;
    public final Context a;
    public final int b = HonorPushAdapter.getHonorPush();
    public final String c;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (TextUtils.isEmpty(this.c)) {
                HonorPushClient.getInstance().getPushToken(new HonorPushCallback<String>() { // from class: X.0HOp
                    @Override // com.hihonor.push.sdk.HonorPushCallback
                    public final void onSuccess(String str) {
                        String str2 = str;
                        if (TextUtils.isEmpty(str2)) {
                            C0HZA.LJ("HonorPush", "get honor token is null");
                            RunnableC444550HOo runnableC444550HOo = this.LIZ;
                            runnableC444550HOo.getClass();
                            C0HZ3.LJIIZILJ().LJIJ(runnableC444550HOo.b, 102, GeckoXAdapter.INVALID_BUCKET_ID, "token is empty");
                            return;
                        }
                        RunnableC444550HOo runnableC444550HOo2 = this.LIZ;
                        runnableC444550HOo2.getClass();
                        C0HZ3.LJIJJ().LJ(runnableC444550HOo2.b, runnableC444550HOo2.a, str2);
                    }

                    @Override // com.hihonor.push.sdk.HonorPushCallback
                    public final void onFailure(int i, String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("get honor error,errorCode:");
                        sb.append(i);
                        sb.append(" errorString:");
                        sb.append(str);
                        C0HZA.LJ("HonorPush", StringBuilderCache.release(sb));
                        RunnableC444550HOo runnableC444550HOo = this.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("");
                        sb2.append(i);
                        String strRelease = StringBuilderCache.release(sb2);
                        runnableC444550HOo.getClass();
                        C0HZ3.LJIIZILJ().LJIJ(runnableC444550HOo.b, 102, strRelease, str);
                    }
                });
            }
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get honor token err: ");
            sb.append(th.getLocalizedMessage());
            sb.append(" stack:");
            sb.append(Log.getStackTraceString(th));
            C0HZA.LJ("HonorPush", StringBuilderCache.release(sb));
            C0HZ3.LJIIZILJ().LJIJ(this.b, 102, GeckoXAdapter.INVALID_BUCKET_ID, th.getLocalizedMessage());
        }
    }

    public RunnableC444550HOo(Context context) {
        this.a = context;
    }

    public RunnableC444550HOo(Context context, String str) {
        this.a = context;
        this.c = str;
    }
}
