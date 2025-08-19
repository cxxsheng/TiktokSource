package X;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DZH, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DZH {
    public static Boolean LIZIZ(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        if (reader.peek() == JsonToken.NULL) {
            reader.nextNull();
            return null;
        }
        return Boolean.valueOf(reader.nextBoolean());
    }

    public static Integer LIZLLL(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        if (reader.peek() == JsonToken.NULL) {
            reader.nextNull();
            return null;
        }
        return Integer.valueOf(reader.nextInt());
    }

    public static Long LJ(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        if (reader.peek() == JsonToken.NULL) {
            reader.nextNull();
            return null;
        }
        return Long.valueOf(reader.nextLong());
    }

    public static String LJII(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        if (reader.peek() == JsonToken.NULL) {
            reader.nextNull();
            return null;
        }
        return reader.nextString();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Float LIZJ(com.google.gson.stream.JsonReader r6) {
        /*
            java.lang.String r0 = "reader"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.google.gson.stream.JsonToken r0 = r6.peek()
            if (r0 != 0) goto L40
            r1 = -1
        Lc:
            r0 = 1
            r5 = 0
            if (r1 == r0) goto L3c
            r0 = 2
            if (r1 == r0) goto L26
            r0 = 3
            if (r1 == r0) goto L26
            r6.skipValue()
        L19:
            r0 = r5
        L1a:
            if (r0 == 0) goto L25
            double r1 = r0.doubleValue()
            float r0 = (float) r1
            java.lang.Float r5 = java.lang.Float.valueOf(r0)
        L25:
            return r5
        L26:
            double r0 = r6.nextDouble()     // Catch: java.lang.NumberFormatException -> L2f
            java.lang.Double r0 = java.lang.Double.valueOf(r0)     // Catch: java.lang.NumberFormatException -> L2f
            goto L1a
        L2f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/NumberFormatException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.anc1.dt.ada.PackTypeAdapterHelper$Companion"
            java.lang.String r0 = "readNextDouble"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            goto L19
        L3c:
            r6.nextNull()
            goto L19
        L40:
            int[] r1 = X.C0DZJ.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DZH.LIZJ(com.google.gson.stream.JsonReader):java.lang.Float");
    }

    public static List LIZ(JsonReader reader, Function1 elementReader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(elementReader, "elementReader");
        JsonToken jsonTokenPeek = reader.peek();
        if (jsonTokenPeek == JsonToken.NULL) {
            reader.nextNull();
            return null;
        }
        if (jsonTokenPeek != JsonToken.BEGIN_ARRAY) {
            reader.skipValue();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        reader.beginArray();
        while (reader.hasNext()) {
            Object objInvoke = elementReader.invoke(reader);
            if (objInvoke != null) {
                arrayList.add(objInvoke);
            }
        }
        reader.endArray();
        return arrayList;
    }

    public static Object LJI(JsonReader reader, Function0 fillAction) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(fillAction, "fillAction");
        if (reader.peek() == JsonToken.NULL) {
            reader.nextNull();
            return null;
        }
        if (reader.peek() == JsonToken.BEGIN_OBJECT) {
            reader.beginObject();
            Object objInvoke = fillAction.invoke();
            reader.endObject();
            return objInvoke;
        }
        reader.skipValue();
        return null;
    }

    public static HashMap LJFF(JsonReader reader, boolean z, Function1 valueReader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(valueReader, "valueReader");
        JsonToken jsonTokenPeek = reader.peek();
        if (jsonTokenPeek == JsonToken.NULL) {
            reader.nextNull();
            return null;
        }
        if (jsonTokenPeek != JsonToken.BEGIN_OBJECT) {
            reader.skipValue();
            return null;
        }
        HashMap map = new HashMap();
        reader.beginObject();
        while (reader.hasNext()) {
            String strNextName = reader.nextName();
            Object objInvoke = valueReader.invoke(reader);
            if (z || objInvoke != null) {
                map.put(strNextName, objInvoke);
            }
        }
        reader.endObject();
        return map;
    }
}
