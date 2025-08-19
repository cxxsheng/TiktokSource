package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("album_upload_video_extract_frame_number")
/* renamed from: X.0ynT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875520ynT {

    @Group(isDefault = true, value = "默认")
    public static final C1875530ynU LIZ = new C1875530ynU(5, 5, 5, 5);

    @JvmStatic
    public static final C1875530ynU LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C1875530ynU c1875530ynU = LIZ;
        C1875530ynU c1875530ynU2 = (C1875530ynU) aBManager.getValueSafely(true, "album_upload_video_extract_frame_number", 31744, C1875530ynU.class, c1875530ynU);
        if (c1875530ynU2 != null) {
            return c1875530ynU2;
        }
        return c1875530ynU;
    }
}
