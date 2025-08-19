package X;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.common.activity.ECSearchActivity;

/* renamed from: X.0gPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168990gPu extends ViewModel {
    public int a = 2;

    public final void Yk1(C1174620gYz c1174620gYz, FragmentActivity fragmentActivity, boolean z) {
        if (fragmentActivity == null) {
            return;
        }
        boolean z2 = true;
        if (this.a != 1) {
            z2 = false;
        }
        if (fragmentActivity instanceof ECSearchActivity) {
            ImmersionBar immersionBarWith = ImmersionBar.with(fragmentActivity);
            immersionBarWith.statusBarDarkFont(!z2);
            immersionBarWith.init();
        }
        if (z2) {
            if (c1174620gYz != null) {
                ImageView backIconView = c1174620gYz.getBackIconView();
                if (backIconView != null) {
                    if (z) {
                        backIconView.setImageResource(R.drawable.__res_0x7f081a6a);
                    } else {
                        backIconView.setImageResource(R.drawable.__res_0x7f0873d3);
                    }
                }
                ImageView backIconViewV2 = c1174620gYz.getBackIconViewV2();
                if (backIconViewV2 != null) {
                    if (z) {
                        backIconViewV2.setImageResource(R.drawable.__res_0x7f081a6a);
                    } else {
                        backIconViewV2.setImageResource(R.drawable.__res_0x7f0873d3);
                    }
                }
                TextView searchTextView = c1174620gYz.getSearchTextView();
                if (searchTextView != null) {
                    searchTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f0601ad));
                    return;
                }
                return;
            }
            return;
        }
        if (c1174620gYz == null) {
            return;
        }
        ImageView backIconView2 = c1174620gYz.getBackIconView();
        if (backIconView2 != null) {
            if (z) {
                backIconView2.setImageResource(R.drawable.__res_0x7f081a69);
            } else {
                backIconView2.setImageResource(R.drawable.__res_0x7f087359);
            }
        }
        ImageView backIconViewV22 = c1174620gYz.getBackIconViewV2();
        if (backIconViewV22 != null) {
            if (z) {
                backIconViewV22.setImageResource(R.drawable.__res_0x7f081a69);
            } else {
                backIconViewV22.setImageResource(R.drawable.__res_0x7f0829f6);
            }
        }
        TextView searchTextView2 = c1174620gYz.getSearchTextView();
        if (searchTextView2 == null) {
            return;
        }
        searchTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f0601ae));
    }
}
