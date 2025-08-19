package com.bytedance.android.live.profile.ui.base;

import X.C0BZS;
import X.C946050acK;
import X.C946100acP;
import X.C946140acT;
import X.C951280akl;
import X.C953290ao0;
import X.C954320apf;
import X.C954540aq1;
import X.C954840aqV;
import X.C955070aqs;
import X.C955220ar7;
import X.InterfaceC953360ao7;
import X.InterfaceC954870aqY;
import X.InterfaceC955170ar2;
import X.InterfaceC955240ar9;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.AdminInfo;
import com.bytedance.android.live.base.model.user.EcomInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileConstant$ProfileType;
import com.bytedance.android.live.base.model.user.ProfileStyleParams;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.platform.ILiveProfilePlatformService;
import com.bytedance.android.live.profile.NewProfileInfoViewModel;
import com.bytedance.android.live.profile.customview.ProfileNestedScrollView;
import com.bytedance.android.live.profile.monitor.LifecycleType;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.standard.honour.ProfileStandardHonourWallComponent;
import com.bytedance.android.live.profile.standard.tag.ProfileStandardTagListComponent;
import com.bytedance.android.live.profile.ui.component.ProfileTextInfoComponent;
import com.bytedance.android.live.profile.ui.component.base.DataAssembler;
import com.bytedance.android.live.profile.ui.util.ProfileComponentManagerImp;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS141S0400000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class BaseUiBehavior implements InterfaceC953360ao7 {
    public final Fragment LIZ;
    public final C955220ar7 LIZIZ;
    public final NewProfileInfoViewModel LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final List<InterfaceC955240ar9> LJFF;
    public final ArrayList<InterfaceC955240ar9> LJI;
    public final Map<InterfaceC955240ar9, InterfaceC955170ar2> LJII;
    public List<? extends ViewGroup> LJIIIIZZ;
    public final ProfileComponentManagerImp LJIIIZ;
    public final C954840aqV LJIIJ;
    public final CompositeDisposable LJIIJJI;

    public DataAssembler LJ(NewProfileUser user, DataAssembler component) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(user, "user");
        return null;
    }

    public DataAssembler LJFF(NewProfileUser user, ProfileStandardHonourWallComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(user, "user");
        return null;
    }

    @Override // X.InterfaceC953360ao7
    public final NewProfileInfoViewModel LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC953360ao7
    public final C954840aqV LIZIZ() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC953360ao7
    public final int LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC953360ao7
    public final Fragment LIZLLL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC953360ao7
    public final int getTargetType() {
        return this.LJ;
    }

    @Override // X.InterfaceC953360ao7
    public final boolean LLIIIL() {
        return this.LIZJ.LLIIIL();
    }

    public final boolean LJIIJJI() {
        IBaseUser iBaseUser;
        boolean z;
        boolean z2;
        boolean z3;
        IUserAttr userAttrExt;
        NewProfileInfoViewModel newProfileInfoViewModel = this.LIZJ;
        DataCenter dataCenter = newProfileInfoViewModel.c;
        if (dataCenter != null) {
            iBaseUser = (IBaseUser) dataCenter.get("data_user_in_room");
        } else {
            iBaseUser = null;
        }
        if (iBaseUser != null && (userAttrExt = iBaseUser.getUserAttrExt()) != null && userAttrExt.isAdmin()) {
            z = true;
        } else {
            z = false;
        }
        AdminInfo adminInfo = newProfileInfoViewModel.f.adminInfo;
        if (adminInfo != null) {
            z2 = adminInfo.isAdmin;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("user is null = ");
        if (iBaseUser == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        sb.append(", selfIsAdmin=");
        sb.append(z);
        sb.append(", targetIsAdmin=");
        sb.append(z2);
        ALogger.i("NewUserProfile", StringBuilderCache.release(sb));
        if (z && !z2) {
            return true;
        }
        return false;
    }

    public final <T extends View> T LJIIJ(int i) {
        View view = this.LIZ.getView();
        if (view != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        return null;
    }

    public final void LJIIIZ(InterfaceC955240ar9 interfaceC955240ar9) {
        ProfileMonitor profileMonitorFe;
        C954840aqV c954840aqV = this.LJIIJ;
        if (c954840aqV != null) {
            profileMonitorFe = c954840aqV.Fe();
        } else {
            profileMonitorFe = null;
        }
        C0BZS.LIZJ(profileMonitorFe, interfaceC955240ar9.getComponentType(), LifecycleType.OnComponentDestroy, new ALambdaS853S0100000_22(interfaceC955240ar9, 331));
    }

    public final boolean LJIILJJIL(NewProfileUser newProfileUser) {
        ProfileStyleParams profileStyleParams;
        EcomInfo ecomInfo;
        if ((!LLIIIL() && C954540aq1.LIZ.getValue().booleanValue()) || (profileStyleParams = newProfileUser.getProfileStyleParams()) == null || ((int) profileStyleParams.getProfileStyle()) != ProfileConstant$ProfileType.SHOP.getType() || (ecomInfo = newProfileUser.ecomInfo) == null || ecomInfo.getEcomType() == 0 || !new SettingKey<Boolean>() { // from class: X.0arC
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f9  */
    /* JADX WARN: Type inference failed for: r0v172, types: [X.0ao0, com.bytedance.android.live.profile.ui.component.base.DataAssembler] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.bytedance.android.live.base.model.user.NewProfileUser r15) {
        /*
            Method dump skipped, instructions count: 1291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.ui.base.BaseUiBehavior.LJIILL(com.bytedance.android.live.base.model.user.NewProfileUser):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(com.bytedance.android.live.base.model.user.NewProfileUser r15) {
        /*
            Method dump skipped, instructions count: 1071
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.ui.base.BaseUiBehavior.LJIILLIIL(com.bytedance.android.live.base.model.user.NewProfileUser):void");
    }

    public DataAssembler<? extends C946100acP> LJI(ProfileTextInfoComponent component, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(user, "user");
        component.LJIIIZ(new C951280akl(0));
        return component;
    }

    public DataAssembler<? extends C946100acP> LJIIIIZZ(C953290ao0 component, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(user, "user");
        String strLIZIZ = C946050acK.LIZIZ(user);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        component.LJIIIZ(new C951280akl(2, strLIZIZ));
        return component;
    }

    public final void LJIILIIL(InterfaceC955240ar9 interfaceC955240ar9, NewProfileUser newProfileUser) {
        ProfileMonitor profileMonitorFe;
        if (interfaceC955240ar9.LIZIZ()) {
            C954840aqV c954840aqV = this.LJIIJ;
            ProfileMonitor profileMonitorFe2 = null;
            if (c954840aqV != null) {
                profileMonitorFe = c954840aqV.Fe();
            } else {
                profileMonitorFe = null;
            }
            C0BZS.LIZJ(profileMonitorFe, interfaceC955240ar9.getComponentType(), LifecycleType.BindUserData, new ALambdaS547S0200000_22(interfaceC955240ar9, newProfileUser, 85));
            C954840aqV c954840aqV2 = this.LJIIJ;
            if (c954840aqV2 != null) {
                profileMonitorFe2 = c954840aqV2.Fe();
            }
            C0BZS.LIZJ(profileMonitorFe2, interfaceC955240ar9.getComponentType(), LifecycleType.LoadSkin, new ALambdaS547S0200000_22(interfaceC955240ar9, newProfileUser, 86));
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0WSD] */
    public BaseUiBehavior(final Fragment fragment, C955220ar7 type) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = fragment;
        this.LIZIZ = type;
        NewProfileInfoViewModel newProfileInfoViewModelCreateProfileViewModel = ((ILiveProfilePlatformService) ServiceManager.LJIIJ(ILiveProfilePlatformService.class)).createProfileViewModel(fragment);
        this.LIZJ = newProfileInfoViewModelCreateProfileViewModel;
        this.LIZLLL = type.LIZ;
        this.LJ = type.LIZIZ;
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList<>();
        this.LJII = new LinkedHashMap();
        this.LJIIIZ = new ProfileComponentManagerImp();
        final View view = fragment.getView();
        this.LJIIJ = new C954840aqV(newProfileInfoViewModelCreateProfileViewModel, new InterfaceC954870aqY(fragment, view) { // from class: X.0WSD
            public final View a;

            @Override // X.InterfaceC954870aqY
            public final Integer LIZJ() {
                ProfileNestedScrollView profileNestedScrollView = (ProfileNestedScrollView) LIZ(R.id.r72);
                if (profileNestedScrollView != null) {
                    return Integer.valueOf(profileNestedScrollView.getScrolledHeight());
                }
                return null;
            }

            @Override // X.InterfaceC954870aqY
            public final Integer LJ() {
                ProfileNestedScrollView profileNestedScrollView = (ProfileNestedScrollView) LIZ(R.id.r72);
                if (profileNestedScrollView != null) {
                    return Integer.valueOf(profileNestedScrollView.getMaxScrollHeight());
                }
                return null;
            }

            @Override // X.InterfaceC954870aqY
            public final int LJI() {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View view2 = this.a;
                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.new_profile_content_white_bg)) != null) {
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
                }
                return 0;
            }

            public final <T extends View> T LIZ(int i) {
                View view2 = this.a;
                if (view2 != null) {
                    return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, i);
                }
                return null;
            }

            @Override // X.InterfaceC954870aqY
            public final InterfaceC954480apv LIZIZ(int i) {
                final View viewLIZ = LIZ(i);
                if (viewLIZ == null) {
                    return null;
                }
                return new InterfaceC954480apv(viewLIZ) { // from class: X.0WSE
                    public final View LIZ;

                    @Override // X.InterfaceC954480apv
                    public final int getBottom() {
                        return this.LIZ.getBottom();
                    }

                    @Override // X.InterfaceC954480apv
                    public final ViewGroup.LayoutParams getLayoutParams() {
                        return this.LIZ.getLayoutParams();
                    }

                    @Override // X.InterfaceC954480apv
                    public final void LIZ(float f) {
                        this.LIZ.setRotation(f);
                    }

                    @Override // X.InterfaceC954480apv
                    public final void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, layoutParams);
                    }

                    {
                        Intrinsics.checkNotNullParameter(viewLIZ, "view");
                        this.LIZ = viewLIZ;
                    }
                };
            }

            @Override // X.InterfaceC954870aqY
            public final void LIZLLL(C0WSB listener) {
                List<C0WSB> list;
                Intrinsics.checkNotNullParameter(listener, "listener");
                ProfileNestedScrollView profileNestedScrollView = (ProfileNestedScrollView) LIZ(R.id.r72);
                if (profileNestedScrollView != null && (list = profileNestedScrollView.b) != null) {
                    ((ArrayList) list).remove(listener);
                }
            }

            @Override // X.InterfaceC954870aqY
            public final void LJFF(C0WSB listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                ProfileNestedScrollView profileNestedScrollView = (ProfileNestedScrollView) LIZ(R.id.r72);
                if (profileNestedScrollView != null) {
                    if (profileNestedScrollView.b == null) {
                        profileNestedScrollView.b = new ArrayList();
                    }
                    List<C0WSB> list = profileNestedScrollView.b;
                    if (list != null) {
                        ((ArrayList) list).add(listener);
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(fragment, "hostFragment");
                this.a = view;
            }
        });
        this.LJIIJJI = new CompositeDisposable();
    }

    public DataAssembler LJII(NewProfileUser user, ProfileStandardTagListComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(user, "user");
        component.LJIIJ(new C946140acT(8), new ALambdaS853S0100000_22(user, 330));
        component.LJIIIZ(new C946140acT(7));
        component.LJIIIZ(new C946140acT(0));
        component.LJIIIZ(new C946140acT(1));
        component.LJIIIZ(new C946140acT(2));
        component.LJIIIZ(new C946140acT(3));
        component.LJIIIZ(new C946140acT(4));
        component.LJIIIZ(new C946140acT(5));
        component.LJIIIZ(new C946140acT(6));
        component.LJIIL(new C954320apf(this.LIZ, this.LIZJ));
        return component;
    }

    public final void LJIIL(InterfaceC955240ar9 interfaceC955240ar9, NewProfileUser newProfileUser, InterfaceC955170ar2 interfaceC955170ar2) {
        C954840aqV c954840aqV;
        ViewGroup viewGroup;
        if (!interfaceC955240ar9.LIZIZ() || (c954840aqV = this.LJIIJ) == null) {
            return;
        }
        C955070aqs c955070aqsLIZLLL = interfaceC955170ar2.LIZLLL(c954840aqV);
        View view = this.LIZ.getView();
        if (view != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, c955070aqsLIZLLL.LIZ)) != null) {
            C0BZS.LIZJ(c954840aqV.Fe(), interfaceC955240ar9.getComponentType(), LifecycleType.InitView, new ALambdaS141S0400000_22(interfaceC955240ar9, this, viewGroup, c955070aqsLIZLLL, 25));
            C0BZS.LIZJ(c954840aqV.Fe(), interfaceC955240ar9.getComponentType(), LifecycleType.BindUserData, new ALambdaS547S0200000_22(interfaceC955240ar9, newProfileUser, 84));
        }
    }
}
