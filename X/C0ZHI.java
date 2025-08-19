package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHI, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0ZHI<CONFIG extends PageConfig> extends Fragment implements SceneInterface {
    public final C874120YAt c = new C874120YAt();
    public CONFIG d;
    public C0ZHL e;
    public boolean f;

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/page/ModuleFragment";
    }

    public String getSceneSimpleName() {
        return "ModuleFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        C0ZHJ c0zhj;
        super.onDestroyView();
        for (IModule iModule : this.c.LIZIZ()) {
            if ((iModule instanceof C0ZHJ) && (c0zhj = (C0ZHJ) iModule) != null) {
                c0zhj.onDestroyView();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        C0ZHJ c0zhj;
        super.onPause();
        for (IModule iModule : this.c.LIZIZ()) {
            if ((iModule instanceof C0ZHJ) && (c0zhj = (C0ZHJ) iModule) != null) {
                c0zhj.onPause();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        C0ZHJ c0zhj;
        super.onResume();
        for (IModule iModule : this.c.LIZIZ()) {
            if ((iModule instanceof C0ZHJ) && (c0zhj = (C0ZHJ) iModule) != null) {
                c0zhj.onResume();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        C0ZHJ c0zhj;
        super.onStart();
        for (IModule iModule : this.c.LIZIZ()) {
            if ((iModule instanceof C0ZHJ) && (c0zhj = (C0ZHJ) iModule) != null) {
                c0zhj.onStart();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        C0ZHJ c0zhj;
        super.onStop();
        for (IModule iModule : this.c.LIZIZ()) {
            if ((iModule instanceof C0ZHJ) && (c0zhj = (C0ZHJ) iModule) != null) {
                c0zhj.onStop();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        String str;
        C0ZHJ c0zhj;
        super.onDestroy();
        Iterator<T> it = this.c.LIZIZ().iterator();
        while (it.hasNext()) {
            ((IModule) it.next()).onDetach();
        }
        for (IModule iModule : this.c.LIZIZ()) {
            if ((iModule instanceof C0ZHJ) && (c0zhj = (C0ZHJ) iModule) != null) {
                c0zhj.onDestroy();
            }
        }
        Map<String, Map<String, IModule.IFactory>> map = C0ZHH.LIZ;
        CONFIG config = this.d;
        if (config == null || (str = config.LIZ) == null) {
            str = "";
        }
        C1219810hjs c1219810hjs = (C1219810hjs) ((LinkedHashMap) C0ZHH.LIZIZ).get(str);
        if (c1219810hjs != null) {
            c1219810hjs.LIZ.clear();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        C0ZHJ c0zhj;
        super.onHiddenChanged(z);
        for (IModule iModule : this.c.LIZIZ()) {
            if ((iModule instanceof C0ZHJ) && (c0zhj = (C0ZHJ) iModule) != null) {
                c0zhj.LJ(z);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        C0ZHJ c0zhj;
        super.setUserVisibleHint(z);
        this.f = z;
        for (IModule iModule : this.c.LIZIZ()) {
            if ((iModule instanceof C0ZHJ) && (c0zhj = (C0ZHJ) iModule) != null) {
                c0zhj.setUserVisibleHint(z);
            }
        }
    }

    public final void uV(C0Z2H pageConfig) {
        Intrinsics.checkNotNullParameter(pageConfig, "pageConfig");
        this.d = pageConfig;
        C874120YAt c874120YAt = this.c;
        c874120YAt.getClass();
        Iterator it = ((ArrayList) pageConfig.LIZIZ).iterator();
        while (it.hasNext()) {
            PageConfig.RegisterModuleConfig registerModuleConfig = (PageConfig.RegisterModuleConfig) it.next();
            String moduleType = registerModuleConfig.getModuleType();
            String str = "";
            if (moduleType == null) {
                moduleType = "";
            }
            String moduleId = registerModuleConfig.getModuleId();
            if (moduleId != null) {
                str = moduleId;
            }
            if (!c874120YAt.LIZ.containsKey(moduleType)) {
                Map<String, Map<String, IModule.IFactory>> map = C0ZHH.LIZ;
                IModule iModuleLIZ = C0ZHH.LIZ(pageConfig.LIZ, moduleType, str);
                if (iModuleLIZ != null) {
                    c874120YAt.LIZ.put(moduleType, iModuleLIZ);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        FragmentActivity activity;
        Context context;
        C0ZHJ c0zhj;
        super.onCreate(bundle);
        CONFIG config = this.d;
        if (config != null && (activity = getActivity()) != null && (context = getContext()) != null) {
            if (this.e == null) {
                this.e = new C0ZHL(context, this, activity, this.c, config);
            }
            C0ZHL c0zhl = this.e;
            if (c0zhl != null) {
                int i = 0;
                for (Object obj : this.c.LIZIZ()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ((IModule) obj).u(c0zhl);
                    i = i2;
                }
            }
            for (IModule iModule : this.c.LIZIZ()) {
                if ((iModule instanceof C0ZHJ) && (c0zhj = (C0ZHJ) iModule) != null) {
                    c0zhj.onCreate(bundle);
                }
            }
            C0ZHL c0zhl2 = this.e;
            if (c0zhl2 != null) {
                Iterator<T> it = this.c.LIZIZ().iterator();
                while (it.hasNext()) {
                    ((IModule) it.next()).LLLLLLLZIL(c0zhl2);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C0ZHJ c0zhj;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        for (IModule iModule : this.c.LIZIZ()) {
            if ((iModule instanceof C0ZHJ) && (c0zhj = (C0ZHJ) iModule) != null) {
                c0zhj.onViewCreated(view, bundle);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C0ZHJ c0zhj;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        for (IModule iModule : this.c.LIZIZ()) {
            if ((iModule instanceof C0ZHJ) && (c0zhj = (C0ZHJ) iModule) != null) {
                c0zhj.onCreateView(inflater, viewGroup, bundle);
            }
        }
        return null;
    }
}
