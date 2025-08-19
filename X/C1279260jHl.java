package X;

import android.content.Context;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279260jHl {
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0jHk] */
    public final C1279250jHk LIZ(Context context, String sessionId, final String dbName, final InterfaceC1279240jHj serializer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        return new InterfaceC1279280jHn(dbName, serializer) { // from class: X.0jHk
            public final InterfaceC1279240jHj LIZ;
            public final ConcurrentHashMap<String, String> LIZIZ;

            @Override // X.InterfaceC1279280jHn
            public final void destroy() {
                this.LIZIZ.clear();
            }

            {
                Intrinsics.checkNotNullParameter(dbName, "dbName");
                Intrinsics.checkNotNullParameter(serializer, "serializer");
                this.LIZ = serializer;
                this.LIZIZ = new ConcurrentHashMap<>();
            }

            @Override // X.InterfaceC1279280jHn
            public final void LIZIZ(Object obj, String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                StringWriter stringWriter = new StringWriter();
                this.LIZ.LIZJ(obj, stringWriter);
                String string = stringWriter.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                this.LIZIZ.put(key, string);
            }

            @Override // X.InterfaceC1279280jHn
            public final Object LIZ(Class clazz, Object obj, String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                String str = this.LIZIZ.get(key);
                if (str == null) {
                    return obj;
                }
                Object objLIZIZ = this.LIZ.LIZIZ(new StringReader(str), clazz);
                if (objLIZIZ != null) {
                    return objLIZIZ;
                }
                return obj;
            }

            @Override // X.InterfaceC1279280jHn
            public final Object LIZJ(String key, Object obj, Type type) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(type, "type");
                String str = this.LIZIZ.get(key);
                if (str == null) {
                    return obj;
                }
                Object objLIZ = this.LIZ.LIZ(new StringReader(str), type);
                if (objLIZ != null) {
                    return objLIZ;
                }
                return obj;
            }
        };
    }
}
