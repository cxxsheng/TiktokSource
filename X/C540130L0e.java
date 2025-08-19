package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540130L0e extends Fragment implements SceneInterface {
    public String c;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/annie/pro/ui/AnnieProFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnnieProFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        BulletCardView bulletCardView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("relative_path");
        } else {
            string = null;
        }
        this.c = string;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.bytedance.annie.pro.ui.AnnieProActivity");
        Uri realUri = Uri.parse(((ActivityC540110L0c) activity).a);
        String str = this.c;
        if (str != null) {
            Intrinsics.checkNotNullExpressionValue(realUri, "realUri");
            realUri = C601502Gc.LIZIZ(realUri, "start_page", str);
        }
        View viewInflate = inflater.inflate(R.layout.__res_0x7f0d1eed, (ViewGroup) null);
        if (viewInflate != null && (bulletCardView = (BulletCardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ayn)) != null) {
            Intrinsics.checkNotNullExpressionValue(realUri, "realUri");
            IBulletContainer.DefaultImpls.loadUri$default(bulletCardView, realUri, null, null, 6, null);
        }
        return viewInflate;
    }
}
