package com.bytedance.android.live.revlink.link.core.layoutstatus;

import X.C14P6;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class ValidStreamsSnapShot$attach$1 extends FunctionReferenceImpl implements Function1<Map<String, ? extends C14P6>, Unit> {
    public ValidStreamsSnapShot$attach$1(Object obj) {
        super(1, obj, ValidStreamsSnapShot.class, "onRenderFramesUpdate", "onRenderFramesUpdate(Ljava/util/Map;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends C14P6> map) {
        invoke2((Map<String, C14P6>) map);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Map<String, C14P6> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ValidStreamsSnapShot validStreamsSnapShot = (ValidStreamsSnapShot) this.receiver;
        if (!validStreamsSnapShot.LIZ(validStreamsSnapShot.d, p0)) {
            validStreamsSnapShot.d = p0;
            validStreamsSnapShot.b.requestLayout();
        }
    }
}
