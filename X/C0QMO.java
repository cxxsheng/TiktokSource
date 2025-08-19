package X;

import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.ui.fragment.ChoosePhotoFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;

/* renamed from: X.0QMO, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0QMO extends ChoosePhotoFragment {
    @Override // com.ss.android.ugc.aweme.album.ui.fragment.ChoosePhotoFragment, com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/album/ui/fragment/ChoosePhotoBottomTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.ChoosePhotoFragment, com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChoosePhotoBottomTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.C = R.drawable.__res_0x7f080a9e;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.ggv);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.color.__res_0x7f061c2c);
        }
    }
}
