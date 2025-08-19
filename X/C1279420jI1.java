package X;

import com.bytedance.locallife.dito.utils.DitoComponentDataDeserializer;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(DitoComponentDataDeserializer.class)
/* renamed from: X.0jI1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279420jI1 {
    public final JsonObject LIZ;

    public C1279420jI1(JsonObject rawData) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        this.LIZ = rawData;
    }
}
