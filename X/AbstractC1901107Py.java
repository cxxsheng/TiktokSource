package X;

import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.VSInputPanelLayout;
import com.bytedance.android.livesdk.chatroom.vs_base.base.view.InputLinearLayout;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Py, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1901107Py extends C07QI<C07QK> implements Observer<KVData> {
    public ViewGroup d;
    public VSInputPanelLayout e;
    public View f;
    public InputLinearLayout g;
    public C07QK h;
    public Context i;
    public C07QD j;
    public final int k = C1621630sBy.LIZJ(14.0f);

    public abstract List<String> LJIIL();

    @Override // androidx.lifecycle.Observer
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public void onChanged(KVData kVData) {
    }

    public final VSInputPanelLayout LJII() {
        VSInputPanelLayout vSInputPanelLayout = this.e;
        if (vSInputPanelLayout != null) {
            return vSInputPanelLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomPanelContainer");
        return null;
    }

    public final ViewGroup LJIIIIZZ() {
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("containerView");
        return null;
    }

    public final Context LJIIIZ() {
        Context context = this.i;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final View LJIIJ() {
        View view = this.f;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("inputPanelContainer");
        return null;
    }

    public final C07QK LJIILIIL() {
        C07QK c07qk = this.h;
        if (c07qk != null) {
            return c07qk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("widget");
        return null;
    }

    public final int LJIIJJI() {
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(LJIIJ(), iArr);
        int iLJ = (C847640X6x.LJ() - iArr[1]) - LJIIJ().getMeasuredHeight();
        if (iArr[1] > C847640X6x.LJ() / 8) {
            if (C847640X6x.LJI()) {
                return iLJ + C1621630sBy.LJJII();
            }
            return iLJ;
        }
        return 0;
    }

    public void LJI(C07QK view) {
        C07QD c07qd;
        BehaviorSubject<Boolean> behaviorSubject;
        InterfaceC918970Zue interfaceC918970Zue;
        Episode episode;
        Integer num;
        List<String> listLJIIL;
        Intrinsics.checkNotNullParameter(view, "view");
        LIZLLL(view);
        this.h = view;
        Context context = LJIILIIL().getContext();
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.i = context;
        LifecycleOwner lifecycleOwnerLJIILIIL = LJIILIIL();
        Intrinsics.checkNotNull(lifecycleOwnerLJIILIIL, "null cannot be cast to non-null type com.bytedance.ies.sdk.widgets.Widget");
        ViewGroup containerView = ((Widget) lifecycleOwnerLJIILIIL).containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        this.d = containerView;
        if (UtilityKotlinExtentionsKt.LJFF(LJIIIIZZ()) instanceof InputLinearLayout) {
            ViewGroup viewGroupLJFF = UtilityKotlinExtentionsKt.LJFF(LJIIIIZZ());
            Intrinsics.checkNotNull(viewGroupLJFF, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.vs_base.base.view.InputLinearLayout");
            this.g = (InputLinearLayout) viewGroupLJFF;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIIIZZ(), R.id.content_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIIIZZ(), R.id.o2i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        VSInputPanelLayout vSInputPanelLayout = (VSInputPanelLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(vSInputPanelLayout, "<set-?>");
        this.e = vSInputPanelLayout;
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            c07qd = (C07QD) dataCenter.get("VSDanmakuInputDialogCallerContext");
        } else {
            c07qd = null;
        }
        this.j = c07qd;
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null && (listLJIIL = LJIIL()) != null) {
            Iterator<T> it = listLJIIL.iterator();
            while (it.hasNext()) {
                dataCenter2.observe((String) it.next(), this);
            }
        }
        DataCenter dataCenter3 = this.b;
        if (dataCenter3 != null && (num = (Integer) dataCenter3.get("VSDanmuInputSource")) != null) {
            num.intValue();
        }
        C1819006xd c1819006xdLIZ = C06JH.LIZ();
        if (c1819006xdLIZ != null && (episode = c1819006xdLIZ.a) != null) {
            episode.getId();
        }
        C07QD c07qd2 = this.j;
        if (c07qd2 != null && (behaviorSubject = c07qd2.LIZ) != null && (interfaceC918970Zue = (InterfaceC918970Zue) behaviorSubject.as(LJ())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 309), 169));
        }
    }
}
