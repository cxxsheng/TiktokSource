package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0jvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303840jvP extends C0BKZ<TeenAmeBaseFragment> {
    public List<C1303860jvR> c;
    public HashMap<String, C1303860jvR> d;
    public List<C1303860jvR> e;
    public final FragmentManager f;
    public int g;
    public InterfaceC1303850jvQ h;

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        return -2;
    }

    @Override // X.C0BKZ
    public final void LJJIFFI(HashMap<Integer, TeenAmeBaseFragment> map) {
        InterfaceC1303850jvQ interfaceC1303850jvQ = this.h;
        if (interfaceC1303850jvQ != null) {
            interfaceC1303850jvQ.LIZJ(map);
        }
    }

    @Override // X.C0BKZ
    public final void LJJII(int i) {
        InterfaceC1303850jvQ interfaceC1303850jvQ = this.h;
        if (interfaceC1303850jvQ != null) {
            interfaceC1303850jvQ.LIZ();
        }
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final long getItemId(int i) {
        List<C1303860jvR> list;
        if (this.e != null && (list = this.c) != null) {
            return list.indexOf(((ArrayList) r0).get(i));
        }
        return i;
    }

    @Override // X.C0BKZ
    public final Fragment LJJI(int i) throws IllegalAccessException, InstantiationException {
        C1303860jvR c1303860jvR = (C1303860jvR) ((ArrayList) this.e).get(i);
        if (c1303860jvR != null) {
            try {
                TeenAmeBaseFragment teenAmeBaseFragmentNewInstance = c1303860jvR.LIZ.newInstance();
                Bundle bundle = c1303860jvR.LIZJ;
                if (bundle != null && teenAmeBaseFragmentNewInstance != null) {
                    teenAmeBaseFragmentNewInstance.setArguments(bundle);
                    return teenAmeBaseFragmentNewInstance;
                }
                return teenAmeBaseFragmentNewInstance;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ui.swi5", "cfr", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    public final TeenAmeBaseFragment LJJIII(String str) {
        int iLJJIIJ = LJJIIJ(str);
        Fragment fragment = null;
        if (iLJJIIJ < 0) {
            return null;
        }
        HashMap<Integer, T> map = this.b;
        if (map != 0 && !map.isEmpty()) {
            fragment = (Fragment) this.b.get(Integer.valueOf(iLJJIIJ));
        }
        return (TeenAmeBaseFragment) fragment;
    }

    public final int LJJIIJ(String str) {
        List<C1303860jvR> list = this.e;
        if (list != null) {
            int size = ((ArrayList) list).size();
            for (int i = 0; i < size; i++) {
                if (TextUtils.equals(str, ((C1303860jvR) ((ArrayList) this.e).get(i)).LIZIZ)) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final float getPageWidth(int i) {
        C1303860jvR c1303860jvR;
        if (i >= 0 && i < ((ArrayList) this.e).size() && (c1303860jvR = (C1303860jvR) ((ArrayList) this.e).get(i)) != null) {
            float f = c1303860jvR.LIZLLL;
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

    public C1303840jvP(FragmentManager fragmentManager, int i) {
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
