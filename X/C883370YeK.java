package X;

import Y.AObjectS159S0100000_21;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.viewmodel.QuestionnaireStatusEnum;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883370YeK extends BaseModule {
    public C0Z12 d;
    public C0Z4H<C898510Z6o> e;
    public C883380YeL f;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onStart() {
        boolean zPush = SceneContextTracker.push(this, "onStart", "business");
        super.onStart();
        SceneContextTracker.pop(zPush);
    }

    public final void J0() {
        C883380YeL c883380YeLI0 = I0();
        if (c883380YeLI0 != null) {
            c883380YeLI0.a.setValue(new C883300YeD(QuestionnaireStatusEnum.UNKNOW, null));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        MutableLiveData<Boolean> mutableLiveData;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        C883380YeL c883380YeLI0 = I0();
        if (c883380YeLI0 != null && (mutableLiveData = c883380YeLI0.b) != null) {
            mutableLiveData.postValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onStop() {
        MutableLiveData<Boolean> mutableLiveData;
        boolean zPush = SceneContextTracker.push(this, "onStop", "business");
        super.onStop();
        SceneContextTracker.pop(zPush);
        C883380YeL c883380YeLI0 = I0();
        if (c883380YeLI0 != null && (mutableLiveData = c883380YeLI0.b) != null) {
            mutableLiveData.postValue(Boolean.FALSE);
        }
    }

    public final C883380YeL I0() {
        C0ZHL c0zhlB0;
        FragmentActivity fragmentActivity;
        if (this.f == null && (c0zhlB0 = B0()) != null && (fragmentActivity = c0zhlB0.LIZJ) != null && !fragmentActivity.isDestroyed()) {
            this.f = (C883380YeL) ViewModelProviders.of(fragmentActivity).get(C883380YeL.class);
        }
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onCreate(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onCreate", "business");
        super.onCreate(bundle);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z12) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z12)) {
            next = null;
        }
        this.d = (C0Z12) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C0Z4H)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof C0Z4H) {
            obj = next2;
        }
        C0Z4H<C898510Z6o> c0z4h = (C0Z4H) obj;
        this.e = c0z4h;
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 391));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        boolean zPush = SceneContextTracker.push(this, "onCreateView", "business");
        super.onCreateView(inflater, viewGroup, bundle);
        SceneContextTracker.pop(zPush);
    }
}
