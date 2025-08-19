package X;

import com.bytedance.forest.model.Response;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceType;

/* renamed from: X.0plr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528560plr {
    public static final ResourceFrom LIZ(com.bytedance.forest.model.ResourceFrom resourceFrom, Response response) {
        if (!response.LJIIJJI && !response.LJIIL) {
            if (resourceFrom == com.bytedance.forest.model.ResourceFrom.MEMORY) {
                com.bytedance.forest.model.ResourceFrom originFrom = response.getOriginFrom();
                if (originFrom == null) {
                    return null;
                }
                return LIZ(originFrom, response);
            }
            if (resourceFrom == com.bytedance.forest.model.ResourceFrom.GECKO) {
                return ResourceFrom.GECKO;
            }
            if (resourceFrom == com.bytedance.forest.model.ResourceFrom.CDN) {
                return ResourceFrom.CDN;
            }
            if (resourceFrom != com.bytedance.forest.model.ResourceFrom.BUILTIN) {
                return null;
            }
            return ResourceFrom.BUILTIN;
        }
        return ResourceFrom.PRELOAD;
    }

    public static final ResourceType LIZIZ(com.bytedance.forest.model.ResourceFrom resourceFrom, Response response) {
        ResourceType resourceTypeLIZIZ;
        int i = C1528310plS.LIZ[resourceFrom.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return ResourceType.DISK;
            }
            com.bytedance.forest.model.ResourceFrom originFrom = response.getOriginFrom();
            if (originFrom != null && (resourceTypeLIZIZ = LIZIZ(originFrom, response)) != null) {
                return resourceTypeLIZIZ;
            }
            return ResourceType.DISK;
        }
        return ResourceType.ASSET;
    }
}
