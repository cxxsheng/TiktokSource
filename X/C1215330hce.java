package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.ugc.android.cachalot.api.CachalotInnerDefault;
import com.ss.ugc.android.cachalot.api.ICachalotInner;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0hce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215330hce {
    public static FeedModel LIZ(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        ICachalotInner.LIZ.getClass();
        CachalotInnerDefault defaultImpl = ICachalotInner.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullParameter(defaultImpl, "defaultImpl");
        Gson gson = ((ICachalotInner) ServiceManagerExt.LIZ(Reflection.getOrCreateKotlinClass(ICachalotInner.class), defaultImpl)).getGson();
        if (gson != null) {
            return (FeedModel) GsonProtectorUtils.fromJson(gson, json, FeedModel.class);
        }
        return null;
    }
}
