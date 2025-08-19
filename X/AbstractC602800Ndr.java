package X;

import Y.ACListenerS40S0100000_2;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ndr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC602800Ndr extends QPresenter {
    public Integer T() {
        return null;
    }

    public abstract int U();

    public abstract int V();

    public AbstractC602800Ndr(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ImageView imageView = (ImageView) C0NMO.LIZ(getQuery().find(R.id.x8e));
        if (imageView != null) {
            Integer numT = T();
            if (numT != null) {
                imageView.setColorFilter(numT.intValue());
            }
            C333070Cus.LIZLLL(imageView, U(), V(), 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 928));
        }
    }
}
