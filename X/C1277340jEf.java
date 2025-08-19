package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonPrimitive;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277340jEf extends JsonWriter {
    public static final C1277350jEg d = new Writer() { // from class: X.0jEg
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
    public static final JsonPrimitive e = new JsonPrimitive("closed");
    public final List<Object> a;
    public String b;
    public Object c;

    @Override // com.google.gson.stream.JsonWriter, java.io.Flushable
    public final void flush() {
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter nullValue() throws JSONException, NumberFormatException {
        LIZJ(JSONObject.NULL);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter beginArray() throws JSONException, NumberFormatException {
        JSONArray jSONArray = new JSONArray();
        LIZJ(jSONArray);
        ((ArrayList) this.a).add(jSONArray);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter beginObject() throws JSONException, NumberFormatException {
        JSONObject jSONObject = new JSONObject();
        LIZJ(jSONObject);
        ((ArrayList) this.a).add(jSONObject);
        return this;
    }

    public C1277340jEf() {
        super(d);
        this.a = new ArrayList();
        this.c = JSONObject.NULL;
    }

    public final Object LIZIZ() {
        return ((ArrayList) this.a).get(((ArrayList) r1).size() - 1);
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (((ArrayList) this.a).isEmpty()) {
            ((ArrayList) this.a).add(e);
            return;
        }
        throw new IOException("Incomplete document");
    }

    public final Object LIZ() {
        if (((ArrayList) this.a).isEmpty()) {
            return this.c;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected one JSON element but was ");
        sb.append(this.a);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter endArray() {
        if (!((ArrayList) this.a).isEmpty() && this.b == null) {
            if (LIZIZ() instanceof JSONArray) {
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
            if (LIZIZ() instanceof JSONObject) {
                ((ArrayList) this.a).remove(((ArrayList) r1).size() - 1);
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter jsonValue(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter value(boolean z) throws JSONException, NumberFormatException {
        LIZJ(Boolean.valueOf(z));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter value(String str) throws JSONException, NumberFormatException {
        if (str == null) {
            LIZJ(JSONObject.NULL);
            return this;
        }
        LIZJ(str);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter value(Boolean bool) throws JSONException, NumberFormatException {
        if (bool == null) {
            LIZJ(JSONObject.NULL);
            return this;
        }
        LIZJ(bool);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter name(String str) {
        Objects.requireNonNull(str, "name == null");
        if (!((ArrayList) this.a).isEmpty() && this.b == null) {
            if (LIZIZ() instanceof JSONObject) {
                this.b = str;
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter value(long j) throws JSONException, NumberFormatException {
        LIZJ(Long.valueOf(j));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter value(double d2) throws JSONException, NumberFormatException {
        if (isLenient() || (!Double.isNaN(d2) && !Double.isInfinite(d2))) {
            LIZJ(Double.valueOf(d2));
            return this;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JSON forbids NaN and infinities: ");
        sb.append(d2);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final void LIZJ(Object obj) throws JSONException, NumberFormatException {
        String strSubstring;
        int i;
        if (obj instanceof LazilyParsedNumber) {
            String string = ((LazilyParsedNumber) obj).toString();
            if (string.indexOf(46) == -1) {
                if (!string.startsWith("0x") && !string.startsWith("0X")) {
                    if (string.startsWith("0") && string.length() > 1) {
                        strSubstring = string.substring(1);
                        i = 8;
                    } else {
                        i = 10;
                        strSubstring = string;
                    }
                } else {
                    strSubstring = string.substring(2);
                    i = 16;
                }
                try {
                    long j = Long.parseLong(strSubstring, i);
                    if (j <= 2147483647L && j >= -2147483648L) {
                        obj = Integer.valueOf((int) j);
                    } else {
                        obj = Long.valueOf(j);
                    }
                } catch (NumberFormatException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.fastgjson.JSONObjectWriter", "parseLazilyParsedNumber", "java/lang/NumberFormatException", ProfileManager.VERSION);
                }
            } else {
                try {
                    obj = Double.valueOf(string);
                } catch (NumberFormatException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.fastgjson.JSONObjectWriter", "parseLazilyParsedNumber", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    obj = new String(string);
                }
            }
        }
        if (this.b != null) {
            if (!JSONObject.NULL.equals(obj) || getSerializeNulls()) {
                try {
                    ((JSONObject) LIZIZ()).put(this.b, obj);
                } catch (JSONException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.fastgjson.JSONObjectWriter", "pu", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                }
            }
            this.b = null;
            return;
        }
        if (((ArrayList) this.a).isEmpty()) {
            this.c = obj;
            return;
        }
        Object objLIZIZ = LIZIZ();
        if (objLIZIZ instanceof JSONArray) {
            ((JSONArray) objLIZIZ).put(obj);
            return;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter value(Number number) throws JSONException, NumberFormatException {
        if (number == null) {
            LIZJ(JSONObject.NULL);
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
        LIZJ(number);
        return this;
    }
}
