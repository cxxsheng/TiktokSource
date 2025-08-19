package X;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Mq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584880Mq3 extends C0N07 {
    public static WeakReference<Function3<JSONObject, String, Boolean, Unit>> f;
    public final View d;
    public final String e;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C584880Mq3(C584940Mq9 mallJsbContext, View view) {
        super(mallJsbContext);
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        this.d = view;
        this.e = "ec.mall.showTaskBanner";
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ee  */
    @Override // X.C0N07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Boolean, java.lang.String> LJ(X.C584940Mq9 r14, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r15, java.util.Map<java.lang.String, ? extends java.lang.Object> r16, java.util.Map<java.lang.String, java.lang.Object> r17) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C584880Mq3.LJ(X.0Mq9, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, java.util.Map):kotlin.Pair");
    }
}
