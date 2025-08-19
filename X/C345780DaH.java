package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0DaH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345780DaH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JsonReader reader, JsonWriter writer) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(writer, "writer");
        JsonToken jsonTokenPeek = reader.peek();
        if (jsonTokenPeek != null) {
            switch (C0DZN.LIZ[jsonTokenPeek.ordinal()]) {
                case 1:
                    reader.beginObject();
                    writer.beginObject();
                    while (reader.hasNext()) {
                        writer.name(reader.nextName());
                        LIZ(reader, writer);
                    }
                    reader.endObject();
                    writer.endObject();
                    return;
                case 2:
                    reader.beginArray();
                    writer.beginArray();
                    while (reader.hasNext()) {
                        LIZ(reader, writer);
                    }
                    reader.endArray();
                    writer.endArray();
                    return;
                case 3:
                    writer.value(reader.nextString());
                    return;
                case 4:
                    String strNextString = reader.nextString();
                    Intrinsics.checkNotNull(strNextString);
                    if (StringsKt__StringsKt.contains$default((CharSequence) strNextString, '.', false, 2, (Object) null)) {
                        writer.value(Double.parseDouble(strNextString));
                        return;
                    }
                    try {
                        writer.value(Long.parseLong(strNextString));
                        return;
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.dt.ada.GsonConvertCompareHelper", "readerToWriter", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        writer.value(strNextString);
                        return;
                    }
                case 5:
                    writer.value(reader.nextBoolean());
                    return;
                case 6:
                    reader.nextNull();
                    writer.nullValue();
                    return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected token: ");
        sb.append(reader.peek());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
