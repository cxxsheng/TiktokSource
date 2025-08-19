package com.bytedance.android.livesdk.ktvimpl.base.sei;

import X.C0PRG;
import X.C651230PZm;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public final /* synthetic */ class SeiDataInterceptor$instance$1 extends FunctionReferenceImpl implements Function1<String, String> {
    public SeiDataInterceptor$instance$1(Object obj) {
        super(1, obj, C651230PZm.class, "defaultSeiFilter", "defaultSeiFilter(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        boolean z;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        if (p0.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C0PRG.LJJJJ(C0PRG.LIZIZ, "data_empty", null, null, null, 30);
        } else {
            if (StringsKt__StringsJVMKt.startsWith$default(p0, "JSON", false, 2, null)) {
                p0 = p0.substring(4);
                Intrinsics.checkNotNullExpressionValue(p0, "substring(...)");
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) p0, (CharSequence) "ktv_", false, 2, (Object) null)) {
                return p0;
            }
        }
        return null;
    }
}
