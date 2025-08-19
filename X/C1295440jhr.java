package X;

import com.ss.android.ugc.aweme.im.sdk.chat.preload.list.BaseSessionListPreloadTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jhr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295440jhr {
    public static void LIZ(String targetStatus, boolean z) {
        Intrinsics.checkNotNullParameter(targetStatus, "targetStatus");
        if (z) {
            BaseSessionListPreloadTask.b = targetStatus;
        } else {
            if (!Intrinsics.areEqual(BaseSessionListPreloadTask.b, "init")) {
                return;
            }
            BaseSessionListPreloadTask.b = targetStatus;
        }
    }
}
