package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.player.player.PageContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AmZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2193681AmZ extends MDBaseFragment {
    public boolean n;
    public final C2193701Amb o;

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void CV() {
        this.n = true;
    }

    public void HV() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/minilunaplayer/views/lyrics/longlyrics/BaseDelegateFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseDelegateFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final boolean wV() {
        return this.n;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC2193681AmZ() {
        this(Page.Null);
        Page.Companion.getClass();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.o.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.o.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.o.onPause();
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.o.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.o.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.o.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.o.onActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        this.o.onSaveInstanceState(outState);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        this.o.onViewStateRestored(bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2193681AmZ(Page page) {
        super(page);
        Intrinsics.checkNotNullParameter(page, "page");
        this.n = true;
        this.o = new C2193701Amb();
    }

    public final void GV(InterfaceC2193721Amd delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        C2193701Amb c2193701Amb = this.o;
        c2193701Amb.getClass();
        if (!c2193701Amb.LIZ.contains(delegate)) {
            c2193701Amb.LIZ.add(delegate);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        PageContext pageContext;
        Bundle arguments = getArguments();
        if (arguments != null) {
            pageContext = (PageContext) arguments.getParcelable("EXTRA_KEY_PAGE_CONTEXT");
        } else {
            pageContext = null;
        }
        this.e = pageContext;
        HV();
        super.onCreate(bundle);
        this.o.onCreate(bundle);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.o.onViewCreated(view, bundle);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = this.o.onCreateView(inflater, viewGroup, bundle);
        if (viewOnCreateView == null) {
            return super.onCreateView(inflater, viewGroup, bundle);
        }
        return viewOnCreateView;
    }
}
