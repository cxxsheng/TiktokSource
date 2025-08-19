package X;

import com.minigame.merge.miniapphost.ubasicbase.stark.download.impl.ADownloadTask;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C494910JMg {
    public static ADownloadTask LIZ(C535910KtG downloadAdapter, String key, String downloadType, String str, List list, List list2) {
        Intrinsics.checkNotNullParameter(downloadAdapter, "downloadAdapter");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(downloadType, "downloadType");
        return new ADownloadTask(downloadAdapter, key, downloadType, str, list, list2, null);
    }
}
