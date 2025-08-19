package X;

import Y.ACListenerS40S0200000_28;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemePanelKt;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348750l5q extends C1351160l9j {
    public DuxImageView i;
    public DuxTextView j;
    public View k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1348750l5q(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.C1351160l9j, com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(C20140813kZ c20140813kZ) {
        DuxTextView duxTextView;
        EntranceParam entranceParam;
        C0YTW.LIZLLL(getView());
        this.i = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n42);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n43);
        this.k = getView();
        EntranceParam entranceParam2 = null;
        if (c20140813kZ != null && c20140813kZ.getAweme() != null && (duxTextView = this.j) != null) {
            C20140813kZ c20140813kZ2 = this.b;
            ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
            if (listenAwemeFragmentVMU != null) {
                entranceParam = listenAwemeFragmentVMU.a;
            } else {
                entranceParam = null;
            }
            duxTextView.setText(ListenAwemePanelKt.LIZ(c20140813kZ2, entranceParam));
            DuxImageView duxImageView = this.i;
            if (duxImageView != null) {
                C20140813kZ c20140813kZ3 = this.b;
                ListenAwemeFragmentVM listenAwemeFragmentVMU2 = U();
                if (listenAwemeFragmentVMU2 != null) {
                    entranceParam2 = listenAwemeFragmentVMU2.a;
                }
                duxImageView.setContentDescription(ListenAwemePanelKt.LIZ(c20140813kZ3, entranceParam2));
            }
        }
        View view = this.k;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0200000_28(this, c20140813kZ, 33));
        }
    }
}
