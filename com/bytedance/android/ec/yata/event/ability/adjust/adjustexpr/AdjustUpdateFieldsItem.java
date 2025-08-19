package com.bytedance.android.ec.yata.event.ability.adjust.adjustexpr;

import com.bytedance.android.ec.yata.common.patch.PatchInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes53.dex */
public final class AdjustUpdateFieldsItem {
    public static final /* synthetic */ KProperty[] LJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 83));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 84));
    public final String LIZJ;
    public final Object LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AdjustUpdateFieldsItem.class), "isDynamicExpr", "isDynamicExpr()Z");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AdjustUpdateFieldsItem.class), "targetPathList", "getTargetPathList()Ljava/util/List;");
        Reflection.property1(propertyReference1Impl2);
        LJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final PatchInfo LIZ() {
        PatchInfo patchInfo = new PatchInfo();
        patchInfo.put("op", "add");
        Lazy lazy = this.LIZIZ;
        KProperty[] kPropertyArr = LJ;
        patchInfo.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, CollectionsKt___CollectionsKt.joinToString$default((List) lazy.getValue(), "", null, null, 0, null, (AdjustUpdateFieldsItem$convertToPatchInfo$1$1) new Function1<String, String>() { // from class: com.bytedance.android.ec.yata.event.ability.adjust.adjustexpr.AdjustUpdateFieldsItem$convertToPatchInfo$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('/');
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
        }, 30, null));
        if (((Boolean) this.LIZ.getValue()).booleanValue()) {
            patchInfo.put(":value", String.valueOf(this.LIZLLL));
            return patchInfo;
        }
        patchInfo.put("value", this.LIZLLL);
        return patchInfo;
    }

    public AdjustUpdateFieldsItem(String str, Object obj) {
        this.LIZJ = str;
        this.LIZLLL = obj;
    }
}
