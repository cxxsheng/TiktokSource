package com.bytedance.android.blender.base.core.render;

import X.C1EGI;
import X.C1EGO;
import X.C1EGP;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class BlenderLynxLoadPattern {
    public final C1EGP LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public final boolean LIZ() {
        C1EGI c1egi = (C1EGI) this.LIZJ.getValue();
        if (c1egi != null && c1egi.LJJIZ()) {
            return true;
        }
        C1EGI c1egi2 = (C1EGI) this.LIZJ.getValue();
        if (c1egi2 != null && c1egi2.LJJI()) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        if ((Intrinsics.areEqual(this.LIZIZ, LoadPattern.LOAD_AFTER_ALL_PREFETCH_END.getValue()) || Intrinsics.areEqual(this.LIZIZ, LoadPattern.LOAD_AFTER_TEMPLATE_BUNDLE_AND_BOTH_API_COMPLETE.getValue())) && LIZ()) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        C1EGI c1egi;
        C1EGI c1egi2 = (C1EGI) this.LIZJ.getValue();
        List<String> listLJIL = null;
        if (c1egi2 != null) {
            listLJIL = c1egi2.LJIL();
        }
        if (listLJIL == null || !(!listLJIL.isEmpty())) {
            return false;
        }
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIL);
        if (str == null) {
            str = "";
        }
        C1EGI c1egi3 = (C1EGI) this.LIZJ.getValue();
        if ((c1egi3 == null || !c1egi3.LJJIIJ(str)) && ((c1egi = (C1EGI) this.LIZJ.getValue()) == null || !c1egi.LJIILL(str))) {
            return false;
        }
        return true;
    }

    public final boolean LIZJ() {
        String strLJIILJJIL;
        ECMegaUrlDataUtils eCMegaUrlDataUtils = ECMegaUrlDataUtils.INSTANCE;
        C1EGO c1ego = (C1EGO) this.LIZLLL.getValue();
        if (c1ego != null) {
            strLJIILJJIL = c1ego.LJIILJJIL("fetch_initial_config_end");
        } else {
            strLJIILJJIL = null;
        }
        if (!eCMegaUrlDataUtils.isNotNullOrEmpty(strLJIILJJIL)) {
            return false;
        }
        String str = this.LIZIZ;
        if (Intrinsics.areEqual(str, LoadPattern.LOAD_AFTER_FIRST_PREFETCH_END.getValue())) {
            return LIZIZ();
        }
        if (Intrinsics.areEqual(str, LoadPattern.LOAD_AFTER_ALL_PREFETCH_END.getValue())) {
            return LIZ();
        }
        if (!Intrinsics.areEqual(str, LoadPattern.LOAD_BEFORE_PREFETCH_END.getValue()) && !Intrinsics.areEqual(str, LoadPattern.LOAD_DIRECTLY.getValue())) {
            if (!Intrinsics.areEqual(str, LoadPattern.LOAD_AFTER_TEMPLATE_BUNDLE_AND_BOTH_API_COMPLETE.getValue())) {
                return false;
            }
            return LIZ();
        }
        return true;
    }

    public BlenderLynxLoadPattern(C1EGP blenderContext, String value) {
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = blenderContext;
        this.LIZIZ = value;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 19));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 18));
    }
}
