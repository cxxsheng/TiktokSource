package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292530BRw {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(IRoom iRoom, String key, String str) {
        Map<String, String> anchorABMap;
        String str2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        if (iRoom != null && (anchorABMap = iRoom.getAnchorABMap()) != null && (str2 = anchorABMap.get(key)) != null) {
            return str2;
        }
        return str;
    }
}
