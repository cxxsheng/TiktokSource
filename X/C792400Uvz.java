package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uvz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792400Uvz implements C18Y0 {
    public final Keva LIZ;

    @Override // X.C18Y0
    public final void apply() {
    }

    @Override // X.C18Y0
    public final void commit() {
    }

    @Override // X.C18Y0
    public final C18Y0 erase(String str) {
        this.LIZ.erase(str);
        return this;
    }

    @Override // X.C18Y0
    public final boolean getBoolean(String str) {
        return this.LIZ.getBoolean(str, false);
    }

    @Override // X.C18Y0
    public final int getInt(String str) {
        return this.LIZ.getInt(str, 0);
    }

    @Override // X.C18Y0
    public final C18Y0 LIZ(int i, String str) {
        this.LIZ.storeInt(str, i);
        return this;
    }

    @Override // X.C18Y0
    public final C18Y0 LIZIZ(long j, String str) {
        this.LIZ.storeLong(str, j);
        return this;
    }

    @Override // X.C18Y0
    public final C18Y0 LIZJ(String str, boolean z) {
        this.LIZ.storeBoolean(str, z);
        return this;
    }

    @Override // X.C18Y0
    public final long getLong(String str, long j) {
        return this.LIZ.getLong(str, j);
    }

    @Override // X.C18Y0
    public final String getString(String str, String str2) {
        return this.LIZ.getString(str, str2);
    }

    @Override // X.C18Y0
    public final C18Y0 storeString(String str, String str2) {
        this.LIZ.storeString(str, str2);
        return this;
    }

    public C792400Uvz(Context context, String repoName, boolean z) {
        Keva repo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        if (z) {
            repo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(context, repoName, 0);
        } else {
            repo = Keva.getRepo(repoName);
        }
        this.LIZ = repo;
    }
}
