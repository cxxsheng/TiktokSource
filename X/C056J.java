package X;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.056J, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C056J extends C04YA implements InterfaceC819210Vy8 {
    public static final /* synthetic */ int d = 0;
    public C056L c;

    @Override // X.InterfaceC819210Vy8
    public final void finish() {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcastgame/qrcode/LiveQRCodeInteractFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveQRCodeInteractFragment";
    }

    @Override // X.InterfaceC819210Vy8
    public final boolean onBackPressed() {
        this.c = null;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC819210Vy8
    public final Bundle Fn(Bundle bundle) {
        C056L c056l;
        boolean zLIZIZ;
        C056L c056l2;
        String string = bundle.getString("cmd");
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != 1011794791) {
                if (iHashCode == 1879027258 && string.equals("onScanFail") && (c056l2 = this.c) != null) {
                    zLIZIZ = c056l2.LIZ(bundle.getInt("onScanErrorCode"));
                } else {
                    return null;
                }
            } else if (string.equals("onScanSuccess") && (c056l = this.c) != null) {
                zLIZIZ = c056l.LIZIZ(bundle.getString("onScanResult"));
            } else {
                return null;
            }
            if (zLIZIZ) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("cmd", "continueScan");
                return bundle2;
            }
            return null;
        }
        return null;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.anp), new ACListenerS40S0100000_2(this, 296));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d408d, viewGroup, false);
    }
}
