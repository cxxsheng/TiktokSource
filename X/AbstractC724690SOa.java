package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS54S0100000_17;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.base.theme.resource.Position;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0SOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC724690SOa<VM extends BaseEditorViewModel> extends ResourcePanelFragment<VM> {
    public Map<Integer, View> j = new LinkedHashMap();
    public final InterfaceC726420SUr k;
    public AnonymousClass0583 l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<Fragment> f2178m;

    public abstract Fragment EV(C724320SMp c724320SMp);

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/ugc/android/editor/components/base/resourcepanel/MultiPagesFragment";
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MultiPagesFragment";
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment
    public final int xV() {
        return R.layout.__res_0x7f0d0f5f;
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public final void _$_clearFindViewByIdCache() {
        this.j.clear();
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        InterfaceC726420SUr interfaceC726420SUr = this.k;
        if (interfaceC726420SUr != null) {
            interfaceC726420SUr.LJ(null);
        }
        super.onDestroy();
    }

    public AbstractC724690SOa() {
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        this.k = C723210SIi.LIZ().LIZ().LIZ;
        this.f2178m = new ArrayList<>();
    }

    public final void BV() {
        String str;
        C0SOS c0sos = this.d;
        if (c0sos != null && this.k != null && (str = c0sos.LIZ) != null && !StringsKt__StringsKt.isBlank(str)) {
            if (Intrinsics.areEqual(str, "text")) {
                ArrayList arrayListLIZIZ = this.k.LIZIZ();
                hideLoadingView();
                CV(arrayListLIZIZ);
            } else {
                this.k.LJ(new InterfaceC2318311Fi6<C724320SMp>(this) { // from class: X.0SOd
                    public final /* synthetic */ AbstractC724690SOa<VM> LIZ;

                    @Override // X.InterfaceC2318311Fi6
                    public final void onStart() {
                        final AbstractC724690SOa<VM> abstractC724690SOa = this.LIZ;
                        abstractC724690SOa._$_findCachedViewById(R.id.pws).setVisibility(0);
                        abstractC724690SOa._$_findCachedViewById(R.id.hu__res_0x7f0a369e).setVisibility(8);
                        abstractC724690SOa._$_findCachedViewById(R.id._4lz_res_0x7f0ac68a).setVisibility(8);
                        AnonymousClass0583 anonymousClass0583 = abstractC724690SOa.l;
                        if (anonymousClass0583 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                            anonymousClass0583 = null;
                        }
                        anonymousClass0583.setVisibility(8);
                        ((ImageView) abstractC724690SOa._$_findCachedViewById(R.id.p8o)).setVisibility(0);
                        LottieCompositionFactory.fromAsset(abstractC724690SOa.getContext(), ThemeStore.LJIIIIZZ().LJ).addListener(new LottieListener() { // from class: X.0SOh
                            @Override // com.airbnb.lottie.LottieListener
                            public final void onResult(Object obj) {
                                LottieComposition lottieComposition = (LottieComposition) obj;
                                LottieAnimationView lottieAnimationView = (LottieAnimationView) abstractC724690SOa._$_findCachedViewById(R.id.p8o);
                                if (lottieAnimationView != null) {
                                    lottieAnimationView.setComposition(lottieComposition);
                                }
                                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) abstractC724690SOa._$_findCachedViewById(R.id.p8o);
                                if (lottieAnimationView2 != null) {
                                    lottieAnimationView2.playAnimation();
                                }
                            }
                        });
                    }

                    {
                        this.LIZ = this;
                    }

                    @Override // X.InterfaceC2318311Fi6
                    public final void onSuccess(List<? extends C724320SMp> dataList) throws Resources.NotFoundException {
                        Intrinsics.checkNotNullParameter(dataList, "dataList");
                        this.LIZ.hideLoadingView();
                        this.LIZ.CV(dataList);
                    }

                    @Override // X.InterfaceC2318311Fi6
                    public final void LIZ(C0SV4 exceptionResult) {
                        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                        this.LIZ.hideLoadingView();
                        AbstractC724690SOa<VM> abstractC724690SOa = this.LIZ;
                        abstractC724690SOa._$_findCachedViewById(R.id.pws).setVisibility(8);
                        abstractC724690SOa._$_findCachedViewById(R.id.hu__res_0x7f0a369e).setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abstractC724690SOa._$_findCachedViewById(R.id.hu__res_0x7f0a369e), new ACListenerS40S0100000_2(abstractC724690SOa, 4496));
                        abstractC724690SOa._$_findCachedViewById(R.id._4lz_res_0x7f0ac68a).setVisibility(8);
                        AnonymousClass0583 anonymousClass0583 = abstractC724690SOa.l;
                        if (anonymousClass0583 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                            anonymousClass0583 = null;
                        }
                        anonymousClass0583.setVisibility(8);
                        C0SU7.LIZJ("资源分类拉取失败");
                    }
                });
                this.k.LJIIJ(str);
            }
        }
    }

    public final void hideLoadingView() {
        _$_findCachedViewById(R.id.pws).setVisibility(8);
        ((ImageView) _$_findCachedViewById(R.id.p8o)).setVisibility(8);
        _$_findCachedViewById(R.id.hu__res_0x7f0a369e).setVisibility(8);
        _$_findCachedViewById(R.id._4lz_res_0x7f0ac68a).setVisibility(0);
        AnonymousClass0583 anonymousClass0583 = this.l;
        if (anonymousClass0583 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
            anonymousClass0583 = null;
        }
        anonymousClass0583.setVisibility(0);
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public final View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.j.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.j.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void CV(final List<C724320SMp> list) throws Resources.NotFoundException {
        final C0SOS c0sos = this.d;
        if (c0sos != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                this.f2178m.add(EV((C724320SMp) it.next()));
            }
            final FragmentActivity activity = getActivity();
            if (activity != null) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                C726140STp c726140STp = new C726140STp(childFragmentManager, activity, this.f2178m, list);
                AnonymousClass0583 anonymousClass0583 = this.l;
                AnonymousClass0583 anonymousClass05832 = null;
                if (anonymousClass0583 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                    anonymousClass0583 = null;
                }
                anonymousClass0583.LIZIZ(c0sos.LIZIZ);
                AnonymousClass0583 anonymousClass05833 = this.l;
                if (anonymousClass05833 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                    anonymousClass05833 = null;
                }
                TabLayout tabLayout = (TabLayout) anonymousClass05833.LIZ(R.id.ro8);
                AnonymousClass0583 anonymousClass05834 = this.l;
                if (anonymousClass05834 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                } else {
                    anonymousClass05832 = anonymousClass05834;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(anonymousClass05832.LIZ(R.id.zu3), new ACListenerS54S0100000_17(this, 77));
                ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.v5t);
                viewPager.setAdapter(c726140STp);
                tabLayout.setupWithViewPager(viewPager);
                Iterator<T> it2 = list.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    it2.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    TabLayout.Tab tabAt = tabLayout.getTabAt(i);
                    if (tabAt != null) {
                        tabAt.setCustomView(c726140STp.LJJ(i, c0sos.LIZIZ.LIZJ));
                    }
                    i = i2;
                }
                tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.0SOe
                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabUnselected(TabLayout.Tab tab) {
                        TextView textView;
                        if (tab != null) {
                            List<C724320SMp> list2 = list;
                            FragmentActivity fragmentActivity = activity;
                            C0SOS c0sos2 = c0sos;
                            String str = list2.get(tab.getPosition()).LIZ;
                            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                                View customView = tab.getCustomView();
                                if (customView != null) {
                                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.x_g_res_0x7f0a9eb0);
                                } else {
                                    textView = null;
                                }
                                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, c0sos2.LIZIZ.LIZJ);
                                if (textView != null) {
                                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                                }
                            }
                        }
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabReselected(TabLayout.Tab tab) throws Resources.NotFoundException {
                        TextView textView;
                        if (tab != null) {
                            List<C724320SMp> list2 = list;
                            FragmentActivity fragmentActivity = activity;
                            C0SOS c0sos2 = c0sos;
                            ResourcePanelFragment resourcePanelFragment = this;
                            String str = list2.get(tab.getPosition()).LIZ;
                            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                                View customView = tab.getCustomView();
                                if (customView != null) {
                                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.x_g_res_0x7f0a9eb0);
                                } else {
                                    textView = null;
                                }
                                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, c0sos2.LIZIZ.LIZLLL);
                                if (textView != null) {
                                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                                }
                            }
                            ((ViewPager) resourcePanelFragment._$_findCachedViewById(R.id.v5t)).setCurrentItem(tab.getPosition());
                        }
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabSelected(TabLayout.Tab tab) {
                        String str;
                        TextView textView;
                        if (tab != null) {
                            List<C724320SMp> list2 = list;
                            FragmentActivity fragmentActivity = activity;
                            C0SOS c0sos2 = c0sos;
                            int size = list2.size();
                            int position = tab.getPosition();
                            if (position >= 0 && position < size && (str = list2.get(tab.getPosition()).LIZ) != null && !StringsKt__StringsKt.isBlank(str)) {
                                View customView = tab.getCustomView();
                                if (customView != null) {
                                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.x_g_res_0x7f0a9eb0);
                                } else {
                                    textView = null;
                                }
                                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, c0sos2.LIZIZ.LIZLLL);
                                if (textView != null) {
                                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                                }
                            }
                        }
                    }
                });
                TabLayout.Tab tabAt2 = tabLayout.getTabAt(0);
                if (tabAt2 != null) {
                    tabAt2.select();
                }
            }
        }
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        C0SOS c0sos;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (c0sos = this.d) != null) {
            this.l = new AnonymousClass0583(activity);
            AnonymousClass0583 anonymousClass0583 = null;
            if (c0sos.LIZIZ.LJ == Position.UP) {
                ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id._4lz_res_0x7f0ac68a);
                AnonymousClass0583 anonymousClass05832 = this.l;
                if (anonymousClass05832 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                } else {
                    anonymousClass0583 = anonymousClass05832;
                }
                viewGroup.addView(anonymousClass0583, 0);
            } else {
                ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id._4lz_res_0x7f0ac68a);
                AnonymousClass0583 anonymousClass05833 = this.l;
                if (anonymousClass05833 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                } else {
                    anonymousClass0583 = anonymousClass05833;
                }
                viewGroup2.addView(anonymousClass0583, 1);
            }
            BV();
        }
    }
}
