package X;

import com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache;

/* renamed from: X.0iL2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1242850iL2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ISensitiveContentCache.Type.values().length];
        LIZ = iArr;
        iArr[ISensitiveContentCache.Type.CLIPBOARD.ordinal()] = 1;
        iArr[ISensitiveContentCache.Type.LOCATION.ordinal()] = 2;
        iArr[ISensitiveContentCache.Type.STORAGE_B.ordinal()] = 3;
        iArr[ISensitiveContentCache.Type.STORAGE_KB.ordinal()] = 4;
        iArr[ISensitiveContentCache.Type.STORAGE_MB.ordinal()] = 5;
        iArr[ISensitiveContentCache.Type.STORAGE_FREE_B.ordinal()] = 6;
        iArr[ISensitiveContentCache.Type.STORAGE_FREE_KB.ordinal()] = 7;
        iArr[ISensitiveContentCache.Type.STORAGE_FREE_MB.ordinal()] = 8;
        iArr[ISensitiveContentCache.Type.APPLIST.ordinal()] = 9;
        iArr[ISensitiveContentCache.Type.FIRST_INSTALL_TIME.ordinal()] = 10;
        iArr[ISensitiveContentCache.Type.LAST_UPDATE_TIME.ordinal()] = 11;
    }
}
