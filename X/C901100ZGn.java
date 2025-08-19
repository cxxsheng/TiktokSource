package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901100ZGn extends TabSearchModuleFeedFragment {
    public static final /* synthetic */ int K = 0;
    public C1068380dnd C;
    public C0Z12 D;
    public C0ZH4 E;
    public InterfaceC899320Z9r F;
    public Aweme G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public Boolean f2656J = Boolean.FALSE;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/ai/specificbiz/bizmodule/content/ui/SearchAiOriginalFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchAiOriginalFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C0ZHI, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1068380dnd c1068380dnd = this.C;
        if (c1068380dnd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleDispatcher");
            c1068380dnd = null;
        }
        c1068380dnd.Yk1(Lifecycle.Event.ON_DESTROY);
        C888000Yln.LIZJ.LIZJ();
    }

    @Override // X.C0ZHI, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        C1068380dnd c1068380dnd = this.C;
        if (c1068380dnd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleDispatcher");
            c1068380dnd = null;
        }
        c1068380dnd.Yk1(Lifecycle.Event.ON_PAUSE);
        super.onPause();
    }

    @Override // X.C0ZHI, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C1068380dnd c1068380dnd = this.C;
        if (c1068380dnd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleDispatcher");
            c1068380dnd = null;
        }
        c1068380dnd.Yk1(Lifecycle.Event.ON_RESUME);
    }

    @Override // X.C0ZHI, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C1068380dnd c1068380dnd = this.C;
        if (c1068380dnd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleDispatcher");
            c1068380dnd = null;
        }
        c1068380dnd.Yk1(Lifecycle.Event.ON_START);
    }

    @Override // X.C0ZHI, androidx.fragment.app.Fragment
    public final void onStop() {
        C1068380dnd c1068380dnd = this.C;
        if (c1068380dnd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleDispatcher");
            c1068380dnd = null;
        }
        c1068380dnd.Yk1(Lifecycle.Event.ON_STOP);
        super.onStop();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        setArguments(null);
        super.onCreate(bundle);
        C888000Yln c888000Yln = C888000Yln.LIZJ;
        c888000Yln.getClass();
        EventBusWrapper.register(c888000Yln);
        c888000Yln.LJ();
        c888000Yln.LIZIZ++;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C1068380dnd c1068380dndLIZ = C0KCU.LIZ(fragmentActivityRequireActivity);
        if (c1068380dndLIZ == null) {
            return;
        }
        this.C = c1068380dndLIZ;
        c1068380dndLIZ.Yk1(Lifecycle.Event.ON_CREATE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttach(android.content.Context r30) {
        /*
            Method dump skipped, instructions count: 1427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C901100ZGn.onAttach(android.content.Context):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C0ZH4 c0zh4;
        InterfaceC899320Z9r interfaceC899320Z9r;
        String authorUid;
        C874120YAt c874120YAt;
        ?? next;
        C874120YAt c874120YAt2;
        Object next2;
        C874120YAt c874120YAt3;
        Object next3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C0ZHL c0zhl = this.e;
        C0Z12 c0z12 = null;
        if (c0zhl != null && (c874120YAt3 = c0zhl.LIZLLL) != null) {
            Iterator it = c874120YAt3.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next3 = it.next();
                    if (next3 instanceof C0ZH4) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            if (!(next3 instanceof C0ZH4)) {
                next3 = null;
            }
            c0zh4 = (C0ZH4) next3;
        } else {
            c0zh4 = null;
        }
        this.E = c0zh4;
        C0ZHL c0zhl2 = this.e;
        if (c0zhl2 != null && (c874120YAt2 = c0zhl2.LIZLLL) != null) {
            Iterator it2 = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2 instanceof InterfaceC899320Z9r) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof InterfaceC899320Z9r)) {
                next2 = null;
            }
            interfaceC899320Z9r = (InterfaceC899320Z9r) next2;
        } else {
            interfaceC899320Z9r = null;
        }
        this.F = interfaceC899320Z9r;
        C0ZHL c0zhl3 = this.e;
        if (c0zhl3 != null && (c874120YAt = c0zhl3.LIZLLL) != null) {
            Iterator it3 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (next instanceof C0Z12) {
                        break;
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            if (next instanceof C0Z12) {
                c0z12 = next;
            }
            c0z12 = c0z12;
        }
        this.D = c0z12;
        if (c0z12 != null) {
            String str = this.H;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            Aweme aweme = this.G;
            if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            String str3 = this.I;
            if (str3 != null) {
                str2 = str3;
            }
            c0z12.c(new HashMap<>(), C1190750gz0.LIZJ(str, authorUid, str2));
        }
    }
}
