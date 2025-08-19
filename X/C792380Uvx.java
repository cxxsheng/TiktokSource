package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uvx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792380Uvx extends AbstractC792390Uvy {
    public final Keva LIZ;

    public C792380Uvx(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        this.LIZ = Keva.getRepo(repoName);
    }
}
