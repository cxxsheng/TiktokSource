package X;

import android.R;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.bridge.SetContainerResultModel;
import com.bytedance.android.annie.container.dialog.BaseDialogFragment;
import com.bytedance.android.annie.container.fragment.AnnieFragment;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.heytap.mcssdk.constant.MessageConstant;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480760oWl extends AbstractC1411050miK<C1480780oWn, SetContainerResultModel> {
    public final HybridFragment a;
    public final InterfaceC1480810oWq b;

    public C1480760oWl(HybridFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    public C1480760oWl(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        HybridFragment hybridFragment = (HybridFragment) providerFactory.provideInstance(HybridFragment.class);
        if (hybridFragment != null) {
            this.a = hybridFragment;
        }
        InterfaceC1480810oWq interfaceC1480810oWq = (InterfaceC1480810oWq) providerFactory.provideInstance(InterfaceC1480810oWq.class);
        if (interfaceC1480810oWq != null) {
            this.b = interfaceC1480810oWq;
        }
        if (this.a == null) {
            this.a = new AnnieFragment();
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Fragment parentFragment;
        HybridDialog hybridDialog;
        HybridDialog hybridDialog2;
        boolean z;
        Fragment parentFragment2;
        HybridDialog hybridDialog3;
        boolean z2;
        HybridDialog hybridDialog4;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Fragment parentFragment3;
        HybridFragment hybridFragment;
        FragmentActivity activity;
        FragmentActivity activity2;
        HybridFragment hybridFragment2;
        FragmentActivity activity3;
        FragmentActivity activity4;
        FragmentActivity activity5;
        HybridFragment hybridFragment3;
        HybridFragment hybridFragment4;
        HybridFragment hybridFragment5;
        HybridFragment hybridFragment6;
        HybridFragment hybridFragment7;
        C1480780oWn params = (C1480780oWn) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C1480770oWm c1480770oWmLIZIZ = params.LIZIZ();
        boolean z8 = false;
        Fragment parentFragment4 = null;
        if (c1480770oWmLIZIZ != null) {
            HybridFragment hybridFragment8 = this.a;
            if (hybridFragment8 != null) {
                parentFragment3 = hybridFragment8.getParentFragment();
            } else {
                parentFragment3 = null;
            }
            if (parentFragment3 instanceof BaseDialogFragment) {
                SetContainerResultModel setContainerResultModel = new SetContainerResultModel();
                setContainerResultModel.LIZ(SetContainerResultModel.Code.Failed);
                setContainerResultModel.LIZIZ("must use pageUI under fullscreen scene");
                finishWithResult(setContainerResultModel);
                return;
            }
            if (this.b != null) {
                SetContainerResultModel setContainerResultModel2 = new SetContainerResultModel();
                setContainerResultModel2.LIZ(SetContainerResultModel.Code.Failed);
                setContainerResultModel2.LIZIZ("must use pageUI under fullscreen scene");
                finishWithResult(setContainerResultModel2);
                return;
            }
            if (c1480770oWmLIZIZ.LJFF() != null && (hybridFragment7 = this.a) != null) {
                hybridFragment7.setHybridTitle(c1480770oWmLIZIZ.LJFF());
            }
            if (c1480770oWmLIZIZ.LJI() != null && (hybridFragment6 = this.a) != null) {
                hybridFragment6.setHybridTitleColor(c1480770oWmLIZIZ.LJI());
            }
            if (c1480770oWmLIZIZ.LIZIZ() != null && (hybridFragment5 = this.a) != null) {
                hybridFragment5.setHybridNavBarColor(c1480770oWmLIZIZ.LIZIZ());
            }
            if (c1480770oWmLIZIZ.LIZJ() != null && (hybridFragment4 = this.a) != null) {
                hybridFragment4.setHybridStatusBarBgColor(c1480770oWmLIZIZ.LIZJ());
            }
            if (c1480770oWmLIZIZ.LJ() != null && (hybridFragment3 = this.a) != null) {
                hybridFragment3.setHybridStatusFontMode(c1480770oWmLIZIZ.LJ());
            }
            if (c1480770oWmLIZIZ.LIZLLL() instanceof Number) {
                Integer numLIZLLL = c1480770oWmLIZIZ.LIZLLL();
                if (numLIZLLL != null && numLIZLLL.intValue() == 1) {
                    HybridFragment hybridFragment9 = this.a;
                    if (hybridFragment9 != null && (activity5 = hybridFragment9.getActivity()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(activity5.getWindow(), 1024, 1024);
                        activity5.getWindow().setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity5.getResources(), R.color.transparent));
                    }
                    HybridFragment hybridFragment10 = this.a;
                    if (hybridFragment10 != null) {
                        activity4 = hybridFragment10.getActivity();
                    } else {
                        activity4 = null;
                    }
                    C1538720q2F.LJII(activity4, "");
                } else {
                    Integer numLIZLLL2 = c1480770oWmLIZIZ.LIZLLL();
                    if (numLIZLLL2 != null && numLIZLLL2.intValue() == 0 && (hybridFragment2 = this.a) != null && (activity3 = hybridFragment2.getActivity()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(activity3.getWindow(), 1024);
                        activity3.getWindow().setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity3.getResources(), R.color.transparent));
                    }
                }
            }
            if (c1480770oWmLIZIZ.LIZ() != null) {
                Integer numLIZ = c1480770oWmLIZIZ.LIZ();
                if (numLIZ != null && numLIZ.intValue() == 1) {
                    HybridFragment hybridFragment11 = this.a;
                    if (hybridFragment11 != null && (activity2 = hybridFragment11.getActivity()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity2.getWindow()), MessageConstant.MessageType.MESSAGE_APP);
                    }
                } else {
                    Integer numLIZ2 = c1480770oWmLIZIZ.LIZ();
                    if (numLIZ2 != null && numLIZ2.intValue() == 0 && (hybridFragment = this.a) != null && (activity = hybridFragment.getActivity()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), 0);
                    }
                }
            }
        }
        C1480790oWo c1480790oWoLIZ = params.LIZ();
        if (c1480790oWoLIZ != null) {
            if (c1480790oWoLIZ.LIZIZ() instanceof Boolean) {
                HybridFragment hybridFragment12 = this.a;
                if (hybridFragment12 != null) {
                    hybridFragment12.enableClose(!Intrinsics.areEqual(c1480790oWoLIZ.LIZIZ(), Boolean.TRUE));
                }
                InterfaceC1480810oWq interfaceC1480810oWq = this.b;
                if (interfaceC1480810oWq != null) {
                    interfaceC1480810oWq.enableClose(!Intrinsics.areEqual(c1480790oWoLIZ.LIZIZ(), Boolean.TRUE));
                }
            }
            if (c1480790oWoLIZ.LIZIZ() instanceof Number) {
                HybridFragment hybridFragment13 = this.a;
                if (hybridFragment13 != null) {
                    if (((Number) c1480790oWoLIZ.LIZIZ()).intValue() != 1) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    hybridFragment13.enableClose(z7);
                }
                InterfaceC1480810oWq interfaceC1480810oWq2 = this.b;
                if (interfaceC1480810oWq2 != null) {
                    if (((Number) c1480790oWoLIZ.LIZIZ()).intValue() != 1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    interfaceC1480810oWq2.enableClose(z6);
                }
            }
            if (c1480790oWoLIZ.LIZ() instanceof Number) {
                HybridFragment hybridFragment14 = this.a;
                if (hybridFragment14 != null) {
                    if (c1480790oWoLIZ.LIZ().intValue() != 1) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    hybridFragment14.setCloseByGesture(z5);
                }
                InterfaceC1480810oWq interfaceC1480810oWq3 = this.b;
                if (interfaceC1480810oWq3 != null) {
                    if (c1480790oWoLIZ.LIZ().intValue() != 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    interfaceC1480810oWq3.setCloseByGesture(z4);
                }
            }
        }
        C1480800oWp c1480800oWpLIZJ = params.LIZJ();
        if (c1480800oWpLIZJ != null) {
            HybridFragment hybridFragment15 = this.a;
            if (hybridFragment15 != null) {
                parentFragment = hybridFragment15.getParentFragment();
            } else {
                parentFragment = null;
            }
            if (!(parentFragment instanceof BaseDialogFragment)) {
                SetContainerResultModel setContainerResultModel3 = new SetContainerResultModel();
                setContainerResultModel3.LIZ(SetContainerResultModel.Code.Failed);
                setContainerResultModel3.LIZIZ("must use popupInteraction under dialog scene");
                finishWithResult(setContainerResultModel3);
                return;
            }
            if (this.b == null) {
                SetContainerResultModel setContainerResultModel4 = new SetContainerResultModel();
                setContainerResultModel4.LIZ(SetContainerResultModel.Code.Failed);
                setContainerResultModel4.LIZIZ("must use popupInteraction under dialog scene");
                finishWithResult(setContainerResultModel4);
                return;
            }
            if (c1480800oWpLIZJ.LIZ() instanceof Number) {
                HybridFragment hybridFragment16 = this.a;
                if (hybridFragment16 != null) {
                    parentFragment2 = hybridFragment16.getParentFragment();
                } else {
                    parentFragment2 = null;
                }
                if ((parentFragment2 instanceof HybridDialog) && (hybridDialog4 = (HybridDialog) parentFragment2) != null) {
                    if (c1480800oWpLIZJ.LIZ().intValue() != 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    hybridDialog4.setCusCancelable(z3);
                }
                Object obj2 = this.b;
                if ((obj2 instanceof HybridDialog) && (hybridDialog3 = (HybridDialog) obj2) != null) {
                    if (c1480800oWpLIZJ.LIZ().intValue() != 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hybridDialog3.setCusCancelable(z2);
                }
            }
            if (c1480800oWpLIZJ.LIZIZ() instanceof Number) {
                HybridFragment hybridFragment17 = this.a;
                if (hybridFragment17 != null) {
                    parentFragment4 = hybridFragment17.getParentFragment();
                }
                if ((parentFragment4 instanceof HybridDialog) && (hybridDialog2 = (HybridDialog) parentFragment4) != null) {
                    if (c1480800oWpLIZJ.LIZIZ().intValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hybridDialog2.setPullDownClose(z);
                }
                Object obj3 = this.b;
                if ((obj3 instanceof HybridDialog) && (hybridDialog = (HybridDialog) obj3) != null) {
                    if (c1480800oWpLIZJ.LIZIZ().intValue() == 1) {
                        z8 = true;
                    }
                    hybridDialog.setPullDownClose(z8);
                }
            }
        }
        SetContainerResultModel setContainerResultModel5 = new SetContainerResultModel();
        setContainerResultModel5.LIZ(SetContainerResultModel.Code.Success);
        finishWithResult(setContainerResultModel5);
    }
}
