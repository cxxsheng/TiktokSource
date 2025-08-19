package X;

import Y.AObserverS238S0100000_4;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.split.module.LandscapeEpiSplitModule;
import com.ss.android.ugc.aweme.ml.video.panel.ISwitchEpisodeParentPanel;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.09Cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2376609Cv extends ISwitchEpisodeParentPanel implements SceneInterface {
    public Function2<? super Aweme, ? super Boolean, Unit> g;
    public Function1<? super String, Unit> h;
    public final QUIManager j = new QUIManager();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/longervideo/landscape/split/fragment/LandscapeLVPlusPanelFragmentV2";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LandscapeLVPlusPanelFragmentV2";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        this.j.unbind(LandscapeEpiSplitModule.class);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        EpisodePanelEnterParams episodePanelEnterParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (episodePanelEnterParams = (EpisodePanelEnterParams) arguments.getParcelable("enter_params")) != null) {
            this.j.bind(LandscapeEpiSplitModule.class, episodePanelEnterParams);
            QLiveData<String> qLiveData = getVm().g;
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            qLiveData.observe(viewLifecycleOwner, new AObserverS238S0100000_4(this, 61));
            QLiveData<String> qLiveData2 = getVm().i;
            LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            qLiveData2.observe(viewLifecycleOwner2, new AObserverS238S0100000_4(this, 62));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.j;
        LandscapeEpiSplitModule landscapeEpiSplitModule = new LandscapeEpiSplitModule();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(landscapeEpiSplitModule, contextRequireContext, this);
        return this.j.rootView();
    }
}
