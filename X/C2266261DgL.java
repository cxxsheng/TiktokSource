package X;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.view.swipeback.SwipeBackLayout;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1DgL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2266261DgL extends AbstractC1408070mdW {
    public final SwipeBackLayout c;

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
    }

    public C2266261DgL() {
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(HostAppInfoUtil.getHostApplication());
        this.c = swipeBackLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(swipeBackLayout, new ViewGroup.LayoutParams(-1, -1));
        swipeBackLayout.setBackgroundColor(0);
        swipeBackLayout.setOnSwipeBackListener(new InterfaceC2266281DgN() { // from class: X.1DgM
            @Override // X.InterfaceC2266281DgN
            public final void LIZ(FragmentActivity fragmentActivity) {
                if (fragmentActivity != null) {
                    fragmentActivity.finish();
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        SwipeBackLayout swipeBackLayout;
        super.onHiddenChanged(z);
        if (z && (swipeBackLayout = this.c) != null) {
            swipeBackLayout.getClass();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("SWIPEBACKFRAGMENT_STATE_SAVE_IS_HIDDEN", isHidden());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View view = getView();
        if (view instanceof SwipeBackLayout) {
            setBackground(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) view, 0));
        } else {
            setBackground(view);
        }
        if (view != null) {
            view.setClickable(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        if (bundle != null) {
            boolean z = bundle.getBoolean("SWIPEBACKFRAGMENT_STATE_SAVE_IS_HIDDEN");
            FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
            if (z) {
                fragmentTransactionBeginTransaction.hide(this);
            } else {
                fragmentTransactionBeginTransaction.show(this);
            }
            fragmentTransactionBeginTransaction.commit();
        }
        AnimationUtils.loadAnimation(getActivity(), R.anim.minigame_microapp_i_no_anim);
    }

    public final void setBackground(View view) {
        if (view != null && view.getBackground() == null) {
            if (getActivity() instanceof ActivityC489520J1n) {
                getActivity().getClass();
            }
            TypedArray typedArrayObtainStyledAttributes = getActivity().getTheme().obtainStyledAttributes(new int[]{android.R.attr.windowBackground});
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            view.setBackgroundResource(resourceId);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final Animation onCreateAnimation(int i, boolean z, int i2) {
        return super.onCreateAnimation(i, z, i2);
    }
}
