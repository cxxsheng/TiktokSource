package X;

import android.view.View;
import com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicUpdateType;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668030Q2c {
    public final View LIZ;
    public final DynamicUpdateType LIZIZ;
    public final String LIZJ;
    public final JsonObject LIZLLL;

    public C668030Q2c(View view, DynamicUpdateType type, String bizId, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        this.LIZ = view;
        this.LIZIZ = type;
        this.LIZJ = bizId;
        this.LIZLLL = jsonObject;
    }
}
