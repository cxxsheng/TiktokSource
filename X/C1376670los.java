package X;

import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0los, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376670los implements ByteXGenericLifecycleObserver {
    public final FragmentActivity a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C1376670los(FragmentActivity fragmentActivity, NormalTitleBar normalTitleBar) {
        this.a = fragmentActivity;
        float f = C1361470lQM.LIZ;
        if (normalTitleBar != null) {
            ImageView startBtn = normalTitleBar.getStartBtn();
            if (startBtn != null) {
                startBtn.setImageResource(R.drawable.__res_0x7f08211e);
            }
            normalTitleBar.setTitleColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(normalTitleBar.getContext(), R.color.ConstTextInverse));
            normalTitleBar.showDividerLine(false);
        }
        normalTitleBar.setOnTitleBarClickListener(new C1377250lpo(this));
        fragmentActivity.getLifecycle().addObserver(this);
    }
}
