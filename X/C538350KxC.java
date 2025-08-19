package X;

import com.bytedance.timon.permission.storage.constant.MediaPickType;

/* renamed from: X.0KxC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class C538350KxC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MediaPickType.values().length];
        LIZ = iArr;
        iArr[MediaPickType.TYPE_IMAGE.ordinal()] = 1;
        iArr[MediaPickType.TYPE_VIDEO.ordinal()] = 2;
        iArr[MediaPickType.TYPE_AUDIO.ordinal()] = 3;
        iArr[MediaPickType.TYPE_IMAGE_AND_VIDEO.ordinal()] = 4;
        iArr[MediaPickType.TYPE_ALL.ordinal()] = 5;
    }
}
