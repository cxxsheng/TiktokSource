package X;

import android.app.Activity;
import android.os.Build;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I6G, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I6G implements InterfaceC315720CJb<LinkCheckResult> {
    public static final TokenCert LIZIZ = TokenCert.Companion.with("bpea-androidcamerapermissionchecker_request_permission");
    public final C1I68 LIZ;

    public C1I6G(C1I68 createConfig) {
        Intrinsics.checkNotNullParameter(createConfig, "createConfig");
        this.LIZ = createConfig;
    }

    @Override // X.InterfaceC315720CJb
    public final void LIZIZ(final InterfaceC315710CJa<LinkCheckResult> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        TokenCert tokenCert = LIZIZ;
        final Activity activityLIZ = C1295704vQ.LIZ(this.LIZ.LIZ);
        if (activityLIZ != null) {
            SettingKey<Boolean> settingKey = C0WW3.LIZ;
            C21244117y8 c21244117y8 = new C21244117y8(activityLIZ);
            c21244117y8.LIZLLL = new Runnable() { // from class: X.1EAY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (Intrinsics.areEqual("SO-04J", Build.MODEL)) {
                        activityLIZ.recreate();
                    }
                }
            };
            String[] strArr = {"android.permission.CAMERA"};
            c21244117y8.LIZIZ(new InterfaceC1774330wAG() { // from class: X.1I69
                @Override // X.InterfaceC1774330wAG
                public final void LIZJ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    ALogger.i("ttlive_link", "checkAndroidSystemPermission success");
                    consumer.onResult(null);
                }

                @Override // X.InterfaceC1774330wAG
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    ALogger.i("ttlive_link", "checkAndroidSystemPermission failure");
                    InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = consumer;
                    C1I68 c1i68 = this.LIZ;
                    interfaceC315710CJa.LIZ(new BaseCheckException(c1i68.LIZJ, c1i68.LIZIZ, BaseCheckException.CheckType.AndroidPermission, "android permission denied."));
                    if (this.LIZ.LIZLLL) {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119b70));
                    } else {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119b0d));
                    }
                }
            }, new InterfaceC2273451Drw() { // from class: X.1I6A
                @Override // X.InterfaceC2273451Drw
                public final void LIZ() {
                    ALogger.i("ttlive_link", "checkAndroidSystemPermission goToSettings");
                    InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = consumer;
                    C1I68 c1i68 = this.LIZ;
                    interfaceC315710CJa.LIZ(new BaseCheckException(c1i68.LIZJ, c1i68.LIZIZ, BaseCheckException.CheckType.AndroidPermission, "android permission denied and go to settings."));
                }
            }, tokenCert, (String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }
}
