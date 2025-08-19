package com.bytedance.android.annie.bridge.method.abs;

import X.C1IF9;
import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.bytedance.android.annie.bridge.method.util.EnumJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public final class OpenPermissionSettingsParamModel implements IParamModel {

    @SerializedName("permission")
    @JsonAdapter(PermissionAdapter.class)
    public Permission LIZ;

    public final Permission LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }

    /* loaded from: classes49.dex */
    public enum Permission {
        Camera,
        Microphone,
        PhotoAlbum,
        Vibrate,
        Notification,
        Location,
        Calendar,
        ReadCalendar,
        WriteCalendar;

        public static final C1IF9 Companion = new Object() { // from class: X.1IF9
        };

        @Override // java.lang.Enum
        public String toString() {
            if (this == Camera) {
                return "camera";
            }
            if (this == Microphone) {
                return "microphone";
            }
            if (this == PhotoAlbum) {
                return "photoAlbum";
            }
            if (this == Vibrate) {
                return "vibrate";
            }
            if (this == Notification) {
                return "notification";
            }
            if (this == Location) {
                return "location";
            }
            if (this == Calendar) {
                return "calendar";
            }
            if (this == ReadCalendar) {
                return "read_calendar";
            }
            if (this == WriteCalendar) {
                return "write_calendar";
            }
            return "";
        }
    }

    /* loaded from: classes49.dex */
    public static final class PermissionAdapter extends EnumJsonAdapter<Permission> {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Object com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (this == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
            }
            if (jsonReader != null) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                String value = jsonReader.nextString();
                C1IF9 c1if9 = Permission.Companion;
                Intrinsics.checkNotNullExpressionValue(value, "value");
                c1if9.getClass();
                if (StringsKt__StringsJVMKt.equals(value, "camera", true)) {
                    return Permission.Camera;
                }
                if (StringsKt__StringsJVMKt.equals(value, "microphone", true)) {
                    return Permission.Microphone;
                }
                if (StringsKt__StringsJVMKt.equals(value, "photoAlbum", true)) {
                    return Permission.PhotoAlbum;
                }
                if (StringsKt__StringsJVMKt.equals(value, "vibrate", true)) {
                    return Permission.Vibrate;
                }
                if (StringsKt__StringsJVMKt.equals(value, "notification", true)) {
                    return Permission.Notification;
                }
                if (StringsKt__StringsJVMKt.equals(value, "location", true)) {
                    return Permission.Location;
                }
                if (StringsKt__StringsJVMKt.equals(value, "calendar", true)) {
                    return Permission.Calendar;
                }
                if (StringsKt__StringsJVMKt.equals(value, "read_calendar", true)) {
                    return Permission.ReadCalendar;
                }
                if (!StringsKt__StringsJVMKt.equals(value, "write_calendar", true)) {
                    return null;
                }
                return Permission.WriteCalendar;
            }
            return null;
        }
    }
}
