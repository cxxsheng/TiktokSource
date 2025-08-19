package X;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("douyin_gray_master_switch")
/* renamed from: X.01Kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C358401Kp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Kq
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("douyin_gray_master_switch", "com/ss/android/ugc/aweme/globalgray/GrayMasterSwitchSettings", "ExpGroup2", false));
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
