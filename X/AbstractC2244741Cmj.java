package X;

import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cmj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2244741Cmj extends AmeBaseFragment {
    public C2244721Cmh c;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/familiar/feed/base/SocialBaseFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SocialBaseFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C2244721Cmh c2244721Cmh = this.c;
        if (c2244721Cmh != null) {
            c2244721Cmh.LIZJ(State.ON_DESTROY, null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C2244721Cmh c2244721Cmh = this.c;
        if (c2244721Cmh != null) {
            c2244721Cmh.LIZJ(State.ON_PAUSE, null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C2244721Cmh c2244721Cmh = this.c;
        if (c2244721Cmh != null) {
            c2244721Cmh.LIZJ(State.ON_RESUME, null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C2244721Cmh c2244721Cmh = this.c;
        if (c2244721Cmh != null) {
            c2244721Cmh.LIZJ(State.ON_START, null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C2244721Cmh c2244721Cmh = this.c;
        if (c2244721Cmh != null) {
            c2244721Cmh.LIZJ(State.ON_STOP, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        C2244721Cmh c2244721Cmh = new C2244721Cmh(new ArrayList());
        this.c = c2244721Cmh;
        c2244721Cmh.LJ = this;
        Iterator it = c2244721Cmh.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC977603lD) it.next()).init(this);
        }
        Iterator it2 = c2244721Cmh.LIZ.iterator();
        while (it2.hasNext()) {
            List components = ((InterfaceC983603mB) it2.next()).getComponents();
            if (!components.isEmpty()) {
                for (Object obj : components) {
                    c2244721Cmh.LIZIZ.put(obj.getClass().getSimpleName(), obj);
                    ((ArrayList) c2244721Cmh.LIZJ).add(obj);
                }
            }
        }
        C2244721Cmh c2244721Cmh2 = this.c;
        if (c2244721Cmh2 != null) {
            c2244721Cmh2.LIZJ(State.BEFORE_SUPER_ON_CREATE, bundle);
        }
        super.onCreate(bundle);
        C2244721Cmh c2244721Cmh3 = this.c;
        if (c2244721Cmh3 != null) {
            c2244721Cmh3.LIZJ(State.ON_CREATE, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C2244721Cmh c2244721Cmh = this.c;
        if (c2244721Cmh != null) {
            Iterator it = ((LinkedHashMap) c2244721Cmh.LIZIZ).entrySet().iterator();
            while (it.hasNext()) {
                C0O4J c0o4j = (C0O4J) ((Map.Entry) it.next()).getValue();
                if (c0o4j instanceof InterfaceC202376140l) {
                    ((InterfaceC202376140l) c0o4j).LJLI(view);
                }
            }
        }
        C2244721Cmh c2244721Cmh2 = this.c;
        if (c2244721Cmh2 != null) {
            c2244721Cmh2.LIZJ(State.BEFORE_SUPER_ON_VIEW_CREATED, bundle);
        }
        super.onViewCreated(view, bundle);
        C2244721Cmh c2244721Cmh3 = this.c;
        if (c2244721Cmh3 != null) {
            c2244721Cmh3.LIZJ(State.ON_VIEW_CREATED, bundle);
        }
    }
}
