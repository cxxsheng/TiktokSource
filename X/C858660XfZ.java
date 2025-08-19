package X;

import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XfZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858660XfZ {
    public final TokenEnum LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ;

    public final C1315910kEs LIZJ() {
        return new C1315910kEs(this.LIZ.getValue(), this.LIZIZ, this.LIZJ);
    }

    public C858660XfZ(TokenEnum tokenEnum) {
        Intrinsics.checkNotNullParameter(tokenEnum, "tokenEnum");
        this.LIZ = tokenEnum;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
    }

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ.put(key, value);
    }

    public final void LIZIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZJ.put(key, value);
    }
}
