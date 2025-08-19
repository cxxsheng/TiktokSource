package X;

import Y.ACListenerS54S0100000_17;
import Y.AObjectS155S0100000_17;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EditEffectVideoModel;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.shortvideo.model.VEEffectSelectOp;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.common.utils.NetworkUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Svt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741380Svt extends AbstractC741370Svs {
    public static final /* synthetic */ int w = 0;
    public C741460Sw1 o;
    public EditEffectVideoModel p;
    public boolean q;
    public boolean r;
    public C741410Svw s;
    public Map<Integer, View> n = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f2257t = LazyKt__LazyKt.lazyOf(new LinkedHashSet());
    public final Lazy u = LazyKt__LazyKt.lazyOf(new ArrayList());
    public final Lazy v = LazyKt__LazyKt.lazyOf(new ArrayList());

    @Override // X.AbstractC741370Svs, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/effect/FilterEffectTabFragment";
    }

    @Override // X.AbstractC741370Svs, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FilterEffectTabFragment";
    }

    @Override // X.AbstractC741370Svs
    public final void _$_clearFindViewByIdCache() {
        this.n.clear();
    }

    @Override // X.AbstractC741370Svs, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void CV(int i) {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._1iz_res_0x7f0ab327);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(i);
        }
    }

    @Override // X.C1FMT
    public final void Qb(Effect rawEffect) {
        Intrinsics.checkNotNullParameter(rawEffect, "rawEffect");
        int iIndexOf = vV().indexOf(rawEffect);
        if (iIndexOf >= 0) {
            C741460Sw1 c741460Sw1 = this.o;
            if (c741460Sw1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
                c741460Sw1 = null;
            }
            c741460Sw1.LLLLJI(iIndexOf, 8);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (this.r) {
            if (z) {
                BV(true);
            } else {
                BV(false);
            }
        }
    }

    public final void BV(boolean z) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        LinearLayoutManager linearLayoutManager = this.f;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
            linearLayoutManager = null;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        LinearLayoutManager linearLayoutManager2 = this.f;
        if (linearLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
            linearLayoutManager2 = null;
        }
        int iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.vq8);
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof C741450Sw0) {
                ((C741450Sw0) viewHolderFindViewHolderForAdapterPosition).c.LJI(z);
            }
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    @Override // X.AbstractC741370Svs
    public final View _$_findCachedViewById(int i) {
        if (this.n == null) {
            this.n = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.n.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.n.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC741370Svs, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        int i;
        super.onActivityCreated(bundle);
        this.r = true;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (this.f2256m.isEmpty()) {
                i = 8;
            } else {
                i = 0;
            }
            CV(i);
            EditEffectVideoModel editEffectVideoModel = (EditEffectVideoModel) C738830Srm.LIZIZ(activity, this).get(EditEffectVideoModel.class);
            this.p = editEffectVideoModel;
            EditEffectVideoModel editEffectVideoModel2 = null;
            if (editEffectVideoModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                editEffectVideoModel = null;
            }
            if (editEffectVideoModel.a != null) {
                EditEffectVideoModel editEffectVideoModel3 = this.p;
                if (editEffectVideoModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                } else {
                    editEffectVideoModel2 = editEffectVideoModel3;
                }
                editEffectVideoModel2.Yk1().hi().observe(this, new AObjectS155S0100000_17(this, 5));
            }
        }
    }

    @Override // X.C1FMT
    public final void cm(Effect effect, ExceptionResult exceptionResult) {
        int iIndexOf;
        if (effect != null && (iIndexOf = vV().indexOf(effect)) >= 0) {
            C741460Sw1 c741460Sw1 = this.o;
            if (c741460Sw1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
                c741460Sw1 = null;
            }
            c741460Sw1.LLLLJI(iIndexOf, 32);
        }
    }

    @Override // X.AbstractC741370Svs
    public final void wV(DiffUtil.DiffResult result, List<? extends EffectModel> newEffectSource) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(newEffectSource, "newEffectSource");
        C741460Sw1 c741460Sw1 = this.o;
        C741460Sw1 c741460Sw12 = null;
        if (c741460Sw1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
            c741460Sw1 = null;
        }
        result.dispatchUpdatesTo(c741460Sw1);
        this.k = newEffectSource;
        C741460Sw1 c741460Sw13 = this.o;
        if (c741460Sw13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
        } else {
            c741460Sw12 = c741460Sw13;
        }
        c741460Sw12.LLLLL(this.k);
    }

    public final void AV(Integer num, EffectModel effectModel) {
        if (num != null) {
            num.intValue();
            if (effectModel == null) {
                return;
            }
            EditEffectVideoModel editEffectVideoModel = this.p;
            EditEffectVideoModel editEffectVideoModel2 = null;
            if (editEffectVideoModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                editEffectVideoModel = null;
            }
            MutableLiveData<VEEffectSelectOp> mutableLiveDataZk1 = editEffectVideoModel.Zk1();
            int iIntValue = num.intValue();
            VEEffectSelectOp vEEffectSelectOp = new VEEffectSelectOp(3);
            vEEffectSelectOp.mEffectModel = effectModel;
            vEEffectSelectOp.action = iIntValue;
            mutableLiveDataZk1.setValue(vEEffectSelectOp);
            ArrayList<EffectPointModel> arrayList = new ArrayList<>();
            EditEffectVideoModel editEffectVideoModel3 = this.p;
            if (editEffectVideoModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                editEffectVideoModel3 = null;
            }
            if (editEffectVideoModel3.a != null) {
                EditEffectVideoModel editEffectVideoModel4 = this.p;
                if (editEffectVideoModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                } else {
                    editEffectVideoModel2 = editEffectVideoModel4;
                }
                arrayList = editEffectVideoModel2.Yk1().ci();
            }
            if (!arrayList.isEmpty()) {
                this.f2256m.add(arrayList.get(arrayList.size() - 1));
            } else {
                CukaieManifest.LJFF().e("add effect failed");
            }
        }
    }

    @Override // X.AbstractC741370Svs, androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.s = new C741410Svw();
        _$_findCachedViewById(R.id.vq8);
        C741460Sw1 c741460Sw1 = new C741460Sw1(this.l);
        this.o = c741460Sw1;
        c741460Sw1.LLLLL(this.k);
        C741460Sw1 c741460Sw12 = this.o;
        if (c741460Sw12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
            c741460Sw12 = null;
        }
        c741460Sw12.d = new InterfaceC741480Sw3() { // from class: X.0Svu
            @Override // X.InterfaceC741480Sw3
            public final void LIZ(int i, int i2, EffectModel model) {
                InterfaceC741310Svm interfaceC741310Svm;
                C0GDR effectPlatform;
                View viewFindViewByPosition;
                C0GDR effectPlatform2;
                C0GDR effectPlatform3;
                C0GDR effectPlatform4;
                C0GDR effectPlatform5;
                EditEffectVideoModel editEffectVideoModel = this.LIZ.p;
                C741410Svw c741410Svw = null;
                if (editEffectVideoModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    editEffectVideoModel = null;
                }
                C741380Svt c741380Svt = this.LIZ;
                View view2 = view;
                ArrayList<EffectPointModel> arrayListCi = editEffectVideoModel.Yk1().ci();
                Effect effect = c741380Svt.vV().get(i2);
                if (5 == i) {
                    if (editEffectVideoModel.b && !NetworkUtils.isNetworkAvailable(view2.getContext())) {
                        C1773190w8Q.LIZJ(CukaieToast.LJ, view2.getContext(), view2.getContext().getString(R.string.__res_0x7f1186b7)).LIZ();
                        return;
                    }
                    c741380Svt.xV(i2);
                    InterfaceC741310Svm interfaceC741310Svm2 = c741380Svt.l;
                    if (interfaceC741310Svm2 != null && (effectPlatform4 = interfaceC741310Svm2.getEffectPlatform()) != null && effectPlatform4.LJIJI(effect)) {
                        MutableLiveData<VEEffectSelectOp> mutableLiveDataZk1 = editEffectVideoModel.Zk1();
                        VEEffectSelectOp vEEffectSelectOp = new VEEffectSelectOp(2);
                        vEEffectSelectOp.mEffectModel = model;
                        mutableLiveDataZk1.setValue(vEEffectSelectOp);
                        InterfaceC741310Svm interfaceC741310Svm3 = c741380Svt.l;
                        if (interfaceC741310Svm3 != null && (effectPlatform5 = interfaceC741310Svm3.getEffectPlatform()) != null) {
                            effectPlatform5.LJIIL(effect);
                        }
                        c741380Svt.CV(0);
                        if (!arrayListCi.isEmpty()) {
                            c741380Svt.f2256m.add(arrayListCi.get(arrayListCi.size() - 1));
                        } else {
                            CukaieManifest.LJFF().e("add effect fail");
                        }
                        C741460Sw1 c741460Sw13 = c741380Svt.o;
                        if (c741460Sw13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
                            c741460Sw13 = null;
                        }
                        c741460Sw13.LLLLJI(i2, 16);
                    } else {
                        InterfaceC741310Svm interfaceC741310Svm4 = c741380Svt.l;
                        if (interfaceC741310Svm4 != null) {
                            interfaceC741310Svm4.LJ(effect);
                        }
                    }
                } else if (i == 0) {
                    if (editEffectVideoModel.b && !NetworkUtils.isNetworkAvailable(view2.getContext())) {
                        C1773190w8Q.LIZJ(CukaieToast.LJ, view2.getContext(), view2.getContext().getString(R.string.__res_0x7f1186b7)).LIZ();
                        return;
                    }
                    c741380Svt.xV(i2);
                    InterfaceC741310Svm interfaceC741310Svm5 = c741380Svt.l;
                    if (interfaceC741310Svm5 != null && (effectPlatform2 = interfaceC741310Svm5.getEffectPlatform()) != null && effectPlatform2.LJIJI(effect)) {
                        if (TextUtils.isEmpty(model.resDir)) {
                            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("applyFilter_resdir_null:");
                            String str = model.key;
                            if (str == null) {
                                str = "";
                            }
                            sb.append(str);
                            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
                        }
                        c741380Svt.AV(Integer.valueOf(i), model);
                        InterfaceC741310Svm interfaceC741310Svm6 = c741380Svt.l;
                        if (interfaceC741310Svm6 != null && (effectPlatform3 = interfaceC741310Svm6.getEffectPlatform()) != null) {
                            effectPlatform3.LJIIL(effect);
                        }
                        C741460Sw1 c741460Sw14 = c741380Svt.o;
                        if (c741460Sw14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
                            c741460Sw14 = null;
                        }
                        c741460Sw14.LLLLJI(i2, 16);
                    } else {
                        InterfaceC741310Svm interfaceC741310Svm7 = c741380Svt.l;
                        if (interfaceC741310Svm7 != null) {
                            interfaceC741310Svm7.LJ(effect);
                        }
                    }
                } else if (1 == i && (interfaceC741310Svm = c741380Svt.l) != null && (effectPlatform = interfaceC741310Svm.getEffectPlatform()) != null && effectPlatform.LJIJI(effect)) {
                    MutableLiveData<VEEffectSelectOp> mutableLiveDataZk12 = editEffectVideoModel.Zk1();
                    VEEffectSelectOp vEEffectSelectOp2 = new VEEffectSelectOp(3);
                    vEEffectSelectOp2.mEffectModel = model;
                    vEEffectSelectOp2.action = i;
                    mutableLiveDataZk12.setValue(vEEffectSelectOp2);
                    RecyclerView recyclerView = (RecyclerView) c741380Svt._$_findCachedViewById(R.id.vq8);
                    String name = model.name;
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i2)) != null) {
                        C1473905j4.LIZ(viewFindViewByPosition, recyclerView.getResources().getString(R.string.__res_0x7f112a61, name));
                    }
                    if (!c741380Svt.f2256m.isEmpty()) {
                        c741380Svt.CV(0);
                    }
                }
                C741410Svw c741410Svw2 = c741380Svt.s;
                if (c741410Svw2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTouchStateHolder");
                } else {
                    c741410Svw = c741410Svw2;
                }
                Intrinsics.checkNotNull(model);
                c741410Svw.getClass();
                Intrinsics.checkNotNullParameter(model, "model");
                c741410Svw.LIZ = i;
                c741410Svw.LIZIZ = i2;
                c741410Svw.LIZJ = model;
            }
        };
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.vq8);
        C741460Sw1 c741460Sw13 = this.o;
        if (c741460Sw13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
            c741460Sw13 = null;
        }
        recyclerView.setAdapter(c741460Sw13);
        ((RecyclerView) _$_findCachedViewById(R.id.vq8)).addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0Svv
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                boolean z;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, i);
                C741380Svt c741380Svt = this.a;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                c741380Svt.q = z;
                c741380Svt.BV(z);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, i, i2);
                C741380Svt c741380Svt = this.a;
                c741380Svt.BV(c741380Svt.q);
            }
        });
        String str = this.d;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCategory");
            str = null;
        }
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "trans", false, 2, null)) {
            ((TextView) _$_findCachedViewById(R.id._1jq_res_0x7f0ab346)).setText(getString(R.string.__res_0x7f112a87));
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._1iz_res_0x7f0ab327);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view_$_findCachedViewById, new ViewOnTouchListenerC959503iI(view_$_findCachedViewById, 0.5f));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._1iz_res_0x7f0ab327), new ACListenerS54S0100000_17(this, 13));
        uV();
    }

    @Override // X.C1FMT
    public final void cH(Effect rawEffect, Effect effect, boolean z) {
        String str;
        String str2;
        String str3;
        C0GDR effectPlatform;
        Intrinsics.checkNotNullParameter(rawEffect, "rawEffect");
        if (CukaieManifest.LIZJ() && !Intrinsics.areEqual(rawEffect, effect)) {
            throw new RuntimeException("not equals");
        }
        int iIndexOf = vV().indexOf(rawEffect);
        if (iIndexOf >= 0) {
            C741460Sw1 c741460Sw1 = this.o;
            String str4 = null;
            if (c741460Sw1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
                c741460Sw1 = null;
            }
            c741460Sw1.LLLLJI(iIndexOf, 16);
            C741410Svw c741410Svw = this.s;
            if (c741410Svw == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTouchStateHolder");
                c741410Svw = null;
            }
            boolean z2 = true;
            if (iIndexOf == c741410Svw.LIZIZ && c741410Svw.LIZ == 0 && !((Set) this.f2257t.getValue()).contains(rawEffect)) {
                C741410Svw c741410Svw2 = this.s;
                if (c741410Svw2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTouchStateHolder");
                    c741410Svw2 = null;
                }
                Integer numValueOf = Integer.valueOf(c741410Svw2.LIZ);
                C741410Svw c741410Svw3 = this.s;
                if (c741410Svw3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTouchStateHolder");
                    c741410Svw3 = null;
                }
                AV(numValueOf, c741410Svw3.LIZJ);
                InterfaceC741310Svm interfaceC741310Svm = this.l;
                if (interfaceC741310Svm != null && (effectPlatform = interfaceC741310Svm.getEffectPlatform()) != null) {
                    effectPlatform.LJIIL(effect);
                }
                C741410Svw c741410Svw4 = this.s;
                if (c741410Svw4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTouchStateHolder");
                    c741410Svw4 = null;
                }
                if (c741410Svw4.LIZ != 0) {
                    z2 = false;
                }
                ((Set) this.f2257t.getValue()).add(rawEffect);
                if (CukaieManifest.LIZJ()) {
                    ((List) this.u.getValue()).add(Integer.valueOf(iIndexOf));
                    ((List) this.v.getValue()).add(rawEffect);
                    C741410Svw c741410Svw5 = this.s;
                    if (c741410Svw5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTouchStateHolder");
                        c741410Svw5 = null;
                    }
                    EffectModel effectModel = c741410Svw5.LIZJ;
                    if (effectModel != null) {
                        str = effectModel.resDir;
                    } else {
                        str = null;
                    }
                    boolean zLIZJ = FileUtils.LIZJ(str);
                    StringBuilder sb = StringBuilderCache.get();
                    if (z2) {
                        str2 = "ACTION_DOWN";
                    } else {
                        str2 = "NOT";
                    }
                    sb.append(str2);
                    sb.append(", ");
                    if (zLIZJ) {
                        str3 = "exist";
                    } else {
                        str3 = "not exist";
                    }
                    sb.append(str3);
                    sb.append(", apply ");
                    C741410Svw c741410Svw6 = this.s;
                    if (c741410Svw6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTouchStateHolder");
                        c741410Svw6 = null;
                    }
                    EffectModel effectModel2 = c741410Svw6.LIZJ;
                    if (effectModel2 != null) {
                        str4 = effectModel2.name;
                    }
                    sb.append(str4);
                    StringBuilderCache.release(sb);
                }
            }
        }
    }
}
