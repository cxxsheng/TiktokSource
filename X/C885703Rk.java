package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Rk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C885703Rk implements C0F9P {
    public final Keva LIZ;

    public final String LIZIZ() {
        String string = this.LIZ.getString("tabCache", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public C885703Rk(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        this.LIZ = Keva.getRepo(repoName);
    }

    public final void LIZJ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.storeString("tabCache", value);
    }

    @Override // X.C0F9P
    public final int getInt(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.getInt(key, 0);
    }

    @Override // X.C0F9P
    public final void LIZ(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.storeInt(key, i);
    }
}
