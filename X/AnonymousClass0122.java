package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("share_strengthen_panel_type")
/* renamed from: X.0122, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0122 {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"weakChannel", "simpleShare", "commonEnlarge", "topForwardAvatarType", "topForwardVideoType"});

    @JvmStatic
    public static final String LIZ() {
        String stringValue = ABManager.getInstance().getStringValue(true, "share_strengthen_panel_type", 31744, "common");
        if (!LIZ.contains(stringValue)) {
            return "common";
        }
        Intrinsics.checkNotNull(stringValue);
        return stringValue;
    }
}
