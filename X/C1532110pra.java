package X;

import com.bytedance.ies.ugc.aweme.poi.toolkit.res.ResLoader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532110pra {
    public final String LIZ;

    public C1532110pra(String cdnUrl) {
        Intrinsics.checkNotNullParameter(cdnUrl, "cdnUrl");
        this.LIZ = cdnUrl;
    }

    public final ResLoader LIZ(String resPath) {
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        return new ResLoader(this.LIZ, resPath);
    }
}
