package X;

import Y.AContinuationS663S0100000_12;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.router.AbsOpenResultCallback;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.SessionFailException;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.SessionInterceptException;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.SessionMissException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y7R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849460y7R {
    public static final C16ET LIZ(String url) {
        Intrinsics.checkNotNullParameter(C1726060uuP.LIZ, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        C16ET c16etLIZ = C1726060uuP.LIZ(url, null);
        c16etLIZ.LJFF = "smart_router";
        return c16etLIZ;
    }

    public static final <T> Task<T> LIZJ(C16ET c16et) {
        Intrinsics.checkNotNullParameter(c16et, "<this>");
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        c16et.LJI = new AbsOpenResultCallback(taskCompletionSource) { // from class: X.0y8A
            public final TaskCompletionSource<T> LIZ;

            {
                Intrinsics.checkNotNullParameter(taskCompletionSource, "source");
                this.LIZ = taskCompletionSource;
            }

            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onIntercept(String str) {
                this.LIZ.LIZLLL(new SessionInterceptException(str));
            }

            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onMissed(String str) {
                this.LIZ.LIZLLL(new SessionMissException(str));
            }

            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onActionResult(Object obj) {
                if (obj instanceof Task) {
                    ((Task) obj).continueWith(new AContinuationS663S0100000_12(this.LIZ, 12));
                } else {
                    this.LIZ.trySetResult(obj);
                }
            }

            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onFail(String str, String str2) {
                this.LIZ.LIZLLL(new SessionFailException(str, str2));
            }
        };
        c16et.LIZIZ();
        Task<T> task = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        return task;
    }

    public static final void LIZIZ(C16ET c16et, String entrance) {
        Intrinsics.checkNotNullParameter(c16et, "<this>");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        c16et.LJ("entrance_key", entrance);
    }

    public static final void LIZLLL(C16ET c16et, String str, String str2) {
        Intrinsics.checkNotNullParameter(c16et, "<this>");
        c16et.LIZJ.putExtra("other_uid_key", str);
        c16et.LJ("other_sec_uid_key", str2);
    }
}
