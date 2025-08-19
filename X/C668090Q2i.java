package X;

import com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicGetType;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668090Q2i {
    public final DynamicGetType LIZ;
    public final String LIZIZ;
    public final JsonObject LIZJ;

    public C668090Q2i(DynamicGetType type, String bizId, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        this.LIZ = type;
        this.LIZIZ = bizId;
        this.LIZJ = jsonObject;
    }
}
