package X;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.bytedance.ies.ui_for_d.view.adapter.ProfileNaviEditorEmotionListAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.view.editor.ProfileNaviViewPagerFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AaZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186241AaZ extends ProfileNaviViewPagerFragment implements C0QT4 {
    public static final /* synthetic */ int g = 0;
    public Map<Integer, View> e = new LinkedHashMap();
    public ProfileNaviTab f;

    @Override // com.ss.android.ugc.aweme.view.editor.ProfileNaviViewPagerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ui_for_d/view/editor/ProfileNaviEditorEmotionFragment";
    }

    @Override // com.ss.android.ugc.aweme.view.editor.ProfileNaviViewPagerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProfileNaviEditorEmotionFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.clear();
    }

    @Override // com.ss.android.ugc.aweme.view.editor.ProfileNaviViewPagerFragment
    public final void initData() {
        ProfileNaviTab profileNaviTab;
        Bundle arguments = getArguments();
        if (arguments != null) {
            profileNaviTab = (ProfileNaviTab) arguments.getParcelable("tab");
        } else {
            profileNaviTab = null;
        }
        this.f = profileNaviTab;
    }

    @Override // com.ss.android.ugc.aweme.view.editor.ProfileNaviViewPagerFragment
    public final void uV() {
        ArrayList<InterfaceC2187131Ac0> children;
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.e).get(Integer.valueOf(R.id.uzw));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uzw)) != null) {
                this.e.put(Integer.valueOf(R.id.uzw), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int iLIZ = (int) C0R3Y.LIZ(11.0f);
        recyclerView.setPadding(iLIZ, 0, iLIZ, 0);
        ProfileNaviTab profileNaviTab = this.f;
        if (profileNaviTab != null && (children = profileNaviTab.getChildren()) != null && !children.isEmpty()) {
            ArrayList<InterfaceC2186311Aag> effects = profileNaviTab.getChildren().get(0).getEffects();
            final ArrayList arrayList = new ArrayList();
            Iterator<InterfaceC2186311Aag> it = effects.iterator();
            while (it.hasNext()) {
                InterfaceC2186311Aag next = it.next();
                if (!C2186721AbL.LIZJ(next.LIZ())) {
                    arrayList.add(next);
                }
            }
            GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 2);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.105s
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (i != arrayList.size() + 1 && i != 0) {
                        return 1;
                    }
                    return 2;
                }
            });
            recyclerView.setLayoutManager(gridLayoutManager);
            recyclerView.setAdapter(new ProfileNaviEditorEmotionListAdapter(arrayList, this, this, ((InterfaceC2187131Ac0) CollectionsKt___CollectionsKt.first((List) profileNaviTab.getChildren())).getKey()));
        }
    }

    @Override // X.C0QT4
    public final void zs(InterfaceC2186311Aag emotion, boolean z) {
        Intrinsics.checkNotNullParameter(emotion, "emotion");
        getEditorViewModel().fm1(emotion, z);
    }
}
