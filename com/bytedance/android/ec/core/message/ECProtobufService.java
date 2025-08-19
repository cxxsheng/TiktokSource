package com.bytedance.android.ec.core.message;

import X.C2474709g6;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ECProtobufService {
    public static volatile boolean LIZJ;
    public static final C2474709g6 LIZ = new C2474709g6();
    public static final List<Function0<Map<Class<?>, IProtoDecoder<?>>>> LIZIZ = new ArrayList();
    public static final ConcurrentHashMap<Class<?>, IProtoDecoder<?>> LIZLLL = new ConcurrentHashMap<>();

    public static final class ModelXDecoderImpl<T> implements IProtoDecoder<T> {
        public final Constructor<T> constructor;

        public ModelXDecoderImpl(Constructor<T> constructor) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            this.constructor = constructor;
        }

        @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
        public T decode(ProtoReader reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return this.constructor.newInstance(reader);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getProtobuf(java.lang.Class<?> r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.09g6 r2 = com.bytedance.android.ec.core.message.ECProtobufService.LIZ
            java.util.concurrent.ConcurrentHashMap r0 = r2.LIZ()
            java.lang.Object r7 = r0.get(r9)
            boolean r0 = r7 instanceof com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
            r6 = 0
            if (r0 == 0) goto L6a
            com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder r7 = (com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder) r7
        L1b:
            r5 = 0
            java.lang.String r4 = "1"
            java.lang.String r3 = "c.b.a.e.co.mes.ecp5"
            if (r7 != 0) goto L34
            boolean r0 = X.C21248617yr.LIZ(r9)
            if (r0 == 0) goto L3a
            com.bytedance.android.ec.core.message.FlexModelDecoderImpl r7 = new com.bytedance.android.ec.core.message.FlexModelDecoderImpl
            r7.<init>(r9)
            java.util.concurrent.ConcurrentHashMap r0 = r2.LIZ()
            r0.put(r9, r7)
        L34:
            com.bytedance.android.tools.pbadapter.runtime.ProtoReader r2 = new com.bytedance.android.tools.pbadapter.runtime.ProtoReader
            r2.<init>()
            goto L6c
        L3a:
            java.lang.Class<X.07WH> r0 = X.C07WH.class
            boolean r0 = r0.isAssignableFrom(r9)
            if (r0 == 0) goto L65
            r0 = 1
            java.lang.Class[] r1 = new java.lang.Class[r0]     // Catch: java.lang.NoSuchMethodException -> L5d
            java.lang.Class<com.bytedance.android.tools.pbadapter.runtime.ProtoReader> r0 = com.bytedance.android.tools.pbadapter.runtime.ProtoReader.class
            r1[r5] = r0     // Catch: java.lang.NoSuchMethodException -> L5d
            java.lang.reflect.Constructor r0 = r9.getConstructor(r1)     // Catch: java.lang.NoSuchMethodException -> L5d
            com.bytedance.android.ec.core.message.ECProtobufService$ModelXDecoderImpl r7 = new com.bytedance.android.ec.core.message.ECProtobufService$ModelXDecoderImpl     // Catch: java.lang.NoSuchMethodException -> L5d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.NoSuchMethodException -> L5d
            r7.<init>(r0)     // Catch: java.lang.NoSuchMethodException -> L5d
            java.util.concurrent.ConcurrentHashMap r0 = r2.LIZ()     // Catch: java.lang.NoSuchMethodException -> L5d
            r0.put(r9, r7)     // Catch: java.lang.NoSuchMethodException -> L5d
            goto L66
        L5d:
            r2 = move-exception
            java.lang.String r1 = "trlomodxpro15con32"
            java.lang.String r0 = "java/lang/NoSuchMethodException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r3, r1, r0, r4)
        L65:
            r7 = r6
        L66:
            if (r7 != 0) goto L34
            r7 = r6
            goto L34
        L6a:
            r7 = r6
            goto L1b
        L6c:
            byte[] r1 = android.util.Base64.decode(r10, r5)     // Catch: java.lang.Exception -> L84
            java.lang.String r0 = "decode(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L84
            X.12XH r0 = new X.12XH     // Catch: java.lang.Exception -> L84
            r0.<init>(r1)     // Catch: java.lang.Exception -> L84
            r2.setup(r0)     // Catch: java.lang.Exception -> L84
            if (r7 == 0) goto L83
            java.lang.Object r6 = r7.decode(r2)     // Catch: java.lang.Exception -> L84
        L83:
            return r6
        L84:
            r2 = move-exception
            java.lang.String r1 = "gpro15"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r3, r1, r0, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.message.ECProtobufService.getProtobuf(java.lang.Class, java.lang.String):java.lang.Object");
    }
}
