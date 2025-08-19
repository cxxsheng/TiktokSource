package X;

import com.ss.android.ugc.aweme.share.CommandShareParams;
import com.ss.android.ugc.aweme.share.MobEventMap;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15lK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20655115lK {
    public static final CommandShareParams LIZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Serializable serializable = sharePackage.getExtras().getSerializable("extra_command_share_params");
        if (serializable instanceof CommandShareParams) {
            return (CommandShareParams) serializable;
        }
        return null;
    }

    public static final Map<String, String> LIZIZ(SharePackage sharePackage) {
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Serializable serializable = sharePackage.getExtras().getSerializable("extra_log_params");
        if (!(serializable instanceof Map) || (map = (Map) serializable) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return map;
    }

    public static final MobEventMap LIZJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Serializable serializable = sharePackage.getExtras().getSerializable("extra_mob_event_map");
        if (serializable instanceof MobEventMap) {
            return (MobEventMap) serializable;
        }
        return null;
    }
}
