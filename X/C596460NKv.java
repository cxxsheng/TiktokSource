package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.hybrid.list.ability.ModelTransformer;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596460NKv implements ModelTransformer {
    public final /* synthetic */ Class<? extends Object> LIZ;
    public final /* synthetic */ Function2<Object, String, InterfaceC597130NNk> LIZIZ;

    @Override // com.bytedance.android.ec.hybrid.list.ability.ModelTransformer
    public final Object modelTransform(String str) {
        if (str == null) {
            return null;
        }
        if (Intrinsics.areEqual(str.getClass(), this.LIZ)) {
            return this.LIZIZ.invoke(str, str);
        }
        Object objFromJson = GsonUtil.fromJson(str, this.LIZ);
        if (objFromJson == null) {
            return null;
        }
        return this.LIZIZ.invoke(objFromJson, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C596460NKv(Class<? extends Object> cls, Function2<Object, ? super String, ? extends InterfaceC597130NNk> function2) {
        this.LIZ = cls;
        this.LIZIZ = function2;
    }
}
