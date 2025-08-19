package X;

import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EditEffectVideoModel;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AI1, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AI1 extends Fragment implements SceneInterface {
    public boolean d;
    public EditEffectVideoModel e;
    public C1827920xYh f;
    public C1827920xYh h;
    public Map<Integer, View> c = new LinkedHashMap();
    public boolean g = true;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/effect/TimeEffectTabFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TimeEffectTabFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final int vV() {
        C0S1H value;
        FragmentActivity activity = getActivity();
        if (activity == null || (value = ((EditEffectVideoModel) C0R63.LIZIZ(this, activity, null).get(EditEffectVideoModel.class)).Yk1().gi().getValue()) == null) {
            return 0;
        }
        return value.LJJJJI();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ViewModelProviders.of(activity).get(EditEffectVideoModel.class).getClass();
        }
    }

    public final View _$_findCachedViewById(int i) {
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

    public final String uV(long j) {
        int i;
        if (C1ANX.LIZJ(j)) {
            if (this.g) {
                this.g = false;
                i = R.string.__res_0x7f112a84;
            } else {
                i = R.string.__res_0x7f112a83;
            }
        } else {
            i = R.string.__res_0x7f112a82;
        }
        String string = getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(view.getContext());
        linearLayoutManager.setOrientation(0);
        ((RecyclerView) _$_findCachedViewById(R.id.vq8)).setLayoutManager(linearLayoutManager);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1827920xYh c1827920xYh = null;
            this.e = (EditEffectVideoModel) C0R63.LIZIZ(this, activity, null).get(EditEffectVideoModel.class);
            _$_findCachedViewById(R.id._1iz_res_0x7f0ab327).setVisibility(8);
            EditEffectVideoModel editEffectVideoModel = this.e;
            if (editEffectVideoModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                editEffectVideoModel = null;
            }
            ((LiveData) editEffectVideoModel.h.getValue()).observe(this, new AObjectS182S0100000_46(this, 120));
            EditEffectVideoModel editEffectVideoModel2 = this.e;
            if (editEffectVideoModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                editEffectVideoModel2 = null;
            }
            ((LiveData) editEffectVideoModel2.h.getValue()).setValue(new C1A98(vV(), 0));
            EditEffectVideoModel editEffectVideoModel3 = this.e;
            if (editEffectVideoModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                editEffectVideoModel3 = null;
            }
            editEffectVideoModel3.Yk1().ei().observe(this, new AObjectS182S0100000_46(this, BuildConfig.VERSION_CODE));
            EditEffectVideoModel editEffectVideoModel4 = this.e;
            if (editEffectVideoModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                editEffectVideoModel4 = null;
            }
            editEffectVideoModel4.Yk1().ii().observe(this, new AObjectS182S0100000_46(this, 122));
            C1827920xYh c1827920xYh2 = new C1827920xYh();
            this.f = c1827920xYh2;
            this.h = c1827920xYh2;
            this.d = C1ANX.LIZJ(vV());
            C1827920xYh c1827920xYh3 = this.f;
            if (c1827920xYh3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c1827920xYh3 = null;
            }
            c1827920xYh3.LLLLIL(this.d);
            EditEffectVideoModel editEffectVideoModel5 = this.e;
            if (editEffectVideoModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                editEffectVideoModel5 = null;
            }
            ((LiveData) editEffectVideoModel5.i.getValue()).observe(this, new AObjectS182S0100000_46(this, 123));
            C1827920xYh c1827920xYh4 = this.f;
            if (c1827920xYh4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c1827920xYh4 = null;
            }
            c1827920xYh4.b = new InterfaceC1827910xYg() { // from class: X.0SwG
                /* JADX WARN: Removed duplicated region for block: B:15:0x005e  */
                /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
                @Override // X.InterfaceC1827910xYg
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean onItemClick(int r11) {
                    /*
                        r10 = this;
                        X.1AI1 r0 = r10.LIZ
                        androidx.fragment.app.FragmentActivity r7 = r0.getActivity()
                        r6 = 0
                        if (r7 != 0) goto La
                        return r6
                    La:
                        X.1AI1 r0 = r10.LIZ
                        int r9 = r0.vV()
                        int r0 = r9 / 5
                        long r2 = (long) r0
                        r0 = 1000(0x3e8, double:4.94E-321)
                        long r4 = java.lang.Math.max(r2, r0)
                        r8 = 3
                        r0 = 2
                        if (r11 == r0) goto L42
                        if (r11 != r8) goto L4b
                        long r0 = (long) r9
                        long r0 = r0 - r4
                        float r3 = (float) r4
                        r2 = 1056964608(0x3f000000, float:0.5)
                        float r3 = r3 / r2
                        long r2 = (long) r3
                        long r0 = r0 + r2
                        boolean r0 = X.C1ANX.LIZJ(r0)
                    L2b:
                        if (r0 == 0) goto L4b
                        X.0w8Q r0 = com.ss.android.ugc.tools.view.widget.CukaieToast.LJ
                        r0.getClass()
                        r0 = 2131831427(0x7f112a83, float:1.929588E38)
                        java.lang.String r1 = r7.getString(r0)
                        com.ss.android.ugc.tools.view.widget.CukaieToast r0 = new com.ss.android.ugc.tools.view.widget.CukaieToast
                        r0.<init>(r7, r1, r6, r8)
                        r0.LIZ()
                        return r6
                    L42:
                        long r2 = (long) r9
                        long r0 = (long) r0
                        long r4 = r4 * r0
                        long r2 = r2 + r4
                        boolean r0 = X.C1ANX.LIZJ(r2)
                        goto L2b
                    L4b:
                        X.1AI1 r1 = r10.LIZ
                        r0 = 0
                        androidx.lifecycle.ViewModelProvider r1 = X.C0R63.LIZIZ(r1, r7, r0)
                        java.lang.Class<com.ss.android.ugc.aweme.effect.EditEffectVideoModel> r0 = com.ss.android.ugc.aweme.effect.EditEffectVideoModel.class
                        androidx.lifecycle.ViewModel r1 = r1.get(r0)
                        com.ss.android.ugc.aweme.effect.EditEffectVideoModel r1 = (com.ss.android.ugc.aweme.effect.EditEffectVideoModel) r1
                        boolean r0 = r1.d
                        if (r0 == 0) goto L73
                        X.0w8Q r0 = com.ss.android.ugc.tools.view.widget.CukaieToast.LJ
                        r0.getClass()
                        r0 = 2131831429(0x7f112a85, float:1.9295883E38)
                        java.lang.String r1 = r7.getString(r0)
                        com.ss.android.ugc.tools.view.widget.CukaieToast r0 = new com.ss.android.ugc.tools.view.widget.CukaieToast
                        r0.<init>(r7, r1, r6, r8)
                        r0.LIZ()
                        return r6
                    L73:
                        androidx.lifecycle.MutableLiveData r2 = r1.Zk1()
                        com.ss.android.ugc.aweme.shortvideo.model.VEEffectSelectOp r1 = new com.ss.android.ugc.aweme.shortvideo.model.VEEffectSelectOp
                        r0 = 1
                        r1.<init>(r0)
                        r1.mTimePosition = r11
                        r2.setValue(r1)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C741610SwG.onItemClick(int):boolean");
                }
            };
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.vq8);
            C1827920xYh c1827920xYh5 = this.f;
            if (c1827920xYh5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                c1827920xYh = c1827920xYh5;
            }
            recyclerView.setAdapter(c1827920xYh);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d128e, viewGroup, false);
    }
}
