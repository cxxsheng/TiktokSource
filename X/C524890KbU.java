package X;

import com.bytedance.ies.android.rifle.xbridge.utils.XFileSelectionMethodHelper;

/* renamed from: X.0KbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class C524890KbU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XFileSelectionMethodHelper.FeatureType.values().length];
        LIZ = iArr;
        iArr[XFileSelectionMethodHelper.FeatureType.PICK_VIDEO_FROM_ALBUM.ordinal()] = 1;
        iArr[XFileSelectionMethodHelper.FeatureType.TAKE_VIDEO.ordinal()] = 2;
        iArr[XFileSelectionMethodHelper.FeatureType.TAKE_PHOTO.ordinal()] = 3;
        iArr[XFileSelectionMethodHelper.FeatureType.PICK_PHOTO_FROM_ALBUM.ordinal()] = 4;
    }
}
