package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.tasks.When;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHK, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0ZHK extends C900270ZDi implements C0ZIA, InterfaceC872300Y3t, C0ZHO {
    public final Set<C0ZHN> q = new LinkedHashSet();
    public C901330ZHk r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2657t;

    @Override // X.InterfaceC872300Y3t
    public final /* synthetic */ Object getAdapter() {
        return null;
    }

    @Override // X.InterfaceC872300Y3t
    public final /* synthetic */ Fragment getContainerFragment() {
        return null;
    }

    @Override // X.C900270ZDi, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/container/ModulesLifecycleFragment";
    }

    @Override // X.C900270ZDi, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ModulesLifecycleFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        GV();
    }

    public final C901330ZHk HV() {
        C901330ZHk c901330ZHk = this.r;
        if (c901330ZHk != null) {
            return c901330ZHk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
        return null;
    }

    @Override // X.C900270ZDi, X.InterfaceC1176160gbT
    public final void LJJJJI() {
        InterfaceC900300ZDl interfaceC900300ZDl;
        for (C0ZHN c0zhn : this.q) {
            if ((c0zhn instanceof InterfaceC900300ZDl) && (interfaceC900300ZDl = (InterfaceC900300ZDl) c0zhn) != null) {
                interfaceC900300ZDl.LJJJJI();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final void LLLLLL() {
        InterfaceC900300ZDl interfaceC900300ZDl;
        for (C0ZHN c0zhn : this.q) {
            if ((c0zhn instanceof InterfaceC900300ZDl) && (interfaceC900300ZDl = (InterfaceC900300ZDl) c0zhn) != null) {
                interfaceC900300ZDl.LLLLLL();
            }
        }
    }

    @Override // X.InterfaceC872300Y3t
    public final boolean M() {
        if (getLifecycle().getCurrentState() == Lifecycle.State.RESUMED && HV().LIZIZ.getUserVisibleHint()) {
            return true;
        }
        return false;
    }

    public final void GV() {
        C0ZHJ c0zhj;
        if (!this.f2657t) {
            this.f2657t = true;
            Iterator<C0ZHN> it = this.q.iterator();
            while (it.hasNext()) {
                it.next().LJFF();
            }
            for (C0ZHN c0zhn : this.q) {
                if ((c0zhn instanceof C0ZHJ) && (c0zhj = (C0ZHJ) c0zhn) != null) {
                    c0zhj.onDestroy();
                }
            }
        }
    }

    @Override // X.C900270ZDi, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        C0ZHJ c0zhj;
        super.onDestroyView();
        for (C0ZHN c0zhn : this.q) {
            if ((c0zhn instanceof C0ZHJ) && (c0zhj = (C0ZHJ) c0zhn) != null) {
                c0zhj.onDestroyView();
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        C0ZHJ c0zhj;
        super.onPause();
        for (C0ZHN c0zhn : this.q) {
            if ((c0zhn instanceof C0ZHJ) && (c0zhj = (C0ZHJ) c0zhn) != null) {
                c0zhj.onPause();
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        C0ZHJ c0zhj;
        super.onResume();
        for (C0ZHN c0zhn : this.q) {
            if ((c0zhn instanceof C0ZHJ) && (c0zhj = (C0ZHJ) c0zhn) != null) {
                c0zhj.onResume();
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        C0ZHJ c0zhj;
        super.onStart();
        for (C0ZHN c0zhn : this.q) {
            if ((c0zhn instanceof C0ZHJ) && (c0zhj = (C0ZHJ) c0zhn) != null) {
                c0zhj.onStart();
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        C0ZHJ c0zhj;
        super.onStop();
        for (C0ZHN c0zhn : this.q) {
            if ((c0zhn instanceof C0ZHJ) && (c0zhj = (C0ZHJ) c0zhn) != null) {
                c0zhj.onStop();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IV(bundle);
    }

    public void IV(Bundle bundle) {
        Context context;
        C0ZHJ c0zhj;
        FragmentActivity activity = getActivity();
        if (activity == null || (context = getContext()) == null) {
            return;
        }
        this.r = new C901330ZHk(context, this, activity, this, this, this, 1572832);
        Iterator<C0ZHN> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().LJIIJJI(HV());
        }
        for (C0ZHN c0zhn : this.q) {
            if ((c0zhn instanceof C0ZHJ) && (c0zhj = (C0ZHJ) c0zhn) != null) {
                c0zhj.onCreate(bundle);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        String str;
        C0ZHJ c0zhj;
        String str2;
        super.setUserVisibleHint(z);
        String str3 = "";
        if (z) {
            C1169800gRD c1169800gRDLIZ = C1169910gRO.LIZ(getActivity());
            When when = When.SEARCH_RESULT_PAGE_SHOW;
            TabFeedModel tabFeedModel = this.o;
            if (tabFeedModel != null && (str2 = tabFeedModel.tabType) != null) {
                str3 = str2;
            }
            c1169800gRDLIZ.LIZJ(when, new C0ZC8(str3));
        } else {
            C1169800gRD c1169800gRDLIZ2 = C1169910gRO.LIZ(getActivity());
            When when2 = When.SEARCH_RESULT_PAGE_HIDE;
            TabFeedModel tabFeedModel2 = this.o;
            if (tabFeedModel2 != null && (str = tabFeedModel2.tabType) != null) {
                str3 = str;
            }
            c1169800gRDLIZ2.LIZJ(when2, new C0ZC8(str3));
        }
        this.s = z;
        for (C0ZHN c0zhn : this.q) {
            if ((c0zhn instanceof C0ZHJ) && (c0zhj = (C0ZHJ) c0zhn) != null) {
                c0zhj.setUserVisibleHint(z);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C0ZHJ c0zhj;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        for (C0ZHN c0zhn : this.q) {
            if ((c0zhn instanceof C0ZHJ) && (c0zhj = (C0ZHJ) c0zhn) != null) {
                c0zhj.onViewCreated(view, bundle);
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C0ZHJ c0zhj;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        for (C0ZHN c0zhn : this.q) {
            if ((c0zhn instanceof C0ZHJ) && (c0zhj = (C0ZHJ) c0zhn) != null) {
                c0zhj.onCreateView(inflater, viewGroup, bundle);
            }
        }
        return null;
    }
}
