package X;

import Y.ACallableS411S0100000_24;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.experiment.CommentComponentCommunicateNewSettings;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0daK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060130daK extends StateViewModel<C1060170daO> implements InterfaceC1060480dat {
    public final C1055690dTA g;
    public InterfaceC1060230daU h;
    public InterfaceC1058480dXf i;
    public final int j;
    public final int k;

    public final InterfaceC1058480dXf nl1() {
        if (this.i == null) {
            C1058500dXh c1058500dXh = InterfaceC1058480dXf.g0;
            C1055690dTA c1055690dTA = this.g;
            c1058500dXh.getClass();
            this.i = C1058500dXh.LIZ(c1055690dTA);
        }
        return this.i;
    }

    public final InterfaceC1060230daU ol1() {
        InterfaceC1060230daU interfaceC1060230daU;
        Fragment fragment;
        if (this.h == null) {
            C1060290daa c1060290daa = InterfaceC1060230daU.j0;
            C1055690dTA c1055690dTA = this.g;
            c1060290daa.getClass();
            if (c1055690dTA != null && (fragment = c1055690dTA.e) != null) {
                interfaceC1060230daU = (InterfaceC1060230daU) C1056400dUJ.LIZ(InterfaceC1060230daU.class, fragment);
            } else {
                interfaceC1060230daU = null;
            }
            this.h = interfaceC1060230daU;
        }
        return this.h;
    }

    public final boolean pl1() {
        Fragment fragment;
        C1060280daZ c1060280daZ = InterfaceC1060250daW.e0;
        C1055690dTA c1055690dTA = this.g;
        c1060280daZ.getClass();
        if (c1055690dTA != null && (fragment = c1055690dTA.e) != null) {
            Intrinsics.checkNotNull(fragment);
            InterfaceC1060250daW interfaceC1060250daW = (InterfaceC1060250daW) C1056400dUJ.LIZ(InterfaceC1060250daW.class, fragment);
            if (interfaceC1060250daW != null) {
                return interfaceC1060250daW.lY0();
            }
            return false;
        }
        return false;
    }

    public final void TJ(C1063430dfe c1063430dfe) {
        if (!CommentComponentCommunicateNewSettings.LIZ()) {
            C1060190daQ c1060190daQ = InterfaceC1060210daS.d0;
            C1055690dTA c1055690dTA = this.g;
            c1060190daQ.getClass();
            InterfaceC1060210daS interfaceC1060210daSLIZ = C1060190daQ.LIZ(c1055690dTA);
            if (interfaceC1060210daSLIZ != null) {
                interfaceC1060210daSLIZ.TJ(c1063430dfe);
                return;
            }
            return;
        }
        InterfaceC1060210daS interfaceC1060210daS = (InterfaceC1060210daS) al1(InterfaceC1060210daS.class);
        if (interfaceC1060210daS == null) {
            return;
        }
        interfaceC1060210daS.TJ(c1063430dfe);
    }

    public final void ml1(String str) {
        Fragment fragment;
        CommentRoot<?> commentRoot;
        C1055690dTA c1055690dTA = this.g;
        if (c1055690dTA != null) {
            fragment = c1055690dTA.e;
        } else {
            fragment = null;
        }
        String strLIZIZ = C0O3W.LIZIZ(fragment);
        C1055690dTA c1055690dTA2 = this.g;
        if (c1055690dTA2 != null) {
            commentRoot = c1055690dTA2.d;
        } else {
            commentRoot = null;
        }
        C1041840d6p.LIZ(new C1041850d6q(str, strLIZIZ, commentRoot, null, false, 120), null);
    }

    public final void rl1(int i) {
        Fragment fragment;
        View viewXi1;
        C1060270daY c1060270daY = InterfaceC1060240daV.LLZZZZ;
        C1055690dTA c1055690dTA = this.g;
        c1060270daY.getClass();
        if (c1055690dTA != null && (fragment = c1055690dTA.e) != null) {
            Intrinsics.checkNotNull(fragment);
            InterfaceC1060240daV interfaceC1060240daV = (InterfaceC1060240daV) C1056400dUJ.LIZ(InterfaceC1060240daV.class, fragment);
            if (interfaceC1060240daV != null && (viewXi1 = interfaceC1060240daV.xi1()) != null) {
                C1044620dBJ.LJJJJZI(viewXi1, null, null, null, null, Integer.valueOf(i), null);
            }
        }
    }

    @Override // X.InterfaceC1060480dat
    public final void Vu(final boolean z) {
        FragmentActivity fragmentActivity;
        InterfaceC1060230daU interfaceC1060230daUOl1;
        Integer numZP0;
        C1055690dTA c1055690dTA = this.g;
        if ((c1055690dTA != null && c1055690dTA.f2865t && (interfaceC1060230daUOl1 = ol1()) != null && (numZP0 = interfaceC1060230daUOl1.ZP0()) != null && numZP0.intValue() == 8) || C1068710doA.LIZIZ()) {
            return;
        }
        C1055690dTA c1055690dTA2 = this.g;
        if (c1055690dTA2 != null) {
            fragmentActivity = c1055690dTA2.b;
        } else {
            fragmentActivity = null;
        }
        if (C1045080dC3.LIZ(fragmentActivity)) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "FullPageBtnViewModel_showFullPageBtnIfNeed");
        transmitHandler.post(new Runnable() { // from class: X.0daJ
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
            @Override // java.lang.Runnable
            public final void run() {
                int iHu0;
                InterfaceC1060230daU interfaceC1060230daUOl12;
                Integer numZP02;
                InterfaceC1060230daU interfaceC1060230daUOl13;
                Integer numZP03;
                Boolean boolValueOf;
                C1060130daK c1060130daK = this.a;
                boolean z2 = z;
                InterfaceC1058480dXf interfaceC1058480dXfNl1 = c1060130daK.nl1();
                InputFunctionConfig inputFunctionConfig = null;
                if (interfaceC1058480dXfNl1 != null && interfaceC1058480dXfNl1.Ki0() != null) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    InterfaceC1058480dXf interfaceC1058480dXfNl12 = c1060130daK.nl1();
                    if (interfaceC1058480dXfNl12 != null) {
                        iHu0 = interfaceC1058480dXfNl12.Hu0();
                    } else {
                        iHu0 = 0;
                    }
                    if (iHu0 > 2 && (interfaceC1060230daUOl13 = c1060130daK.ol1()) != null && (numZP03 = interfaceC1060230daUOl13.ZP0()) != null && numZP03.intValue() == 8) {
                        objectRef.element = 0;
                        objectRef2.element = 0;
                        C1055690dTA c1055690dTA3 = c1060130daK.g;
                        if (c1055690dTA3 != null) {
                            boolValueOf = Boolean.valueOf(c1055690dTA3.o);
                        } else {
                            boolValueOf = null;
                        }
                        if (C0QME.LIZ() || Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            C1055690dTA c1055690dTA4 = c1060130daK.g;
                            if (c1055690dTA4 != null) {
                                inputFunctionConfig = c1055690dTA4.A;
                            }
                            if (C1059410dZA.LIZ(inputFunctionConfig)) {
                                c1060130daK.rl1(c1060130daK.k);
                            } else {
                                c1060130daK.rl1(c1060130daK.j);
                            }
                        }
                        if (z2) {
                            Task.callInBackground(new ACallableS411S0100000_24(c1060130daK, 4));
                        }
                    }
                    InterfaceC1058480dXf interfaceC1058480dXfNl13 = c1060130daK.nl1();
                    if ((interfaceC1058480dXfNl13 == null || interfaceC1058480dXfNl13.Hu0() <= 2) && (interfaceC1060230daUOl12 = c1060130daK.ol1()) != null && (numZP02 = interfaceC1060230daUOl12.ZP0()) != null && numZP02.intValue() == 0) {
                        objectRef.element = 8;
                        objectRef2.element = 8;
                        c1060130daK.rl1(c1060130daK.j);
                    }
                    c1060130daK.ll1(new ALambdaS497S0200000_24(objectRef, (Ref.ObjectRef<Integer>) objectRef2, (Ref.ObjectRef<Integer>) 46));
                }
            }
        });
    }

    public final void ql1(String str) {
        Integer numValueOf;
        String str2;
        User userLIZIZ;
        C1055690dTA c1055690dTA = this.g;
        if (c1055690dTA != null) {
            String str3 = c1055690dTA.q;
            CommentRoot<?> commentRoot = c1055690dTA.d;
            InterfaceC1058480dXf.g0.getClass();
            InterfaceC1058480dXf interfaceC1058480dXfLIZ = C1058500dXh.LIZ(c1055690dTA);
            String uid = null;
            if (interfaceC1058480dXfLIZ != null) {
                numValueOf = Integer.valueOf(interfaceC1058480dXfLIZ.Hu0());
            } else {
                numValueOf = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str3);
            if (commentRoot != null) {
                str2 = commentRoot.LIZ;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str2);
            if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
                uid = userLIZIZ.getUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            if (commentRoot != null) {
                commentRoot.LIZIZ();
            }
            eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
            eventMapBuilderNewBuilder.appendParam("button_type", str);
            eventMapBuilderNewBuilder.appendParam("location", numValueOf);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("fullpage_text_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobFullPageEditBtnClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;Ljava/lang/Integer;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        boolean z;
        InterfaceC1049520dJD interfaceC1049520dJD;
        InterfaceC1058700dY1 interfaceC1058700dY1;
        InterfaceC1058700dY1 interfaceC1058700dY12;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1049760dJb) {
            ll1(AFLambdaS382S0000000_24.get$arr$(43));
            return;
        }
        if (event instanceof C08TZ) {
            if (pl1()) {
                return;
            }
            C1055690dTA c1055690dTA = this.g;
            if (c1055690dTA != null && (interfaceC1058700dY12 = c1055690dTA.D) != null) {
                interfaceC1058700dY12.LIZLLL(true);
            }
            C1048990dIM c1048990dIM = InterfaceC1058400dXX.D1;
            C1055690dTA c1055690dTA2 = this.g;
            c1048990dIM.getClass();
            InterfaceC1058400dXX interfaceC1058400dXXLIZ = C1048990dIM.LIZ(c1055690dTA2);
            if (interfaceC1058400dXXLIZ != null) {
                interfaceC1058400dXXLIZ.ue0();
            }
            TJ(new C1063430dfe(true, false));
            ql1("fullpage");
            C1053000dOp.LJI("FullEditPage: click full page btn");
            ml1("input_magnify_tap");
            return;
        }
        if (!(event instanceof C08TX) || pl1()) {
            return;
        }
        C1055690dTA c1055690dTA3 = this.g;
        if (c1055690dTA3 != null && (interfaceC1058700dY1 = c1055690dTA3.D) != null) {
            interfaceC1058700dY1.LIZLLL(false);
        }
        C1048990dIM c1048990dIM2 = InterfaceC1058400dXX.D1;
        C1055690dTA c1055690dTA4 = this.g;
        c1048990dIM2.getClass();
        InterfaceC1058400dXX interfaceC1058400dXXLIZ2 = C1048990dIM.LIZ(c1055690dTA4);
        if (interfaceC1058400dXXLIZ2 != null) {
            interfaceC1058400dXXLIZ2.ue0();
        }
        C1055690dTA c1055690dTA5 = this.g;
        if (c1055690dTA5 != null && c1055690dTA5.h) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = null;
        if (z || (c1055690dTA5 != null && !c1055690dTA5.LJIIJ())) {
            TJ(new C1063430dfe(false, false));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FullEditPage#clickExitFullPage: to normal edit page(keyboard: ");
            C1055690dTA c1055690dTA6 = this.g;
            if (c1055690dTA6 != null) {
                boolValueOf = Boolean.valueOf(c1055690dTA6.h);
            }
            sb.append(boolValueOf);
            sb.append(')');
            C1053000dOp.LJI(StringBuilderCache.release(sb));
        } else {
            C1055690dTA c1055690dTA7 = this.g;
            if (c1055690dTA7 != null && (interfaceC1049520dJD = c1055690dTA7.B) != null) {
                interfaceC1049520dJD.K7(null);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("FullEditPage#clickExitFullPage: hide page directly(keyboard: ");
            C1055690dTA c1055690dTA8 = this.g;
            if (c1055690dTA8 != null) {
                boolValueOf = Boolean.valueOf(c1055690dTA8.h);
            }
            sb2.append(boolValueOf);
            sb2.append(')');
            C1053000dOp.LJI(StringBuilderCache.release(sb2));
        }
        ql1("original");
        ml1("input_shrink_tap");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1060130daK(C1055690dTA inputContext, C1060170daO initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.g = inputContext;
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1060480dat.class, this, fragment);
        }
        this.j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.k = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
