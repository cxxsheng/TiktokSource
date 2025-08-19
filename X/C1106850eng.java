package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106850eng implements InterfaceC1107740ep7 {
    public final Keva LIZ;

    public C1106850eng() {
        this(0);
    }

    public /* synthetic */ C1106850eng(int i) {
        this("CampaignDefaultRepo");
    }

    @Override // X.InterfaceC1107740ep7
    public final C1106850eng LIZ(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        return new C1106850eng(repoName);
    }

    @Override // X.InterfaceC1107870epK
    public final void LIZIZ(String pendantIdAndStyle) {
        Intrinsics.checkNotNullParameter(pendantIdAndStyle, "pendantIdAndStyle");
        this.LIZ.storeString("pendant_id_and_timer_style", pendantIdAndStyle);
    }

    @Override // X.InterfaceC1107740ep7
    public final long getLong(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.getLong(key, 0L);
    }

    public C1106850eng(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        this.LIZ = Keva.getRepo(repoName);
    }

    @Override // X.InterfaceC1107740ep7
    public final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.LIZ.getString(key, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.InterfaceC1107740ep7
    public final boolean getBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.getBoolean(key, z);
    }

    @Override // X.InterfaceC1107740ep7
    public final void putBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.storeBoolean(key, z);
    }

    @Override // X.InterfaceC1107740ep7
    public final void putLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.storeLong(key, j);
    }
}
