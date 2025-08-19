package X;

import Y.ACListenerS55S0200000_43;
import Y.ACListenerS80S0100000_43;
import Y.AObjectS332S0100000_43;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.widget.LinkNoScrollViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.176e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210169176e extends AnonymousClass1754<AnonymousClass1762<?>> implements C040J {
    public static final /* synthetic */ int o = 0;
    public DataCenter g;
    public C210217178a h;
    public C178Y j;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4391m;
    public ViewGroup n;
    public Map<Integer, View> f = new LinkedHashMap();
    public final int k = 2;

    @Override // X.C040J
    public final boolean LJLLI() {
        return true;
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/multianchor/dialog/fragment/InteractRecordContainerFragment";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractRecordContainerFragment";
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        return "";
    }

    @Override // X.AnonymousClass1754
    public final ViewGroup BV() {
        return this.n;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f.clear();
    }

    @Override // X.AnonymousClass1754
    public final float wV() {
        if (AnonymousClass1701.LIZ.LJIIIIZZ().getEnable()) {
            return C1752906my.LIZLLL(C1621630sBy.LJI(), C1752906my.LIZIZ(C1621630sBy.LJI()) * C176F.LIZ(r3)) - 48;
        }
        return 432.0f;
    }

    public final boolean EV(int i) throws Resources.NotFoundException {
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.vpu);
        if (viewPager != null && viewPager.getCurrentItem() == i) {
            return false;
        }
        ViewPager viewPager2 = (ViewPager) _$_findCachedViewById(R.id.vpu);
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(i);
        }
        return true;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void FV(TabLayout.Tab tab, boolean z) {
        CharSequence text;
        int i;
        boolean z2;
        if (tab != null) {
            text = tab.getText();
        } else {
            text = null;
        }
        String strValueOf = String.valueOf(text);
        int length = strValueOf.length() - 1;
        int i2 = 0;
        boolean z3 = false;
        while (i2 <= length) {
            if (!z3) {
                i = i2;
            } else {
                i = length;
            }
            if (Intrinsics.compare((int) strValueOf.charAt(i), 32) <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z3) {
                if (!z2) {
                    z3 = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String string = strValueOf.subSequence(i2, length + 1).toString();
        SpannableString spannableString = new SpannableString(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(z ? 1 : 0), 0, string.length(), 17);
        if (tab != null) {
            tab.setText(spannableString);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TabLayout.Tab tabAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TabLayout.Tab tabAt2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        TabLayout.Tab tabAt3;
        View view2;
        TabLayout.Tab tabAt4;
        View view3;
        TabLayout.Tab tabAt5;
        TabLayout.Tab tabAt6;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((LinkNoScrollViewPager) _$_findCachedViewById(R.id.vpu)).setScrollEnable(this);
        ((ViewPager) _$_findCachedViewById(R.id.vpu)).setOffscreenPageLimit(this.k);
        final FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            ((ViewPager) _$_findCachedViewById(R.id.vpu)).setAdapter(new FragmentStatePagerAdapter(fragmentManager) { // from class: X.178Z
                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return this.k;
                }

                @Override // androidx.fragment.app.FragmentStatePagerAdapter
                public final Fragment getItem(int i) {
                    boolean z;
                    C04YA c04ya;
                    IRoom iRoomK6;
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str = "pk_banner";
                    IRoom iRoomK62 = null;
                    if (z) {
                        C210169176e c210169176e = this;
                        C04YA c04ya2 = c210169176e.h;
                        c04ya = c04ya2;
                        if (c04ya2 == null) {
                            InterfaceC210136174x interfaceC210136174x = c210169176e.c;
                            DataCenter dataCenter = c210169176e.g;
                            Intrinsics.checkNotNull(dataCenter);
                            int i2 = this.l;
                            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                            C210217178a c210217178a = new C210217178a();
                            c210217178a.e = new C210198177h(c210217178a);
                            c210217178a.c = interfaceC210136174x;
                            c210217178a.j = dataCenter;
                            InterfaceC15980067j.LJJLIL.getClass();
                            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                            if (interfaceC1642330sjM != null) {
                                iRoomK6 = interfaceC1642330sjM.k6();
                            } else {
                                iRoomK6 = null;
                            }
                            c210217178a.k = iRoomK6;
                            c210217178a.q = new AnonymousClass1792();
                            c210217178a.o = i2;
                            c210217178a.n = false;
                            c210217178a.u = false;
                            c210217178a.v = "";
                            c210217178a.w = null;
                            c210217178a.x = null;
                            c210217178a.C = true;
                            c210217178a.D = false;
                            c210217178a.z = new AObjectS332S0100000_43(this, 80);
                            C210169176e c210169176e2 = this;
                            if (!c210169176e2.f4391m) {
                                str = "link_banner";
                            }
                            c210217178a.g = str;
                            ViewPager viewPager = (ViewPager) c210169176e2._$_findCachedViewById(R.id.vpu);
                            if (viewPager != null && viewPager.getCurrentItem() == 1 && !c210217178a.E) {
                                Function1<? super CharSequence, Unit> function1 = c210217178a.z;
                                if (function1 != null) {
                                    function1.invoke(c210217178a.y);
                                }
                                c210217178a.JV();
                                c210217178a.E = true;
                            }
                            this.h = c210217178a;
                            c04ya = c210217178a;
                        }
                    } else {
                        C210169176e c210169176e3 = this;
                        C04YA c04ya3 = c210169176e3.j;
                        c04ya = c04ya3;
                        if (c04ya3 == null) {
                            InterfaceC210136174x interfaceC210136174x2 = c210169176e3.c;
                            DataCenter dataCenter2 = c210169176e3.g;
                            Intrinsics.checkNotNull(dataCenter2);
                            int i3 = this.l;
                            Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                            C178Y c178y = new C178Y();
                            c178y.e = new C210197177g(c178y);
                            c178y.c = interfaceC210136174x2;
                            c178y.h = dataCenter2;
                            InterfaceC15980067j.LJJLIL.getClass();
                            InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                            if (interfaceC1642330sjM2 != null) {
                                iRoomK62 = interfaceC1642330sjM2.k6();
                            }
                            c178y.j = iRoomK62;
                            c178y.o = new AnonymousClass1792();
                            c178y.f4397m = i3;
                            c178y.s = false;
                            c178y.x = true;
                            c178y.y = false;
                            c178y.u = new AObjectS332S0100000_43(this, 81);
                            C210169176e c210169176e4 = this;
                            if (!c210169176e4.f4391m) {
                                str = "link_banner";
                            }
                            c178y.g = str;
                            ViewPager viewPager2 = (ViewPager) c210169176e4._$_findCachedViewById(R.id.vpu);
                            if (viewPager2 != null && viewPager2.getCurrentItem() == 0 && !c178y.z) {
                                Function1<? super CharSequence, Unit> function12 = c178y.u;
                                if (function12 != null) {
                                    function12.invoke(c178y.f4398t);
                                }
                                c178y.JV();
                                c178y.z = true;
                            }
                            this.j = c178y;
                            return c178y;
                        }
                    }
                    return c04ya;
                }
            });
        }
        _$_findCachedViewById(R.id.zpb).setBackgroundColor(-1);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d39c5, (ViewGroup) null);
        this.n = viewGroup;
        if (viewGroup != null) {
            TabLayout tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0tf_res_0x7f0aae86);
            int i = this.k;
            while (true) {
                int i2 = i - 1;
                if (i <= 0) {
                    break;
                }
                if (tabLayout != null) {
                    tabLayout.addTab(tabLayout.newTab());
                }
                i = i2;
            }
            TabLayout tabLayout2 = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0tf_res_0x7f0aae86);
            if (tabLayout2 != null) {
                tabLayout2.setupWithViewPager((ViewPager) _$_findCachedViewById(R.id.vpu));
            }
            TabLayout tabLayout3 = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0tf_res_0x7f0aae86);
            if (tabLayout3 != null && (tabAt6 = tabLayout3.getTabAt(0)) != null) {
                tabAt6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b8b));
            }
            TabLayout tabLayout4 = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0tf_res_0x7f0aae86);
            if (tabLayout4 != null && (tabAt5 = tabLayout4.getTabAt(1)) != null) {
                tabAt5.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119c64));
            }
            TabLayout tabLayout5 = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0tf_res_0x7f0aae86);
            if (tabLayout5 != null) {
                tabLayout5.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.177M
                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabReselected(TabLayout.Tab tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabSelected(TabLayout.Tab tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        if (tab.getText() == null) {
                            return;
                        }
                        this.a.FV(tab, true);
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabUnselected(TabLayout.Tab tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        if (tab.getText() == null) {
                            return;
                        }
                        this.a.FV(tab, false);
                    }
                });
            }
            TabLayout tabLayout6 = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0tf_res_0x7f0aae86);
            if (tabLayout6 != null && (tabAt4 = tabLayout6.getTabAt(0)) != null) {
                Object objLJ = C624702Pa.LJ(tabAt4);
                if ((objLJ instanceof View) && (view3 = (View) objLJ) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS55S0200000_43(viewGroup, this, 3));
                }
            }
            TabLayout tabLayout7 = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0tf_res_0x7f0aae86);
            if (tabLayout7 != null && (tabAt3 = tabLayout7.getTabAt(1)) != null) {
                Object objLJ2 = C624702Pa.LJ(tabAt3);
                if ((objLJ2 instanceof View) && (view2 = (View) objLJ2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS55S0200000_43(viewGroup, this, 4));
                }
            }
            TabLayout tabLayout8 = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0tf_res_0x7f0aae86);
            if (tabLayout8 != null) {
                tabLayout8.setSelectedTabIndicatorColor(0);
            }
            TabLayout tabLayout9 = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0tf_res_0x7f0aae86);
            if (tabLayout9 != null) {
                tabLayout9.setSelectedTabIndicatorHeight(0);
            }
        }
        ViewGroup viewGroup2 = this.n;
        if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.iv_back)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS80S0100000_43(this, 26));
        }
        ViewGroup viewGroup3 = this.n;
        if (viewGroup3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id._1_1_res_0x7f0ab7e1)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS80S0100000_43(this, 27));
        }
        ((ViewPager) _$_findCachedViewById(R.id.vpu)).addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.178s
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i3) {
                super.onPageSelected(i3);
                if (i3 != 0) {
                    C210169176e c210169176e = this.a;
                    C178Y c178y = c210169176e.j;
                    if (c178y != null) {
                        c178y.z = false;
                    }
                    C210217178a c210217178a = c210169176e.h;
                    if (c210217178a != null) {
                        Function1<? super CharSequence, Unit> function1 = c210217178a.z;
                        if (function1 != null) {
                            function1.invoke(c210217178a.y);
                        }
                        c210217178a.JV();
                        c210217178a.E = true;
                        return;
                    }
                    return;
                }
                C210169176e c210169176e2 = this.a;
                C210217178a c210217178a2 = c210169176e2.h;
                if (c210217178a2 != null) {
                    c210217178a2.E = false;
                }
                C178Y c178y2 = c210169176e2.j;
                if (c178y2 == null) {
                    return;
                }
                Function1<? super CharSequence, Unit> function12 = c178y2.u;
                if (function12 != null) {
                    function12.invoke(c178y2.f4398t);
                }
                c178y2.JV();
                c178y2.z = true;
            }
        });
        if (this.f4391m) {
            ((ViewPager) _$_findCachedViewById(R.id.vpu)).setCurrentItem(1);
        } else {
            ((ViewPager) _$_findCachedViewById(R.id.vpu)).setCurrentItem(0);
        }
        int i3 = this.k;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 == ((ViewPager) _$_findCachedViewById(R.id.vpu)).getCurrentItem()) {
                ViewGroup viewGroup4 = this.n;
                if (viewGroup4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id._0tf_res_0x7f0aae86);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                }
                TabLayout tabLayout10 = (TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                if (tabLayout10 != null) {
                    tabAt2 = tabLayout10.getTabAt(i4);
                } else {
                    tabAt2 = null;
                }
                FV(tabAt2, true);
            } else {
                ViewGroup viewGroup5 = this.n;
                if (viewGroup5 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id._0tf_res_0x7f0aae86);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                TabLayout tabLayout11 = (TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (tabLayout11 != null) {
                    tabAt = tabLayout11.getTabAt(i4);
                } else {
                    tabAt = null;
                }
                FV(tabAt, false);
            }
        }
        InterfaceC20899716jg perfManager = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPerfManager();
        if (perfManager != null) {
            perfManager.LJ();
        }
        ((InterfaceC210131174s) C1486680ogJ.LIZ(InterfaceC210131174s.class)).checkDegradeForNative("anchor_invite_panel");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39c4, viewGroup, false);
    }
}
