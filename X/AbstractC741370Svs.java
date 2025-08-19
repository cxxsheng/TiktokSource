package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EditEffectVideoModel;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.view.widget.statusview.AVStatusView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Svs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC741370Svs extends Fragment implements InterfaceC2182621ANl, C1FMT, SceneInterface {
    public String d;
    public List<? extends Effect> e;
    public LinearLayoutManager f;
    public InterfaceC741440Svz g;
    public int h;
    public AVStatusView j;
    public InterfaceC741310Svm l;
    public Map<Integer, View> c = new LinkedHashMap();
    public List<? extends EffectModel> k = CollectionsKt__CollectionsKt.emptyList();

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<EffectPointModel> f2256m = new ArrayList<>();

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/effect/EditEffectTabFragment";
    }

    public String getSceneSimpleName() {
        return "EditEffectTabFragment";
    }

    public abstract void wV(DiffUtil.DiffResult diffResult, List<? extends EffectModel> list);

    @Override // X.InterfaceC2182621ANl
    public final List<EffectPointModel> getCurrentEffect() {
        return this.f2256m;
    }

    public void _$_clearFindViewByIdCache() {
        this.c.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC741310Svm interfaceC741310Svm = this.l;
        if (interfaceC741310Svm != null) {
            interfaceC741310Svm.LIZIZ(this);
        }
    }

    public final List<Effect> vV() {
        List list = this.e;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mEffectList");
        return null;
    }

    public final void uV() {
        showLoading(true);
        int i = 0;
        for (Object obj : vV()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Effect effect = (Effect) obj;
            String str = this.d;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                str = null;
            }
            EffectModel effectModelLIZ = C2182711ANu.LIZ(str, i, effect);
            Intrinsics.checkNotNullExpressionValue(effectModelLIZ, "coverEffectToEffectModel(...)");
            List<? extends EffectModel> list = this.k;
            List<? extends EffectModel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            mutableList.add(effectModelLIZ);
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new C741120SvT(list, mutableList), true);
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            wV(diffResultCalculateDiff, mutableList);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.vq8);
            if (view_$_findCachedViewById != null && view_$_findCachedViewById.getVisibility() == 8) {
                showLoading(false);
            }
            i = i2;
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        InterfaceC741440Svz interfaceC741440Svz;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            EditEffectVideoModel editEffectVideoModel = (EditEffectVideoModel) C738830Srm.LIZIZ(activity, this).get(EditEffectVideoModel.class);
            if (editEffectVideoModel.a == null && (interfaceC741440Svz = this.g) != null) {
                editEffectVideoModel.a = interfaceC741440Svz;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            ArrayList parcelableArrayList = arguments.getParcelableArrayList("effect_list");
            Intrinsics.checkNotNull(parcelableArrayList);
            Intrinsics.checkNotNullParameter(parcelableArrayList, "<set-?>");
            this.e = parcelableArrayList;
            String string = arguments.getString("effect_category");
            Intrinsics.checkNotNull(string);
            Intrinsics.checkNotNullParameter(string, "<set-?>");
            this.d = string;
        }
        this.f2256m.clear();
        InterfaceC741310Svm interfaceC741310Svm = this.l;
        if (interfaceC741310Svm != null) {
            interfaceC741310Svm.LIZJ(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            EditEffectVideoModel editEffectVideoModel = (EditEffectVideoModel) C738830Srm.LIZIZ(activity, this).get(EditEffectVideoModel.class);
            if (editEffectVideoModel.a != null) {
                ArrayList<EffectPointModel> arrayList = this.f2256m;
                ArrayList<EffectPointModel> arrayListCi = editEffectVideoModel.Yk1().ci();
                ArrayList arrayList2 = new ArrayList();
                Iterator<EffectPointModel> it = arrayListCi.iterator();
                while (it.hasNext()) {
                    EffectPointModel next = it.next();
                    EffectPointModel effectPointModel = next;
                    String str = this.d;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                        str = null;
                    }
                    if (Intrinsics.areEqual(str, effectPointModel.getCategory())) {
                        arrayList2.add(next);
                    }
                }
                arrayList.addAll(arrayList2);
            }
        }
    }

    public final void showLoading(boolean z) {
        AVStatusView aVStatusView = null;
        if (z) {
            _$_findCachedViewById(R.id.pw7).setVisibility(0);
            _$_findCachedViewById(R.id.vq8).setVisibility(8);
            AVStatusView aVStatusView2 = this.j;
            if (aVStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            } else {
                aVStatusView = aVStatusView2;
            }
            aVStatusView.setVisibility(0);
            aVStatusView.setStatus(0);
            return;
        }
        AVStatusView aVStatusView3 = this.j;
        if (aVStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
        } else {
            aVStatusView = aVStatusView3;
        }
        aVStatusView.LIZIZ();
        _$_findCachedViewById(R.id.pw7).setVisibility(8);
        _$_findCachedViewById(R.id.vq8).setVisibility(0);
    }

    public final void xV(int i) {
        InterfaceC741310Svm interfaceC741310Svm;
        C0GDR effectPlatform;
        if (CukaieManifest.LIZJ()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i2 = 0;
            for (Object obj : vV()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                linkedHashSet.add(((Effect) obj).getId());
                i2 = i3;
            }
        }
        if (this.h < 0) {
            return;
        }
        int size = vV().size();
        for (int i4 = i + 1; i4 < size; i4++) {
            InterfaceC741310Svm interfaceC741310Svm2 = this.l;
            if (interfaceC741310Svm2 == null || (effectPlatform = interfaceC741310Svm2.getEffectPlatform()) == null || !effectPlatform.LJJIIJZLJL(vV().get(i4), true, false)) {
                if (i4 != -1 && (interfaceC741310Svm = this.l) != null) {
                    interfaceC741310Svm.LJ(vV().get(i4));
                    return;
                }
                return;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(view.getContext());
        linearLayoutManager.setOrientation(0);
        this.f = linearLayoutManager;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.vq8);
        LinearLayoutManager linearLayoutManager2 = this.f;
        if (linearLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
            linearLayoutManager2 = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager2);
    }

    public final void zV(EffectPointModel effectPointModel, boolean z) {
        Intrinsics.checkNotNullParameter(effectPointModel, "effectPointModel");
        if (z && !this.f2256m.contains(effectPointModel)) {
            this.f2256m.add(effectPointModel);
        } else {
            if (!this.f2256m.contains(effectPointModel)) {
                return;
            }
            this.f2256m.remove(effectPointModel);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d128e, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l7m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AVStatusView aVStatusView = (AVStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.j = aVStatusView;
        if (aVStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            aVStatusView = null;
        }
        C1327960kYJ c1327960kYJLIZ = C1327960kYJ.LIZ(getContext());
        c1327960kYJLIZ.LJ = 1;
        aVStatusView.LIZJ(c1327960kYJLIZ, 1);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
