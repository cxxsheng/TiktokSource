package com.bytedance.android.livesdk.chatroom.dsl;

import X.C06MU;
import X.C06MV;
import X.C06MW;
import X.C06MX;
import X.C1631906Kk;
import X.C313670CBe;
import X.C955860as9;
import X.C956230ask;
import X.InterfaceC1591810rPs;
import X.InterfaceC1631806Kj;
import X.InterfaceC1636306Mc;
import X.InterfaceC1702406ep;
import X.InterfaceC2323641Fqh;
import X.InterfaceC956240asl;
import X.InterfaceC956410at2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.core.tetris.IDSLContainerProvider;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.livesdk.chatroom.dsl.DSLContainerDynamicProxy;
import com.bytedance.android.livesdk.dsl.util.DSLLog;
import com.bytedance.android.livesdk.room.api.ITetrisDSLComponent;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DSLContainerDynamicProxy implements ITetrisDSLComponent {
    public static InterfaceC1636306Mc LJFF;
    public final Context LIZ;
    public final C06MX LIZIZ;
    public final List<InterfaceC1631806Kj<C1631906Kk>> LIZJ;
    public final IDSLContainerProvider LIZLLL;
    public InterfaceC956240asl LJ;

    @Override // com.bytedance.android.livesdk.room.api.ITetrisDSLComponent
    public final ViewGroup getView() {
        View view;
        InterfaceC956240asl interfaceC956240asl = this.LJ;
        if (interfaceC956240asl != null) {
            view = interfaceC956240asl.getView();
        } else {
            view = null;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) view;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    @Override // com.bytedance.android.livesdk.room.api.ITetrisDSLComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.ViewGroup createDSLRootView() {
        /*
            r3 = this;
            X.06MX r0 = r3.LIZIZ
            if (r0 == 0) goto L13
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r0 = "Root"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = 1
            if (r1 != r0) goto L13
        Lf:
            r2 = 0
            if (r0 != 0) goto L15
            return r2
        L13:
            r0 = 0
            goto Lf
        L15:
            kotlin.Lazy r0 = com.bytedance.android.livesdk.dsl.util.DSLLog.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "start createDSLRootView "
            r1.append(r0)
            X.06MX r0 = r3.LIZIZ
            X.0ask r0 = r0.LIZ
            X.1Fqs r0 = r0.LIZ
            java.lang.String r0 = r0.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.livesdk.dsl.util.DSLLog.LIZ(r0)
            r3.loadDSLDynamicView(r2)
            android.view.ViewGroup r0 = r3.getView()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.dsl.DSLContainerDynamicProxy.createDSLRootView():android.view.ViewGroup");
    }

    @Override // com.bytedance.android.livesdk.room.api.ITetrisDSLComponent
    public final void release() {
        InterfaceC1702406ep<InterfaceC956410at2> interfaceC1702406epIa;
        InterfaceC956410at2 value;
        ViewGroup viewGroup;
        InterfaceC956240asl interfaceC956240asl = this.LJ;
        View view = null;
        if (interfaceC956240asl != null) {
            view = interfaceC956240asl.getView();
        }
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            LIZ(viewGroup, AFLambdaS355S0000000_3.get$arr$(154));
        }
        C06MX c06mx = this.LIZIZ;
        if (c06mx != null && c06mx.LIZLLL) {
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null && (interfaceC1702406epIa = interfaceC1591810rPsLJ.Ia()) != null && (value = interfaceC1702406epIa.getValue()) != null) {
                value.LIZLLL(this.LIZIZ.LIZ.LIZ, this.LJ);
                return;
            }
            return;
        }
        InterfaceC956240asl interfaceC956240asl2 = this.LJ;
        if (interfaceC956240asl2 == null) {
            return;
        }
        interfaceC956240asl2.release();
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.dsl.DSLContainerDynamicProxy$loadDSLDynamicView$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<View, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, DSLContainerDynamicProxy.class, "doAfterViewCreated", "doAfterViewCreated(Landroid/view/View;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            invoke2(view);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(View p0) {
            C1631906Kk containerData;
            ViewGroup viewGroupLIZIZ;
            InterfaceC1591810rPs interfaceC1591810rPsLJ;
            InterfaceC1702406ep<C06MW> interfaceC1702406epL5;
            C06MW value;
            Intrinsics.checkNotNullParameter(p0, "p0");
            DSLContainerDynamicProxy dSLContainerDynamicProxy = (DSLContainerDynamicProxy) this.receiver;
            dSLContainerDynamicProxy.getClass();
            if (p0 instanceof ViewGroup) {
                Object obj = null;
                if (p0 instanceof C06MV) {
                    obj = p0;
                }
                C06MV c06mv = (C06MV) obj;
                if (c06mv != null && (containerData = c06mv.getContainerData()) != null) {
                    Lazy lazy = DSLLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start to load view: ");
                    String str = containerData.LIZIZ;
                    if (str == null) {
                        str = "";
                    }
                    sb.append(str);
                    DSLLog.LIZ(StringBuilderCache.release(sb));
                    C06MU c06mu = new C06MU((ViewGroup) p0);
                    String str2 = containerData.LIZIZ;
                    if (str2 != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(str2) && (interfaceC1591810rPsLJ = C313670CBe.LJ()) != null && (interfaceC1702406epL5 = interfaceC1591810rPsLJ.l5()) != null && (value = interfaceC1702406epL5.getValue()) != null) {
                        value.LIZ(str2, c06mu);
                    }
                    if (Intrinsics.areEqual(containerData.LIZ, "native") && (viewGroupLIZIZ = c06mu.LIZIZ()) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ViewAssign: ");
                        sb2.append(containerData.LIZIZ);
                        sb2.append('.');
                        DSLLog.LIZ(StringBuilderCache.release(sb2));
                        Function1<ViewGroup, Unit> function1 = dSLContainerDynamicProxy.LIZLLL.getOnViewCreatedMap().get(containerData.LIZIZ);
                        if (function1 != null) {
                            function1.invoke(viewGroupLIZIZ);
                        }
                    }
                    List<InterfaceC1631806Kj<C1631906Kk>> list = dSLContainerDynamicProxy.LIZJ;
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            InterfaceC1631806Kj interfaceC1631806Kj = (InterfaceC1631806Kj) it.next();
                            if (interfaceC1631806Kj.LIZIZ(containerData) && interfaceC1631806Kj.LIZ(containerData, c06mu)) {
                                return;
                            }
                        }
                    }
                    Lazy lazy2 = DSLLog.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("can't handle ");
                    sb3.append(containerData.LIZ);
                    sb3.append('.');
                    DSLLog.LIZ(StringBuilderCache.release(sb3));
                }
            }
        }
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.dsl.DSLContainerDynamicProxy$loadDSLDynamicView$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<InterfaceC956240asl, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, DSLContainerDynamicProxy.class, "setAsyncFinished", "setAsyncFinished(Lcom/bytedance/android/livesdk/dsl/api/IDSLComponent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC956240asl interfaceC956240asl) {
            invoke2(interfaceC956240asl);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC956240asl interfaceC956240asl) {
            ((DSLContainerDynamicProxy) this.receiver).LIZLLL.setAllViewCreatedStatus(1);
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.ITetrisDSLComponent
    public final void loadDSLDynamicView(ViewGroup viewGroup) {
        InterfaceC956240asl interfaceC956240aslLIZ;
        View view;
        InterfaceC1702406ep<InterfaceC956410at2> interfaceC1702406epIa;
        InterfaceC956410at2 value;
        if (this.LIZIZ == null) {
            return;
        }
        this.LIZLLL.setAllViewCreatedStatus(0);
        C06MX c06mx = this.LIZIZ;
        Context context = this.LIZ;
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null && (interfaceC1702406epIa = interfaceC1591810rPsLJ.Ia()) != null && (value = interfaceC1702406epIa.getValue()) != null) {
            C956230ask c956230ask = c06mx.LIZ;
            String str = c06mx.LIZJ;
            InterfaceC2323641Fqh interfaceC2323641Fqh = new InterfaceC2323641Fqh() { // from class: X.06Mg
                @Override // X.InterfaceC2323641Fqh
                public final void LIZ() {
                }

                @Override // X.InterfaceC2323641Fqh
                public final void LIZJ(String type, String reason, Throwable th) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    C1636806Mh.LIZ(type, reason);
                    Function1<InterfaceC956240asl, Unit> function1 = anonymousClass2;
                    if (function1 != null) {
                        function1.invoke(null);
                    }
                }

                @Override // X.InterfaceC2323641Fqh
                public final void LIZIZ(AbstractC2323761Fqt abstractC2323761Fqt, boolean z, String loadFrom) {
                    ViewGroup viewGroup2;
                    Intrinsics.checkNotNullParameter(loadFrom, "loadFrom");
                    if (abstractC2323761Fqt == null) {
                        return;
                    }
                    View view2 = abstractC2323761Fqt.getView();
                    if ((view2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view2) != null) {
                        DSLContainerDynamicProxy dSLContainerDynamicProxy = this.LIZ;
                        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(anonymousClass1, (Function1<? super C1906107Rw, Unit>) 201);
                        dSLContainerDynamicProxy.getClass();
                        DSLContainerDynamicProxy.LIZ(viewGroup2, aLambdaS887S0100000_3);
                    }
                    Function1<InterfaceC956240asl, Unit> function1 = anonymousClass2;
                    if (function1 != null) {
                        function1.invoke(abstractC2323761Fqt);
                    }
                }
            };
            C955860as9 c955860as9 = new C955860as9();
            c955860as9.LIZIZ = true;
            interfaceC956240aslLIZ = value.LIZ(c956230ask, str, context, c955860as9, interfaceC2323641Fqh);
        } else {
            interfaceC956240aslLIZ = null;
        }
        this.LJ = interfaceC956240aslLIZ;
        if (interfaceC956240aslLIZ != null && (view = interfaceC956240aslLIZ.getView()) != null && viewGroup != null) {
            viewGroup.addView(view);
        }
    }

    public static void LIZ(ViewGroup viewGroup, Function1 visitor) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        visitor.invoke(viewGroup);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                LIZ((ViewGroup) childAt, visitor);
            } else {
                visitor.invoke(viewGroup);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.ITetrisDSLComponent
    public final void replaceComponentView(String key, View view) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        C06MX c06mx = this.LIZIZ;
        if (c06mx != null) {
            str = c06mx.LIZIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, key) || !(view instanceof ViewGroup)) {
            return;
        }
        Lazy lazy = DSLLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start replaceComponentView ");
        sb.append(key);
        sb.append(' ');
        sb.append(this.LIZIZ.LIZ.LIZ.LIZ);
        DSLLog.LIZ(StringBuilderCache.release(sb));
        loadDSLDynamicView((ViewGroup) view);
    }

    public DSLContainerDynamicProxy(DataCenter dataCenter, Context context, C06MX c06mx, List list, Tetris functionProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(functionProvider, "functionProvider");
        this.LIZ = context;
        this.LIZIZ = c06mx;
        this.LIZJ = list;
        this.LIZLLL = functionProvider;
    }
}
