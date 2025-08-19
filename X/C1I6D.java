package X;

import android.app.Activity;
import android.os.Build;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I6D, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I6D implements InterfaceC315720CJb<LinkCheckResult>, InterfaceC315710CJa<LinkCheckResult> {
    public static final TokenCert LIZLLL = TokenCert.Companion.with("bpea-androidpermissionchecker_request_permission");
    public final C1GKM LIZ;
    public final InterfaceC315720CJb<LinkCheckResult> LIZIZ;
    public InterfaceC315710CJa<LinkCheckResult> LIZJ;

    @Override // X.InterfaceC315710CJa
    public final void LIZ(BaseCheckException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = this.LIZJ;
        if (interfaceC315710CJa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            interfaceC315710CJa = null;
        }
        interfaceC315710CJa.LIZ(exception);
    }

    @Override // X.InterfaceC315720CJb
    public final void LIZIZ(InterfaceC315710CJa<LinkCheckResult> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZJ = consumer;
        InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb = this.LIZIZ;
        if (interfaceC315720CJb != null) {
            interfaceC315720CJb.LIZIZ(this);
        } else {
            onResult(null);
        }
    }

    @Override // X.InterfaceC315710CJa
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void onResult(LinkCheckResult linkCheckResult) {
        if (C0Q6W.LLIFFJFJJ() && Build.VERSION.SDK_INT >= 31) {
            PluginProperty<Boolean> pluginProperty = C0C07.LJIILLIIL;
            if (!pluginProperty.LIZ().booleanValue()) {
                TokenCert tokenCert = LIZLLL;
                final Activity activityLIZ = C1295704vQ.LIZ(this.LIZ.LIZ);
                if (activityLIZ != null) {
                    SettingKey<Boolean> settingKey = C0WW3.LIZ;
                    C21244117y8 c21244117y8 = new C21244117y8(activityLIZ);
                    c21244117y8.LIZLLL = new Runnable() { // from class: X.1EAX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (Intrinsics.areEqual("SO-04J", Build.MODEL)) {
                                activityLIZ.recreate();
                            }
                        }
                    };
                    InterfaceC1774330wAG interfaceC1774330wAG = new InterfaceC1774330wAG() { // from class: X.1I6J
                        @Override // X.InterfaceC1774330wAG
                        public final void LIZ(String... permissions) {
                            Intrinsics.checkNotNullParameter(permissions, "permissions");
                            ALogger.d("ttlive_link", "skip bluetooth permission denied");
                            InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = this.LIZ.LIZJ;
                            if (interfaceC315710CJa == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("consumer");
                                interfaceC315710CJa = null;
                            }
                            interfaceC315710CJa.onResult(null);
                        }

                        @Override // X.InterfaceC1774330wAG
                        public final void LIZJ(String... permissions) {
                            Intrinsics.checkNotNullParameter(permissions, "permissions");
                            ALogger.d("ttlive_link", "check bluetooth permission denied");
                            InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = this.LIZ.LIZJ;
                            if (interfaceC315710CJa == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("consumer");
                                interfaceC315710CJa = null;
                            }
                            interfaceC315710CJa.onResult(null);
                        }
                    };
                    InterfaceC2273451Drw interfaceC2273451Drw = new InterfaceC2273451Drw() { // from class: X.1I6M
                        @Override // X.InterfaceC2273451Drw
                        public final void LIZ() {
                            ALogger.d("ttlive_link", "skip bluetooth permission denied and go to settings");
                            InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = this.LIZ.LIZJ;
                            if (interfaceC315710CJa == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("consumer");
                                interfaceC315710CJa = null;
                            }
                            interfaceC315710CJa.onResult(null);
                        }
                    };
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("android.permission.BLUETOOTH_CONNECT");
                    String[] strArr = (String[]) arrayList.toArray(new String[0]);
                    c21244117y8.LIZIZ(interfaceC1774330wAG, interfaceC2273451Drw, tokenCert, (String[]) Arrays.copyOf(strArr, strArr.length));
                } else {
                    InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = this.LIZJ;
                    if (interfaceC315710CJa == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consumer");
                        interfaceC315710CJa = null;
                    }
                    interfaceC315710CJa.onResult(null);
                }
                Boolean bool = Boolean.TRUE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, bool);
                return;
            }
        }
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa2 = this.LIZJ;
        if (interfaceC315710CJa2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            interfaceC315710CJa2 = null;
        }
        interfaceC315710CJa2.onResult(null);
    }

    public C1I6D(C1GKM createConfig, InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        Intrinsics.checkNotNullParameter(createConfig, "createConfig");
        this.LIZ = createConfig;
        this.LIZIZ = interfaceC315720CJb;
    }
}
