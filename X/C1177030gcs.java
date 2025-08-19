package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleConfig;
import com.ss.android.ugc.aweme.discover.commodity.experiment.ECSearchAmbientOptAB;
import com.ss.android.ugc.aweme.discover.tabguide.IndicatorSetColorFrom;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.helper.ambient.lifecycle.AmbientLifeCycleParams;
import com.ss.android.ugc.aweme.helper.ambient.lifecycle.AmbientShowParams;
import com.ss.android.ugc.aweme.helper.ambient.propertyholder.PropertyHolderViewTag;
import com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBarConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBarStyleExperiment;
import com.ss.android.ugc.aweme.search.ecommerce.api.vision.entrance.SearchScanHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gcs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177030gcs implements InterfaceC1177820ge9 {
    public List<? extends InterfaceC1177720gdz<?>> a;
    public boolean b;

    @Override // X.InterfaceC1177820ge9
    public final void bX0(AmbientShowParams showParams) {
        Intrinsics.checkNotNullParameter(showParams, "showParams");
    }

    @Override // X.InterfaceC1177820ge9
    public final void nN0(AmbientShowParams showParams) {
        Intrinsics.checkNotNullParameter(showParams, "showParams");
    }

    public final void LIZIZ(FragmentActivity context) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PropertyHolderManager_onRequestStart] size: ");
        List<? extends InterfaceC1177720gdz<?>> list = this.a;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" initialized: ");
        sb.append(this.b);
        C1177920geJ.LIZ(StringBuilderCache.release(sb));
        LIZ(context);
    }

    @Override // X.InterfaceC1177820ge9
    public final void sS0(AmbientLifeCycleParams lifeCycleParams) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
        FragmentActivity context = lifeCycleParams.getContext();
        if (context == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PropertyHolderManager_onReset] size ");
        List<? extends InterfaceC1177720gdz<?>> list = this.a;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1177920geJ.LIZ(StringBuilderCache.release(sb));
        PropertyManager propertyManager = C893090Yu0.LIZ(context).h;
        List<? extends InterfaceC1177720gdz<?>> list2 = this.a;
        if (list2 != null) {
            for (InterfaceC1177720gdz<?> interfaceC1177720gdz : list2) {
                if (propertyManager != null) {
                    propertyManager.fl1(interfaceC1177720gdz);
                }
            }
        }
    }

    @Override // X.InterfaceC1177820ge9
    public final void L51(AmbientLifeCycleParams lifeCycleParams) {
        AmbientBackgroundHelper ambientBackgroundHelperLIZ;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
        FragmentActivity context = lifeCycleParams.getContext();
        if (context == null || (ambientBackgroundHelperLIZ = C893090Yu0.LIZ(context)) == null) {
            return;
        }
        PropertyManager propertyManager = ambientBackgroundHelperLIZ.h;
        boolean zG10 = ambientBackgroundHelperLIZ.G10();
        LIZ(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PropertyHolderManager_onBind] size: ");
        List<? extends InterfaceC1177720gdz<?>> list = this.a;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" needRevertColor: ");
        sb.append(zG10);
        C1177920geJ.LIZ(StringBuilderCache.release(sb));
        List<? extends InterfaceC1177720gdz<?>> list2 = this.a;
        if (list2 != null) {
            for (InterfaceC1177720gdz<?> interfaceC1177720gdz : list2) {
                if (!(interfaceC1177720gdz instanceof C1176900gcf) && !(interfaceC1177720gdz instanceof AbstractC1177210gdA) && propertyManager != null) {
                    PropertyManager.hl1(zG10, interfaceC1177720gdz);
                }
            }
        }
        ((C1176080gbL) ViewModelProviders.of(context).get(C1176080gbL.class)).d.setValue(Boolean.valueOf(zG10));
        List<? extends InterfaceC1177720gdz<?>> list3 = this.a;
        if (list3 != null) {
            for (InterfaceC1177720gdz<?> interfaceC1177720gdz2 : list3) {
                if (propertyManager != null) {
                    propertyManager.Yk1(true, new InterfaceC1177720gdz[]{interfaceC1177720gdz2});
                }
            }
        }
    }

    public final void LIZ(FragmentActivity fragmentActivity) {
        String enterSearchFrom;
        ArrayList arrayList;
        String enterFromSecond;
        if (this.b) {
            return;
        }
        this.b = true;
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(fragmentActivity).a;
        String str = "";
        if (searchEnterParam == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
            enterSearchFrom = "";
        }
        SearchEnterParam searchEnterParam2 = C1168140gOX.LJIJI(fragmentActivity).a;
        if (searchEnterParam2 != null && (enterFromSecond = searchEnterParam2.getEnterFromSecond()) != null) {
            str = enterFromSecond;
        }
        ECSearchAmbientOptAB.LIZ.getClass();
        if (ECSearchAmbientOptAB.LIZIZ) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new C1176940gcj());
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC1177200gd9) it.next()).LIZ(new C1177230gdC(fragmentActivity, enterSearchFrom, str)));
            }
        } else {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new InterfaceC1177200gd9<Drawable>() { // from class: X.0gcm
                public Drawable LIZ;
                public Drawable LIZIZ;

                @Override // X.InterfaceC1177200gd9
                public final InterfaceC1177720gdz<Drawable> LIZ(C1177230gdC buildParams) {
                    final ImageView imageView;
                    Intrinsics.checkNotNullParameter(buildParams, "buildParams");
                    Context context = buildParams.LIZ;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentActivity fragmentActivity2 = (FragmentActivity) context;
                    View viewLJ = C893090Yu0.LIZ(fragmentActivity2).ul1().LJ(PropertyHolderViewTag.BACK_ICON);
                    if (viewLJ instanceof ImageView) {
                        imageView = (ImageView) viewLJ;
                    } else {
                        imageView = null;
                    }
                    this.LIZ = C1166390gLi.LIZIZ(R.drawable.__res_0x7f0829f6, 0, fragmentActivity2);
                    this.LIZIZ = C1166390gLi.LIZIZ(R.drawable.__res_0x7f0829f6, 3, fragmentActivity2);
                    String str2 = buildParams.LIZIZ;
                    String str3 = buildParams.LIZJ;
                    if (SearchScanHelper.INSTANCE.isEcomScan(str2) || C389301Wm.LIZ(str2, str3) || SearchInputStyleAB.LJFF(str2) || SearchInputStyleAB.LJ(str2)) {
                        this.LIZ = ContextCompat.getDrawable(fragmentActivity2, R.drawable.__res_0x7f085615);
                        this.LIZIZ = C1170870gSw.LIZLLL(fragmentActivity2, R.drawable.__res_0x7f085615);
                    }
                    final Drawable drawable = this.LIZ;
                    final Drawable drawable2 = this.LIZIZ;
                    return new PropertyHolder<Drawable>(drawable, drawable2) { // from class: X.0gdB
                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(Drawable drawable3) {
                            Drawable drawable4 = drawable3;
                            ImageView imageView2 = imageView;
                            if (imageView2 != null) {
                                imageView2.setImageDrawable(drawable4);
                            }
                        }
                    };
                }
            });
            arrayList3.add(new InterfaceC1177200gd9<Integer>() { // from class: X.0gco
                public int LIZ;
                public final C1185720gqt LIZIZ = new C1185720gqt();

                @Override // X.InterfaceC1177200gd9
                public final InterfaceC1177720gdz<Integer> LIZ(C1177230gdC buildParams) {
                    Intrinsics.checkNotNullParameter(buildParams, "buildParams");
                    this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(buildParams.LIZ, R.color.BGPrimary);
                    Context context = buildParams.LIZ;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperUl1 = C893090Yu0.LIZ((FragmentActivity) context).ul1();
                    List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(searchBoxHeaderAmbientHelperUl1.LJ(PropertyHolderViewTag.NESTED_REFRESH_LAYOUT), searchBoxHeaderAmbientHelperUl1.LJ(PropertyHolderViewTag.LAYOUT_SEARCH_CONTAINER));
                    if (!searchBoxHeaderAmbientHelperUl1.LJLJI) {
                        listMutableListOf.add(searchBoxHeaderAmbientHelperUl1.LJ(PropertyHolderViewTag.GAP_STATUS_BAR));
                        listMutableListOf.add(searchBoxHeaderAmbientHelperUl1.LJ(PropertyHolderViewTag.SEARCH_BAR_ROOT));
                        listMutableListOf.add(searchBoxHeaderAmbientHelperUl1.LJ(PropertyHolderViewTag.SEARCH_BAR_BACKGROUND));
                    }
                    return new C1176900gcf(this.LIZ, 0, this.LIZIZ, listMutableListOf);
                }
            });
            arrayList3.add(new InterfaceC1177200gd9<Drawable>() { // from class: X.0gcn
                public Drawable LIZ;
                public Drawable LIZIZ;

                @Override // X.InterfaceC1177200gd9
                public final InterfaceC1177720gdz<Drawable> LIZ(C1177230gdC buildParams) {
                    int i;
                    Intrinsics.checkNotNullParameter(buildParams, "buildParams");
                    Context context = buildParams.LIZ;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    final FragmentActivity fragmentActivity2 = (FragmentActivity) context;
                    final View viewLJ = C893090Yu0.LIZ(fragmentActivity2).ul1().LJ(PropertyHolderViewTag.CLEAR_BUTTON);
                    this.LIZ = C1166390gLi.LIZJ(fragmentActivity2, R.drawable.__res_0x7f083025, R.color.__res_0x7f060187, 0);
                    this.LIZIZ = C1166390gLi.LIZJ(fragmentActivity2, R.drawable.__res_0x7f083025, R.color.__res_0x7f060187, 3);
                    String str2 = buildParams.LIZIZ;
                    String str3 = buildParams.LIZJ;
                    if (SearchScanHelper.INSTANCE.isEcomScan(str2) || C389301Wm.LIZ(str2, str3) || SearchInputStyleAB.LJFF(str2) || SearchInputStyleAB.LJ(str2)) {
                        this.LIZ = ContextCompat.getDrawable(fragmentActivity2, R.drawable.__res_0x7f085637);
                        if (C0Z8X.LIZ(fragmentActivity2)) {
                            i = R.drawable.__res_0x7f085639;
                        } else {
                            i = R.drawable.__res_0x7f085638;
                        }
                        this.LIZIZ = ContextCompat.getDrawable(fragmentActivity2, i);
                    }
                    final Drawable drawable = this.LIZ;
                    final Drawable drawable2 = this.LIZIZ;
                    return new PropertyHolder<Drawable>(drawable, drawable2) { // from class: X.0gd6
                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(Drawable drawable3) {
                            Drawable drawable4 = drawable3;
                            SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(fragmentActivity2);
                            if (searchImmersiveHelperLIZ != null && searchImmersiveHelperLIZ.rl1(this.LJI) && LJIIIZ()) {
                                View view = viewLJ;
                                if (view != null) {
                                    view.setBackground(C1166390gLi.LIZJ(fragmentActivity2, R.drawable.__res_0x7f083025, R.color.__res_0x7f060192, 3));
                                    return;
                                }
                                return;
                            }
                            View view2 = viewLJ;
                            if (view2 == null) {
                                return;
                            }
                            view2.setBackground(drawable4);
                        }
                    };
                }
            });
            arrayList3.add(new C1177050gcu());
            arrayList3.add(new C1177160gd5());
            arrayList3.add(new InterfaceC1177200gd9<Drawable>() { // from class: X.0gcp
                public Drawable LIZ;
                public Drawable LIZIZ;

                @Override // X.InterfaceC1177200gd9
                public final InterfaceC1177720gdz<Drawable> LIZ(C1177230gdC buildParams) {
                    Drawable background;
                    Intrinsics.checkNotNullParameter(buildParams, "buildParams");
                    Context context = buildParams.LIZ;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    final FragmentActivity fragmentActivity2 = (FragmentActivity) context;
                    final SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperUl1 = C893090Yu0.LIZ(fragmentActivity2).ul1();
                    final View viewLJ = searchBoxHeaderAmbientHelperUl1.LJ(PropertyHolderViewTag.INPUT_CONTAINER);
                    this.LIZ = ContextCompat.getDrawable(fragmentActivity2, R.drawable.__res_0x7f08562b);
                    this.LIZIZ = C1170870gSw.LIZLLL(fragmentActivity2, R.drawable.__res_0x7f08562b);
                    Context context2 = buildParams.LIZ;
                    String str2 = buildParams.LIZIZ;
                    if (!SearchInputStyleAB.LIZLLL(str2)) {
                        if (viewLJ != null) {
                            background = viewLJ.getBackground();
                        } else {
                            background = null;
                        }
                        this.LIZ = background;
                        this.LIZIZ = SearchInputStyleConfig.LIZ(context2, false, false, str2, 0);
                    }
                    final Drawable drawable = this.LIZ;
                    final Drawable drawable2 = this.LIZIZ;
                    return new PropertyHolder<Drawable>(drawable, drawable2) { // from class: X.0gd0
                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(Drawable drawable3) {
                            Drawable drawable4 = drawable3;
                            SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(fragmentActivity2);
                            if (searchImmersiveHelperLIZ != null && searchImmersiveHelperLIZ.rl1(this.LJI) && LJIIIZ()) {
                                View view = viewLJ;
                                if (view != null) {
                                    view.setBackground(C1170870gSw.LIZLLL(fragmentActivity2, R.drawable.__res_0x7f085619));
                                }
                                SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelper = searchBoxHeaderAmbientHelperUl1;
                                if (searchBoxHeaderAmbientHelper.LJLJI) {
                                    searchBoxHeaderAmbientHelper.LJLJJI = true;
                                    searchBoxHeaderAmbientHelper.LJIIIZ();
                                    return;
                                }
                                return;
                            }
                            View view2 = viewLJ;
                            if (view2 != null) {
                                view2.setBackground(drawable4);
                            }
                            SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelper2 = searchBoxHeaderAmbientHelperUl1;
                            if (!searchBoxHeaderAmbientHelper2.LJLJI) {
                                return;
                            }
                            searchBoxHeaderAmbientHelper2.LJLJJI = false;
                            searchBoxHeaderAmbientHelper2.LJIIIZ();
                        }
                    };
                }
            });
            arrayList3.add(new InterfaceC1177200gd9<Integer>() { // from class: X.0gcr
                public int LIZ;
                public int LIZIZ;
                public final C1185720gqt LIZJ = new C1185720gqt();

                /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
                @Override // X.InterfaceC1177200gd9
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.InterfaceC1177720gdz<java.lang.Integer> LIZ(X.C1177230gdC r10) {
                    /*
                        r9 = this;
                        java.lang.String r0 = "buildParams"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        android.content.Context r2 = r10.LIZ
                        java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
                        androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
                        android.content.Context r0 = r10.LIZ
                        r1 = 2131100034(0x7f060182, float:1.7812438E38)
                        int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r1)
                        r9.LIZ = r0
                        android.content.Context r0 = r10.LIZ
                        java.lang.Integer r0 = X.C1170870gSw.LIZJ(r0, r1)
                        if (r0 == 0) goto L27
                        int r0 = r0.intValue()
                        r9.LIZIZ = r0
                    L27:
                        com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper r0 = X.C893090Yu0.LIZ(r2)
                        com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper r4 = r0.ul1()
                        com.ss.android.ugc.aweme.helper.ambient.propertyholder.PropertyHolderViewTag r0 = com.ss.android.ugc.aweme.helper.ambient.propertyholder.PropertyHolderViewTag.INPUT_VIEW
                        android.view.View r3 = r4.LJ(r0)
                        boolean r0 = r3 instanceof android.widget.EditText
                        r1 = 0
                        if (r0 == 0) goto L5a
                        android.widget.EditText r3 = (android.widget.EditText) r3
                    L3c:
                        boolean r0 = r4.LJLJI
                        if (r0 == 0) goto L58
                        com.ss.android.ugc.aweme.helper.ambient.propertyholder.PropertyHolderViewTag r0 = com.ss.android.ugc.aweme.helper.ambient.propertyholder.PropertyHolderViewTag.SEARCH_BUTTON
                        android.view.View r5 = r4.LJ(r0)
                        boolean r0 = r5 instanceof android.widget.TextView
                        if (r0 == 0) goto L58
                        android.widget.TextView r5 = (android.widget.TextView) r5
                    L4c:
                        int r6 = r9.LIZ
                        int r7 = r9.LIZIZ
                        X.0gqt r8 = r9.LIZJ
                        X.0gcv r1 = new X.0gcv
                        r1.<init>(r3, r4, r5, r6, r7, r8)
                        return r1
                    L58:
                        r5 = r1
                        goto L4c
                    L5a:
                        r3 = r1
                        goto L3c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1177020gcr.LIZ(X.0gdC):X.0gdz");
                }
            });
            arrayList3.add(new InterfaceC1177200gd9<Integer>() { // from class: X.0gcy
                public final C1185720gqt LIZ = new C1185720gqt();

                @Override // X.InterfaceC1177200gd9
                public final InterfaceC1177720gdz<Integer> LIZ(C1177230gdC buildParams) {
                    Intrinsics.checkNotNullParameter(buildParams, "buildParams");
                    Context context = buildParams.LIZ;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    final View viewLJ = C893090Yu0.LIZ((FragmentActivity) context).ul1().LJ(PropertyHolderViewTag.LINE_DIVIDER);
                    final C1185720gqt c1185720gqt = this.LIZ;
                    return new PropertyHolder<Integer>(c1185720gqt) { // from class: X.0gd8
                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(Integer num) {
                            int iIntValue = num.intValue();
                            View view = viewLJ;
                            if (view != null) {
                                view.setBackgroundColor(iIntValue);
                            }
                        }
                    };
                }
            });
            arrayList3.add(new C1176930gci());
            arrayList3.add(new InterfaceC1177200gd9<Drawable>() { // from class: X.0gcq
                public Drawable LIZ;
                public Drawable LIZIZ;

                @Override // X.InterfaceC1177200gd9
                public final InterfaceC1177720gdz<Drawable> LIZ(C1177230gdC buildParams) {
                    SearchBarConfig searchBarConfig;
                    Intrinsics.checkNotNullParameter(buildParams, "buildParams");
                    Context context = buildParams.LIZ;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentActivity fragmentActivity2 = (FragmentActivity) context;
                    final View viewLJ = C893090Yu0.LIZ(fragmentActivity2).ul1().LJ(PropertyHolderViewTag.SEARCH_BAR);
                    if (C1167710gNq.LIZJ(fragmentActivity2)) {
                        List<String> list = C1167710gNq.LIZ;
                        SearchBarStyleExperiment.Config configLJII = C1167710gNq.LJII();
                        if (configLJII != null) {
                            searchBarConfig = configLJII.getSearchBarConfig();
                        } else {
                            searchBarConfig = null;
                        }
                        this.LIZ = C1167710gNq.LIZLLL(fragmentActivity2, searchBarConfig, false);
                        this.LIZIZ = C1167710gNq.LIZLLL(fragmentActivity2, searchBarConfig, true);
                    }
                    final Drawable drawable = this.LIZ;
                    final Drawable drawable2 = this.LIZIZ;
                    return new PropertyHolder<Drawable>(drawable, drawable2) { // from class: X.0gdD
                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(Drawable drawable3) {
                            Drawable drawable4 = drawable3;
                            View view = viewLJ;
                            if (view != null) {
                                view.setBackground(drawable4);
                            }
                        }
                    };
                }
            });
            arrayList3.add(new C1176920gch());
            arrayList3.add(new InterfaceC1177200gd9<Drawable>() { // from class: X.0gct
                public Drawable LIZ;
                public Drawable LIZIZ;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v13, types: [T, android.graphics.drawable.Drawable] */
                @Override // X.InterfaceC1177200gd9
                public final InterfaceC1177720gdz<Drawable> LIZ(C1177230gdC buildParams) {
                    final ImageView imageView;
                    Drawable drawable;
                    int i;
                    Drawable drawable2;
                    Intrinsics.checkNotNullParameter(buildParams, "buildParams");
                    Context context = buildParams.LIZ;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    final FragmentActivity fragmentActivity2 = (FragmentActivity) context;
                    View viewLJ = C893090Yu0.LIZ(fragmentActivity2).ul1().LJ(PropertyHolderViewTag.SEARCH_ICON);
                    if (viewLJ instanceof ImageView) {
                        imageView = (ImageView) viewLJ;
                    } else {
                        imageView = null;
                    }
                    try {
                        if (PrivacySearchManager.LIZIZ()) {
                            drawable = ContextCompat.getDrawable(fragmentActivity2, R.drawable.__res_0x7f0855cf);
                        } else {
                            CallScope callScope = new CallScope();
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            if (!callScope.getHasMatched()) {
                                callScope.getCallResult().value = ContextCompat.getDrawable(fragmentActivity2, R.drawable.__res_0x7f085653);
                            }
                            drawable = (Drawable) callScope.getCallResult().value;
                        }
                        this.LIZ = drawable;
                        if (PrivacySearchManager.LIZIZ()) {
                            drawable2 = ContextCompat.getDrawable(fragmentActivity2, R.drawable.__res_0x7f0855cf);
                        } else {
                            if (C0Z8X.LIZ(fragmentActivity2)) {
                                i = R.drawable.__res_0x7f085655;
                            } else {
                                i = R.drawable.__res_0x7f085654;
                            }
                            drawable2 = ContextCompat.getDrawable(fragmentActivity2, i);
                        }
                        this.LIZIZ = drawable2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.h.amb.propertyholder.gen.SearchIconPropertyHolderBuilder", "buildPropertyHolder", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                    final Drawable drawable3 = this.LIZ;
                    final Drawable drawable4 = this.LIZIZ;
                    return new PropertyHolder<Drawable>(drawable3, drawable4) { // from class: X.0gd2
                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(Drawable drawable5) {
                            Drawable drawable6 = drawable5;
                            SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(fragmentActivity2);
                            if (searchImmersiveHelperLIZ != null && searchImmersiveHelperLIZ.rl1(this.LJI) && LJIIIZ() && !PrivacySearchManager.LIZIZ()) {
                                ImageView imageView2 = imageView;
                                if (imageView2 != null) {
                                    imageView2.setImageDrawable(ContextCompat.getDrawable(fragmentActivity2, R.drawable.__res_0x7f085655));
                                    return;
                                }
                                return;
                            }
                            ImageView imageView3 = imageView;
                            if (imageView3 == null) {
                                return;
                            }
                            imageView3.setImageDrawable(drawable6);
                        }
                    };
                }
            });
            arrayList3.add(new InterfaceC1177200gd9<Integer>() { // from class: X.0gd1
                public int LIZ;
                public int LIZIZ;
                public final C1185720gqt LIZJ = new C1185720gqt();

                @Override // X.InterfaceC1177200gd9
                public final InterfaceC1177720gdz<Integer> LIZ(C1177230gdC buildParams) {
                    Intrinsics.checkNotNullParameter(buildParams, "buildParams");
                    this.LIZ = C1175970gbA.LIZIZ(buildParams.LIZ, false);
                    Integer numLIZ = C1175970gbA.LIZ(buildParams.LIZ, false);
                    if (numLIZ != null) {
                        this.LIZIZ = numLIZ.intValue();
                    }
                    return new PropertyHolder<Integer>(this.LIZ, this.LIZIZ, this.LIZJ) { // from class: X.0gbo
                        @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
                        public final void LJIIIIZZ(Integer num) {
                            int iIntValue = num.intValue();
                            C1175910gb4 c1175910gb4LIZ = C1170840gSt.LIZ();
                            if (c1175910gb4LIZ != null) {
                                c1175910gb4LIZ.Yk1(iIntValue, IndicatorSetColorFrom.AMBIENT);
                            }
                        }

                        {
                            super(Integer.valueOf(i), Integer.valueOf(i), c1185720gqt);
                        }
                    };
                }
            });
            arrayList3.add(new C1177070gcw());
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList.add(((InterfaceC1177200gd9) it2.next()).LIZ(new C1177230gdC(fragmentActivity, enterSearchFrom, str)));
            }
        }
        this.a = arrayList;
    }
}
