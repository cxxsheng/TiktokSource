package X;

import android.content.Context;
import android.widget.Toast;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.toast.IXQToast;
import com.bytedance.android.xr.utils.XrDebugUtils;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrSuccessSetting;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xMW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820370xMW implements IXQToast, ByteXGenericLifecycleObserver {
    public DmtToast a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestory();
        }
    }

    static {
        new Object() { // from class: X.0xKu
        };
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToast
    public final void LIZJ() {
        DmtToast dmtToast = this.a;
        if (dmtToast != null) {
            dmtToast.cancel();
        }
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToast
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestory() {
        DmtToast dmtToast = this.a;
        if (dmtToast != null) {
            dmtToast.cancel();
        }
        this.a = null;
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToast
    public final void LIZLLL(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (XrDebugUtils.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((Context) null, text, 0));
        }
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToast
    public final void LIZ(String text, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (XrSuccessSetting.LIZ().LJII() == 1 && z2) {
            DmtToast dmtToastMakeNeutralToast = DmtToast.makeNeutralToast((Context) null, text, z ? 1 : 0);
            this.a = dmtToastMakeNeutralToast;
            if (dmtToastMakeNeutralToast != null) {
                dmtToastMakeNeutralToast.show();
            }
        }
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToast
    public final void LIZIZ(Integer num, String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (XrSuccessSetting.LIZ().LJII() == 1 && z) {
            DmtToast dmtToastMakeNeutralToast = DmtToast.makeNeutralToast((Context) null, text, 1);
            this.a = dmtToastMakeNeutralToast;
            if (dmtToastMakeNeutralToast != null) {
                dmtToastMakeNeutralToast.show();
                return;
            }
            return;
        }
        if (num == null) {
            return;
        }
        num.intValue();
    }
}
