package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectResManager;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W6T, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W6T extends PagerAdapter {
    public final Context a;
    public final List<String> b;
    public Function0<Unit> c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<String> list;
        if (C619602Nb.LIZ(this.b) || (list = this.b) == null) {
            return 1;
        }
        return list.size();
    }

    public C0W6T(Context context, List<String> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = list;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        String str;
        Function0<Unit> function0;
        List<String> list;
        Intrinsics.checkNotNullParameter(container, "container");
        FrameLayout frameLayout = new FrameLayout(this.a);
        ImageView imageView = new ImageView(this.a);
        ImageView imageView2 = new ImageView(this.a);
        try {
            list = this.b;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.cs.ima72", "ins8it", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (list != null) {
            str = list.get(i);
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        ColorEffectResManager colorEffectResManager = ColorEffectResManager.LIZ;
        if (ColorEffectResManager.LJ(str)) {
            imageView.setImageBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str));
            imageView2.setImageBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str));
        } else {
            imageView.setImageResource(R.drawable.__res_0x7f0840a3);
            imageView2.setImageResource(R.drawable.__res_0x7f0840a3);
        }
        imageView.setTag("csr_custom_tag_under_imageview_" + i);
        frameLayout.addView(imageView, 0);
        imageView2.setTag("csr_custom_tag_top_imageview_" + i);
        frameLayout.addView(imageView2, 1);
        container.addView(frameLayout, i);
        if (i == 0 && (function0 = this.c) != null) {
            function0.invoke();
        }
        return frameLayout;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if (object instanceof View) {
            view = (View) object;
        } else {
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
    }
}
