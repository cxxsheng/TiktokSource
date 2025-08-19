package X;

import com.bytedance.caijing.sdk.infra.base.api.env.INetEnv;
import com.ss.android.ugc.aweme.local_test.LocalTest;

/* renamed from: X.12DU, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12DU implements INetEnv {
    public static final C12DU a = new C12DU();

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.INetEnv
    public final String getEnvChannel() {
        isBoe();
        isPpe();
        return null;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.INetEnv
    public final boolean isBoe() {
        LocalTest.get().enableBoe();
        return false;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.INetEnv
    public final boolean isPpe() {
        LocalTest.get().enablePpe();
        return false;
    }
}
