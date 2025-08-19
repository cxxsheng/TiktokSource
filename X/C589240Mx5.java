package X;

import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Mx5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589240Mx5 extends C0N07 {
    public static WeakReference<Function3<JSONObject, String, Boolean, Unit>> f;
    public final String d;
    public final List<String> e;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C589240Mx5(C584940Mq9 mallJsbContext) {
        super(mallJsbContext);
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        this.d = "ec.mall.anchor_pendant_show";
        this.e = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"margin_left", "margin_top", "margin_right", "margin_bottom"});
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017c A[PHI: r0
      0x017c: PHI (r0v83 android.view.View) = (r0v30 android.view.View), (r0v84 android.view.View) binds: [B:67:0x0103, B:63:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0N07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Boolean, java.lang.String> LJ(X.C584940Mq9 r26, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r27, java.util.Map<java.lang.String, ? extends java.lang.Object> r28, java.util.Map<java.lang.String, java.lang.Object> r29) {
        /*
            Method dump skipped, instructions count: 727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C589240Mx5.LJ(X.0Mq9, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, java.util.Map):kotlin.Pair");
    }
}
