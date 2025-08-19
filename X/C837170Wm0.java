package X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockSelectTimeFragmentV2_ViewBinding;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.Iterator;

/* renamed from: X.0Wm0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C837170Wm0 extends AmeBaseFragment {
    public TextView c;
    public ViewGroup d;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/TimeLockSelectTimeFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TimeLockSelectTimeFragmentV2";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        Bundle arguments;
        super.onResume();
        if (TiktokSkinHelper.isNightMode() && (arguments = getArguments()) != null && arguments.getBoolean("from_parental", false)) {
            FragmentActivity activity = getActivity();
            View view = getView();
            if (view != null && activity != null) {
                ImmersionBar immersionBarWith = ImmersionBar.with(this);
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.init();
                C837210Wm4.LIZIZ(view, activity.findViewById(R.id.root));
                C837210Wm4.LJI(this.c);
                for (int i = 0; i < this.d.getChildCount(); i++) {
                    C837210Wm4.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.d, i), R.id.tv_left_text));
                }
                C837210Wm4.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        this.mUnBinder = new TimeLockSelectTimeFragmentV2_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        MutableLiveData<C837200Wm3> mutableLiveData = ((C837190Wm2) ViewModelProviders.of(getActivity()).get(C837190Wm2.class)).a;
        this.c.setText(getString(R.string.__res_0x7f118b5c));
        Iterator<C837200Wm3> it = C837200Wm3.LIZIZ.iterator();
        while (it.hasNext()) {
            C837200Wm3 next = it.next();
            C834490Whg c834490Whg = new C834490Whg(getContext());
            boolean z = false;
            c834490Whg.setStartText(getString(R.string.__res_0x7f118b85, Integer.valueOf(next.LIZ)));
            c834490Whg.setOnSettingItemClickListener(new C834500Whh(mutableLiveData, next));
            C837200Wm3 value = mutableLiveData.getValue();
            if (value != null && value.LIZ == next.LIZ) {
                z = true;
            }
            c834490Whg.setChecked(z);
            c834490Whg.setRippleColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0600c3));
            c834490Whg.setRippleDelayClick(true);
            c834490Whg.setRippleOverlay(true);
            c834490Whg.setRippleHover(true);
            ViewGroup viewGroup = this.d;
            viewGroup.addView(c834490Whg, viewGroup.getChildCount());
        }
        C837180Wm1.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zub));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d0a6c, viewGroup, false);
    }
}
