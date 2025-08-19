package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.EditorSDK;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0STp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726140STp extends FragmentStatePagerAdapter {
    public final Context a;
    public final ArrayList<Fragment> b;
    public final List<C724320SMp> c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.c.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public final Fragment getItem(int i) {
        if (i >= 0 && i < this.c.size()) {
            Fragment fragment = this.b.get(i);
            Intrinsics.checkNotNullExpressionValue(fragment, "get(...)");
            return fragment;
        }
        return new Fragment();
    }

    public final View LJJ(int i, int i2) {
        boolean z;
        boolean z2;
        if (i >= 0 && i < this.c.size()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        View viewInflate = LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d0f5d, (ViewGroup) null);
        C724320SMp c724320SMp = this.c.get(i);
        String str = c724320SMp.LIZ;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            String str2 = c724320SMp.LIZJ;
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_g_res_0x7f0a9eb0).setVisibility(8);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zuh)).setVisibility(0);
                Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
                C0SV7 c0sv7 = C723210SIi.LIZ().LIZ().LIZJ;
                if (c0sv7 != null) {
                    Context context = this.a;
                    String str3 = c724320SMp.LIZJ;
                    Intrinsics.checkNotNull(str3);
                    c0sv7.LIZLLL(context, str3, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zuh), new C0LW2(new C0LW1()));
                }
                return viewInflate;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_g_res_0x7f0a9eb0).setVisibility(8);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zuh)).setVisibility(8);
            return viewInflate;
        }
        String str4 = c724320SMp.LIZJ;
        if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_g_res_0x7f0a9eb0).setVisibility(0);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zuh)).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_g_res_0x7f0a9eb0)).setText(c724320SMp.LIZ);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_g_res_0x7f0a9eb0)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, i2));
            Lazy<EditorSDK> lazy2 = EditorSDK.LIZLLL;
            C0SV7 c0sv72 = C723210SIi.LIZ().LIZ().LIZJ;
            if (c0sv72 != null) {
                Context context2 = this.a;
                String str5 = c724320SMp.LIZJ;
                Intrinsics.checkNotNull(str5);
                c0sv72.LIZLLL(context2, str5, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zuh), new C0LW2(new C0LW1()));
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_g_res_0x7f0a9eb0)).setText(c724320SMp.LIZ);
            return viewInflate;
        }
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zuh)).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_g_res_0x7f0a9eb0).setVisibility(0);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_g_res_0x7f0a9eb0)).setText(c724320SMp.LIZ);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_g_res_0x7f0a9eb0)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, i2));
        return viewInflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C726140STp(FragmentManager fragmentManager, FragmentActivity context, ArrayList fragmentList, List categoryList) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentList, "fragmentList");
        Intrinsics.checkNotNullParameter(categoryList, "categoryList");
        this.a = context;
        this.b = fragmentList;
        this.c = categoryList;
    }
}
