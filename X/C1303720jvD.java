package X;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0jvD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303720jvD extends C0BKZ<AbsFragment> {
    public List<C1303730jvE> c;
    public HashMap<String, C1303730jvE> d;
    public List<C1303730jvE> e;
    public final FragmentManager f;
    public int g;
    public InterfaceC1303740jvF h;

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        return -2;
    }

    @Override // X.C0BKZ
    public final void LJJIFFI(HashMap<Integer, AbsFragment> map) {
        InterfaceC1303740jvF interfaceC1303740jvF = this.h;
        if (interfaceC1303740jvF != null) {
            interfaceC1303740jvF.LIZJ(map);
        }
    }

    @Override // X.C0BKZ
    public final void LJJII(int i) {
        InterfaceC1303740jvF interfaceC1303740jvF = this.h;
        if (interfaceC1303740jvF != null) {
            interfaceC1303740jvF.LIZ();
        }
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final long getItemId(int i) {
        List<C1303730jvE> list;
        if (this.e != null && (list = this.c) != null) {
            return list.indexOf(((ArrayList) r0).get(i));
        }
        return i;
    }

    @Override // X.C0BKZ
    public final Fragment LJJI(int i) throws IllegalAccessException, InstantiationException {
        C1303730jvE c1303730jvE = (C1303730jvE) ((ArrayList) this.e).get(i);
        if (c1303730jvE != null) {
            try {
                AbsFragment absFragmentNewInstance = c1303730jvE.LIZ.newInstance();
                Bundle bundle = c1303730jvE.LIZJ;
                if (bundle != null && absFragmentNewInstance != null) {
                    absFragmentNewInstance.setArguments(bundle);
                    return absFragmentNewInstance;
                }
                return absFragmentNewInstance;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.ut.swi10", "cfr", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final float getPageWidth(int i) {
        C1303730jvE c1303730jvE;
        if (i >= 0 && i < ((ArrayList) this.e).size() && (c1303730jvE = (C1303730jvE) ((ArrayList) this.e).get(i)) != null) {
            float f = c1303730jvE.LIZLLL;
            if (f > 0.0f) {
                return f;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    @Override // X.C0BKZ
    public final /* bridge */ /* synthetic */ void LJJ(int i, Fragment fragment) {
    }

    public C1303720jvD(FragmentManager fragmentManager, int i) {
        super(fragmentManager, i);
        this.f = fragmentManager;
    }

    @Override // X.C0BKZ, androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        this.g = viewGroup.getId();
        return super.instantiateItem(viewGroup, i);
    }

    public static String makeFragmentName(int i, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android:switcher:");
        sb.append(i);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(j);
        return StringBuilderCache.release(sb);
    }
}
