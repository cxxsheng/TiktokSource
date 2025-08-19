package X;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.ies.ui_for_d.view.adapter.ProfileNaviEditorCategoryListAdapter;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.view.editor.ProfileNaviViewPagerFragment;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186321Aah extends ProfileNaviViewPagerFragment implements InterfaceC2186351Aak {
    public static final /* synthetic */ int h = 0;
    public Map<Integer, View> e = new LinkedHashMap();
    public ProfileNaviTab f;
    public RecyclerView.OnScrollListener g;

    @Override // com.ss.android.ugc.aweme.view.editor.ProfileNaviViewPagerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/view/editor/ProfileNaviEditorCategoryFragment";
    }

    @Override // com.ss.android.ugc.aweme.view.editor.ProfileNaviViewPagerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProfileNaviEditorCategoryFragment";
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
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.uzw);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.uzw);
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Tw
                public final int a = 4;

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null && (itemCount = adapter.getItemCount()) > 0 && childAdapterPosition != itemCount) {
                        outRect.top = this.a;
                    }
                }
            });
        }
        getEditorViewModel().getClass();
        if (C2186741AbN.LIZJ != null && this.f != null) {
            RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R.id.uzw);
            if (recyclerView3 != null) {
                ProfileNaviTab profileNaviTab = this.f;
                Intrinsics.checkNotNull(profileNaviTab);
                recyclerView3.setAdapter(new ProfileNaviEditorCategoryListAdapter(profileNaviTab, this, this));
            }
            RecyclerView recyclerView4 = (RecyclerView) _$_findCachedViewById(R.id.uzw);
            ProfileNaviTab profileNaviTab2 = this.f;
            Intrinsics.checkNotNull(profileNaviTab2);
            recyclerView4.setItemViewCacheSize(profileNaviTab2.getChildren().size() + 1);
        }
        RecyclerView.ItemAnimator itemAnimator = ((RecyclerView) _$_findCachedViewById(R.id.uzw)).getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        RecyclerView.OnScrollListener onScrollListener = this.g;
        if (onScrollListener != null) {
            ((RecyclerView) _$_findCachedViewById(R.id.uzw)).addOnScrollListener(onScrollListener);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.e).get(Integer.valueOf(R.id.uzw));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uzw)) != null) {
                this.e.put(Integer.valueOf(R.id.uzw), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        ProfileNaviEditorCategoryListAdapter profileNaviEditorCategoryListAdapter;
        super.setUserVisibleHint(z);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.uzw);
        RecyclerView.Adapter adapter = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof ProfileNaviEditorCategoryListAdapter) && (profileNaviEditorCategoryListAdapter = (ProfileNaviEditorCategoryListAdapter) adapter) != null) {
            profileNaviEditorCategoryListAdapter.d = z;
            if (!z) {
                profileNaviEditorCategoryListAdapter.notifyDataSetChanged();
            }
        }
    }

    @Override // X.InterfaceC2186351Aak
    public final void eI(InterfaceC2187131Ac0 category, C2187081Abv selectedColor, int i) {
        String name;
        String str;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(selectedColor, "selectedColor");
        ProfileNaviTab profileNaviTab = this.f;
        if (profileNaviTab != null) {
            name = profileNaviTab.getName();
        } else {
            name = null;
        }
        if (i == 0 && name != null) {
            String name2 = category.getName();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("third_level_tab_name", name2);
            linkedHashMap.put("second_level_tab_name", name);
            BaseJediViewModel baseJediViewModel = (BaseJediViewModel) this.d.getValue();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            if (((ProfileNaviState) baseJediViewModel.Yk1(fragmentActivityRequireActivity)).isFirstCreate()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            linkedHashMap.put("has_avatar", str);
            EventHelper.LIZ.onEvent("choose_avatar_color", linkedHashMap);
        }
        getEditorViewModel().il1(category, selectedColor);
    }

    @Override // X.InterfaceC2186351Aak
    public final void iD(InterfaceC2186101AaL selectable, boolean z, int i, boolean z2) {
        RecyclerView.Adapter adapter;
        String key;
        String key2;
        Intrinsics.checkNotNullParameter(selectable, "selectable");
        InterfaceC2187131Ac0 category = selectable.getCategory();
        if (category != null && (key2 = category.getKey()) != null) {
            int iHashCode = key2.hashCode();
            if (iHashCode != -1741312354) {
                if (iHashCode != 99151507) {
                    if (iHashCode == 832622730 && key2.equals("makeups")) {
                        ProfileNaviEditorViewModel editorViewModel = getEditorViewModel();
                        FragmentActivity fragmentActivityRequireActivity = requireActivity();
                        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                        editorViewModel.Yk1(fragmentActivityRequireActivity).setLastSelectedMakeupKey(selectable.getKey());
                    }
                } else if (key2.equals("heads")) {
                    ProfileNaviEditorViewModel editorViewModel2 = getEditorViewModel();
                    FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                    editorViewModel2.Yk1(fragmentActivityRequireActivity2).setLastSelectedHeadKey(selectable.getKey());
                }
            } else if (key2.equals("collection")) {
                ProfileNaviEditorViewModel editorViewModel3 = getEditorViewModel();
                FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                editorViewModel3.Yk1(fragmentActivityRequireActivity3).setLastSelectedCollectionKey(selectable.getKey());
            }
        }
        if (!z2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC2187131Ac0 category2 = selectable.getCategory();
            if (category2 == null || (key = category2.getKey()) == null) {
                key = "";
            }
            linkedHashMap.put("asset_category", key);
            linkedHashMap.put("asset_id", selectable.getKey());
            EventHelper.LIZ.onEvent("select_avatar_asset", linkedHashMap);
        }
        getEditorViewModel().fm1(selectable, z2);
        if (z && (adapter = ((RecyclerView) _$_findCachedViewById(R.id.uzw)).getAdapter()) != null) {
            adapter.notifyItemChanged(i);
        }
    }
}
