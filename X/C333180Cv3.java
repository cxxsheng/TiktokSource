package X;

import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.AnchorContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cv3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333180Cv3 {
    public static AnchorContainer LIZ(String str) {
        for (AnchorContainer anchorContainer : AnchorContainer.values()) {
            if (Intrinsics.areEqual(anchorContainer.getValue(), str)) {
                return anchorContainer;
            }
        }
        return null;
    }
}
