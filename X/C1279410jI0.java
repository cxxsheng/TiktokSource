package X;

import com.bytedance.ies.ugc.aweme.dito.utils.DitoComponentDataDeserializer;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(DitoComponentDataDeserializer.class)
/* renamed from: X.0jI0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279410jI0 {
    public final JsonObject LIZ;

    public C1279410jI0(JsonObject rawData) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        this.LIZ = rawData;
    }
}
