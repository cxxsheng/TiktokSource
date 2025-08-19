package X;

import Y.AObjectS186S0100000_51;
import Y.AObjectS76S0200000_20;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.AwemeSwitchButton;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: X.1HPH, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HPH implements InterfaceC19890912lM {
    public static QArchLiveData<Boolean> LJIILL;
    public final QPlayVM LIZ;
    public boolean LIZIZ;
    public final View LIZJ;
    public final List<C1HPK> LIZLLL;
    public final ViewPager LJ;
    public final ArrayList<AbstractC20033213Jv> LJFF = new ArrayList<>();
    public final String[] LJI = {"media info", "player", "mdl"};
    public boolean LJII = false;
    public final AObjectS186S0100000_51 LJIIIIZZ = new AObjectS186S0100000_51(this, 20);
    public final AObjectS186S0100000_51 LJIIIZ = new AObjectS186S0100000_51(this, 21);
    public final AObjectS186S0100000_51 LJIIJ = new AObjectS186S0100000_51(this, 22);
    public final AObjectS186S0100000_51 LJIIJJI = new AObjectS186S0100000_51(this, 23);
    public final AObjectS186S0100000_51 LJIIL = new AObjectS186S0100000_51(this, 24);
    public final AObjectS186S0100000_51 LJIILIIL = new AObjectS186S0100000_51(this, 25);
    public final AObjectS186S0100000_51 LJIILJJIL = new AObjectS186S0100000_51(this, 26);

    @Override // X.InterfaceC19890912lM
    public final /* synthetic */ void LIZ() {
    }

    @Override // X.InterfaceC19890912lM
    public final /* synthetic */ void LIZIZ() {
    }

    public final void LIZJ(C1025120cfr c1025120cfr) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        this.LIZ.j.observe(c1025120cfr, this.LJIIIIZZ);
        this.LIZ.c.observe(c1025120cfr, this.LJIIIZ);
        this.LIZ.v.observe(c1025120cfr, this.LJIIJ);
        this.LIZ.w.observe(c1025120cfr, this.LJIIJJI);
        this.LIZ.f10002m.observe(c1025120cfr, this.LJIIL);
        this.LIZ.x.observe(c1025120cfr, this.LJIILIIL);
        this.LIZ.g.observe(c1025120cfr, this.LJIILJJIL);
    }

    public C1HPH(Context context, FrameLayout frameLayout, Fragment fragment) throws Resources.NotFoundException {
        int i;
        AbstractC20033213Jv c1782980wOD;
        if (LJIILL == null) {
            QArchLiveData<Boolean> qArchLiveData = new QArchLiveData<>();
            LJIILL = qArchLiveData;
            qArchLiveData.setValue(Boolean.TRUE);
        }
        this.LIZLLL = new ArrayList();
        this.LIZ = (QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2814, (ViewGroup) null);
        frameLayout.addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
        this.LIZJ = frameLayout;
        ViewPager viewPager = new ViewPager(context);
        this.LJ = viewPager;
        viewPager.setId(hashCode());
        SceneContextHookUtil.setViewInvokePoint(viewPager, "com.ss.android.ugc.aweme.video.widget.PlayerDebugViewHolder.<init>()");
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f1j)).addView(viewPager, new FrameLayout.LayoutParams(-1, -1));
        final ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f1i);
        AwemeSwitchButton awemeSwitchButton = (AwemeSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f1h);
        boolean zBooleanValue = LJIILL.getValue().booleanValue();
        awemeSwitchButton.LIZIZ(zBooleanValue);
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 8;
        }
        viewGroup.setVisibility(i);
        awemeSwitchButton.setOnStateChangedListener(new InterfaceC835360Wj5() { // from class: X.1HPJ
            @Override // X.InterfaceC835360Wj5
            public final void LIZ(AwemeSwitchButton awemeSwitchButton2) {
                awemeSwitchButton2.LIZIZ(false);
                viewGroup.setVisibility(8);
                C1HPH.LJIILL.setValue(Boolean.FALSE);
            }

            @Override // X.InterfaceC835360Wj5
            public final void LIZIZ(AwemeSwitchButton awemeSwitchButton2) {
                awemeSwitchButton2.LIZIZ(true);
                viewGroup.setVisibility(0);
                C1HPH.LJIILL.setValue(Boolean.TRUE);
            }
        });
        LJIILL.observeForever(new AObjectS76S0200000_20(awemeSwitchButton, viewGroup, 10));
        int i2 = 0;
        while (true) {
            String[] strArr = this.LJI;
            if (i2 < strArr.length) {
                String str = strArr[i2];
                if ("media info".equals(str)) {
                    c1782980wOD = new AbstractC20033213Jv() { // from class: X.13Ju
                        public C20111613fr c;
                        public C20033013Jt d;
                        public int e;

                        @Override // X.AbstractC20033213Jv, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneFullName() {
                            return "com/ss/android/ugc/aweme/video/widget/MediaInfoFragment";
                        }

                        @Override // X.AbstractC20033213Jv, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneSimpleName() {
                            return "MediaInfoFragment";
                        }

                        @Override // X.AbstractC20033213Jv, X.C1HPK
                        public final void ar() throws Throwable {
                            int i3 = this.e + 1;
                            this.e = i3;
                            if (i3 == 5 && this.c != null) {
                                HashMap map = (HashMap) ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).execCommand(C13PM.e);
                                for (String str2 : map.keySet()) {
                                    this.c.LIZ(str2, (String) map.get(str2));
                                }
                            }
                        }

                        @Override // X.AbstractC20033213Jv, X.C1HPK
                        public final void Mx(C20033013Jt c20033013Jt) {
                            C20111613fr c20111613fr;
                            if (c20033013Jt != null && (c20111613fr = this.c) != null) {
                                this.e = 0;
                                this.d = c20033013Jt;
                                uV(c20111613fr, c20033013Jt);
                            }
                        }

                        public static void uV(C20111613fr c20111613fr, C20033013Jt c20033013Jt) {
                            if (c20033013Jt != null && c20111613fr != null) {
                                try {
                                    throw null;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.w.med39", "upliui", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                        }

                        @Override // androidx.fragment.app.Fragment
                        public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup2, Bundle bundle) {
                            C20111613fr c20111613fr = this.c;
                            if (c20111613fr != null) {
                                return c20111613fr.LIZ.LIZIZ;
                            }
                            if (viewGroup2 != null) {
                                this.c = new C20111613fr(viewGroup2.getContext());
                            } else {
                                this.c = new C20111613fr(getContext());
                            }
                            uV(this.c, this.d);
                            return this.c.LIZ.LIZIZ;
                        }
                    };
                } else if ("player".equals(str)) {
                    c1782980wOD = new AbstractC20033213Jv() { // from class: X.13Js
                        public C20111613fr c;
                        public final List<C0IMV> d = new ArrayList();
                        public String e;
                        public long f;
                        public long g;
                        public long h;
                        public long j;
                        public long k;
                        public long l;

                        @Override // X.AbstractC20033213Jv, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneFullName() {
                            return "com/ss/android/ugc/aweme/video/widget/PlayerEventFragment";
                        }

                        @Override // X.AbstractC20033213Jv, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneSimpleName() {
                            return "PlayerEventFragment";
                        }

                        @Override // X.AbstractC20033213Jv, X.C1HPK
                        public final void Mx(C20033013Jt c20033013Jt) throws Throwable {
                            C20111613fr c20111613fr = this.c;
                            if (c20111613fr != null) {
                                c20033013Jt.getClass();
                                c20111613fr.LIZIZ(R.string.__res_0x7f116b9c, "buffer");
                            }
                        }

                        @Override // X.AbstractC20033213Jv, X.C1HPK
                        public final void NF(int i3) throws Throwable {
                            C20111613fr c20111613fr = this.c;
                            if (c20111613fr != null) {
                                c20111613fr.LIZIZ(R.string.__res_0x7f1155df, String.valueOf(i3));
                            }
                        }

                        @Override // X.AbstractC20033213Jv, X.C1HPK
                        public final void d4(C0IMV c0imv) throws Throwable {
                            C20111613fr c20111613fr = this.c;
                            if (c20111613fr == null) {
                                ((ArrayList) this.d).add(c0imv);
                            } else {
                                uV(c20111613fr, c0imv);
                            }
                        }

                        @Override // X.AbstractC20033213Jv, X.C1HPK
                        public final void onPreparePlay(String str2) {
                            C0IMV c0imv = new C0IMV(str2);
                            c0imv.LIZIZ = 0;
                            c0imv.LIZLLL = System.currentTimeMillis();
                            d4(c0imv);
                        }

                        public final void wV(C20111613fr c20111613fr) throws Throwable {
                            if (c20111613fr != null) {
                                c20111613fr.LIZIZ(R.string.__res_0x7f1184e6, "N/A");
                                c20111613fr.LIZIZ(R.string.__res_0x7f116b9c, "N/A");
                                c20111613fr.LIZIZ(R.string.__res_0x7f113070, "N/A");
                                c20111613fr.LIZIZ(R.string.__res_0x7f113073, "N/A");
                                c20111613fr.LIZIZ(R.string.__res_0x7f11306f, "N/A");
                                c20111613fr.LIZIZ(R.string.__res_0x7f113074, "N/A");
                                c20111613fr.LIZIZ(R.string.__res_0x7f113072, "N/A");
                                c20111613fr.LIZIZ(R.string.__res_0x7f1130ac, "N/A");
                                c20111613fr.LIZIZ(R.string.__res_0x7f1155df, String.valueOf(0));
                            }
                            this.e = "";
                            this.f = 0L;
                            this.g = 0L;
                            this.h = 0L;
                            this.j = 0L;
                            this.k = 0L;
                            this.l = 0L;
                        }

                        public final void uV(C20111613fr c20111613fr, C0IMV c0imv) throws Throwable {
                            if (c0imv != null && c20111613fr != null) {
                                int i3 = c0imv.LIZIZ;
                                if (i3 == 0) {
                                    wV(c20111613fr);
                                    this.f = c0imv.LIZLLL;
                                    String str2 = c0imv.LIZ;
                                    this.e = str2;
                                    c20111613fr.LIZIZ(R.string.__res_0x7f1184e6, str2);
                                    return;
                                }
                                if (1 == i3) {
                                    long j = c0imv.LIZLLL;
                                    this.g = j;
                                    c20111613fr.LIZIZ(R.string.__res_0x7f113070, vV(c0imv.LIZJ, j, this.f, c0imv.LIZ));
                                    return;
                                }
                                if (4 == i3) {
                                    long j2 = c0imv.LIZLLL;
                                    this.h = j2;
                                    c20111613fr.LIZIZ(R.string.__res_0x7f113073, vV(c0imv.LIZJ, j2, this.g, c0imv.LIZ));
                                    return;
                                }
                                if (5 == i3) {
                                    long j3 = this.h;
                                    c0imv.LIZJ = j3;
                                    long j4 = c0imv.LIZLLL;
                                    this.j = j4;
                                    c20111613fr.LIZIZ(R.string.__res_0x7f11306f, vV(j3, j4, j3, c0imv.LIZ));
                                    return;
                                }
                                if (6 == i3) {
                                    long j5 = c0imv.LIZLLL;
                                    this.k = j5;
                                    c20111613fr.LIZIZ(R.string.__res_0x7f113074, vV(c0imv.LIZJ, j5, this.j, c0imv.LIZ));
                                    return;
                                }
                                if (7 != i3) {
                                    return;
                                }
                                long j6 = this.k;
                                c0imv.LIZJ = j6;
                                long j7 = c0imv.LIZLLL;
                                this.l = j7;
                                String strVV = vV(j6, j7, j6, c0imv.LIZ);
                                long j8 = this.k;
                                long j9 = this.h;
                                if (j8 >= j9 && j9 > 0) {
                                    c20111613fr.LIZIZ(R.string.__res_0x7f113072, strVV);
                                }
                                c20111613fr.LIZIZ(R.string.__res_0x7f1130ac, String.valueOf(this.l - this.f));
                            }
                        }

                        @Override // androidx.fragment.app.Fragment
                        public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup2, Bundle bundle) throws Throwable {
                            C20111613fr c20111613fr = this.c;
                            if (c20111613fr != null) {
                                return c20111613fr.LIZ.LIZIZ;
                            }
                            C20111613fr c20111613fr2 = new C20111613fr(viewGroup2.getContext());
                            this.c = c20111613fr2;
                            wV(c20111613fr2);
                            Iterator it = ((ArrayList) this.d).iterator();
                            while (it.hasNext()) {
                                uV(this.c, (C0IMV) it.next());
                            }
                            ((ArrayList) this.d).clear();
                            return this.c.LIZ.LIZIZ;
                        }

                        public final String vV(long j, long j2, long j3, String str2) {
                            StringBuilder sb = new StringBuilder();
                            Locale locale = Locale.US;
                            sb.append(String.format(locale, "%4d, since last: ", Long.valueOf(j2 - j)));
                            if (j3 > 0) {
                                sb.append(String.format(locale, "%3d", Long.valueOf(j - j3)));
                            } else {
                                sb.append("N/A");
                            }
                            if (!str2.equals(this.e)) {
                                sb.append(", id not match!!");
                            }
                            return sb.toString();
                        }
                    };
                } else if ("mdl".equals(str)) {
                    c1782980wOD = new C1782980wOD();
                } else {
                    c1782980wOD = null;
                }
                ((ArrayList) this.LIZLLL).add(c1782980wOD);
                this.LJFF.add(c1782980wOD);
                i2++;
            } else {
                ViewPager viewPager2 = this.LJ;
                final FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                final ArrayList<AbstractC20033213Jv> arrayList = this.LJFF;
                final String[] strArr2 = this.LJI;
                viewPager2.setAdapter(new FragmentPagerAdapter(childFragmentManager, arrayList, strArr2) { // from class: X.0B9c
                    public final ArrayList<AbstractC20033213Jv> a;
                    public final String[] b;

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final int getCount() {
                        return this.a.size();
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final CharSequence getPageTitle(int i3) {
                        return this.b[i3];
                    }

                    @Override // androidx.fragment.app.FragmentPagerAdapter
                    public final Fragment getItem(int i3) {
                        ArrayList<AbstractC20033213Jv> arrayList2 = this.a;
                        return arrayList2.get(i3 % arrayList2.size());
                    }

                    {
                        this.a = arrayList;
                        this.b = strArr2;
                    }
                });
                ((TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wn6)).setupWithViewPager(this.LJ);
                this.LJ.setCurrentItem(0);
                return;
            }
        }
    }
}
