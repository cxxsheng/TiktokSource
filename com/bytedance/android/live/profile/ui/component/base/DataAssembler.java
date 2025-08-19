package com.bytedance.android.live.profile.ui.component.base;

import X.AbstractViewOnClickListenerC955610ark;
import X.C1694006dT;
import X.C946080acN;
import X.C946100acP;
import X.C953300ao1;
import X.C955200ar5;
import X.InterfaceC1862307Ba;
import X.InterfaceC953320ao3;
import X.InterfaceC953360ao7;
import X.InterfaceC953490aoK;
import X.InterfaceC953500aoL;
import X.InterfaceC954800aqR;
import X.InterfaceC955240ar9;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class DataAssembler<T extends C946100acP> implements InterfaceC955240ar9 {
    public final InterfaceC953360ao7 LIZ;
    public final ViewGroup LIZIZ;
    public final Lazy LIZJ;
    public final ArrayList<T> LIZLLL;
    public InterfaceC953490aoK<T> LJ;
    public final List<C953300ao1<T>> LJFF;

    @Override // X.InterfaceC955240ar9
    public boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC955240ar9
    public void LIZJ() {
    }

    @Override // X.InterfaceC955240ar9
    public void LJ(InterfaceC954800aqR interfaceC954800aqR) {
    }

    @Override // X.InterfaceC955240ar9
    public void LJII(Object obj) {
    }

    public abstract View LJIILJJIL(T t2, NewProfileUser newProfileUser);

    public ViewGroup.LayoutParams LJIJI(int i, T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return null;
    }

    public InterfaceC953490aoK<T> LJIILL() {
        return this.LJ;
    }

    public final List<T> LJIILLIIL() {
        return this.LIZLLL;
    }

    public final ViewGroup LJIIZILJ() {
        return this.LIZIZ;
    }

    public final InterfaceC953360ao7 LJIJ() {
        return this.LIZ;
    }

    public void LJIL(InterfaceC953490aoK<T> interfaceC953490aoK) {
        this.LJ = interfaceC953490aoK;
    }

    @Override // X.InterfaceC955240ar9
    public void LJFF(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC955240ar9
    public void LIZLLL(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LIZ(user);
    }

    public final DataAssembler<T> LJIIIZ(T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZLLL.add(data);
        return this;
    }

    public final <R extends DataAssembler<T>> R LJIIJJI(Function1<? super R, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type R of com.bytedance.android.live.profile.ui.component.base.DataAssembler.config");
        action.invoke(this);
        return this;
    }

    public final DataAssembler<T> LJIIL(InterfaceC953490aoK<T> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIL(listener);
        return this;
    }

    public final void LJI(ArrayList<InterfaceC955240ar9> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        InterfaceC953500aoL interfaceC953500aoL = (InterfaceC953500aoL) this.LIZJ.getValue();
        if (interfaceC953500aoL != null) {
            new ArrayList(this.LIZLLL);
            List listLIZIZ = interfaceC953500aoL.LIZIZ();
            this.LIZLLL.clear();
            this.LIZLLL.addAll(listLIZIZ);
        }
        list.add(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(NewProfileUser user) {
        InterfaceC953320ao3 interfaceC953320ao3;
        Intrinsics.checkNotNullParameter(user, "user");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZIZ);
        ((ArrayList) this.LJFF).clear();
        Iterator<T> it = this.LIZLLL.iterator();
        int i = 0;
        while (it.hasNext()) {
            T next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            T t2 = next;
            View viewLJIILIIL = LJIILIIL(i, t2, user);
            LJIJJ(viewLJIILIIL, user, t2);
            List<C953300ao1<T>> list = this.LJFF;
            int i3 = t2.LIZ;
            if (viewLJIILIIL instanceof InterfaceC953320ao3) {
                interfaceC953320ao3 = (InterfaceC953320ao3) viewLJIILIIL;
            } else {
                interfaceC953320ao3 = null;
            }
            ((ArrayList) list).add(new C953300ao1(i3, i, t2, interfaceC953320ao3));
            i = i2;
        }
    }

    public DataAssembler(InterfaceC953360ao7 hostInterface, ViewGroup container) {
        Intrinsics.checkNotNullParameter(hostInterface, "hostInterface");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = hostInterface;
        this.LIZIZ = container;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22((DataAssembler) this, 347));
        this.LIZLLL = new ArrayList<>();
        this.LJFF = new ArrayList();
    }

    public final DataAssembler<T> LJIIJ(T data, Function0<Boolean> filter) {
        InterfaceC953500aoL interfaceC953500aoL;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(filter, "filter");
        if (!filter.invoke().booleanValue() || ((interfaceC953500aoL = (InterfaceC953500aoL) this.LIZJ.getValue()) != null && !interfaceC953500aoL.LIZ())) {
            return this;
        }
        this.LIZLLL.add(data);
        return this;
    }

    public final void LJIJJLI(View view, NewProfileUser user, T data) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC953490aoK<T> interfaceC953490aoKLJIILL = LJIILL();
        if (interfaceC953490aoKLJIILL != null) {
            interfaceC953490aoKLJIILL.LIZ(view, user, data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIJJ(View view, NewProfileUser user, C946100acP data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        if (view != 0 && (view instanceof InterfaceC953320ao3)) {
            try {
                ((InterfaceC953320ao3) view).LIZIZ(data, user);
                ProfileSkin profileSkin = user.mProfileSkin;
                if (profileSkin != null) {
                    ((InterfaceC953320ao3) view).LJFF(data, profileSkin);
                }
                ((InterfaceC953320ao3) view).LJI(data);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.ba.dat64", "ininnv", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("NewUserProfile", "DataAssembler-" + e);
            }
        }
    }

    public final View LJIILIIL(int i, final T data, final NewProfileUser user) {
        IMiddlewareHostBusiness iMiddlewareHostBusiness;
        InterfaceC1862307Ba liveLargeFontService;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        ViewGroup.LayoutParams layoutParamsLJIJI = LJIJI(i, data);
        View viewLJIILJJIL = LJIILJJIL(data, user);
        if (viewLJIILJJIL != null) {
            if (layoutParamsLJIJI != null) {
                this.LIZIZ.addView(viewLJIILJJIL, layoutParamsLJIJI);
            } else {
                this.LIZIZ.addView(viewLJIILJJIL);
            }
            if ((viewLJIILJJIL instanceof C946080acN) && C1694006dT.LIZ() && (iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class)) != null && (liveLargeFontService = iMiddlewareHostBusiness.getLiveLargeFontService()) != null) {
                ((C955200ar5) liveLargeFontService).LIZIZ((ViewGroup) viewLJIILJJIL);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILJJIL, new AbstractViewOnClickListenerC955610ark() { // from class: X.0aoJ
                @Override // X.AbstractViewOnClickListenerC955610ark
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.d.LJIJJLI(v, user, data);
                }
            });
        }
        return viewLJIILJJIL;
    }
}
