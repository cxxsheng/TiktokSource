package X;

import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.shopping.store.tabkit.TabKitTabFragment;
import com.bytedance.android.shopping.store.tabkit.mixframe.ECTabKitMixFrameModule;
import com.bytedance.android.shopping.store.tabkit.mixframe.impl.ECTabKitMixFrameBaseImpl;
import com.bytedance.android.shopping.store.tabkit.mixframe.impl.ECTabKitMixFrameFollowImpl;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0NLA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NLA extends TabKitTabFragment implements QViewModelOwner {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1828m = 0;
    public final QUIManager f = new QUIManager();
    public View g;
    public C0NLB h;
    public boolean j;
    public boolean k;
    public boolean l;

    @Override // com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/tabkit/mixframe/TabKitMixFrameTabFragment";
    }

    @Override // com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TabKitMixFrameTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        C0NLB c0nlb = this.h;
        if (c0nlb != null) {
            c0nlb.destroy();
        }
        this.f.unbind(ECTabKitMixFrameModule.class);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String bizTag;
        C0NLB eCTabKitMixFrameBaseImpl;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i = arguments.getInt("tab_id");
            if (uH().e == null || (bizTag = uH().hl1().getBizTag()) == null) {
                bizTag = "";
            }
            String key = bizTag + '_' + i;
            C0NLB.LIZ.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            if (Intrinsics.areEqual(key, "follow_shop_page_2")) {
                eCTabKitMixFrameBaseImpl = new ECTabKitMixFrameFollowImpl(this);
            } else {
                eCTabKitMixFrameBaseImpl = new ECTabKitMixFrameBaseImpl(this);
            }
            this.h = eCTabKitMixFrameBaseImpl;
            eCTabKitMixFrameBaseImpl.init();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C0NLB c0nlb;
        View viewLIZ;
        List<QIPresenter> listLIZIZ;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.g == null && (c0nlb = this.h) != null && (viewLIZ = c0nlb.LIZ()) != null) {
            C0NLB c0nlb2 = this.h;
            if (c0nlb2 != null) {
                listLIZIZ = c0nlb2.LIZIZ(viewLIZ);
            } else {
                listLIZIZ = null;
            }
            ECTabKitMixFrameModule eCTabKitMixFrameModule = new ECTabKitMixFrameModule(viewLIZ, listLIZIZ);
            this.f.setFragment(this);
            QUIManager qUIManager = this.f;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            qUIManager.init((QUIModule) eCTabKitMixFrameModule, contextRequireContext, true);
            this.g = this.f.rootView();
            this.f.bind(ECTabKitMixFrameModule.class, null);
        }
        uH().k.observe(getViewLifecycleOwner(), new AObjectS152S0100000_14(this, 274));
        return this.g;
    }
}
