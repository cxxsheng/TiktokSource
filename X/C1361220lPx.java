package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0lPx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361220lPx extends RoundCornerFrameLayout implements InterfaceC1361150lPq {
    public Map<Integer, View> c;
    public C1361240lPz d;
    public final Lazy e;

    private final C1361260lQ1 getMobViewModel() {
        return (C1361260lQ1) this.e.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0lPr] */
    public final void LIZLLL() {
        final String strLIZIZ;
        C1361230lPy c1361230lPyLIZ;
        C1361240lPz c1361240lPz = this.d;
        if (c1361240lPz == null || (c1361230lPyLIZ = c1361240lPz.LIZ()) == null || (strLIZIZ = c1361230lPyLIZ.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        if (!StringsKt__StringsKt.isBlank(strLIZIZ)) {
            C1361070lPi c1361070lPi = C1361070lPi.LIZ;
            final Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1361070lPi.getClass();
            IMProxy.get().getConversationService().LJJ(context, strLIZIZ, new Callback() { // from class: X.0lPr
                public final /* synthetic */ String LIZJ = "join_cell";
                public final /* synthetic */ HashMap<String, String> LIZLLL = null;

                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    if (!((Boolean) obj).booleanValue()) {
                        C1376620lon.LIZ(IMProxy.get().getF2fService(), context, strLIZIZ, this.LIZJ, null, null, this.LIZLLL, 184);
                    }
                }
            });
        }
    }

    public final View LIZJ(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.ui.F2fNearbyGroupItemView", "com_ss_android_ugc_aweme_face2face_ui_F2fNearbyGroupItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1361220lPx(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new LinkedHashMap();
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(context, 269));
        View.inflate(context, R.layout.__res_0x7f0d12fb, this);
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS913S0100000_29(this, 305));
        View viewLIZJ = LIZJ(R.id.ci4);
        if (viewLIZJ != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewLIZJ, new ALambdaS913S0100000_29(this, 306));
        }
    }

    @Override // X.InterfaceC1361150lPq
    public final void LIZIZ(C1361530lQS c1361530lQS, int i) {
        C1361240lPz c1361240lPzLIZIZ;
        String strLIZLLL;
        C1361230lPy c1361230lPyLIZ;
        String strLIZIZ;
        String strLIZ;
        SimpleDraweeView simpleDraweeView;
        String strLIZJ;
        C1361230lPy c1361230lPyLIZ2;
        String strLIZJ2;
        String strRemoveSuffix = null;
        if (c1361530lQS != null) {
            c1361240lPzLIZIZ = c1361530lQS.LIZIZ();
        } else {
            c1361240lPzLIZIZ = null;
        }
        this.d = c1361240lPzLIZIZ;
        if (c1361240lPzLIZIZ != null) {
            C1361230lPy c1361230lPyLIZ3 = c1361240lPzLIZIZ.LIZ();
            if (c1361230lPyLIZ3 == null || (strLIZLLL = c1361230lPyLIZ3.LIZLLL()) == null || (c1361230lPyLIZ2 = c1361240lPzLIZIZ.LIZ()) == null || (strLIZJ2 = c1361230lPyLIZ2.LIZJ()) == null || !StringsKt__StringsJVMKt.endsWith$default(strLIZJ2, strLIZLLL, false, 2, null)) {
                strLIZLLL = "";
            }
            TextView textView = (TextView) LIZJ(R.id._2dm_res_0x7f0ab89b);
            if (textView != null) {
                C1361230lPy c1361230lPyLIZ4 = c1361240lPzLIZIZ.LIZ();
                if (c1361230lPyLIZ4 != null && (strLIZJ = c1361230lPyLIZ4.LIZJ()) != null) {
                    strRemoveSuffix = StringsKt__StringsKt.removeSuffix(strLIZJ, (CharSequence) strLIZLLL);
                }
                textView.setText(strRemoveSuffix);
            }
            ((TextView) LIZJ(R.id._2dn_res_0x7f0ab89c)).setText(strLIZLLL);
            ((TextView) LIZJ(R.id._2do_res_0x7f0ab89d)).setText(strLIZLLL);
            C1361230lPy c1361230lPyLIZ5 = c1361240lPzLIZIZ.LIZ();
            if (c1361230lPyLIZ5 != null && (strLIZ = c1361230lPyLIZ5.LIZ()) != null && (simpleDraweeView = (SimpleDraweeView) LIZJ(R.id.m4e)) != null) {
                simpleDraweeView.setImageURI(strLIZ);
            }
            View viewLIZJ = LIZJ(R.id.ci4);
            if (viewLIZJ != null) {
                ViewExtentionKt.LIZIZ(viewLIZJ, !c1361240lPzLIZIZ.LIZIZ());
            }
            View viewLIZJ2 = LIZJ(R.id.m4k);
            if (viewLIZJ2 != null) {
                ViewExtentionKt.LIZIZ(viewLIZJ2, c1361240lPzLIZIZ.LIZIZ());
            }
            C1361260lQ1 mobViewModel = getMobViewModel();
            if (mobViewModel != null && (c1361230lPyLIZ = c1361240lPzLIZIZ.LIZ()) != null && (strLIZIZ = c1361230lPyLIZ.LIZIZ()) != null && strLIZIZ.length() != 0 && mobViewModel.a.add(strLIZIZ)) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "face_to_face");
                eventMapBuilderNewBuilder.appendParam("type", "group");
                eventMapBuilderNewBuilder.appendParam("strategy", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("douyidou_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.F2fCardShowMobViewModel", "com.ss.android.ugc.aweme.face2face.F2fCardShowMobViewModel", "mobDouyidouGroupCardShow", "(Ljava/lang/String;I)V", "0");
            }
        }
    }
}
