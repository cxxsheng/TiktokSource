package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.ab.BaseThreadConfig;
import com.vivo.push.BuildConfig;

@ABKey("warm_main_thread_config")
/* renamed from: X.07jc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1986907jc extends BaseThreadConfig {
    public static final C1986907jc LJIIIIZZ = new C1986907jc();

    @Override // com.ss.android.ugc.aweme.ab.BaseThreadConfig
    public final C1986707ja LIZ() {
        return C1986607jZ.LIZ(ABManager.getInstance().getIntValue(true, "warm_main_thread_config", 31744, BuildConfig.VERSION_CODE));
    }
}
