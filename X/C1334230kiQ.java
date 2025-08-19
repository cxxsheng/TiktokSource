package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.multitab.MultiTabDialogFragment;
import com.ss.android.ugc.aweme.multitab.container.MultiPagePresenter;
import com.ss.android.ugc.aweme.multitab.container.MultiTabBottomSheetBehavior;
import com.ss.android.ugc.aweme.multitab.entity.MultiTabRouterParams;
import com.ss.android.ugc.aweme.multitab.fragment.MultiTabInteractDialogFragment;
import com.ss.android.ugc.aweme.multitab.view.MultiTabCoordinatorLayout;
import com.ss.android.ugc.aweme.multitab.view.ScrollableViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kiQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334230kiQ extends Fragment implements InterfaceC1334320kiZ, QViewModelOwner, SceneInterface {
    public MultiTabRouterParams c;
    public C08SF e;
    public FrameLayout f;
    public MultiTabCoordinatorLayout g;
    public View h;
    public ScrollableViewPager j;
    public C1334240kiR k;
    public MultiTabDialogFragment l;
    public C1302680jtX n;
    public InterfaceC1334260kiT<View> o;
    public Integer q;
    public final MultiPagePresenter d = new MultiPagePresenter(this);

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList<C1302680jtX> f3225m = new LinkedList<>();
    public boolean p = true;
    public final MutableLiveData<String> r = new MutableLiveData<>();
    public final MutableLiveData<Float> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final C1334250kiS f3226t = new InterfaceC1228270hxW() { // from class: X.0kiS
        @Override // X.InterfaceC1228270hxW
        public final void LIZ(View bottomSheet, float f) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            this.LIZ.s.postValue(Float.valueOf(f));
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // X.InterfaceC1228270hxW
        public final void onStateChanged(View bottomSheet, int i) {
            String str;
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            switch (i) {
                case 1:
                case 2:
                    if (this.LIZ.p) {
                        str = "leaveHalfScreen";
                        break;
                    } else {
                        str = "leaveFullScreen";
                        break;
                    }
                case 3:
                case 6:
                    this.LIZ.p = false;
                    str = "enterFullScreen";
                    break;
                case 4:
                    this.LIZ.p = true;
                    str = "enterHalfScreen";
                    break;
                case 5:
                    str = "destroy";
                    break;
                default:
                    str = "enterHalfScreen";
                    break;
            }
            this.LIZ.r.postValue(str);
        }
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/multitab/fragment/MultiTabCoreFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MultiTabCoreFragment";
    }

    @Override // X.InterfaceC1334320kiZ
    public final Fragment qS() {
        return this;
    }

    @Override // X.InterfaceC1334320kiZ
    public final MutableLiveData<String> Qw() {
        return this.r;
    }

    @Override // X.InterfaceC1334320kiZ
    public final MutableLiveData<Float> lH() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // X.InterfaceC1334320kiZ
    public final int LJJIJIIJIL() {
        ScrollableViewPager scrollableViewPager = this.j;
        if (scrollableViewPager != null) {
            return scrollableViewPager.getCurrentItem();
        }
        return -1;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.d.unbind();
    }

    @Override // X.InterfaceC1334320kiZ
    public final void WL(int i) throws Resources.NotFoundException {
        ScrollableViewPager scrollableViewPager = this.j;
        if (scrollableViewPager != null) {
            scrollableViewPager.setCurrentItem(i);
        }
    }

    @Override // X.InterfaceC1334320kiZ
    public final void ff(C1334330kia anchorView) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        C1302680jtX c1302680jtX = new C1302680jtX();
        this.n = c1302680jtX;
        c1302680jtX.f = anchorView;
        this.f3225m.add(c1302680jtX);
        C1334240kiR c1334240kiR = this.k;
        if (c1334240kiR != null) {
            LinkedList<C1302680jtX> linkedList = this.f3225m;
            Intrinsics.checkNotNullParameter(linkedList, "<set-?>");
            c1334240kiR.a = linkedList;
        }
        C1334240kiR c1334240kiR2 = this.k;
        if (c1334240kiR2 != null) {
            c1334240kiR2.notifyDataSetChanged();
        }
        ScrollableViewPager scrollableViewPager = this.j;
        if (scrollableViewPager != null) {
            scrollableViewPager.setCurrentItem(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle arguments = getArguments();
        MultiTabRouterParams multiTabRouterParams = null;
        if (arguments != null) {
            obj = arguments.get("multi_tab_router_params");
        } else {
            obj = null;
        }
        if (obj instanceof MultiTabRouterParams) {
            multiTabRouterParams = (MultiTabRouterParams) obj;
        }
        this.c = multiTabRouterParams;
        MultiPagePresenter multiPagePresenter = this.d;
        multiPagePresenter.b = multiTabRouterParams;
        multiPagePresenter.c = this.e;
        super.onAttach(context);
    }

    public final void uV(Integer num) {
        Object objCreateFailure;
        float fFloatValue;
        int dp;
        String radius;
        if (num != null && (num.intValue() == 6 || num.intValue() == 3)) {
            dp = 0;
        } else {
            Object obj = null;
            try {
                MultiTabRouterParams multiTabRouterParams = this.c;
                if (multiTabRouterParams != null && (radius = multiTabRouterParams.getRadius()) != null) {
                    objCreateFailure = Float.valueOf(Float.parseFloat(radius));
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mul.fra.mul50", "sebacor3acc7sta1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Float f = (Float) obj;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 12.0f;
            }
            dp = DimensUtilKt.getDp(Float.valueOf(fFloatValue));
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.setOutlineProvider(new C08JZ(dp));
        }
        FrameLayout frameLayout2 = this.f;
        if (frameLayout2 != null) {
            frameLayout2.setClipToOutline(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        ScrollableViewPager scrollableViewPager;
        FrameLayout frameLayout;
        MultiTabCoordinatorLayout multiTabCoordinatorLayout;
        Object objCreateFailure;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String strLIZ;
        String containerBgColor;
        MultiTabInteractDialogFragment.DialogWithWindowVisibility dialogWithWindowVisibility;
        MutableLiveData<Integer> mutableLiveData;
        Object objLLIIJLIL;
        InterfaceC1334260kiT<View> interfaceC1334260kiT;
        final MultiTabBottomSheetBehavior multiTabBottomSheetBehavior;
        FrameLayout frameLayout2;
        CoordinatorLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        uV(this.q);
        View view2 = this.h;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ro__res_0x7f0a7500);
        }
        View view3 = this.h;
        if (view3 != null) {
            scrollableViewPager = (ScrollableViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ro__res_0x7f0a7502);
        } else {
            scrollableViewPager = null;
        }
        this.j = scrollableViewPager;
        View view4 = this.h;
        if (view4 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.ro_);
        } else {
            frameLayout = null;
        }
        this.f = frameLayout;
        View view5 = this.h;
        if (view5 != null) {
            multiTabCoordinatorLayout = (MultiTabCoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ro__res_0x7f0a7503);
        } else {
            multiTabCoordinatorLayout = null;
        }
        this.g = multiTabCoordinatorLayout;
        if (multiTabCoordinatorLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(multiTabCoordinatorLayout, new ACListenerS42S0100000_4(this, 431));
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        this.k = new C1334240kiR(childFragmentManager);
        ScrollableViewPager scrollableViewPager2 = this.j;
        if (scrollableViewPager2 != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                MultiTabRouterParams multiTabRouterParams = this.c;
                if (multiTabRouterParams == null || (containerBgColor = multiTabRouterParams.getContainerBgColor()) == null || (strLIZ = C08GP.LIZ(containerBgColor)) == null) {
                    strLIZ = "FFFFFF";
                }
                sb.append(strLIZ);
                objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb)));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mul.fra.mul50", "invpag1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = num.intValue();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
            }
            scrollableViewPager2.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            scrollableViewPager2.setOffscreenPageLimit(5);
            scrollableViewPager2.setAdapter(this.k);
            scrollableViewPager2.setScrollable(false);
        }
        InterfaceC1334260kiT<View> interfaceC1334260kiT2 = this.o;
        if (interfaceC1334260kiT2 != null && (objLLIIJLIL = interfaceC1334260kiT2.LLIIJLIL()) != null && (interfaceC1334260kiT = this.o) != null) {
            interfaceC1334260kiT.LL();
            if ((objLLIIJLIL instanceof MultiTabBottomSheetBehavior) && (multiTabBottomSheetBehavior = (MultiTabBottomSheetBehavior) objLLIIJLIL) != null && (frameLayout2 = this.f) != null) {
                ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                    C1334250kiS callback = this.f3226t;
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    multiTabBottomSheetBehavior.w.add(callback);
                    layoutParams.setBehavior(multiTabBottomSheetBehavior);
                    TimonTransmit.android_view_View_post(frameLayout2, new Runnable() { // from class: X.0hxV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            multiTabBottomSheetBehavior.setState(4);
                        }
                    });
                }
            }
        }
        MultiTabDialogFragment multiTabDialogFragment = this.l;
        if (multiTabDialogFragment != null && (mutableLiveData = multiTabDialogFragment.q) != null) {
            mutableLiveData.observe(this, new C2280808pv(new ALambdaS912S0100000_28(this, 259)));
        }
        this.d.bind(null, view, null);
        InterfaceC1334260kiT<View> interfaceC1334260kiT3 = this.o;
        if (interfaceC1334260kiT3 != null) {
            interfaceC1334260kiT3.LL();
            MultiTabDialogFragment multiTabDialogFragment2 = this.l;
            if (multiTabDialogFragment2 != null && (dialogWithWindowVisibility = multiTabDialogFragment2.k) != null) {
                dialogWithWindowVisibility.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0kJ1
                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                        if (i != 4 || keyEvent == null || keyEvent.getAction() != 0) {
                            return false;
                        }
                        C08SF c08sf = this.a.e;
                        if (c08sf != null) {
                            c08sf.LLIL();
                        }
                        return true;
                    }
                });
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d129b, viewGroup, false);
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC1334320kiZ
    public final void pD(int i, int i2, List bodyViewList) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(bodyViewList, "bodyViewList");
        Integer num = this.q;
        if (num != null) {
            uV(Integer.valueOf(num.intValue()));
        }
        this.f3225m.clear();
        ArrayList arrayList = (ArrayList) bodyViewList;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C1302680jtX c1302680jtX = this.n;
            if (i2 == i3 && c1302680jtX != null) {
                this.f3225m.add(c1302680jtX);
            } else {
                C1302680jtX c1302680jtX2 = new C1302680jtX();
                c1302680jtX2.f = (InterfaceC1302690jtY) arrayList.get(i3);
                this.f3225m.add(c1302680jtX2);
            }
        }
        C1334240kiR c1334240kiR = this.k;
        if (c1334240kiR != null) {
            LinkedList<C1302680jtX> linkedList = this.f3225m;
            Intrinsics.checkNotNullParameter(linkedList, "<set-?>");
            c1334240kiR.a = linkedList;
        }
        C1334240kiR c1334240kiR2 = this.k;
        if (c1334240kiR2 != null) {
            c1334240kiR2.notifyDataSetChanged();
        }
        ScrollableViewPager scrollableViewPager = this.j;
        if (scrollableViewPager != null) {
            scrollableViewPager.setCurrentItem(i);
        }
    }
}
