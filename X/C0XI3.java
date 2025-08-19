package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.ml.video.panel.ISwitchEpisodeChildPanel;
import com.ss.android.ugc.aweme.ml.video.panel.model.AlbumQModel;
import com.ss.android.ugc.aweme.ml.video.panel.uimodule.PanelListRootModule;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0XI3, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XI3 extends ISwitchEpisodeChildPanel implements SceneInterface {
    public final QUIManager e = new QUIManager();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ml/video/panel/EpisodeListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EpisodeListFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        this.e.unbind(PanelListRootModule.class);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        AlbumQModel albumQModel;
        super.onResume();
        Bundle arguments = getArguments();
        if (arguments != null && (albumQModel = (AlbumQModel) arguments.getParcelable("q_album_params")) != null) {
            this.e.bind(PanelListRootModule.class, albumQModel);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.e;
        PanelListRootModule panelListRootModule = new PanelListRootModule();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(panelListRootModule, contextRequireContext, this);
        return this.e.rootView();
    }
}
