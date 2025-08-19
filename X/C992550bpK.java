package X;

import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.parser.DslParser;
import com.ss.android.ugc.aweme.bizmodule.diamond.monitor.BaseGlobalConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bpK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992550bpK {
    public static Function2<? super AbsElement<?>, ? super View, Unit> LIZIZ;
    public static final C992640bpT LIZ = new C992640bpT();
    public static final C992560bpL LIZJ = new InterfaceC993450bqm() { // from class: X.0bpL
        @Override // X.InterfaceC993450bqm
        public final void LIZJ(AbsElement<?> element) {
            Intrinsics.checkNotNullParameter(element, "element");
        }

        @Override // X.InterfaceC993450bqm
        public final void LIZIZ(AbsElement<?> element) {
            Intrinsics.checkNotNullParameter(element, "element");
            C992550bpK.LIZIZ = null;
        }

        @Override // X.InterfaceC993450bqm
        public final void LIZ(AbsElement<?> element, View view) {
            Intrinsics.checkNotNullParameter(element, "element");
            Intrinsics.checkNotNullParameter(view, "view");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewCreated() called with: element = [");
            sb.append(element);
            sb.append(']');
            StringBuilderCache.release(sb);
            Function2<? super AbsElement<?>, ? super View, Unit> function2 = C992550bpK.LIZIZ;
            if (function2 != null) {
                function2.invoke(element, view);
            }
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZJ(java.lang.String r8) {
        /*
            r6 = 0
            java.lang.String r5 = "perf_parse_dsl"
            X.C993420bqj.LIZIZ(r6, r5)
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L11
            r4.<init>(r8)     // Catch: java.lang.Throwable -> L11
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L14
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L14
            goto L27
        L11:
            r7 = move-exception
            r4 = r6
            goto L15
        L14:
            r7 = move-exception
        L15:
            java.lang.String r3 = "c.s.a.u.aw.bas2.sha1.im.ui.sha35"
            java.lang.String r2 = "patj"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r7)
            kotlin.Result.m1866constructorimpl(r0)
        L27:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L49
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "dsl: {"
            r1.append(r0)
            r1.append(r8)
            r0 = 125(0x7d, float:1.75E-43)
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "parse_failed"
            java.lang.String r0 = "parse_dsl_json_failed"
            com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper.LIZJ(r1, r0, r2, r6)
        L49:
            r0 = 14
            X.C993420bqj.LIZLLL(r0, r6, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C992550bpK.LIZJ(java.lang.String):org.json.JSONObject");
    }

    public static void LIZ(Context context, BaseGlobalConfig baseGlobalConfig, C989720bkl c989720bkl, JSONObject jSONObject, Function1 function1) {
        AbsElement absElement;
        List<AbsElement<? extends View>> list;
        List<AbsElement<? extends View>> list2;
        CrashlyticsWrapper.log("SharkContainerViewFactory", "onBind: find dsl: hybrid");
        DslParser.LIZ.getClass();
        AbsElement absElement2 = null;
        AbsElement absElementLJ = DslParser.LJ(jSONObject, baseGlobalConfig, null);
        if (absElementLJ instanceof AbstractC993540bqv) {
            absElement = absElementLJ;
        } else {
            absElement = null;
        }
        AbstractC993540bqv abstractC993540bqv = (AbstractC993540bqv) absElement;
        if (abstractC993540bqv != null && (list2 = abstractC993540bqv.LJIIZILJ) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (c989720bkl.LIZ((AbsElement) next)) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject init data to ");
                sb.append(next2);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            }
        }
        C993420bqj.LIZIZ(null, "perf_create_view_tree");
        if (absElementLJ != null) {
            View viewLIZJ = absElementLJ.LIZJ(context);
            C993420bqj.LIZLLL(14, null, "perf_create_view_tree");
            function1.invoke(viewLIZJ);
            InterfaceC992860bpp interfaceC992860bppLIZ = baseGlobalConfig.LIZ();
            if (absElementLJ instanceof AbstractC993540bqv) {
                absElement2 = absElementLJ;
            }
            AbstractC993540bqv abstractC993540bqv2 = (AbstractC993540bqv) absElement2;
            if (abstractC993540bqv2 != null && (list = abstractC993540bqv2.LJIIZILJ) != null) {
                Iterator it3 = ((ArrayList) list).iterator();
                while (it3.hasNext()) {
                    AbsElement<?> absElement3 = (AbsElement) it3.next();
                    if (interfaceC992860bppLIZ != null) {
                        ((C989670bkg) interfaceC992860bppLIZ).LIZ(absElement3);
                    }
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dsl: {");
        sb2.append(jSONObject);
        sb2.append('}');
        SharkMobHelper.LIZJ("parse_failed", "parse_dsl_json_failed", StringBuilderCache.release(sb2), null);
    }

    public static void LIZIZ(Context context, AbstractC992620bpR abstractC992620bpR, JSONObject jSONObject, Function2 function2, Function2 function22, Function1 function1) throws Exception {
        List<AbsElement<? extends View>> list;
        CrashlyticsWrapper.log("SharkContainerViewFactory", "onBind: find dsl: container");
        LIZIZ = function2;
        DslParser dslParser = DslParser.LIZ;
        C992560bpL c992560bpL = LIZJ;
        dslParser.getClass();
        AbsElement absElementLJ = DslParser.LJ(jSONObject, abstractC992620bpR, c992560bpL);
        C993420bqj.LIZIZ(null, "perf_create_view_tree");
        if (absElementLJ != null) {
            View viewLIZJ = absElementLJ.LIZJ(context);
            C993420bqj.LIZLLL(14, null, "perf_create_view_tree");
            function22.invoke(absElementLJ, viewLIZJ);
            InterfaceC992860bpp interfaceC992860bppLIZ = abstractC992620bpR.LIZ();
            if (!(absElementLJ instanceof AbstractC993540bqv)) {
                absElementLJ = null;
            }
            AbstractC993540bqv abstractC993540bqv = (AbstractC993540bqv) absElementLJ;
            if (abstractC993540bqv != null && (list = abstractC993540bqv.LJIIZILJ) != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    AbsElement<?> absElement = (AbsElement) it.next();
                    if (interfaceC992860bppLIZ != null) {
                        interfaceC992860bppLIZ.LIZ(absElement);
                    }
                }
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dsl: {");
            sb.append(jSONObject);
            sb.append('}');
            SharkMobHelper.LIZJ("parse_failed", "parse_dsl_json_failed", StringBuilderCache.release(sb), null);
            function1.invoke("parse_dsl_json_failed");
        }
        LIZIZ = null;
    }
}
