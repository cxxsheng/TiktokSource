package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("album_upload_photo_extract_frame_number")
/* renamed from: X.0SHI, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SHI {
    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "album_upload_photo_extract_frame_number", 31744, 5);
    }
}
