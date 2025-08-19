package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Xfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C858760Xfj extends C0BKZ<CommonPageFragment> {
    public List<C858740Xfh> c;
    public HashMap<String, C858740Xfh> d;
    public List<C858740Xfh> e;
    public final FragmentManager f;
    public int g;
    public InterfaceC858750Xfi h;
    public InterfaceC858770Xfk i;

    public void LJJIIJ(int i) {
    }

    public void LJJIIZ(String str) {
    }

    public <T> void LJJIJIIJI(Class<T> cls) {
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        return -2;
    }

    @Override // X.C0BKZ
    public final void LJJIFFI(HashMap<Integer, CommonPageFragment> map) {
        InterfaceC858750Xfi interfaceC858750Xfi = this.h;
        if (interfaceC858750Xfi != null) {
            interfaceC858750Xfi.LIZJ(map);
        }
    }

    @Override // X.C0BKZ
    public final void LJJII(int i) {
        InterfaceC858750Xfi interfaceC858750Xfi = this.h;
        if (interfaceC858750Xfi != null) {
            interfaceC858750Xfi.LIZ();
        }
    }

    public final void LJJIII(CommonPageFragment commonPageFragment) {
        if (this.i != null && (commonPageFragment instanceof C1351240l9r)) {
            C1351240l9r c1351240l9r = (C1351240l9r) commonPageFragment;
            c1351240l9r.v = false;
            VerticalViewPager viewPager = c1351240l9r.u.getViewPager();
            if (viewPager != null) {
                viewPager.setDisableScroll(true);
            }
        }
    }

    public final String LJJIJ(C858740Xfh c858740Xfh) {
        long jIndexOf;
        if (c858740Xfh == null) {
            jIndexOf = -1;
        } else {
            jIndexOf = this.c.indexOf(c858740Xfh);
        }
        return makeFragmentName(this.g, jIndexOf);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final long getItemId(int i) {
        List<C858740Xfh> list;
        if (this.e != null && (list = this.c) != null) {
            return list.indexOf(((ArrayList) r0).get(i));
        }
        return i;
    }

    @Override // X.C0BKZ
    public final Fragment LJJI(int i) throws IllegalAccessException, InstantiationException {
        C858740Xfh c858740Xfh = (C858740Xfh) ((ArrayList) this.e).get(i);
        if (c858740Xfh != null) {
            try {
                CommonPageFragment commonPageFragmentNewInstance = c858740Xfh.LIZ.newInstance();
                Bundle bundle = c858740Xfh.LIZJ;
                if (bundle != null && commonPageFragmentNewInstance != null) {
                    commonPageFragmentNewInstance.setArguments(bundle);
                    return commonPageFragmentNewInstance;
                }
                return commonPageFragmentNewInstance;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.swi5", "cfr", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    public final C858740Xfh LJJIIZI(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            C858740Xfh c858740Xfh = (C858740Xfh) it.next();
            if (str.equals(c858740Xfh.LIZIZ)) {
                return c858740Xfh;
            }
        }
        return null;
    }

    public final boolean LJJIJIIJIL(String str) {
        List<C858740Xfh> list = this.e;
        if (list != null) {
            int size = ((ArrayList) list).size();
            for (int i = 0; i < size; i++) {
                if (TextUtils.equals(str, ((C858740Xfh) ((ArrayList) this.e).get(i)).LIZIZ)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void LJJIJIL(String str) {
        C858740Xfh c858740Xfh;
        if (CollectionUtils.isEmpty(this.c) || CollectionUtils.isEmpty(this.e) || TextUtils.isEmpty(str) || (c858740Xfh = this.d.get(str)) == null) {
            return;
        }
        int size = ((ArrayList) this.e).size();
        int i = c858740Xfh.LJFF;
        if (size <= i || str.equals(((C858740Xfh) ((ArrayList) this.e).get(i)).LIZIZ)) {
            return;
        }
        C858740Xfh c858740Xfh2 = (C858740Xfh) ((ArrayList) this.e).get(c858740Xfh.LJFF);
        FragmentTransaction fragmentTransactionBeginTransaction = this.f.beginTransaction();
        Fragment fragmentFindFragmentByTag = this.f.findFragmentByTag(LJJIJ(c858740Xfh2));
        if (fragmentFindFragmentByTag != null) {
            fragmentTransactionBeginTransaction.hide(fragmentFindFragmentByTag);
        }
        Fragment fragmentFindFragmentByTag2 = this.f.findFragmentByTag(LJJIJ(c858740Xfh));
        if (fragmentFindFragmentByTag2 != null && fragmentFindFragmentByTag2.isAdded()) {
            fragmentTransactionBeginTransaction.show(fragmentFindFragmentByTag2);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        ((ArrayList) this.e).remove(c858740Xfh.LJFF);
        ((ArrayList) this.e).add(c858740Xfh.LJFF, c858740Xfh);
        InterfaceC858750Xfi interfaceC858750Xfi = this.h;
        if (interfaceC858750Xfi != null) {
            interfaceC858750Xfi.LIZIZ(this.e);
        }
        notifyDataSetChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    @Override // androidx.viewpager.widget.PagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float getPageWidth(int r8) {
        /*
            r7 = this;
            if (r8 < 0) goto La1
            java.util.List<X.0Xfh> r0 = r7.e
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r8 >= r0) goto La1
            java.util.List<X.0Xfh> r0 = r7.e
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r8)
            X.0Xfh r0 = (X.C858740Xfh) r0
        L16:
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L9e
            float r5 = r0.LIZLLL
            r1 = 0
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 <= 0) goto L9e
        L21:
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate r1 = com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate.INSTANCE
            boolean r1 = r1.LJII()
            if (r1 == 0) goto L9b
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getMainActivity()
            int r3 = com.bytedance.common.utility.UIUtils.getScreenWidth(r1)
            if (r0 == 0) goto L7d
            int r1 = r0.LJ
            if (r1 <= 0) goto L42
            if (r3 <= 0) goto L42
            double r1 = (double) r1
            int r1 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r1)
            float r5 = (float) r1
            float r5 = r5 * r6
            float r1 = (float) r3
            float r5 = r5 / r1
        L42:
            android.os.Bundle r2 = r0.LIZJ
            if (r2 == 0) goto L7d
            java.lang.String r1 = "use_fixed_width"
            r3 = 0
            boolean r1 = r2.getBoolean(r1, r3)
            if (r1 == 0) goto L7d
            android.os.Bundle r2 = r0.LIZJ
            java.lang.String r1 = "fixed_width_dp"
            int r4 = r2.getInt(r1, r3)
            if (r4 <= 0) goto L7d
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getMainActivity()
            if (r1 == 0) goto L94
            android.app.Activity r3 = com.ss.android.ugc.aweme.utils.ActivityStack.getMainActivity()
        L63:
            Y.AObjectS311S0100000_20 r2 = new Y.AObjectS311S0100000_20
            r1 = 3
            r2.<init>(r3, r1)
            java.lang.Object r1 = com.ss.aweme.paas.AwemePaasTargetUtilsKt.call(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r2 = r1.intValue()
            float r1 = (float) r4
            float r1 = r1 * r6
            float r5 = com.bytedance.common.utility.UIUtils.dip2Px(r3, r1)
            float r1 = (float) r2
            float r5 = r5 / r1
            r0.LIZLLL = r5
        L7d:
            boolean r1 = com.ss.android.ugc.aweme.pad_api.experiment.PadCoreSceneSplitScreenFixExperiment.LIZ()
            if (r1 == 0) goto La4
            if (r0 == 0) goto La4
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r0 = "page_setting"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La4
            int r0 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r0 <= 0) goto La4
            return r6
        L94:
            com.bytedance.ies.ugc.appcontext.AppContextManager r1 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r3 = r1.getApplicationContext()
            goto L63
        L9b:
            if (r0 == 0) goto L7d
            goto L42
        L9e:
            r5 = 1065353216(0x3f800000, float:1.0)
            goto L21
        La1:
            r0 = 0
            goto L16
        La4:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C858760Xfj.getPageWidth(int):float");
    }

    public C858760Xfj(FragmentManager fragmentManager, int i) {
        super(fragmentManager, i);
        this.f = fragmentManager;
    }

    @Override // X.C0BKZ
    public final /* bridge */ /* synthetic */ void LJJ(int i, Fragment fragment) {
        LJJIII((CommonPageFragment) fragment);
    }

    @Override // X.C0BKZ, androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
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
