package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS59S0100000_22;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.livesdk.profile.VSProgramListFragment;
import com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.VSStruct;
import com.ss.android.ugc.aweme.setting.CommonThemeServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aET, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931260aET extends AbstractC19287710Rc {
    public final String l = "vs_profile_tab";

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f2728m;
    public DmtStatusView n;
    public C08KC o;
    public C10UV p;
    public InterfaceC931290aEW q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2729t;
    public VSProgramListFragment u;

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/vs/VSProgramWrapperFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VSProgramWrapperFragment";
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        VSProgramListFragment vSProgramListFragment = this.u;
        if (vSProgramListFragment != null) {
            vSProgramListFragment.LLILZLL();
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
        VSProgramListFragment vSProgramListFragment = this.u;
        if (vSProgramListFragment != null) {
            vSProgramListFragment.clearData();
        }
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        HV();
        VSProgramListFragment vSProgramListFragment = this.u;
        if (vSProgramListFragment != null) {
            return vSProgramListFragment.d;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0aEU] */
    public final void HV() {
        VSProgramListFragment vSProgramListFragment;
        if (this.u != null) {
            return;
        }
        ?? r1 = new InterfaceC931010aE4() { // from class: X.0aEU
            @Override // X.InterfaceC931010aE4
            public final boolean isNightMode() {
                return TiktokSkinHelper.isNightMode();
            }

            @Override // X.InterfaceC931010aE4
            public final void LIZIZ() {
                DmtStatusView dmtStatusView = this.LIZ.n;
                if (dmtStatusView != null) {
                    dmtStatusView.showLoading();
                }
            }

            @Override // X.InterfaceC931010aE4
            public final void LIZJ() {
                DmtStatusView dmtStatusView = this.LIZ.n;
                if (dmtStatusView != null) {
                    dmtStatusView.showError();
                }
            }

            @Override // X.InterfaceC931010aE4
            public final void LIZLLL() {
                C10UV c10uv = this.LIZ.p;
                if (c10uv != null) {
                    c10uv.LJJIIJZLJL(true);
                }
            }

            @Override // X.InterfaceC931010aE4
            public final void LJFF() {
                InterfaceC931290aEW interfaceC931290aEW = this.LIZ.q;
                if (interfaceC931290aEW != null) {
                    interfaceC931290aEW.C8();
                }
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIIIIZZ() {
                InterfaceC931290aEW interfaceC931290aEW = this.LIZ.q;
                if (interfaceC931290aEW != null) {
                    interfaceC931290aEW.startLoading();
                }
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIIJ() {
                DmtStatusView dmtStatusView = this.LIZ.n;
                if (dmtStatusView != null) {
                    C931360aEd.LIZJ(dmtStatusView);
                }
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIIJJI() {
                DmtStatusView dmtStatusView = this.LIZ.n;
                if (dmtStatusView != null) {
                    dmtStatusView.showEmpty();
                }
                this.LIZ.IV();
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIILIIL() {
                DmtStatusView dmtStatusView = this.LIZ.n;
                if (dmtStatusView != null) {
                    dmtStatusView.reset();
                }
            }

            @Override // X.InterfaceC931010aE4
            public final int LJIILJJIL() {
                return CommonThemeServiceImpl.createICommonThemeServicebyMonsterPlugin(false).getMainActivityTheme();
            }

            @Override // X.InterfaceC931010aE4
            public final boolean LJIILLIIL() {
                C19512111Fk.LIZIZ.profileOutExpService().LIZ();
                return false;
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIIZILJ() {
                InterfaceC931290aEW interfaceC931290aEW = this.LIZ.q;
                if (interfaceC931290aEW != null) {
                    interfaceC931290aEW.A8();
                }
            }

            @Override // X.InterfaceC931010aE4
            public final boolean isLiveAvailable() {
                return LiveOuterService.LLLLLLIL().isLiveAvailable();
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIILL() {
                DmtStatusView dmtStatusView = this.LIZ.n;
                if (dmtStatusView != null) {
                    dmtStatusView.setLoadSucceed();
                }
                DmtStatusView dmtStatusView2 = this.LIZ.n;
                if (dmtStatusView2 != null) {
                    C931360aEd.LIZJ(dmtStatusView2);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
            @Override // X.InterfaceC931010aE4
            public final boolean LJ() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                return ((Boolean) callScope.getCallResult().value).booleanValue();
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
            @Override // X.InterfaceC931010aE4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJII() {
                /*
                    r5 = this;
                    X.0aET r1 = r5.LIZ
                    boolean r0 = r1.g
                    if (r0 != 0) goto L39
                    X.10Sn r4 = X.C19288310Ri.LIZLLL(r1)
                    r1 = 0
                    if (r4 == 0) goto L3a
                    X.10TZ r2 = r4.a
                    r2.getClass()
                    java.lang.Class<com.ss.android.ugc.aweme.profile.panda.PandaUserBottomArea> r0 = com.ss.android.ugc.aweme.profile.panda.PandaUserBottomArea.class
                    X.10TV r0 = r2.LIZLLL(r0)
                    com.ss.android.ugc.aweme.profile.panda.PandaUserBottomArea r0 = (com.ss.android.ugc.aweme.profile.panda.PandaUserBottomArea) r0
                    if (r0 == 0) goto L3a
                    X.10UW r3 = r0.h
                L1e:
                    X.10TZ r2 = r4.a
                    r2.getClass()
                    java.lang.Class<com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager> r0 = com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager.class
                    X.10TV r0 = r2.LIZLLL(r0)
                    com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager r0 = (com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager) r0
                    if (r0 == 0) goto L2f
                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.j
                L2f:
                    X.0aET r0 = r5.LIZ
                    r0.LJIJJ(r1)
                    X.0aET r0 = r5.LIZ
                    r0.JV(r3)
                L39:
                    return
                L3a:
                    r3 = r1
                    if (r4 == 0) goto L2f
                    goto L1e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C931270aEU.LJII():void");
            }

            @Override // X.InterfaceC931010aE4
            public final void LIZ(int i) {
                InterfaceC931290aEW interfaceC931290aEW = this.LIZ.q;
                if (interfaceC931290aEW != null) {
                    interfaceC931290aEW.LIZ(i);
                }
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIIIZ(RecyclerView recyclerView) {
                FpsMonitorFactory.Companion.create(this.LIZ.l).startRecyclerView(recyclerView);
            }

            @Override // X.InterfaceC931010aE4
            public final void showToast(String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                DmtToast.makeNeutralToast(this.LIZ.getContext(), content).show();
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIIL(long j, final Function1<? super Boolean, Unit> onCheckAction) {
                Intrinsics.checkNotNullParameter(onCheckAction, "onCheckAction");
                ILive live = LiveOuterService.LLLLLLIL().getLive();
                if (live != null) {
                    live.asyncCheckRoomStatus(j, new InterfaceC279930ArM() { // from class: X.0ArN
                        @Override // X.InterfaceC279930ArM
                        public final void onFailed() {
                            onCheckAction.invoke(Boolean.FALSE);
                        }

                        @Override // X.InterfaceC279930ArM
                        public final void onSuccess(boolean z) {
                            onCheckAction.invoke(Boolean.valueOf(z));
                        }
                    });
                }
            }

            @Override // X.InterfaceC931010aE4
            public final void LJI(C930690aDY enterRoom, Bundle bundle) {
                Intrinsics.checkNotNullParameter(enterRoom, "enterRoom");
                LiveOuterService.LLLLLLIL().LJJLIL();
                C937470aOU c937470aOU = C620150ODy.LIZ;
                Context context = enterRoom.LIZ;
                long j = enterRoom.LIZIZ;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("live.intent.extra.ITEM_ID", enterRoom.LIZIZ);
                Integer num = enterRoom.LIZJ;
                if (num != null) {
                    bundle2.putInt("live.intent.extra.ITEM_TYPE", num.intValue());
                }
                String str = enterRoom.LIZLLL;
                if (str != null) {
                    bundle2.putString("live.intent.extra.VIDEO_MODEL", str);
                }
                Boolean bool = enterRoom.LJ;
                if (bool != null) {
                    bundle2.putBoolean("live.intent.extra.VS_SHARE_VIDEO_VIEW", bool.booleanValue());
                }
                Long l = enterRoom.LJFF;
                if (l != null) {
                    bundle2.putLong("live.intent.extra.VS_SHOW_WATCH_RECORD", l.longValue());
                }
                Bundle bundle3 = enterRoom.LJI;
                if (bundle3 != null) {
                    bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle3);
                }
                String str2 = enterRoom.LJII;
                if (str2 != null) {
                    bundle2.putString("live.intent.extra.VS_AWEME_VIDEO_ID", str2);
                }
                Integer num2 = enterRoom.LJIIIIZZ;
                if (num2 != null) {
                    bundle2.putInt("live.intent.extra.VS_IS_WATCHED_AWEME_VIDEO", num2.intValue());
                }
                c937470aOU.LJFF(context, j, bundle2, bundle);
            }
        };
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LLIIII();
            vSProgramListFragment = new VSProgramListFragment(r1);
        } else {
            vSProgramListFragment = null;
        }
        this.u = vSProgramListFragment;
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        VSProgramViewModel vSProgramViewModel;
        HV();
        VSProgramListFragment vSProgramListFragment = this.u;
        Intrinsics.checkNotNull(vSProgramListFragment);
        if (!vSProgramListFragment.l && !vSProgramListFragment.h && (vSProgramViewModel = vSProgramListFragment.f7910m) != null) {
            return vSProgramViewModel.B;
        }
        return false;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
        VSProgramViewModel vSProgramViewModel;
        VSProgramListFragment vSProgramListFragment = this.u;
        if (vSProgramListFragment != null && vSProgramListFragment.getUserVisibleHint() && (vSProgramViewModel = vSProgramListFragment.f7910m) != null) {
            vSProgramViewModel.dl1(true);
        }
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        VSProgramListFragment vSProgramListFragment = this.u;
        if (vSProgramListFragment == null) {
            return false;
        }
        VSProgramViewModel vSProgramViewModel = vSProgramListFragment.f7910m;
        if (vSProgramViewModel != null && vSProgramViewModel.b.getValue() == null) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC19287710Rc
    public final void xV() {
        VSProgramListFragment vSProgramListFragment;
        if (!this.g && (vSProgramListFragment = this.u) != null) {
            C931110aEE c931110aEE = vSProgramListFragment.g;
            if (c931110aEE != null) {
                c931110aEE.LIZJ(false, false);
            }
            C931060aE9 c931060aE9 = vSProgramListFragment.x;
            if (c931060aE9 != null) {
                c931060aE9.LJI();
            }
        }
    }

    public final void IV() {
        int i;
        int i2;
        if (this.f2729t) {
            i = R.string.__res_0x7f11b80e;
            i2 = R.string.__res_0x7f11b80f;
        } else {
            i = R.string.__res_0x7f115027;
            i2 = R.string.__res_0x7f11b811;
        }
        Context context = getContext();
        if (context != null) {
            C08KC c08kc = this.o;
            if (c08kc != null) {
                c08kc.setTitle(context.getResources().getString(i));
            }
            C08KC c08kc2 = this.o;
            if (c08kc2 != null) {
                c08kc2.setSubTitle(context.getResources().getString(i2));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Od() {
        /*
            r5 = this;
            boolean r0 = r5.g
            if (r0 != 0) goto L33
            X.10Sn r4 = X.C19288310Ri.LIZLLL(r5)
            r0 = 0
            if (r4 == 0) goto L34
            X.10TZ r2 = r4.a
            r2.getClass()
            java.lang.Class<com.ss.android.ugc.aweme.profile.panda.PandaUserBottomArea> r1 = com.ss.android.ugc.aweme.profile.panda.PandaUserBottomArea.class
            X.10TV r1 = r2.LIZLLL(r1)
            com.ss.android.ugc.aweme.profile.panda.PandaUserBottomArea r1 = (com.ss.android.ugc.aweme.profile.panda.PandaUserBottomArea) r1
            if (r1 == 0) goto L34
            X.10UW r3 = r1.h
        L1c:
            X.10TZ r2 = r4.a
            r2.getClass()
            java.lang.Class<com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager> r1 = com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager.class
            X.10TV r1 = r2.LIZLLL(r1)
            com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager r1 = (com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager) r1
            if (r1 == 0) goto L2d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.j
        L2d:
            r5.LJIJJ(r0)
            r5.JV(r3)
        L33:
            return
        L34:
            r3 = r0
            if (r4 == 0) goto L2d
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C931260aET.Od():void");
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void h9(C1050920dLT c1050920dLT) {
        if (!this.g && c1050920dLT != null && c1050920dLT.LIZJ == 1) {
            EV(true);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        VSProgramListFragment vSProgramListFragment = this.u;
        if (vSProgramListFragment != null) {
            vSProgramListFragment.setUserVisibleHint(z);
        }
    }

    @Override // X.AbstractC19287710Rc
    public final boolean AV(int i) {
        RecyclerView recyclerView;
        VSProgramListFragment vSProgramListFragment = this.u;
        if (vSProgramListFragment != null && vSProgramListFragment.isViewValid() && vSProgramListFragment.d != null && (recyclerView = vSProgramListFragment.d) != null && recyclerView.getChildCount() > 0) {
            vSProgramListFragment.zV(0, false);
        }
        return true;
    }

    @Override // X.AbstractC19287710Rc
    public final void GV(boolean z) {
        HV();
        VSProgramListFragment vSProgramListFragment = this.u;
        if (vSProgramListFragment != null && vSProgramListFragment.h != z) {
            vSProgramListFragment.h = z;
            if (z) {
                vSProgramListFragment.DP();
            } else {
                vSProgramListFragment.LLILZLL();
            }
        }
    }

    public final void JV(C10UW c10uw) {
        this.q = c10uw;
        VSProgramListFragment vSProgramListFragment = this.u;
        if (vSProgramListFragment != null) {
            vSProgramListFragment.g = new C931110aEE() { // from class: X.0aEV
                @Override // X.C931110aEE
                public final boolean LIZ() {
                    InterfaceC931290aEW interfaceC931290aEW = this.LIZ.q;
                    if (interfaceC931290aEW != null) {
                        return interfaceC931290aEW.x8();
                    }
                    return false;
                }

                @Override // X.C931110aEE
                public final void LIZIZ(ACListenerS59S0100000_22 aCListenerS59S0100000_22) {
                    InterfaceC931290aEW interfaceC931290aEW = this.LIZ.q;
                    if (interfaceC931290aEW != null) {
                        interfaceC931290aEW.B8(aCListenerS59S0100000_22);
                    }
                }

                @Override // X.C931110aEE
                public final void LIZJ(boolean z, boolean z2) {
                    if (z2) {
                        InterfaceC931290aEW interfaceC931290aEW = this.LIZ.q;
                        if (interfaceC931290aEW != null) {
                            interfaceC931290aEW.y8(z);
                            return;
                        }
                        return;
                    }
                    InterfaceC931290aEW interfaceC931290aEW2 = this.LIZ.q;
                    if (interfaceC931290aEW2 == null) {
                        return;
                    }
                    interfaceC931290aEW2.z8(z);
                }
            };
            InterfaceC931010aE4 interfaceC931010aE4 = vSProgramListFragment.c;
            if (interfaceC931010aE4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHostService");
                interfaceC931010aE4 = null;
            }
            C931060aE9 c931060aE9 = new C931060aE9(new C931000aE3(interfaceC931010aE4, vSProgramListFragment.g, vSProgramListFragment.r, vSProgramListFragment.q, vSProgramListFragment.s, vSProgramListFragment.o, vSProgramListFragment.v, vSProgramListFragment.d, vSProgramListFragment.n, vSProgramListFragment));
            vSProgramListFragment.x = c931060aE9;
            VSProgramViewModel vSProgramViewModel = vSProgramListFragment.f7910m;
            if (vSProgramViewModel != null) {
                vSProgramViewModel.u = c931060aE9;
            }
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void zV(Boolean bool) {
        AppBarLayout appBarLayout;
        if (bool != null) {
            bool.booleanValue();
            VSProgramListFragment vSProgramListFragment = this.u;
            if (vSProgramListFragment != null) {
                boolean zBooleanValue = bool.booleanValue();
                InterfaceC931010aE4 interfaceC931010aE4 = vSProgramListFragment.c;
                if (interfaceC931010aE4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHostService");
                    interfaceC931010aE4 = null;
                }
                if (interfaceC931010aE4.LJIILLIIL() && zBooleanValue) {
                    View view = vSProgramListFragment.f;
                    if ((view instanceof AppBarLayout) && (appBarLayout = (AppBarLayout) view) != null) {
                        appBarLayout.setExpanded(false);
                    }
                }
            }
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void EV(boolean z) {
        this.f2729t = z;
        HV();
        VSProgramListFragment vSProgramListFragment = this.u;
        if (vSProgramListFragment != null && vSProgramListFragment.l != z) {
            vSProgramListFragment.l = z;
            InterfaceC931010aE4 interfaceC931010aE4 = null;
            if (z) {
                View viewUV = vSProgramListFragment.uV();
                if (viewUV != null) {
                    viewUV.setVisibility(4);
                }
                InterfaceC931010aE4 interfaceC931010aE42 = vSProgramListFragment.c;
                if (interfaceC931010aE42 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHostService");
                } else {
                    interfaceC931010aE4 = interfaceC931010aE42;
                }
                interfaceC931010aE4.LJIIJJI();
                vSProgramListFragment.clearData();
            } else {
                InterfaceC931010aE4 interfaceC931010aE43 = vSProgramListFragment.c;
                if (interfaceC931010aE43 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHostService");
                } else {
                    interfaceC931010aE4 = interfaceC931010aE43;
                }
                interfaceC931010aE4.LJIILIIL();
                vSProgramListFragment.LLILZLL();
            }
        }
        IV();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014 A[PHI: r1
      0x0014: PHI (r1v3 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:9:0x0012, B:7:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(com.ss.android.ugc.aweme.profile.model.User r4) {
        /*
            r3 = this;
            super.W(r4)
            boolean r0 = r3.g
            if (r0 != 0) goto L48
            java.lang.String r2 = ""
            if (r4 == 0) goto L11
            java.lang.String r1 = r4.getUid()
            if (r1 != 0) goto L14
        L11:
            r1 = r2
            if (r4 == 0) goto L1b
        L14:
            java.lang.String r0 = r4.getSecUid()
            if (r0 == 0) goto L1b
            r2 = r0
        L1b:
            r3.qF0(r1, r2)
            r2 = 0
            r3.EV(r2)
            X.10Sn r0 = X.C19288310Ri.LIZLLL(r3)
            if (r0 == 0) goto L3b
            X.10TZ r1 = r0.a
            r1.getClass()
            java.lang.Class<com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager> r0 = com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager.class
            X.10TV r0 = r1.LIZLLL(r0)
            com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager r0 = (com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager) r0
            if (r0 == 0) goto L3b
            boolean r2 = r0.LJLL()
        L3b:
            r3.GV(r2)
            X.10g6 r0 = X.C19288310Ri.LIZJ(r3)
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.LJI
        L46:
            r3.e = r0
        L48:
            return
        L49:
            r0 = 0
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C931260aET.W(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            r9 = this;
            com.bytedance.livesdk.profile.VSProgramListFragment r6 = r9.u
            r5 = 0
            if (r6 == 0) goto L4a
            if (r10 == 0) goto L90
            com.ss.ugc.aweme.VSBarStruct r0 = r10.getVsBar()
            if (r0 == 0) goto L90
            java.lang.String r8 = r0.content
        Lf:
            java.lang.String r7 = r10.getAid()
        L13:
            long r1 = r6.r
            long r3 = X.C930750aDe.LIZJ(r8)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L8e
            r4 = 1
        L1e:
            long r0 = X.C930750aDe.LIZJ(r8)
            r6.r = r0
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            r3 = r0 ^ 1
            r6.q = r3
            r6.s = r7
            com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel r2 = r6.f7910m
            if (r2 == 0) goto L3a
            long r0 = r6.r
            r2.q = r0
            r2.r = r7
            r2.s = r3
        L3a:
            if (r4 == 0) goto L4a
            X.0aE9 r0 = r6.x
            if (r0 == 0) goto L43
            r0.LJI()
        L43:
            com.bytedance.livesdk.profile.view.VSProgramAdapter r0 = r6.n
            if (r0 == 0) goto L4a
            r0.notifyDataSetChanged()
        L4a:
            com.bytedance.livesdk.profile.VSProgramListFragment r4 = r9.u
            if (r4 == 0) goto L8d
            java.lang.String r3 = r9.r
            if (r3 == 0) goto L87
            java.lang.String r0 = X.C934330aJQ.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L87
            java.lang.String r2 = X.C934330aJQ.LIZIZ
            if (r2 == 0) goto L87
            java.lang.String r0 = X.C934330aJQ.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L87
            java.lang.String r1 = X.C934330aJQ.LIZJ
            if (r1 == 0) goto L87
            java.lang.String r0 = X.C934330aJQ.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L74
            java.lang.String r5 = X.C934330aJQ.LIZLLL
        L74:
            X.0aDX r0 = new X.0aDX
            r0.<init>()
            r0.LJ(r2)
            r0.LJFF(r1)
            if (r5 != 0) goto L83
            java.lang.String r5 = ""
        L83:
            r0.LIZLLL(r5)
            r5 = r0
        L87:
            com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel r0 = r4.f7910m
            if (r0 == 0) goto L8d
            r0.C = r5
        L8d:
            return
        L8e:
            r4 = 0
            goto L1e
        L90:
            r8 = r5
            if (r10 != 0) goto Lf
            r7 = r5
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C931260aET.LJIJJ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
        HV();
        VSProgramListFragment vSProgramListFragment = this.u;
        if (vSProgramListFragment != null) {
            vSProgramListFragment.qF0(str, str2);
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void updateAweme(Aweme aweme, boolean z) {
        String authorUid;
        super.updateAweme(aweme, z);
        if (!this.g) {
            EV(false);
            String secAuthorUid = null;
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
                secAuthorUid = aweme.getSecAuthorUid();
            } else {
                authorUid = null;
            }
            qF0(authorUid, secAuthorUid);
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void vz(FollowStatus status, User user) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (!this.g && isViewValid() && status.getFollowStatus() != 0 && user != null && user.isBlock()) {
            clearData();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (getContext() != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
            try {
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                ALambdaS853S0100000_22 aLambdaS853S0100000_22 = new ALambdaS853S0100000_22(this, 783);
                Intrinsics.checkNotNullParameter(context, "context");
                C1058903yK c1058903yK = new C1058903yK(context, null, 0);
                View view2 = c1058903yK.a;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(aLambdaS853S0100000_22, 4537));
                }
                Context context2 = getContext();
                Intrinsics.checkNotNull(context2);
                C08KC c08kcLIZ = C08KD.LIZ(context2);
                this.o = c08kcLIZ;
                builderCreateDefaultBuilder.setEmptyView(c08kcLIZ);
                builderCreateDefaultBuilder.setErrorView(c1058903yK);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vs.vsp4", "set3stav", "java/lang/Exception", ProfileManager.VERSION);
            }
            DmtStatusView dmtStatusView = this.n;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
        }
        HV();
        VSProgramListFragment vSProgramListFragment = this.u;
        if (vSProgramListFragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id._45p_res_0x7f0ac9a8, vSProgramListFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2bf6, viewGroup, false);
        this.f2728m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._45p_res_0x7f0ac9a8);
        this.n = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uje);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        String str;
        String uid;
        int i2;
        VSStruct vsPersonal;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        Object obj = data.LJIJ;
        if (obj instanceof C10UV) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.widget.scrollablelayout.IProfileScrollWrapper");
            this.p = (C10UV) obj;
        }
        this.d = data.LIZLLL;
        if (z) {
            User user = data.LIZIZ;
            String secUid = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            this.r = uid;
            User user2 = data.LIZIZ;
            if (user2 != null) {
                secUid = user2.getSecUid();
            }
            this.s = secUid;
            HV();
            VSProgramListFragment vSProgramListFragment = this.u;
            if (vSProgramListFragment != null) {
                vSProgramListFragment.qF0(this.r, this.s);
            }
            VSProgramListFragment vSProgramListFragment2 = this.u;
            if (vSProgramListFragment2 != null) {
                User user3 = data.LIZIZ;
                if (user3 != null && (vsPersonal = user3.getVsPersonal()) != null) {
                    i2 = vsPersonal.account_type;
                } else {
                    i2 = 0;
                }
                vSProgramListFragment2.w = i2;
                VSProgramViewModel vSProgramViewModel = vSProgramListFragment2.f7910m;
                if (vSProgramViewModel != null) {
                    vSProgramViewModel.f7915m = i2;
                }
            }
        }
        if (!data.LIZ) {
            this.e = data.LJIIJJI;
            HV();
            VSProgramListFragment vSProgramListFragment3 = this.u;
            if (vSProgramListFragment3 != null) {
                String str2 = this.e;
                if (str2 == null) {
                    str = "";
                } else {
                    str = str2;
                }
                vSProgramListFragment3.v = str;
                VSProgramViewModel vSProgramViewModel2 = vSProgramListFragment3.f7910m;
                if (vSProgramViewModel2 != null) {
                    vSProgramViewModel2.p = str2;
                }
            }
        }
    }
}
