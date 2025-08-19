package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCForbiddenMethods;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCHandleActivityMethods;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity;
import com.ss.android.ugc.aweme.singlecreation.ToolOptiCheckRelease;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DtZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2274461DtZ {
    public static final <T> T LIZ(Activity activity, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (activity instanceof SCreationPreventionActivity) {
            return (T) LIZIZ((SCreationPreventionActivity) activity, block);
        }
        return block.invoke();
    }

    public static final <T> T LIZIZ(SCreationPreventionActivity sCreationPreventionActivity, Function0<? extends T> block) {
        T tInvoke;
        Intrinsics.checkNotNullParameter(sCreationPreventionActivity, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (((Boolean) ToolOptiCheckRelease.LIZ.getValue()).booleanValue()) {
            SCHandleActivityMethods sCHandleActivityMethodsC4 = sCreationPreventionActivity.c4();
            if (sCHandleActivityMethodsC4 != null) {
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("single_creation: safeInvokeOpen, beginRemind=");
                sb.append(sCHandleActivityMethodsC4.LIZ.get());
                sb.append(", safeInvokeMark=");
                sb.append(sCHandleActivityMethodsC4.LIZIZ.get());
                sb.append(", thread=");
                sb.append(ThreadMethodProxy.currentThread().getName());
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                sCHandleActivityMethodsC4.LIZIZ.set(true);
            }
            tInvoke = block.invoke();
            SCHandleActivityMethods sCHandleActivityMethodsC42 = sCreationPreventionActivity.c4();
            if (sCHandleActivityMethodsC42 != null) {
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("single_creation: safeInvokeClose, beginRemind=");
                sb2.append(sCHandleActivityMethodsC42.LIZ.get());
                sb2.append(", safeInvokeMark=");
                sb2.append(sCHandleActivityMethodsC42.LIZIZ.get());
                sb2.append(", thread=");
                sb2.append(ThreadMethodProxy.currentThread().getName());
                interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
                sCHandleActivityMethodsC42.LIZIZ.set(false);
            }
        } else {
            SCHandleActivityMethods sCHandleActivityMethodsC43 = sCreationPreventionActivity.c4();
            if (sCHandleActivityMethodsC43 != null) {
                sCHandleActivityMethodsC43.LIZLLL();
            }
            tInvoke = block.invoke();
            SCHandleActivityMethods sCHandleActivityMethodsC44 = sCreationPreventionActivity.c4();
            if (sCHandleActivityMethodsC44 != null) {
                sCHandleActivityMethodsC44.LIZ();
                return tInvoke;
            }
        }
        return tInvoke;
    }

    public static final void LIZJ(SCreationPreventionActivity sCreationPreventionActivity, SCForbiddenMethods method, Function0 block) {
        HashMap<SCForbiddenMethods, Boolean> map;
        HashMap<SCForbiddenMethods, Boolean> map2;
        Intrinsics.checkNotNullParameter(sCreationPreventionActivity, "<this>");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(block, "block");
        SCHandleActivityMethods sCHandleActivityMethodsC4 = sCreationPreventionActivity.c4();
        if (sCHandleActivityMethodsC4 != null && (map2 = sCHandleActivityMethodsC4.LIZLLL) != null) {
            map2.put(method, Boolean.FALSE);
        }
        block.invoke();
        SCHandleActivityMethods sCHandleActivityMethodsC42 = sCreationPreventionActivity.c4();
        if (sCHandleActivityMethodsC42 != null && (map = sCHandleActivityMethodsC42.LIZLLL) != null) {
            map.put(method, Boolean.TRUE);
        }
    }
}
