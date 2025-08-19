package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.homepage.tab.ab.BottomTabDrawablePreloadOptAB;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.BottomTabDelegate;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.DefaultTextContentView;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FIp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2308761FIp implements InterfaceC2308791FIs {
    public final InterfaceC2308791FIs LIZ;

    @Override // X.InterfaceC2308791FIs
    public final TextView getTabTitle() {
        return this.LIZ.getTabTitle();
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJI(float f) {
        this.LIZ.LJI(f);
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJII(int i) {
        this.LIZ.LJII(i);
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJIIIZ(float f) {
        this.LIZ.LJIIIZ(f);
    }

    @Override // X.InterfaceC2308791FIs
    public final void updateStyle(int i) {
        this.LIZ.updateStyle(i);
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJFF(boolean z, boolean z2) {
        this.LIZ.LJFF(z, z2);
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJIIIIZZ(boolean z, C2307911FFi avatarType) {
        Intrinsics.checkNotNullParameter(avatarType, "avatarType");
        this.LIZ.LJIIIIZZ(z, avatarType);
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJIIJ(float f, C2307911FFi avatarType) {
        Intrinsics.checkNotNullParameter(avatarType, "avatarType");
        this.LIZ.LJIIJ(f, avatarType);
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJ(int i, boolean z, boolean z2) {
        this.LIZ.LJ(i, z, z2);
    }

    @Override // X.InterfaceC2308791FIs
    public final void LJIIJJI(String str, boolean z, boolean z2) {
        this.LIZ.LJIIJJI(str, z, z2);
    }

    public C2308761FIp(final BottomTabDelegate bottomTabDelegate, final View defaultContentRootView, int i) {
        InterfaceC2308791FIs defaultTextContentView;
        Intrinsics.checkNotNullParameter(bottomTabDelegate, "bottomTabDelegate");
        Intrinsics.checkNotNullParameter(defaultContentRootView, "defaultContentRootView");
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 5) {
                        defaultTextContentView = new DefaultTextContentView(bottomTabDelegate, defaultContentRootView);
                    } else {
                        LegouBizServiceDefault.LJJIJLIJ().LJJIIJZLJL(defaultContentRootView, bottomTabDelegate);
                        defaultTextContentView = new DefaultTextContentView(bottomTabDelegate, defaultContentRootView);
                    }
                } else {
                    defaultTextContentView = new InterfaceC2308791FIs(bottomTabDelegate, defaultContentRootView) { // from class: X.1FIo
                        public final BottomTabDelegate LIZ;
                        public final View LIZIZ;
                        public final View LIZJ;
                        public final DuxImageView LIZLLL;

                        @Override // X.InterfaceC2308791FIs
                        public final void LJI(float f) {
                        }

                        @Override // X.InterfaceC2308791FIs
                        public final TextView getTabTitle() {
                            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, R.id._0we_res_0x7f0aaefe);
                        }

                        @Override // X.InterfaceC2308791FIs
                        public final void LJIIIZ(float f) {
                            View view = this.LIZJ;
                            if (view != null) {
                                view.setAlpha(f);
                            }
                        }

                        public final void LIZ(C19908212o9 c19908212o9) {
                            DuxImageView duxImageView;
                            if (c19908212o9 == null) {
                                return;
                            }
                            Integer num = c19908212o9.LIZJ;
                            Drawable drawable = c19908212o9.LIZLLL;
                            if (drawable != null) {
                                DuxImageView duxImageView2 = this.LIZLLL;
                                if (duxImageView2 != null) {
                                    duxImageView2.setImageDrawable(drawable);
                                    return;
                                }
                                return;
                            }
                            if (num != null && (duxImageView = this.LIZLLL) != null) {
                                duxImageView.setImageResource(num.intValue());
                            }
                        }

                        @Override // X.InterfaceC2308791FIs
                        public final void updateStyle(int i2) {
                            if (i2 == 4) {
                                View view = this.LIZJ;
                                if (view != null) {
                                    view.setVisibility(0);
                                    return;
                                }
                                return;
                            }
                            View view2 = this.LIZJ;
                            if (view2 == null) {
                                return;
                            }
                            view2.setVisibility(8);
                        }

                        @Override // X.InterfaceC2308791FIs
                        public final void LJII(int i2) {
                            boolean zBooleanValue;
                            String str;
                            String str2;
                            C782350Ufm viewModel;
                            MutableLiveData<Boolean> mutableLiveData;
                            Boolean value;
                            boolean zIsSelected = this.LIZ.b.isSelected();
                            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                            if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null && (value = mutableLiveData.getValue()) != null) {
                                zBooleanValue = value.booleanValue();
                            } else {
                                zBooleanValue = true;
                            }
                            BottomTabDelegate bottomTabDelegate2 = this.LIZ;
                            String tabId = bottomTabDelegate2.c;
                            InterfaceC2308771FIq interfaceC2308771FIq = C2308821FIv.LIZ;
                            C1BNM c1bnm = bottomTabDelegate2.M;
                            Intrinsics.checkNotNullParameter(tabId, "tabId");
                            C19908212o9 c19908212o9LJ = C2308821FIv.LIZ.LJ(tabId, zIsSelected, zBooleanValue, false, c1bnm);
                            if (c19908212o9LJ != null && (str = c19908212o9LJ.LIZ) != null && str.length() != 0) {
                                try {
                                    View view = this.LIZIZ;
                                    Resources resources = this.LIZ.b.getResources();
                                    Object[] objArr = new Object[1];
                                    if (c19908212o9LJ == null || (str2 = c19908212o9LJ.LIZ) == null) {
                                        str2 = "";
                                    }
                                    objArr[0] = str2;
                                    view.setContentDescription(resources.getString(R.string.__res_0x7f111ee9, objArr));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.ui.bot.DefaultIconContentView", "updateTabStyle", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            LIZ(c19908212o9LJ);
                        }

                        @Override // X.InterfaceC2308791FIs
                        public final void LJFF(boolean z, boolean z2) {
                            View view = this.LIZJ;
                            if (view != null) {
                                view.setAlpha(C2308821FIv.LIZ(z, z2));
                            }
                        }

                        @Override // X.InterfaceC2308791FIs
                        public final void LJIIJ(float f, C2307911FFi avatarType) {
                            Intrinsics.checkNotNullParameter(avatarType, "avatarType");
                            this.LIZIZ.setAlpha(f);
                        }

                        @Override // X.InterfaceC2308791FIs
                        public final void LJIIIIZZ(boolean z, C2307911FFi avatarType) {
                            Intrinsics.checkNotNullParameter(avatarType, "avatarType");
                            if (z) {
                                this.LIZIZ.setVisibility(0);
                            } else {
                                this.LIZIZ.setVisibility(4);
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(bottomTabDelegate, "bottomTabDelegate");
                            Intrinsics.checkNotNullParameter(defaultContentRootView, "defaultContentRootView");
                            this.LIZ = bottomTabDelegate;
                            this.LIZIZ = defaultContentRootView;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(defaultContentRootView, R.id._43p_res_0x7f0ac954);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                            ((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).inflate();
                            this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(defaultContentRootView, R.id.zuj);
                            DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(defaultContentRootView, R.id.zui);
                            this.LIZLLL = duxImageView;
                            C1FJ4.LIZ.i4(duxImageView);
                        }

                        @Override // X.InterfaceC2308791FIs
                        public final void LJ(int i2, boolean z, boolean z2) {
                            BottomTabDelegate bottomTabDelegate2 = this.LIZ;
                            String tabId = bottomTabDelegate2.c;
                            InterfaceC2308771FIq interfaceC2308771FIq = C2308821FIv.LIZ;
                            C1BNM c1bnm = bottomTabDelegate2.M;
                            Intrinsics.checkNotNullParameter(tabId, "tabId");
                            LIZ(C2308821FIv.LIZ.LJ(tabId, z2, z, false, c1bnm));
                        }

                        @Override // X.InterfaceC2308791FIs
                        public final void LJIIJJI(String str, boolean z, boolean z2) {
                            boolean zBooleanValue;
                            C782350Ufm viewModel;
                            MutableLiveData<Boolean> mutableLiveData;
                            Boolean value;
                            boolean zIsSelected = this.LIZ.b.isSelected();
                            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                            if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null && (value = mutableLiveData.getValue()) != null) {
                                zBooleanValue = value.booleanValue();
                            } else {
                                zBooleanValue = true;
                            }
                            BottomTabDelegate bottomTabDelegate2 = this.LIZ;
                            String tabId = bottomTabDelegate2.c;
                            InterfaceC2308771FIq interfaceC2308771FIq = C2308821FIv.LIZ;
                            C1BNM c1bnm = bottomTabDelegate2.M;
                            Intrinsics.checkNotNullParameter(tabId, "tabId");
                            LIZ(C2308821FIv.LIZ.LJ(tabId, zIsSelected, zBooleanValue, false, c1bnm));
                        }
                    };
                }
            } else {
                defaultTextContentView = new InterfaceC2308791FIs(bottomTabDelegate, defaultContentRootView) { // from class: X.1FIn
                    public final BottomTabDelegate LIZ;
                    public final View LIZIZ;
                    public final View LIZJ;
                    public final DuxTextView LIZLLL;
                    public final DuxImageView LJ;
                    public boolean LJFF;

                    @Override // X.InterfaceC2308791FIs
                    public final void LJI(float f) {
                    }

                    @Override // X.InterfaceC2308791FIs
                    public final TextView getTabTitle() {
                        return this.LIZLLL;
                    }

                    @Override // X.InterfaceC2308791FIs
                    public final void LJIIIZ(float f) {
                        this.LIZJ.setAlpha(f);
                    }

                    @Override // X.InterfaceC2308791FIs
                    public final void updateStyle(int i2) {
                        if (i2 == 1) {
                            View view = this.LIZJ;
                            if (view != null) {
                                view.setVisibility(0);
                            }
                            DuxTextView duxTextView = this.LIZLLL;
                            if (duxTextView != null) {
                                duxTextView.setVisibility(0);
                            }
                            DuxImageView duxImageView = this.LJ;
                            if (duxImageView != null) {
                                duxImageView.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        View view2 = this.LIZJ;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        DuxTextView duxTextView2 = this.LIZLLL;
                        if (duxTextView2 != null) {
                            duxTextView2.setVisibility(8);
                        }
                        DuxImageView duxImageView2 = this.LJ;
                        if (duxImageView2 == null) {
                            return;
                        }
                        duxImageView2.setVisibility(8);
                    }

                    @Override // X.InterfaceC2308791FIs
                    public final void LJII(int i2) throws Resources.NotFoundException {
                        boolean z;
                        boolean zBooleanValue;
                        String str;
                        String str2;
                        C782350Ufm viewModel;
                        MutableLiveData<Boolean> mutableLiveData;
                        Boolean value;
                        if (i2 == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.LJFF = z;
                        boolean zIsSelected = this.LIZ.b.isSelected();
                        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null && (value = mutableLiveData.getValue()) != null) {
                            zBooleanValue = value.booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        boolean z2 = this.LJFF;
                        BottomTabDelegate bottomTabDelegate2 = this.LIZ;
                        String tabId = bottomTabDelegate2.c;
                        InterfaceC2308771FIq interfaceC2308771FIq = C2308821FIv.LIZ;
                        C1BNM c1bnm = bottomTabDelegate2.M;
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        C19908212o9 c19908212o9LJ = C2308821FIv.LIZ.LJ(tabId, zIsSelected, zBooleanValue, z2, c1bnm);
                        String str3 = null;
                        if (c19908212o9LJ != null && (str = c19908212o9LJ.LIZ) != null && str.length() != 0) {
                            View view = this.LIZJ;
                            Resources resources = this.LIZ.b.getResources();
                            Object[] objArr = new Object[1];
                            if (c19908212o9LJ == null || (str2 = c19908212o9LJ.LIZ) == null) {
                                str2 = "";
                            }
                            objArr[0] = str2;
                            view.setContentDescription(resources.getString(R.string.__res_0x7f111ee9, objArr));
                            DuxTextView duxTextView = this.LIZLLL;
                            if (c19908212o9LJ != null) {
                                str3 = c19908212o9LJ.LIZ;
                            }
                            duxTextView.setText(str3);
                        }
                        LIZ(c19908212o9LJ);
                    }

                    public final void LIZ(C19908212o9 c19908212o9) throws Resources.NotFoundException {
                        if (c19908212o9 == null) {
                            return;
                        }
                        Integer num = c19908212o9.LIZIZ;
                        Integer num2 = c19908212o9.LIZJ;
                        Drawable drawable = c19908212o9.LIZLLL;
                        Drawable drawable2 = null;
                        if (num != null) {
                            try {
                                if (((Boolean) BottomTabDrawablePreloadOptAB.LIZ.getValue()).booleanValue()) {
                                    this.LJ.setImageDrawable(this.LIZ.LJJIJIIJIL(num.intValue()));
                                    return;
                                }
                                DuxImageView duxImageView = this.LJ;
                                Resources resources = this.LIZ.b.getResources();
                                if (resources != null) {
                                    drawable2 = resources.getDrawable(num.intValue());
                                }
                                duxImageView.setImageDrawable(drawable2);
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.ui.bot.DefaultIconTextContentView", "updateIcon", "java/lang/Exception", ProfileManager.VERSION);
                                return;
                            }
                        }
                        if (drawable != null) {
                            this.LJ.setImageDrawable(drawable);
                            return;
                        }
                        if (num2 != null) {
                            try {
                                if (((Boolean) BottomTabDrawablePreloadOptAB.LIZ.getValue()).booleanValue()) {
                                    this.LJ.setImageDrawable(this.LIZ.LJJIJIIJIL(num2.intValue()));
                                    return;
                                }
                                DuxImageView duxImageView2 = this.LJ;
                                Resources resources2 = this.LIZ.b.getResources();
                                if (resources2 != null) {
                                    drawable2 = resources2.getDrawable(num2.intValue());
                                }
                                duxImageView2.setImageDrawable(drawable2);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.tab.ui.bot.DefaultIconTextContentView", "updateIcon", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }

                    @Override // X.InterfaceC2308791FIs
                    public final void LJFF(boolean z, boolean z2) {
                        this.LIZJ.setAlpha(C2308821FIv.LIZ(z, z2));
                    }

                    @Override // X.InterfaceC2308791FIs
                    public final void LJIIJ(float f, C2307911FFi avatarType) {
                        Intrinsics.checkNotNullParameter(avatarType, "avatarType");
                        if (Intrinsics.areEqual(avatarType, C2307931FFk.LIZ)) {
                            this.LIZIZ.setAlpha(f);
                        } else {
                            this.LJ.setAlpha(f);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(bottomTabDelegate, "bottomTabDelegate");
                        Intrinsics.checkNotNullParameter(defaultContentRootView, "defaultContentRootView");
                        this.LIZ = bottomTabDelegate;
                        this.LIZIZ = defaultContentRootView;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(defaultContentRootView, R.id._43r_res_0x7f0ac956);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        ((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).inflate();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(defaultContentRootView, R.id.zv0);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(defaultContentRootView, R.id.zv1);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        this.LIZLLL = duxTextView;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(defaultContentRootView, R.id.zvz);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        DuxImageView duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                        this.LJ = duxImageView;
                        C1FJ4 c1fj4 = C1FJ4.LIZ;
                        c1fj4.Q3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                        c1fj4.u4(duxTextView);
                        c1fj4.L3(duxTextView);
                        c1fj4.f4(duxTextView);
                        c1fj4.Y3(duxImageView);
                    }

                    @Override // X.InterfaceC2308791FIs
                    public final void LJIIIIZZ(boolean z, C2307911FFi avatarType) {
                        Intrinsics.checkNotNullParameter(avatarType, "avatarType");
                        if (Intrinsics.areEqual(avatarType, C2307931FFk.LIZ)) {
                            if (z) {
                                this.LIZIZ.setVisibility(0);
                                return;
                            } else {
                                this.LIZIZ.setVisibility(4);
                                return;
                            }
                        }
                        if (z) {
                            int i2 = this.LIZ.I;
                            if (i2 == 3) {
                                this.LIZJ.setVisibility(4);
                                this.LIZLLL.setVisibility(4);
                                this.LJ.setVisibility(4);
                                return;
                            } else {
                                if (i2 != 1) {
                                    return;
                                }
                                this.LIZJ.setVisibility(0);
                                this.LIZLLL.setVisibility(0);
                                this.LJ.setVisibility(0);
                                return;
                            }
                        }
                        this.LIZJ.setVisibility(0);
                        this.LIZLLL.setVisibility(0);
                        this.LJ.setVisibility(4);
                    }

                    @Override // X.InterfaceC2308791FIs
                    public final void LJ(int i2, boolean z, boolean z2) throws Resources.NotFoundException {
                        this.LIZLLL.setTextColor(i2);
                        boolean z3 = this.LJFF;
                        BottomTabDelegate bottomTabDelegate2 = this.LIZ;
                        String tabId = bottomTabDelegate2.c;
                        InterfaceC2308771FIq interfaceC2308771FIq = C2308821FIv.LIZ;
                        C1BNM c1bnm = bottomTabDelegate2.M;
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        LIZ(C2308821FIv.LIZ.LJ(tabId, z2, z, z3, c1bnm));
                    }

                    @Override // X.InterfaceC2308791FIs
                    public final void LJIIJJI(String str, boolean z, boolean z2) throws Resources.NotFoundException {
                        C782350Ufm viewModel;
                        MutableLiveData<Boolean> mutableLiveData;
                        Boolean value;
                        boolean zBooleanValue = true;
                        if (!TextUtils.isEmpty(this.LIZLLL.getText()) && TextUtils.equals(this.LIZLLL.getText(), str) && this.LIZ.I == 1) {
                            return;
                        }
                        if (!z2) {
                            this.LIZ.LJJJJJL(1);
                        }
                        this.LIZJ.setContentDescription(this.LIZ.b.getResources().getString(R.string.__res_0x7f111ee9, str));
                        this.LIZLLL.setText(str);
                        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null && (value = mutableLiveData.getValue()) != null) {
                            zBooleanValue = value.booleanValue();
                        }
                        boolean zIsSelected = this.LIZ.b.isSelected();
                        boolean z3 = this.LJFF;
                        BottomTabDelegate bottomTabDelegate2 = this.LIZ;
                        String tabId = bottomTabDelegate2.c;
                        InterfaceC2308771FIq interfaceC2308771FIq = C2308821FIv.LIZ;
                        C1BNM c1bnm = bottomTabDelegate2.M;
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        LIZ(C2308821FIv.LIZ.LJ(tabId, zIsSelected, zBooleanValue, z3, c1bnm));
                    }
                };
            }
        } else {
            defaultTextContentView = new DefaultTextContentView(bottomTabDelegate, defaultContentRootView);
        }
        this.LIZ = defaultTextContentView;
    }
}
