package com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt;

import X.AnonymousClass1742;
import X.AnonymousClass1743;
import X.AnonymousClass1744;
import X.AnonymousClass1747;
import X.AnonymousClass1748;
import X.AnonymousClass1749;
import X.AnonymousClass1768;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1639270seQ;
import X.C174E;
import X.C174F;
import X.C174G;
import X.C174V;
import X.C20901916k2;
import X.C20905416kb;
import X.C20914616m5;
import X.C20920816n5;
import X.C20926816o3;
import X.C20927216o7;
import X.C20927316o8;
import X.C20927916oE;
import X.C210107173u;
import X.C210112173z;
import X.C21198317qk;
import X.C2481609hD;
import X.InterfaceC15980067j;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC20929516oU;
import X.InterfaceC210114174b;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.ICustomConfig;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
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
public final class MultiAnchorPersonalPkLaunchFragmentNew extends Fragment implements C174E, SceneInterface {
    public final InterfaceC210114174b c;
    public Map<Integer, View> d;
    public C174V e;
    public final CompositeDisposable f;
    public final IRoom g;
    public final InterfaceC1641580si9 h;
    public C210112173z j;
    public boolean k;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/multianchor/dialog/linkopt/MultiAnchorPersonalPkLaunchFragmentNew";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MultiAnchorPersonalPkLaunchFragmentNew";
    }

    @Override // X.C174E
    public final boolean Ib() {
        return this.k;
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

    /* renamed from: com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorPersonalPkLaunchFragmentNew$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, MultiAnchorPersonalPkLaunchFragmentNew.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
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
            MultiAnchorPersonalPkLaunchFragmentNew multiAnchorPersonalPkLaunchFragmentNew = (MultiAnchorPersonalPkLaunchFragmentNew) this.receiver;
            multiAnchorPersonalPkLaunchFragmentNew.getClass();
            if ((p0 instanceof ILinkMicBattleMessageBridge) && (vm = multiAnchorPersonalPkLaunchFragmentNew.getVm()) != null) {
                vm.dismiss();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Disposable disposableSubscribe;
        super.onCreate(bundle);
        InterfaceC1641580si9 interfaceC1641580si9 = this.h;
        if (interfaceC1641580si9 != null) {
            C2481609hD.LIZIZ.getClass();
            Observable observableI91 = interfaceC1641580si9.i91(C2481609hD.LJFF, false, null);
            if (observableI91 != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 269))) != null) {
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

    public static void uV(MultiAnchorPersonalPkLaunchFragmentNew multiAnchorPersonalPkLaunchFragmentNew) {
        int size;
        int size2;
        PlayMode value;
        NextLiveData<PlayMode> nextLiveData;
        List<IAnchorLinkUser> listEB0;
        List<IAnchorLinkUser> listEB02;
        multiAnchorPersonalPkLaunchFragmentNew.getClass();
        C20920816n5 c20920816n5LJJJJJL = C20901916k2.LJJJJJL();
        if (c20920816n5LJJJJJL != null) {
            C210107173u vm = multiAnchorPersonalPkLaunchFragmentNew.getVm();
            if (vm != null && (listEB02 = vm.eB0()) != null) {
                size = listEB02.size();
            } else {
                size = 0;
            }
            C210107173u vm2 = multiAnchorPersonalPkLaunchFragmentNew.getVm();
            if (vm2 != null && (listEB0 = vm2.eB0()) != null) {
                size2 = listEB0.size();
            } else {
                size2 = 0;
            }
            C210107173u vm3 = multiAnchorPersonalPkLaunchFragmentNew.getVm();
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
        MutableLiveData<C210112173z> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C210107173u vm = getVm();
        if (vm != null && (mutableLiveData = vm.d) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 47));
        }
    }

    public MultiAnchorPersonalPkLaunchFragmentNew(DataCenter dataCenter, AnonymousClass1742 metricUtil) {
        IRoom iRoomK6;
        Intrinsics.checkNotNullParameter(metricUtil, "metricUtil");
        this.c = metricUtil;
        this.d = new LinkedHashMap();
        this.f = new CompositeDisposable();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            iRoomK6 = interfaceC1642330sjM.k6();
        } else {
            iRoomK6 = null;
        }
        this.g = iRoomK6;
        this.h = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        new ArrayList();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bd7, viewGroup, false);
    }

    public final void startPkInner(String str, String str2, AnonymousClass1744 anonymousClass1744, long j) {
        boolean z;
        String str3;
        List<IAnchorLinkUser> listEB0;
        List<IAnchorLinkUser> listEB02;
        List<IAnchorLinkUser> listEB03;
        ICustomConfig iCustomConfig;
        C20927916oE c20927916oE;
        IBattleShellConfig iBattleShellConfig;
        String strLIZ;
        AnonymousClass1747 anonymousClass1747;
        String str4;
        Integer numValueOf;
        List<IAnchorLinkUser> listEB04;
        String str5;
        List<IAnchorLinkUser> listEB05;
        String str6;
        List<IAnchorLinkUser> listEB06;
        String str7;
        List<IAnchorLinkUser> listEB07;
        C210107173u vm = getVm();
        int size = 0;
        if (vm != null && vm.i) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf2 = null;
        numValueOf = null;
        Integer numValueOf3 = null;
        numValueOf = null;
        Integer numValueOf4 = null;
        numValueOf = null;
        Integer numValueOf5 = null;
        ISpecifyGiftConfig iSpecifyGiftConfig = null;
        numValueOf2 = null;
        if (z) {
            C20920816n5 c20920816n5LJJJJJL = C20901916k2.LJJJJJL();
            if (c20920816n5LJJJJJL != null) {
                C210107173u vm2 = getVm();
                if (vm2 != null) {
                    str7 = vm2.j;
                } else {
                    str7 = null;
                }
                C210107173u vm3 = getVm();
                if (vm3 != null && (listEB07 = vm3.eB0()) != null) {
                    numValueOf3 = Integer.valueOf(listEB07.size());
                }
                c20920816n5LJJJJJL.LJII(0, numValueOf3, str7, "individual_pk");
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
                    str6 = vm5.j;
                } else {
                    str6 = null;
                }
                C210107173u vm6 = getVm();
                if (vm6 != null && (listEB06 = vm6.eB0()) != null) {
                    numValueOf4 = Integer.valueOf(listEB06.size());
                }
                c20920816n5LJJJJJL2.LJII(0, numValueOf4, str6, "individual_pk");
            }
            uV(this);
            C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ab4, str), 0);
            return;
        }
        C210107173u vm7 = getVm();
        if (vm7 != null && (listEB02 = vm7.eB0()) != null && listEB02.size() > 2) {
            if (!this.k) {
                C20920816n5 c20920816n5LJJJJJL3 = C20901916k2.LJJJJJL();
                if (c20920816n5LJJJJJL3 != null) {
                    C210107173u vm8 = getVm();
                    if (vm8 != null) {
                        str5 = vm8.j;
                    } else {
                        str5 = null;
                    }
                    C210107173u vm9 = getVm();
                    if (vm9 != null && (listEB05 = vm9.eB0()) != null) {
                        numValueOf5 = Integer.valueOf(listEB05.size());
                    }
                    c20920816n5LJJJJJL3.LJII(0, numValueOf5, str5, "individual_pk");
                }
                uV(this);
                return;
            }
            C20920816n5 c20920816n5LJJJJJL4 = C20901916k2.LJJJJJL();
            if (c20920816n5LJJJJJL4 != null) {
                C210107173u vm10 = getVm();
                if (vm10 != null) {
                    str4 = vm10.j;
                } else {
                    str4 = null;
                }
                C210107173u vm11 = getVm();
                if (vm11 != null && (listEB04 = vm11.eB0()) != null) {
                    numValueOf = Integer.valueOf(listEB04.size());
                } else {
                    numValueOf = null;
                }
                c20920816n5LJJJJJL4.LJII(1, numValueOf, str4, "individual_pk");
            }
            C20926816o3 c20926816o3LJJIJ = C20901916k2.LJJIJ();
            if (c20926816o3LJJIJ != null) {
                C210107173u vm12 = getVm();
                if (vm12 != null) {
                    listEB03 = vm12.eB0();
                } else {
                    listEB03 = null;
                }
                if ((anonymousClass1744 instanceof AnonymousClass1747) && (anonymousClass1747 = (AnonymousClass1747) anonymousClass1744) != null) {
                    iCustomConfig = anonymousClass1747.LIZIZ;
                } else {
                    iCustomConfig = null;
                }
                PkBaseDataContext.PKModType pKModType = PkBaseDataContext.PKModType.Default;
                PlayMode playMode = PlayMode.PERSONAL_PK;
                if (listEB03 != null) {
                    size = listEB03.size();
                }
                ArrayList arrayList = new ArrayList();
                if (listEB03 != null) {
                    Iterator<IAnchorLinkUser> it = listEB03.iterator();
                    while (it.hasNext()) {
                        IBaseUser user = it.next().getUser();
                        if (user != null && (strLIZ = C1639270seQ.LIZ(user)) != null) {
                            arrayList.add(strLIZ);
                        }
                    }
                }
                C20927316o8 c20927316o8 = new C20927316o8(playMode, size, arrayList);
                if (iCustomConfig != null) {
                    c20927916oE = new C20927916oE(iCustomConfig);
                } else {
                    c20927916oE = null;
                }
                if (anonymousClass1744 instanceof AnonymousClass1748) {
                    iBattleShellConfig = ((AnonymousClass1748) anonymousClass1744).LIZIZ;
                } else {
                    iBattleShellConfig = null;
                }
                if (anonymousClass1744 instanceof AnonymousClass1749) {
                    iSpecifyGiftConfig = ((AnonymousClass1749) anonymousClass1744).LIZIZ;
                }
                c20926816o3LJJIJ.al1(new C20927216o7(pKModType, j, c20927316o8, null, null, c20927916oE, iBattleShellConfig, iSpecifyGiftConfig, anonymousClass1744, this.c.LIZ(), new AnonymousClass1743() { // from class: X.174U
                }), new InterfaceC20929516oU() { // from class: X.174B
                    @Override // X.InterfaceC20929516oU
                    public final void onFailed() {
                        C210107173u vm13 = this.LIZ.getVm();
                        if (vm13 != null) {
                            vm13.dismiss();
                        }
                    }

                    @Override // X.InterfaceC20929516oU
                    public final void onSuccess() {
                        C210107173u vm13 = this.LIZ.getVm();
                        if (vm13 != null) {
                            vm13.dismiss();
                        }
                    }
                });
                return;
            }
            return;
        }
        C20920816n5 c20920816n5LJJJJJL5 = C20901916k2.LJJJJJL();
        if (c20920816n5LJJJJJL5 != null) {
            C210107173u vm13 = getVm();
            if (vm13 != null) {
                str3 = vm13.j;
            } else {
                str3 = null;
            }
            C210107173u vm14 = getVm();
            if (vm14 != null && (listEB0 = vm14.eB0()) != null) {
                numValueOf2 = Integer.valueOf(listEB0.size());
            }
            c20920816n5LJJJJJL5.LJII(0, numValueOf2, str3, "individual_pk");
        }
        uV(this);
        C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ab5, str2), 0);
    }
}
