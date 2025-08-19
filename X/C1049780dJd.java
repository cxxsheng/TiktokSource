package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("AWECommentEnableAlbumVideoPublish_AWE_AB")
/* renamed from: X.0dJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049780dJd {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "AWECommentEnableAlbumVideoPublish_AWE_AB", 31744, 0);

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
