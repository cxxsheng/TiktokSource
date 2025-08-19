package Y;

import X.C1518730pW0;
import X.C1781390wLe;
import X.C1781420wLh;
import X.C1781430wLi;
import X.InterfaceC1781480wLn;
import X.InterfaceC1781490wLo;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ACListenerS8S1400000_35 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS8S1400000_35 aCListenerS8S1400000_35, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            if (i == -1) {
                final C1781420wLh c1781420wLh = (C1781420wLh) aCListenerS8S1400000_35.l1;
                final FragmentActivity _activity = (FragmentActivity) aCListenerS8S1400000_35.l3;
                Intrinsics.checkNotNullExpressionValue(_activity, "_activity");
                String str = aCListenerS8S1400000_35.s0;
                final Intent intent = (Intent) aCListenerS8S1400000_35.l4;
                c1781420wLh.getClass();
                if (C1518730pW0.LIZ(_activity, str)) {
                    c1781420wLh.zV(intent);
                } else {
                    c1781420wLh.d = new InterfaceC1781480wLn() { // from class: X.0wLj
                        @Override // X.InterfaceC1781480wLn
                        public final void onPermissionGranted() {
                            c1781420wLh.zV(intent);
                        }

                        @Override // X.InterfaceC1781480wLn
                        public final void onPermissionDenied() {
                            C1422730n1A.LIZIZ(_activity, R.string.__res_0x7f113a50);
                            c1781420wLh.vV(null);
                        }
                    };
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(c1781420wLh, new String[]{str}, 1024);
                }
            }
        } else {
            ((C1781420wLh) aCListenerS8S1400000_35.l1).zV((Intent) aCListenerS8S1400000_35.l2);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS8S1400000_35 aCListenerS8S1400000_35, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            if (i == -1) {
                final C1781430wLi c1781430wLi = (C1781430wLi) aCListenerS8S1400000_35.l1;
                final FragmentActivity _activity = (FragmentActivity) aCListenerS8S1400000_35.l3;
                Intrinsics.checkNotNullExpressionValue(_activity, "_activity");
                String str = aCListenerS8S1400000_35.s0;
                final Intent intent = (Intent) aCListenerS8S1400000_35.l4;
                c1781430wLi.getClass();
                if (C1518730pW0.LIZ(_activity, str)) {
                    c1781430wLi.xV(intent);
                } else {
                    c1781430wLi.d = new InterfaceC1781490wLo() { // from class: X.0wLk
                        @Override // X.InterfaceC1781490wLo
                        public final void onPermissionGranted() {
                            c1781430wLi.xV(intent);
                        }

                        @Override // X.InterfaceC1781490wLo
                        public final void onPermissionDenied() {
                            C1422730n1A.LIZIZ(_activity, R.string.__res_0x7f113a50);
                            c1781430wLi.vV(null);
                        }
                    };
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(c1781430wLi, new String[]{str}, 1024);
                }
            }
        } else {
            ((C1781430wLi) aCListenerS8S1400000_35.l1).xV((Intent) aCListenerS8S1400000_35.l2);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$2(ACListenerS8S1400000_35 aCListenerS8S1400000_35, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            if (i == -1) {
                final C1781390wLe c1781390wLe = (C1781390wLe) aCListenerS8S1400000_35.l1;
                final FragmentActivity fragmentActivity = (FragmentActivity) aCListenerS8S1400000_35.l3;
                String str = aCListenerS8S1400000_35.s0;
                final Intent intent = (Intent) aCListenerS8S1400000_35.l4;
                c1781390wLe.getClass();
                if (EzPermission.isAllGranted(fragmentActivity, str)) {
                    c1781390wLe.zV(intent);
                } else {
                    EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(fragmentActivity, TokenCert.Companion.with("bpea-crossplatform_upload_request_permission"));
                    ezPermissionRequestBuilderWith.permissions(str);
                    ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0wLP
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z, List<String> list, List<String> list2) {
                            Intrinsics.checkNotNullParameter(list, "<unused var>");
                            Intrinsics.checkNotNullParameter(list2, "<unused var>");
                            if (z) {
                                c1781390wLe.zV(intent);
                            } else {
                                DuxToast.showText(fragmentActivity, R.string.__res_0x7f113a50);
                                c1781390wLe.vV(null);
                            }
                        }
                    });
                }
            }
        } else {
            ((C1781390wLe) aCListenerS8S1400000_35.l1).zV((Intent) aCListenerS8S1400000_35.l2);
        }
        dialogInterface.dismiss();
    }

    public ACListenerS8S1400000_35(Object obj, Object obj2, Object obj3, String str, Object obj4, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
        this.s0 = str;
        this.l4 = obj4;
    }
}
