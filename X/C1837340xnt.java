package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.sharer.ui.SerializableMap;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xnt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837340xnt {
    public static final String LIZ(SharePackage sharePackage) {
        Bundle extras;
        String string;
        if (sharePackage == null || (extras = sharePackage.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
            return "";
        }
        return string;
    }

    public static final Map<String, String> LIZIZ(Bundle bundle, String key) {
        SerializableMap serializableMap;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Serializable serializable = bundle.getSerializable(key);
        if (!(serializable instanceof SerializableMap) || (serializableMap = (SerializableMap) serializable) == null || (map = serializableMap.getMap()) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return map;
    }

    public static final void LIZJ(Bundle bundle, String key, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(map, "map");
        SerializableMap serializableMap = new SerializableMap();
        serializableMap.setMap(map);
        bundle.putSerializable(key, serializableMap);
    }
}
