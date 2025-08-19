package X;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C901120ZGp extends TabSearchModuleFeedFragment {
    public boolean C;
    public C891240Yr1 D;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/page/BaseRebuildFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseRebuildFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void setInitialSavedState(Fragment.SavedState savedState) {
        if (savedState != null) {
            this.C = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C0ZH1 c0zh1;
        if (this.C) {
            KeyEventDispatcher.Component activity = getActivity();
            C891240Yr1 c891240Yr1ES = null;
            if ((activity instanceof C0ZH1) && (c0zh1 = (C0ZH1) activity) != null) {
                c891240Yr1ES = c0zh1.eS(String.valueOf(this.y));
            }
            this.D = c891240Yr1ES;
            if (c891240Yr1ES != null) {
                this.r = false;
            }
        }
        super.onCreate(bundle);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        C0ZH1 c0zh1;
        C874120YAt c874120YAt;
        List<IModule> listLIZIZ;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        C891240Yr1 c891240Yr1 = new C891240Yr1();
        C0ZHL c0zhl = this.e;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null && (listLIZIZ = c874120YAt.LIZIZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZIZ) {
                if (obj instanceof C0ZH2) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IModule iModule = (IModule) it.next();
                Intrinsics.checkNotNull(iModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IRebuildModule");
                ((C0ZH2) iModule).q(c891240Yr1);
            }
        }
        KeyEventDispatcher.Component activity = getActivity();
        if ((activity instanceof C0ZH1) && (c0zh1 = (C0ZH1) activity) != null) {
            c0zh1.Hu(String.valueOf(this.y), c891240Yr1);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C0ZHL c0zhl;
        C874120YAt c874120YAt;
        List<IModule> listLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C891240Yr1 c891240Yr1 = this.D;
        if (c891240Yr1 != null && (c0zhl = this.e) != null && (c874120YAt = c0zhl.LIZLLL) != null && (listLIZIZ = c874120YAt.LIZIZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZIZ) {
                if (obj instanceof C0ZH2) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IModule iModule = (IModule) it.next();
                Intrinsics.checkNotNull(iModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IRebuildModule");
                ((C0ZH2) iModule).LLLZIIL(c891240Yr1);
            }
        }
    }
}
