package X;

import Y.ACallableS1S2200000_12;
import android.content.Context;
import bolts.Task;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KfQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527330KfQ {
    public static void LIZ(Context context, C0LBI shareCoinTaskDownloadListener, String url, String fileName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareCoinTaskDownloadListener, "shareCoinTaskDownloadListener");
        Task.callInBackground(new ACallableS1S2200000_12(context, shareCoinTaskDownloadListener, url, fileName, 1));
    }
}
