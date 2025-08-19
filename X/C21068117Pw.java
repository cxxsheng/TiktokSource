package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21068117Pw {
    public static final Gson LIZ = GsonHelper.get();

    public static Extra LIZ(Extra originExtra, Class extraType) {
        Intrinsics.checkNotNullParameter(originExtra, "originExtra");
        Intrinsics.checkNotNullParameter(extraType, "extraType");
        if (originExtra instanceof C1430970nES) {
            Object objFromJson = GsonProtectorUtils.fromJson(LIZ, ((C1430970nES) originExtra).b, (Class<Object>) extraType);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (Extra) objFromJson;
        }
        Object objNewInstance = extraType.newInstance();
        Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
        return (Extra) objNewInstance;
    }
}
