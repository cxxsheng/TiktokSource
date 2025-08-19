package X;

import Y.AObjectS155S0100000_17;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EditEffectVideoModel;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.shortvideo.model.VEEffectSelectOp;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Svo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741330Svo extends AbstractC741370Svs {
    public static final /* synthetic */ int q = 0;
    public Map<Integer, View> n = new LinkedHashMap();
    public EditEffectVideoModel o;
    public C741470Sw2 p;

    @Override // X.AbstractC741370Svs, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/effect/StickerEffectTabFragment";
    }

    @Override // X.AbstractC741370Svs, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StickerEffectTabFragment";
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

    public final void AV() {
        C741470Sw2 c741470Sw2 = this.p;
        C741470Sw2 c741470Sw22 = null;
        if (c741470Sw2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
            c741470Sw2 = null;
        }
        if ((!c741470Sw2.b.isEmpty()) && (!this.f2256m.isEmpty())) {
            C741470Sw2 c741470Sw23 = this.p;
            if (c741470Sw23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
            } else {
                c741470Sw22 = c741470Sw23;
            }
            c741470Sw22.LLLLLIL(this.f2256m.get(0));
        }
    }

    @Override // X.C1FMT
    public final void Qb(Effect rawEffect) {
        Intrinsics.checkNotNullParameter(rawEffect, "rawEffect");
        int iIndexOf = vV().indexOf(rawEffect);
        if (iIndexOf >= 0) {
            C741470Sw2 c741470Sw2 = this.p;
            if (c741470Sw2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
                c741470Sw2 = null;
            }
            c741470Sw2.LLLLJI(iIndexOf, 8);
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
        super.onActivityCreated(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AV();
            EditEffectVideoModel editEffectVideoModel = (EditEffectVideoModel) C738830Srm.LIZIZ(activity, this).get(EditEffectVideoModel.class);
            this.o = editEffectVideoModel;
            EditEffectVideoModel editEffectVideoModel2 = null;
            if (editEffectVideoModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                editEffectVideoModel = null;
            }
            editEffectVideoModel.Yk1().hi().observe(this, new AObjectS155S0100000_17(this, 6));
            EditEffectVideoModel editEffectVideoModel3 = this.o;
            if (editEffectVideoModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            } else {
                editEffectVideoModel2 = editEffectVideoModel3;
            }
            ((LiveData) editEffectVideoModel2.g.getValue()).observe(this, new AObjectS155S0100000_17(this, 7));
            _$_findCachedViewById(R.id._1iz_res_0x7f0ab327).setVisibility(8);
        }
    }

    @Override // X.C1FMT
    public final void cm(Effect effect, ExceptionResult exceptionResult) {
        int iIndexOf;
        if (effect != null && (iIndexOf = vV().indexOf(effect)) >= 0) {
            C741470Sw2 c741470Sw2 = this.p;
            if (c741470Sw2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
                c741470Sw2 = null;
            }
            c741470Sw2.LLLLJI(iIndexOf, 32);
        }
    }

    @Override // X.AbstractC741370Svs
    public final void wV(DiffUtil.DiffResult result, List<? extends EffectModel> newEffectSource) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(newEffectSource, "newEffectSource");
        C741470Sw2 c741470Sw2 = this.p;
        C741470Sw2 c741470Sw22 = null;
        if (c741470Sw2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
            c741470Sw2 = null;
        }
        result.dispatchUpdatesTo(c741470Sw2);
        this.k = newEffectSource;
        C741470Sw2 c741470Sw23 = this.p;
        if (c741470Sw23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
        } else {
            c741470Sw22 = c741470Sw23;
        }
        c741470Sw22.LLLLL(this.k);
        AV();
    }

    @Override // X.AbstractC741370Svs, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((TextView) _$_findCachedViewById(R.id._1jq_res_0x7f0ab346)).setText(getString(R.string.__res_0x7f1107aa));
        _$_findCachedViewById(R.id.vq8);
        C741470Sw2 c741470Sw2 = new C741470Sw2(this.l);
        this.p = c741470Sw2;
        c741470Sw2.LLLLL(this.k);
        C741470Sw2 c741470Sw22 = this.p;
        C741470Sw2 c741470Sw23 = null;
        if (c741470Sw22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
            c741470Sw22 = null;
        }
        if ((!((ArrayList) c741470Sw22.b).isEmpty()) && (!this.f2256m.isEmpty())) {
            C741470Sw2 c741470Sw24 = this.p;
            if (c741470Sw24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
                c741470Sw24 = null;
            }
            c741470Sw24.LLLLLIL(this.f2256m.get(0));
        }
        C741470Sw2 c741470Sw25 = this.p;
        if (c741470Sw25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
            c741470Sw25 = null;
        }
        c741470Sw25.d = new InterfaceC741340Svp() { // from class: X.0Svr
            @Override // X.InterfaceC741340Svp
            public final void LIZ(int i, int i2, EffectModel effectModel) {
                C0GDR effectPlatform;
                C0GDR effectPlatform2;
                EditEffectVideoModel editEffectVideoModel = this.LIZ.o;
                EffectPointModel effectPointModelRemove = null;
                if (editEffectVideoModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    editEffectVideoModel = null;
                }
                C741330Svo c741330Svo = this.LIZ;
                Effect effect = c741330Svo.vV().get(i2);
                if (i == 2) {
                    InterfaceC741310Svm interfaceC741310Svm = c741330Svo.l;
                    if (interfaceC741310Svm != null && (effectPlatform2 = interfaceC741310Svm.getEffectPlatform()) != null && effectPlatform2.LJIJI(effect)) {
                        if (!c741330Svo.f2256m.isEmpty()) {
                            EffectPointModel effectPointModelRemove2 = c741330Svo.f2256m.remove(0);
                            Intrinsics.checkNotNullExpressionValue(effectPointModelRemove2, "removeAt(...)");
                            EffectPointModel effectPointModel = effectPointModelRemove2;
                            C908020Zcz<C713310Rri> c908020ZczHi = editEffectVideoModel.Yk1().hi();
                            int index = effectPointModel.getIndex();
                            String uuid = effectPointModel.getUuid();
                            C713310Rri c713310Rri = new C713310Rri();
                            c713310Rri.LJI = 7;
                            c713310Rri.LIZ = new int[]{index};
                            c713310Rri.LIZIZ = new String[]{uuid};
                            c908020ZczHi.setValue(c713310Rri);
                        }
                        ((TextView) c741330Svo._$_findCachedViewById(R.id._1jq_res_0x7f0ab346)).setText(c741330Svo.getString(R.string.__res_0x7f1107aa));
                        return;
                    }
                    return;
                }
                c741330Svo.xV(i2);
                InterfaceC741310Svm interfaceC741310Svm2 = c741330Svo.l;
                if (interfaceC741310Svm2 != null && (effectPlatform = interfaceC741310Svm2.getEffectPlatform()) != null && effectPlatform.LJIJI(effect)) {
                    MutableLiveData<VEEffectSelectOp> mutableLiveDataZk1 = editEffectVideoModel.Zk1();
                    if (!c741330Svo.f2256m.isEmpty()) {
                        effectPointModelRemove = c741330Svo.f2256m.remove(0);
                    }
                    VEEffectSelectOp vEEffectSelectOp = new VEEffectSelectOp(4);
                    vEEffectSelectOp.mEffectModel = effectModel;
                    vEEffectSelectOp.mPreviousModel = effectPointModelRemove;
                    mutableLiveDataZk1.setValue(vEEffectSelectOp);
                    LiveData liveData = (LiveData) editEffectVideoModel.k.getValue();
                    String str = effectModel.hint;
                    C741590SwE c741590SwE = new C741590SwE();
                    if (str == null) {
                        str = "";
                    }
                    c741590SwE.LIZIZ = str;
                    c741590SwE.LIZJ = 2000L;
                    liveData.setValue(c741590SwE);
                    ((TextView) c741330Svo._$_findCachedViewById(R.id._1jq_res_0x7f0ab346)).setText(c741330Svo.getString(R.string.__res_0x7f1107aa));
                    ArrayList<EffectPointModel> arrayListCi = editEffectVideoModel.Yk1().ci();
                    if (!arrayListCi.isEmpty()) {
                        c741330Svo.f2256m.add(arrayListCi.get(arrayListCi.size() - 1));
                        return;
                    } else {
                        CukaieManifest.LJFF().e("add effect fail");
                        return;
                    }
                }
                InterfaceC741310Svm interfaceC741310Svm3 = c741330Svo.l;
                if (interfaceC741310Svm3 != null) {
                    interfaceC741310Svm3.LJ(effect);
                }
            }
        };
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.vq8);
        C741470Sw2 c741470Sw26 = this.p;
        if (c741470Sw26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
        } else {
            c741470Sw23 = c741470Sw26;
        }
        recyclerView.setAdapter(c741470Sw23);
        uV();
    }

    @Override // X.C1FMT
    public final void cH(Effect rawEffect, Effect effect, boolean z) {
        Intrinsics.checkNotNullParameter(rawEffect, "rawEffect");
        int iIndexOf = vV().indexOf(rawEffect);
        if (iIndexOf >= 0) {
            C741470Sw2 c741470Sw2 = this.p;
            if (c741470Sw2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEffectAdapter");
                c741470Sw2 = null;
            }
            c741470Sw2.LLLLJI(iIndexOf, 16);
        }
    }
}
