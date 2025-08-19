package com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt;

import X.AnonymousClass1742;
import X.AnonymousClass1743;
import X.AnonymousClass1744;
import X.AnonymousClass1745;
import X.AnonymousClass1747;
import X.AnonymousClass1748;
import X.AnonymousClass1749;
import X.AnonymousClass1768;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1639270seQ;
import X.C174E;
import X.C174F;
import X.C174G;
import X.C174V;
import X.C175E;
import X.C1828830xaA;
import X.C20893516ig;
import X.C20901916k2;
import X.C20903916kM;
import X.C20905416kb;
import X.C20914616m5;
import X.C20920816n5;
import X.C20926816o3;
import X.C20927216o7;
import X.C20927316o8;
import X.C20927916oE;
import X.C20936016pX;
import X.C20954316sU;
import X.C210107173u;
import X.C210115174c;
import X.C210116174d;
import X.C21198317qk;
import X.C2481609hD;
import X.C637402Tx;
import X.C945080aal;
import X.InterfaceC15980067j;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import X.InterfaceC20867216eR;
import X.InterfaceC20929516oU;
import X.InterfaceC20981816wv;
import X.InterfaceC210114174b;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS1S0100100_43;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.multianchor.ui.TeamPkMatchView;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.IChangeMultiPkTeamResponse;
import com.bytedance.android.livesdk.link.model.ICustomConfig;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class MultiAnchorTeamPkLaunchFragmentNew extends Fragment implements C175E, C174E, SceneInterface {
    public final InterfaceC210114174b c;
    public Map<Integer, View> d;
    public C174V e;
    public final CompositeDisposable f;
    public final InterfaceC1641580si9 g;
    public boolean h;
    public C210115174c j;
    public boolean k;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/multianchor/dialog/linkopt/MultiAnchorTeamPkLaunchFragmentNew";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MultiAnchorTeamPkLaunchFragmentNew";
    }

    @Override // X.C174E
    public final boolean Ib() {
        return this.k;
    }

    @Override // X.C175E
    public final boolean isTeamChangeRequest() {
        return this.h;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f.dispose();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.d.clear();
    }

    public final C210107173u getVm() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment.getActivity() == null) {
                return null;
            }
            return (C210107173u) ViewModelProviders.of(parentFragment).get(C210107173u.class);
        }
        if (getActivity() == null) {
            return null;
        }
        return (C210107173u) ViewModelProviders.of(requireActivity()).get(C210107173u.class);
    }

    @Override // X.C175E
    public final void requestChangeMultiTeam() {
        int i;
        String str;
        MutableLiveData<C210115174c> mutableLiveData;
        C210115174c value;
        long jLIZ;
        NextLiveData<PlayMode> nextLiveData;
        PlayMode value2;
        String str2;
        HashMap map = new HashMap();
        C210107173u vm = getVm();
        if (vm != null && (str2 = vm.j) != null) {
            map.put("npk_invite_page_source", str2);
        }
        C210107173u vm2 = getVm();
        Disposable disposableSubscribe = null;
        if (vm2 != null && (nextLiveData = vm2.a) != null && (value2 = nextLiveData.getValue()) != null) {
            i = C1828830xaA.LIZ[value2.ordinal()];
        } else {
            i = -1;
        }
        String strLIZIZ = "";
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "team_pk";
            }
        } else {
            str = "individual_pk";
        }
        map.put("battle_mode", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903916kM.LIZIZ(c20936016pX);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_npk_invite_page_switch_teams_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            C210107173u vm3 = getVm();
            if (vm3 != null && (mutableLiveData = vm3.e) != null && (value = mutableLiveData.getValue()) != null && value.LIZIZ()) {
                C210107173u vm4 = getVm();
                if (vm4 != null) {
                    AnonymousClass1745 anonymousClass1745 = vm4.l.LIZJ;
                    Disposable disposable = anonymousClass1745.LIZLLL;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    anonymousClass1745.LIZLLL = null;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    IBattleConfigSetting iBattleConfigSetting = anonymousClass1745.LIZ;
                    if (iBattleConfigSetting != null) {
                        strLIZIZ = C637402Tx.LIZIZ(iBattleConfigSetting);
                    }
                    InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                    C20893516ig c20893516igLJIJJLI = C20901916k2.LJIJJLI();
                    long roomId = 0;
                    if (c20893516igLJIJJLI != null) {
                        jLIZ = c20893516igLJIJJLI.LIZ();
                    } else {
                        jLIZ = 0;
                    }
                    IRoom iRoom = anonymousClass1745.LIZIZ;
                    if (iRoom != null) {
                        roomId = iRoom.getRoomId();
                    }
                    Observable<ExtraResponse<IChangeMultiPkTeamResponse, Extra>> observableLIZLLL = interfaceC20981816wvLIZ.LIZLLL(jLIZ, roomId, strLIZIZ);
                    if (observableLIZLLL != null) {
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        Observable<R> observableCompose = observableLIZLLL.compose(new C945080aal());
                        if (observableCompose != 0) {
                            disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS1S0100100_43(jCurrentTimeMillis, anonymousClass1745, 17), 769), new AConsumerS130S0100000_43((Object) new AObjectS1S0100100_43(jCurrentTimeMillis, anonymousClass1745, 18), 770));
                        }
                    }
                    anonymousClass1745.LIZLLL = disposableSubscribe;
                }
                this.h = true;
                return;
            }
            C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ab8, "比拼"), 0);
            C210115174c c210115174c = this.j;
            if (c210115174c != null) {
                ((TeamPkMatchView) _$_findCachedViewById(R.id.avz)).I1(new ArrayList(c210115174c.LIZIZ), new ArrayList(c210115174c.LIZJ));
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorTeamPkLaunchFragmentNew$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, MultiAnchorTeamPkLaunchFragmentNew.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            C210107173u vm;
            Intrinsics.checkNotNullParameter(p0, "p0");
            MultiAnchorTeamPkLaunchFragmentNew multiAnchorTeamPkLaunchFragmentNew = (MultiAnchorTeamPkLaunchFragmentNew) this.receiver;
            multiAnchorTeamPkLaunchFragmentNew.getClass();
            if ((p0 instanceof ILinkMicBattleMessageBridge) && (vm = multiAnchorTeamPkLaunchFragmentNew.getVm()) != null) {
                vm.dismiss();
            }
        }
    }

    public MultiAnchorTeamPkLaunchFragmentNew(AnonymousClass1742 metricUtil) {
        Intrinsics.checkNotNullParameter(metricUtil, "metricUtil");
        this.c = metricUtil;
        this.d = new LinkedHashMap();
        this.f = new CompositeDisposable();
        InterfaceC15980067j.LJJLIL.getClass();
        this.g = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.d).get(Integer.valueOf(R.id.avz));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avz)) != null) {
                this.d.put(Integer.valueOf(R.id.avz), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Disposable disposableSubscribe;
        super.onCreate(bundle);
        InterfaceC1641580si9 interfaceC1641580si9 = this.g;
        if (interfaceC1641580si9 != null) {
            C2481609hD.LIZIZ.getClass();
            Observable observableI91 = interfaceC1641580si9.i91(C2481609hD.LJFF, false, null);
            if (observableI91 != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 274))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.f);
            }
        }
    }

    @Override // X.C174E
    public final void startShellPk(IBattleShellConfig shellConfig) {
        Intrinsics.checkNotNullParameter(shellConfig, "shellConfig");
        String name = shellConfig.getName();
        if (name != null && (!StringsKt__StringsKt.isBlank(name))) {
            startPkInner(name, name, new AnonymousClass1748(shellConfig), AnonymousClass1768.LJII());
        }
    }

    @Override // X.C174E
    public final void ut(AnonymousClass1744 anonymousClass1744) {
        boolean z;
        AnonymousClass1744 anonymousClass17442;
        long jLJII;
        AnonymousClass1747 anonymousClass1747;
        ICustomConfig iCustomConfig;
        C20914616m5 c20914616m5LJI;
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && (c20914616m5LJI = c20905416kbLJJJJL.LJI()) != null && c20914616m5LJI.b != null) {
            z = true;
        } else {
            z = false;
        }
        if (anonymousClass1744 == null) {
            if (z) {
                anonymousClass17442 = C174F.LIZIZ;
            } else {
                anonymousClass17442 = C174G.LIZIZ;
            }
        } else {
            anonymousClass17442 = anonymousClass1744;
        }
        if ((anonymousClass1744 instanceof AnonymousClass1747) && (anonymousClass1747 = (AnonymousClass1747) anonymousClass1744) != null && (iCustomConfig = anonymousClass1747.LIZIZ) != null) {
            jLJII = iCustomConfig.getDuration();
        } else {
            jLJII = AnonymousClass1768.LJII();
        }
        startPkInner("PK", "多人PK", anonymousClass17442, jLJII);
    }

    public static void uV(MultiAnchorTeamPkLaunchFragmentNew multiAnchorTeamPkLaunchFragmentNew) {
        int size;
        int size2;
        PlayMode value;
        NextLiveData<PlayMode> nextLiveData;
        List<IAnchorLinkUser> listEB0;
        List<IAnchorLinkUser> listEB02;
        multiAnchorTeamPkLaunchFragmentNew.getClass();
        C20920816n5 c20920816n5LJJJJJL = C20901916k2.LJJJJJL();
        if (c20920816n5LJJJJJL != null) {
            C210107173u vm = multiAnchorTeamPkLaunchFragmentNew.getVm();
            if (vm != null && (listEB02 = vm.eB0()) != null) {
                size = listEB02.size();
            } else {
                size = 0;
            }
            C210107173u vm2 = multiAnchorTeamPkLaunchFragmentNew.getVm();
            if (vm2 != null && (listEB0 = vm2.eB0()) != null) {
                size2 = listEB0.size();
            } else {
                size2 = 0;
            }
            C210107173u vm3 = multiAnchorTeamPkLaunchFragmentNew.getVm();
            if (vm3 != null && (nextLiveData = vm3.a) != null) {
                value = nextLiveData.getValue();
            } else {
                value = null;
            }
            c20920816n5LJJJJJL.LJIIIIZZ(false, size, size2, value);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        IBattleConfigSetting iBattleConfigSetting;
        MutableLiveData<C210115174c> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TeamPkMatchView teamPkMatchView = (TeamPkMatchView) _$_findCachedViewById(R.id.avz);
        C210107173u vm = getVm();
        if (vm != null) {
            iBattleConfigSetting = vm.k;
        } else {
            iBattleConfigSetting = null;
        }
        teamPkMatchView.setBattleConfigSetting(iBattleConfigSetting);
        C210107173u vm2 = getVm();
        if (vm2 != null && (mutableLiveData = vm2.e) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 50));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bd8, viewGroup, false);
    }

    public final void startPkInner(String str, String str2, AnonymousClass1744 anonymousClass1744, long j) {
        boolean z;
        List<IAnchorLinkUser> arrayList;
        ICustomConfig iCustomConfig;
        IBattleShellConfig iBattleShellConfig;
        C20927916oE c20927916oE;
        String strLIZ;
        AnonymousClass1747 anonymousClass1747;
        String str3;
        Integer numValueOf;
        List<IAnchorLinkUser> listEB0;
        String str4;
        List<IAnchorLinkUser> listEB02;
        String str5;
        List<IAnchorLinkUser> listEB03;
        String str6;
        List<IAnchorLinkUser> listEB04;
        String str7;
        List<IAnchorLinkUser> listEB05;
        String str8;
        List<IAnchorLinkUser> listEB06;
        C210107173u vm = getVm();
        if (vm != null && vm.i) {
            z = true;
        } else {
            z = false;
        }
        ISpecifyGiftConfig iSpecifyGiftConfig = null;
        numValueOf = null;
        Integer numValueOf2 = null;
        numValueOf = null;
        Integer numValueOf3 = null;
        numValueOf = null;
        Integer numValueOf4 = null;
        numValueOf = null;
        Integer numValueOf5 = null;
        numValueOf = null;
        Integer numValueOf6 = null;
        if (z) {
            C20920816n5 c20920816n5LJJJJJL = C20901916k2.LJJJJJL();
            if (c20920816n5LJJJJJL != null) {
                C210107173u vm2 = getVm();
                if (vm2 != null) {
                    str8 = vm2.j;
                } else {
                    str8 = null;
                }
                C210107173u vm3 = getVm();
                if (vm3 != null && (listEB06 = vm3.eB0()) != null) {
                    numValueOf2 = Integer.valueOf(listEB06.size());
                }
                c20920816n5LJJJJJL.LJII(0, numValueOf2, str8, "team_pk");
            }
            uV(this);
            C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ab6, str), 0);
            return;
        }
        C210107173u vm4 = getVm();
        if (vm4 != null && vm4.h) {
            C20920816n5 c20920816n5LJJJJJL2 = C20901916k2.LJJJJJL();
            if (c20920816n5LJJJJJL2 != null) {
                C210107173u vm5 = getVm();
                if (vm5 != null) {
                    str7 = vm5.j;
                } else {
                    str7 = null;
                }
                C210107173u vm6 = getVm();
                if (vm6 != null && (listEB05 = vm6.eB0()) != null) {
                    numValueOf3 = Integer.valueOf(listEB05.size());
                }
                c20920816n5LJJJJJL2.LJII(0, numValueOf3, str7, "team_pk");
            }
            uV(this);
            C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ab4, str), 0);
            return;
        }
        C210115174c c210115174c = this.j;
        if (c210115174c != null) {
            List<C210116174d> list = c210115174c.LIZIZ;
            List<C210116174d> list2 = c210115174c.LIZJ;
            ArrayList arrayList2 = (ArrayList) list;
            if (arrayList2.size() > 0) {
                ArrayList arrayList3 = (ArrayList) list2;
                if (arrayList3.size() > 0 && arrayList2.size() + arrayList3.size() <= 2) {
                    C20920816n5 c20920816n5LJJJJJL3 = C20901916k2.LJJJJJL();
                    if (c20920816n5LJJJJJL3 != null) {
                        C210107173u vm7 = getVm();
                        if (vm7 != null) {
                            str6 = vm7.j;
                        } else {
                            str6 = null;
                        }
                        C210107173u vm8 = getVm();
                        if (vm8 != null && (listEB04 = vm8.eB0()) != null) {
                            numValueOf4 = Integer.valueOf(listEB04.size());
                        }
                        c20920816n5LJJJJJL3.LJII(0, numValueOf4, str6, "team_pk");
                    }
                    C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ab5, str2), 0);
                    uV(this);
                    return;
                }
            }
            if (arrayList2.size() == 0 || ((ArrayList) list2).size() == 0) {
                C20920816n5 c20920816n5LJJJJJL4 = C20901916k2.LJJJJJL();
                if (c20920816n5LJJJJJL4 != null) {
                    C210107173u vm9 = getVm();
                    if (vm9 != null) {
                        str5 = vm9.j;
                    } else {
                        str5 = null;
                    }
                    C210107173u vm10 = getVm();
                    if (vm10 != null && (listEB03 = vm10.eB0()) != null) {
                        numValueOf5 = Integer.valueOf(listEB03.size());
                    }
                    c20920816n5LJJJJJL4.LJII(0, numValueOf5, str5, "team_pk");
                }
                C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ab8, str2), 0);
                uV(this);
                return;
            }
        }
        if (!this.k) {
            C20920816n5 c20920816n5LJJJJJL5 = C20901916k2.LJJJJJL();
            if (c20920816n5LJJJJJL5 != null) {
                C210107173u vm11 = getVm();
                if (vm11 != null) {
                    str4 = vm11.j;
                } else {
                    str4 = null;
                }
                C210107173u vm12 = getVm();
                if (vm12 != null && (listEB02 = vm12.eB0()) != null) {
                    numValueOf6 = Integer.valueOf(listEB02.size());
                }
                c20920816n5LJJJJJL5.LJII(0, numValueOf6, str4, "team_pk");
            }
            uV(this);
            return;
        }
        C20920816n5 c20920816n5LJJJJJL6 = C20901916k2.LJJJJJL();
        if (c20920816n5LJJJJJL6 != null) {
            C210107173u vm13 = getVm();
            if (vm13 != null) {
                str3 = vm13.j;
            } else {
                str3 = null;
            }
            C210107173u vm14 = getVm();
            if (vm14 != null && (listEB0 = vm14.eB0()) != null) {
                numValueOf = Integer.valueOf(listEB0.size());
            } else {
                numValueOf = null;
            }
            c20920816n5LJJJJJL6.LJII(1, numValueOf, str3, "team_pk");
        }
        C20926816o3 c20926816o3LJJIJ = C20901916k2.LJJIJ();
        if (c20926816o3LJJIJ != null) {
            C210107173u vm15 = getVm();
            if (vm15 == null || (arrayList = vm15.eB0()) == null) {
                arrayList = new ArrayList<>();
            }
            if ((anonymousClass1744 instanceof AnonymousClass1747) && (anonymousClass1747 = (AnonymousClass1747) anonymousClass1744) != null) {
                iCustomConfig = anonymousClass1747.LIZIZ;
            } else {
                iCustomConfig = null;
            }
            if (anonymousClass1744 instanceof AnonymousClass1748) {
                iBattleShellConfig = ((AnonymousClass1748) anonymousClass1744).LIZIZ;
            } else {
                iBattleShellConfig = null;
            }
            PkBaseDataContext.PKModType pKModType = PkBaseDataContext.PKModType.Default;
            PlayMode playMode = PlayMode.TEAM_PK;
            int size = arrayList.size();
            ArrayList arrayList4 = new ArrayList();
            Iterator<IAnchorLinkUser> it = arrayList.iterator();
            while (it.hasNext()) {
                IBaseUser user = it.next().getUser();
                if (user != null && (strLIZ = C1639270seQ.LIZ(user)) != null) {
                    arrayList4.add(strLIZ);
                }
            }
            C20927316o8 c20927316o8 = new C20927316o8(playMode, size, arrayList4);
            if (iCustomConfig != null) {
                c20927916oE = new C20927916oE(iCustomConfig);
            } else {
                c20927916oE = null;
            }
            if (anonymousClass1744 instanceof AnonymousClass1749) {
                iSpecifyGiftConfig = ((AnonymousClass1749) anonymousClass1744).LIZIZ;
            }
            c20926816o3LJJIJ.al1(new C20927216o7(pKModType, j, c20927316o8, null, null, c20927916oE, iBattleShellConfig, iSpecifyGiftConfig, anonymousClass1744, this.c.LIZ(), new AnonymousClass1743() { // from class: X.174L
            }), new InterfaceC20929516oU() { // from class: X.174A
                @Override // X.InterfaceC20929516oU
                public final void onFailed() {
                    C210107173u vm16 = this.LIZ.getVm();
                    if (vm16 != null) {
                        vm16.dismiss();
                    }
                }

                @Override // X.InterfaceC20929516oU
                public final void onSuccess() {
                    C210107173u vm16 = this.LIZ.getVm();
                    if (vm16 != null) {
                        vm16.dismiss();
                    }
                }
            });
        }
    }
}
