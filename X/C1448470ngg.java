package X;

import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.content.res.Resources;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.banner.view.AutoScrollViewPager;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ngg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448470ngg extends AbsPagerAdapter implements WeakHandler.IHandler {
    public final Context d;
    public final AutoScrollViewPager e;
    public InterfaceC1448500ngj f;
    public C0BAB g;
    public final ArrayList<C1463550o50> h;
    public final WeakHandler i;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.h.size();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (i != 1001) {
            if (i == 1002) {
                this.e.setCurrentItem(this.h.size() - 2, false);
                return;
            }
            return;
        }
        this.e.setCurrentItem(1, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1448470ngg(Context context, AutoScrollViewPager mViewPager) {
        super(context, LayoutInflater.from(context));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mViewPager, "mViewPager");
        this.d = context;
        this.e = mViewPager;
        this.h = new ArrayList<>();
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "PreviewBannerPageAdapter_<init>_mHandle");
        this.i = weakHandler;
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0ngh
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                if (i == this.a.h.size() - 1 && this.a.h.size() > 1) {
                    this.a.i.sendEmptyMessageDelayed(1001, 200L);
                } else if (i == 0 && this.a.h.size() > 1) {
                    this.a.i.sendEmptyMessageDelayed(1002, 200L);
                } else {
                    QmiHandler.removeCallbacksAndMessages2(this.a.i, null);
                }
                InterfaceC1448500ngj interfaceC1448500ngj = this.a.f;
                if (interfaceC1448500ngj != null) {
                    interfaceC1448500ngj.onPageSelected(i);
                }
            }
        });
    }

    @Override // com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
    }

    @Override // com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
        String str;
        String str2;
        if (i < 0) {
            i = 0;
        } else if (i >= this.h.size()) {
            i = this.h.size() - 1;
        }
        C1463550o50 c1463550o50 = this.h.get(i);
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d3874, viewGroup, false);
        }
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1bq_res_0x7f0ab206);
        if (c1463550o50 != null) {
            str = c1463550o50.a;
        } else {
            str = null;
        }
        ImageLoader.LJIIJ(hSImageView, str);
        if (c1463550o50 == null || (str2 = c1463550o50.f) == null) {
            str2 = "活动";
        }
        view.setContentDescription(str2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS19S0200000_6(c1463550o50, this, 166));
        Intrinsics.checkNotNull(view);
        return view;
    }
}
