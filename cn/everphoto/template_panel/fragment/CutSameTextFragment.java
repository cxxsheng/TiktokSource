package cn.everphoto.template_panel.fragment;

import X.C04AB;
import X.C1356410lIC;
import X.C1362440lRv;
import X.C1377880lqp;
import X.C973010bJo;
import Y.AObjectS166S0100000_29;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import cn.everphohto.template_base.textedit.controller.PlayerTextEditController;
import cn.everphohto.template_base.textedit.view.PlayerTextEditExtraView;
import cn.everphoto.template_panel.helper.TextEditManager;
import cn.everphoto.template_panel.viewModel.CutSameMaterialViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CutSameTextFragment extends Fragment {
    public ViewGroup d;
    public ViewModelProvider h;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 19));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 20));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 18));

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        TextEditManager textEditManager = ((CutSameMaterialViewModel) this.g.getValue()).f5118m;
        if (textEditManager != null) {
            PlayerTextEditController playerTextEditController = textEditManager.LIZLLL;
            C1362440lRv c1362440lRv = playerTextEditController.LJ;
            if (c1362440lRv != null) {
                Intrinsics.checkNotNull(c1362440lRv);
                c1362440lRv.LJFF = null;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1362440lRv.LIZLLL);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1362440lRv.LIZJ);
                playerTextEditController.LJ = null;
            }
            C973010bJo c973010bJo = playerTextEditController.LJIILIIL;
            if (c973010bJo != null) {
                Iterator<String> it = c973010bJo.LJFF.keySet().iterator();
                while (it.hasNext()) {
                    Bitmap bitmap = c973010bJo.LJFF.get(it.next());
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
                c973010bJo.LJFF.clear();
            }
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

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        float fLIZ;
        float fLIZ2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((CutSameMaterialViewModel) this.g.getValue()).v.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 0));
        boolean zLIZ = C1356410lIC.LIZ(((C1377880lqp) this.e.getValue()).Zk1());
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.tku).getLayoutParams();
        if (zLIZ) {
            fLIZ = C04AB.LIZ(requireContext(), 258.0f);
        } else {
            fLIZ = C04AB.LIZ(requireContext(), 224.0f);
        }
        layoutParams.height = (int) fLIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.tku), layoutParams);
        ViewGroup.LayoutParams layoutParams2 = ((PlayerTextEditExtraView) _$_findCachedViewById(R.id.th__res_0x7f0a806a)).getPlayStatusViewGroup().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (zLIZ) {
            fLIZ2 = C04AB.LIZ(requireContext(), 258.0f);
        } else {
            fLIZ2 = C04AB.LIZ(requireContext(), 224.0f);
        }
        marginLayoutParams.bottomMargin = (int) fLIZ2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((PlayerTextEditExtraView) _$_findCachedViewById(R.id.th__res_0x7f0a806a)).getPlayStatusViewGroup(), marginLayoutParams);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0ade, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.d = viewGroup2;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return viewGroup2;
    }
}
