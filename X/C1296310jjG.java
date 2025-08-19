package X;

import com.bytedance.timon.log.codec_v2.Tag;
import com.bytedance.timon.log.codec_v2.TagBody;

/* renamed from: X.0jjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1296310jjG implements TagBody {
    public static final String[] LIZIZ = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO", "android.permission.WRITE_CALENDAR"};
    public final byte[] LIZ;

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public final Tag getTag() {
        return Tag.PermissionStatus;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public final int length() {
        return C1250410iXE.LIZ(this);
    }

    public C1296310jjG(byte[] bArr) {
        this.LIZ = bArr;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public final void pack(C1296300jjF c1296300jjF) {
        c1296300jjF.LJFF(this.LIZ);
    }
}
