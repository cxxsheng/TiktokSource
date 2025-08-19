package com.bytedance.android.interact_game.service;

import X.C2220251BoK;
import X.C485130ItY;
import X.InterfaceC485140ItZ;
import android.util.LruCache;
import com.bytedance.android.interact_game.schema.LiveSchemaInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public final class InteractGameService implements IInteractGameService {
    public static volatile InteractGameService LIZ;

    public static InteractGameService LIZJ() {
        if (LIZ == null) {
            synchronized (InteractGameService.class) {
                if (LIZ == null) {
                    LIZ = new InteractGameService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.interact_game.service.IInteractGameService
    public final boolean LIZ(String schema) {
        String str;
        Intrinsics.checkNotNullParameter(schema, "schema");
        LruCache<String, LiveSchemaInfo> lruCache = LiveSchemaInfo.f;
        LiveSchemaInfo liveSchemaInfoLIZ = C2220251BoK.LIZ(schema);
        Object value = null;
        if (liveSchemaInfoLIZ != null) {
            str = (String) liveSchemaInfoLIZ.c.getValue();
        } else {
            str = null;
        }
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        if (liveSchemaInfoLIZ != null) {
            value = liveSchemaInfoLIZ.b.getValue();
        }
        if (value == LiveSchemaInfo.Host.MICROAPP && Integer.parseInt((String) liveSchemaInfoLIZ.c.getValue()) == 16 && !Intrinsics.areEqual(liveSchemaInfoLIZ.LIZ("shelled_tech_type"), "2")) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.interact_game.service.IInteractGameService
    public final boolean LIZIZ(String schema, Map<String, ? extends Object> map, InterfaceC485140ItZ interfaceC485140ItZ) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        LruCache<String, LiveSchemaInfo> lruCache = LiveSchemaInfo.f;
        LiveSchemaInfo liveSchemaInfoLIZ = C2220251BoK.LIZ(schema);
        if (liveSchemaInfoLIZ == null) {
            return false;
        }
        C485130ItY.LIZ(liveSchemaInfoLIZ, map, interfaceC485140ItZ);
        return true;
    }
}
