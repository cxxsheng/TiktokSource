package X;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B4s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203231B4s {
    public static final C2203231B4s LIZ = new C2203231B4s();

    public static void LIZ(JsonReader reader, C2203201B4p mlViewChannelResponseTemp) {
        String strNextString;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(mlViewChannelResponseTemp, "mlViewChannelResponseTemp");
        if (reader.peek() == JsonToken.NULL) {
            reader.nextNull();
            return;
        }
        reader.beginObject();
        while (reader.hasNext()) {
            String strNextName = reader.nextName();
            Intrinsics.checkNotNullExpressionValue(strNextName, "nextName(...)");
            if (Intrinsics.areEqual(strNextName, "aweme_list")) {
                mlViewChannelResponseTemp.LIZ = new ArrayList<>();
                if (reader.peek() == JsonToken.NULL) {
                    reader.nextNull();
                } else {
                    reader.beginArray();
                    while (reader.hasNext()) {
                        C2203241B4t c2203241B4t = new C2203241B4t();
                        ArrayList<C2203241B4t> arrayList = mlViewChannelResponseTemp.LIZ;
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add(c2203241B4t);
                        if (reader.peek() == JsonToken.NULL) {
                            reader.nextNull();
                        } else {
                            reader.beginObject();
                            while (reader.hasNext()) {
                                String strNextName2 = reader.nextName();
                                Intrinsics.checkNotNullExpressionValue(strNextName2, "nextName(...)");
                                if (Intrinsics.areEqual(strNextName2, "chan_feed_video")) {
                                    c2203241B4t.LIZ = new C2203221B4r();
                                    if (reader.peek() == JsonToken.NULL) {
                                        reader.nextNull();
                                    } else {
                                        reader.beginObject();
                                        while (reader.hasNext()) {
                                            String strNextName3 = reader.nextName();
                                            Intrinsics.checkNotNullExpressionValue(strNextName3, "nextName(...)");
                                            if (Intrinsics.areEqual(strNextName3, "small_card_url")) {
                                                C2203221B4r c2203221B4r = c2203241B4t.LIZ;
                                                Intrinsics.checkNotNull(c2203221B4r);
                                                c2203221B4r.LIZ = new C2203211B4q();
                                                if (reader.peek() == JsonToken.NULL) {
                                                    reader.nextNull();
                                                } else {
                                                    reader.beginObject();
                                                    while (reader.hasNext()) {
                                                        String strNextName4 = reader.nextName();
                                                        Intrinsics.checkNotNullExpressionValue(strNextName4, "nextName(...)");
                                                        if (Intrinsics.areEqual(strNextName4, "url_list")) {
                                                            C2203221B4r c2203221B4r2 = c2203241B4t.LIZ;
                                                            Intrinsics.checkNotNull(c2203221B4r2);
                                                            C2203211B4q c2203211B4q = c2203221B4r2.LIZ;
                                                            Intrinsics.checkNotNull(c2203211B4q);
                                                            c2203211B4q.LIZ = new ArrayList<>();
                                                            if (reader.peek() == JsonToken.NULL) {
                                                                reader.nextNull();
                                                            } else {
                                                                reader.beginArray();
                                                                int i = 0;
                                                                while (reader.hasNext()) {
                                                                    i++;
                                                                    if (i == 1) {
                                                                        JsonToken jsonTokenPeek = reader.peek();
                                                                        if (jsonTokenPeek == JsonToken.NULL) {
                                                                            reader.nextNull();
                                                                            strNextString = null;
                                                                        } else if (jsonTokenPeek == JsonToken.BOOLEAN) {
                                                                            strNextString = String.valueOf(reader.nextBoolean());
                                                                        } else {
                                                                            strNextString = reader.nextString();
                                                                        }
                                                                        C2203221B4r c2203221B4r3 = c2203241B4t.LIZ;
                                                                        Intrinsics.checkNotNull(c2203221B4r3);
                                                                        C2203211B4q c2203211B4q2 = c2203221B4r3.LIZ;
                                                                        Intrinsics.checkNotNull(c2203211B4q2);
                                                                        ArrayList<String> arrayList2 = c2203211B4q2.LIZ;
                                                                        Intrinsics.checkNotNull(arrayList2);
                                                                        if (strNextString == null) {
                                                                            strNextString = "";
                                                                        }
                                                                        arrayList2.add(strNextString);
                                                                    } else if (reader.peek() == JsonToken.NULL) {
                                                                        reader.nextNull();
                                                                    } else {
                                                                        reader.skipValue();
                                                                    }
                                                                }
                                                                reader.endArray();
                                                            }
                                                        } else {
                                                            reader.skipValue();
                                                        }
                                                    }
                                                    reader.endObject();
                                                }
                                            } else {
                                                reader.skipValue();
                                            }
                                        }
                                        reader.endObject();
                                    }
                                } else {
                                    reader.skipValue();
                                }
                            }
                            reader.endObject();
                        }
                    }
                    reader.endArray();
                }
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
    }
}
