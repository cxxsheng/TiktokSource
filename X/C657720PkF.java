package X;

import com.bytedance.android.live.ktv.common.util.KtvCommonConfigParams;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657720PkF {
    public final String LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public C658000Pkh LIZLLL;

    public C657720PkF(String vId, String str, Long l) {
        Intrinsics.checkNotNullParameter(vId, "vId");
        StringBuilder sb = new StringBuilder(KtvCommonConfigParams.LIZ());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("musicPack");
        sb.append(str2);
        sb.append(str2);
        sb.append(vId);
        sb.append(str2);
        Intrinsics.checkNotNullExpressionValue(sb.toString(), "toString(...)");
        this.LIZ = vId;
        this.LIZIZ = str;
        this.LIZJ = l;
        this.LIZLLL = null;
    }
}
