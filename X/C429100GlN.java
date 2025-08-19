package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GlN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429100GlN {
    public static final void LIZ(List<C426470Gh8<InterfaceC426510GhC>> list, InterfaceC426510GhC handler, String handlerName, Function0<Boolean> enable) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(handlerName, "handlerName");
        Intrinsics.checkNotNullParameter(enable, "enable");
        if (enable.invoke().booleanValue()) {
            ((ArrayList) list).add(new C426470Gh8(handler, handlerName));
        }
    }

    public static final void LIZIZ(List<C426470Gh8<InterfaceC429060GlJ>> list, InterfaceC429060GlJ handler, String handlerName, Function0<Boolean> enable) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(handlerName, "handlerName");
        Intrinsics.checkNotNullParameter(enable, "enable");
        if (enable.invoke().booleanValue()) {
            ((ArrayList) list).add(new C426470Gh8(handler, handlerName));
        }
    }

    public static final void LIZJ(List<C426470Gh8<InterfaceC426440Gh5>> list, String handlerName, InterfaceC426440Gh5 handler, Function0<Boolean> enable) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(handlerName, "handlerName");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(enable, "enable");
        if (enable.invoke().booleanValue()) {
            ((ArrayList) list).add(new C426470Gh8(handler, handlerName));
        }
    }
}
