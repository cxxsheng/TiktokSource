package X;

import cn.ever.cloud.sdk.entity.EcVideoPlayInfo;

/* renamed from: X.0LUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547980LUj {
    public static final C547990LUk LIZ(EcVideoPlayInfo ecVideoPlayInfo) {
        if (ecVideoPlayInfo == null) {
            return null;
        }
        return new C547990LUk(ecVideoPlayInfo.getPrimaryUrl(), ecVideoPlayInfo.getSecondaryUrl(), ecVideoPlayInfo.getKey());
    }
}
