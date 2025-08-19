package X;

import android.app.Activity;
import android.os.Build;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I6C, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I6C implements InterfaceC315720CJb<LinkCheckResult>, InterfaceC315710CJa<LinkCheckResult> {
    public static final TokenCert LIZLLL = TokenCert.Companion.with("bpea-androidpermissionchecker_request_permission");
    public final C1I66 LIZ;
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
        TokenCert tokenCert = LIZLLL;
        final Activity activityLIZ = C1295704vQ.LIZ(this.LIZ.LIZ);
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = null;
        if (activityLIZ == null) {
            InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa2 = this.LIZJ;
            if (interfaceC315710CJa2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consumer");
            } else {
                interfaceC315710CJa = interfaceC315710CJa2;
            }
            C1I66 c1i66 = this.LIZ;
            interfaceC315710CJa.LIZ(new BaseCheckException(c1i66.LIZJ, c1i66.LIZIZ, BaseCheckException.CheckType.AndroidPermission, "context is not Activity"));
            return;
        }
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        C21244117y8 c21244117y8 = new C21244117y8(activityLIZ);
        c21244117y8.LIZLLL = new Runnable() { // from class: X.1EAZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (Intrinsics.areEqual("SO-04J", Build.MODEL)) {
                    activityLIZ.recreate();
                }
            }
        };
        InterfaceC1774330wAG interfaceC1774330wAG = new InterfaceC1774330wAG() { // from class: X.1I6H
            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa3 = this.LIZ.LIZJ;
                if (interfaceC315710CJa3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consumer");
                    interfaceC315710CJa3 = null;
                }
                interfaceC315710CJa3.onResult(null);
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... permissions) {
                boolean z;
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa3 = this.LIZ.LIZJ;
                if (interfaceC315710CJa3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consumer");
                    interfaceC315710CJa3 = null;
                }
                C1I66 c1i662 = this.LIZ.LIZ;
                interfaceC315710CJa3.LIZ(new BaseCheckException(c1i662.LIZJ, c1i662.LIZIZ, BaseCheckException.CheckType.AndroidPermission, "android permission denied."));
                boolean z2 = false;
                if (ArraysKt___ArraysKt.contains(permissions, "android.permission.RECORD_AUDIO")) {
                    z = true;
                } else {
                    z = false;
                }
                if (ArraysKt___ArraysKt.contains(permissions, "android.permission.CAMERA")) {
                    z2 = true;
                }
                int i = this.LIZ.LIZ.LIZJ;
                if (i == 1) {
                    if (z) {
                        if (z2) {
                            ToastUtil.centerToast(R.string.__res_0x7f119af0);
                            return;
                        }
                    } else if (z2) {
                        ToastUtil.centerToast(R.string.__res_0x7f119b0d);
                        return;
                    } else if (!z) {
                        return;
                    }
                    ToastUtil.centerToast(R.string.__res_0x7f119af3);
                    return;
                }
                if (i != 2 || !z) {
                    return;
                }
                ToastUtil.centerToast(R.string.__res_0x7f119af2);
            }
        };
        InterfaceC2273451Drw interfaceC2273451Drw = new InterfaceC2273451Drw() { // from class: X.1I6B
            @Override // X.InterfaceC2273451Drw
            public final void LIZ() {
                InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa3 = this.LIZ.LIZJ;
                if (interfaceC315710CJa3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consumer");
                    interfaceC315710CJa3 = null;
                }
                C1I66 c1i662 = this.LIZ.LIZ;
                interfaceC315710CJa3.LIZ(new BaseCheckException(c1i662.LIZJ, c1i662.LIZIZ, BaseCheckException.CheckType.AndroidPermission, "android permission denied and go to settings."));
            }
        };
        boolean z = true;
        if (this.LIZ.LIZJ != 1 || !((Boolean) C0Q6Z.LJI.getValue(null, C0Q6Z.LIZ[5])).booleanValue()) {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.RECORD_AUDIO");
        if (z) {
            arrayList.add("android.permission.CAMERA");
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        c21244117y8.LIZIZ(interfaceC1774330wAG, interfaceC2273451Drw, tokenCert, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public C1I6C(C1I66 createConfig, InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        Intrinsics.checkNotNullParameter(createConfig, "createConfig");
        this.LIZ = createConfig;
        this.LIZIZ = interfaceC315720CJb;
    }
}
