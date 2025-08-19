package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Qeg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679750Qeg extends JsonWriter {
    public static final C700810RUe d = new Writer() { // from class: X.0RUe
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    };
    public final List<Object> a;
    public String b;
    public Object c;

    @Override // com.google.gson.stream.JsonWriter, java.io.Flushable
    public final void flush() {
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter nullValue() {
        LIZIZ(null);
        return this;
    }

    public C679750Qeg() {
        super(d);
        this.a = new ArrayList();
        this.c = null;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter beginArray() {
        LinkedList linkedList = new LinkedList();
        LIZIZ(linkedList);
        ((ArrayList) this.a).add(linkedList);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter beginObject() {
        HashMap map = new HashMap();
        LIZIZ(map);
        ((ArrayList) this.a).add(map);
        return this;
    }

    public final Object LIZ() {
        return ((ArrayList) this.a).get(((ArrayList) r1).size() - 1);
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (((ArrayList) this.a).isEmpty()) {
        } else {
            throw new IOException("Incomplete document");
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter endArray() {
        if (!((ArrayList) this.a).isEmpty() && this.b == null) {
            if (LIZ() instanceof List) {
                ((ArrayList) this.a).remove(((ArrayList) r1).size() - 1);
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter endObject() {
        if (!((ArrayList) this.a).isEmpty() && this.b == null) {
            if (LIZ() instanceof Map) {
                ((ArrayList) this.a).remove(((ArrayList) r1).size() - 1);
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter value(long j) {
        LIZIZ(Long.valueOf(j));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter value(Boolean bool) {
        if (bool == null) {
            LIZIZ(null);
            return this;
        }
        LIZIZ(bool);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter value(String str) {
        if (str == null) {
            LIZIZ(null);
            return this;
        }
        LIZIZ(str);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter name(String str) {
        if (!((ArrayList) this.a).isEmpty() && this.b == null) {
            if (LIZ() instanceof Map) {
                this.b = str;
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter value(boolean z) {
        LIZIZ(Boolean.valueOf(z));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter value(Number number) {
        if (number == null) {
            LIZIZ(null);
            return this;
        }
        if (!isLenient()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("JSON forbids NaN and infinities: ");
                sb.append(number);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        LIZIZ(number);
        return this;
    }

    public final void LIZIZ(Object obj) {
        if (obj instanceof Number) {
            Number number = (Number) obj;
            String string = number.toString();
            if (string.equals(String.valueOf(number.intValue()))) {
                obj = Integer.valueOf(number.intValue());
            } else if (string.equals(String.valueOf(number.longValue()))) {
                obj = Long.valueOf(number.longValue());
            } else if (string.equals(String.valueOf(number.floatValue()))) {
                obj = Float.valueOf(number.floatValue());
            } else if (string.equals(String.valueOf(number.doubleValue()))) {
                obj = Double.valueOf(number.doubleValue());
            } else {
                obj = null;
            }
        }
        if (this.b != null) {
            if (obj != null || getSerializeNulls()) {
                Object objLIZ = LIZ();
                if (objLIZ instanceof Map) {
                    ((Map) objLIZ).put(this.b, obj);
                } else {
                    throw new IllegalStateException();
                }
            }
            this.b = null;
            return;
        }
        if (((ArrayList) this.a).isEmpty()) {
            this.c = obj;
            return;
        }
        Object objLIZ2 = LIZ();
        if (objLIZ2 instanceof List) {
            ((List) objLIZ2).add(obj);
            return;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter value(double d2) {
        if (isLenient() || (!Double.isNaN(d2) && !Double.isInfinite(d2))) {
            LIZIZ(Double.valueOf(d2));
            return this;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JSON forbids NaN and infinities: ");
        sb.append(d2);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
