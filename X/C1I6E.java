package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.soloktv.permission.BaseCheckException;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I6E, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I6E implements InterfaceC270740AcX<LinkCheckResult>, C1GK7<LinkCheckResult> {
    public static final TokenCert LIZLLL = TokenCert.Companion.with("bpea-androidpermissionchecker_request_permission");
    public final Context LIZ;
    public final InterfaceC270740AcX<LinkCheckResult> LIZIZ;
    public C1GK7<LinkCheckResult> LIZJ;

    @Override // X.C1GK7
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final void LIZJ() {
        C1GK7<LinkCheckResult> c1gk7 = null;
        if (C0Q6W.LLIFFJFJJ() && Build.VERSION.SDK_INT >= 31) {
            PluginProperty<Boolean> pluginProperty = C0C07.LJIILLIIL;
            if (!pluginProperty.LIZ().booleanValue()) {
                TokenCert tokenCert = LIZLLL;
                final Activity activityLIZ = C1295704vQ.LIZ(this.LIZ);
                if (activityLIZ != null) {
                    SettingKey<Boolean> settingKey = C0WW3.LIZ;
                    C21244117y8 c21244117y8 = new C21244117y8(activityLIZ);
                    c21244117y8.LIZLLL = new Runnable() { // from class: X.1EAa
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (Intrinsics.areEqual("SO-04J", Build.MODEL)) {
                                activityLIZ.recreate();
                            }
                        }
                    };
                    InterfaceC1774330wAG interfaceC1774330wAG = new InterfaceC1774330wAG() { // from class: X.1I6K
                        @Override // X.InterfaceC1774330wAG
                        public final void LIZ(String... permissions) {
                            Intrinsics.checkNotNullParameter(permissions, "permissions");
                            ALogger.d("ttlive_link", "skip bluetooth permission denied");
                            C1GK7<LinkCheckResult> c1gk72 = this.LIZ.LIZJ;
                            if (c1gk72 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("consumer");
                                c1gk72 = null;
                            }
                            c1gk72.LIZJ();
                        }

                        @Override // X.InterfaceC1774330wAG
                        public final void LIZJ(String... permissions) {
                            Intrinsics.checkNotNullParameter(permissions, "permissions");
                            ALogger.d("ttlive_link", "check bluetooth permission denied");
                            C1GK7<LinkCheckResult> c1gk72 = this.LIZ.LIZJ;
                            if (c1gk72 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("consumer");
                                c1gk72 = null;
                            }
                            c1gk72.LIZJ();
                        }
                    };
                    InterfaceC2273451Drw interfaceC2273451Drw = new InterfaceC2273451Drw() { // from class: X.1I6N
                        @Override // X.InterfaceC2273451Drw
                        public final void LIZ() {
                            ALogger.d("ttlive_link", "skip bluetooth permission denied and go to settings");
                            C1GK7<LinkCheckResult> c1gk72 = this.LIZ.LIZJ;
                            if (c1gk72 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("consumer");
                                c1gk72 = null;
                            }
                            c1gk72.LIZJ();
                        }
                    };
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("android.permission.BLUETOOTH_CONNECT");
                    String[] strArr = (String[]) arrayList.toArray(new String[0]);
                    c21244117y8.LIZIZ(interfaceC1774330wAG, interfaceC2273451Drw, tokenCert, (String[]) Arrays.copyOf(strArr, strArr.length));
                } else {
                    C1GK7<LinkCheckResult> c1gk72 = this.LIZJ;
                    if (c1gk72 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consumer");
                    } else {
                        c1gk7 = c1gk72;
                    }
                    c1gk7.LIZJ();
                }
                C289910BHu.LJ(pluginProperty, Boolean.TRUE);
                return;
            }
        }
        C1GK7<LinkCheckResult> c1gk73 = this.LIZJ;
        if (c1gk73 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
        } else {
            c1gk7 = c1gk73;
        }
        c1gk7.LIZJ();
    }

    @Override // X.C1GK7
    public final void LIZ(BaseCheckException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        C1GK7<LinkCheckResult> c1gk7 = this.LIZJ;
        if (c1gk7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            c1gk7 = null;
        }
        c1gk7.LIZ(exception);
    }

    @Override // X.InterfaceC270740AcX
    public final void LIZIZ(C1GK7<LinkCheckResult> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZJ = consumer;
        InterfaceC270740AcX<LinkCheckResult> interfaceC270740AcX = this.LIZIZ;
        if (interfaceC270740AcX != null) {
            interfaceC270740AcX.LIZIZ(this);
        } else {
            LIZJ();
        }
    }

    public C1I6E(Context context, InterfaceC270740AcX<LinkCheckResult> interfaceC270740AcX) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = interfaceC270740AcX;
    }
}
