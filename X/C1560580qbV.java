package X;

import com.bytedance.iesgurd.core.BlockType;

/* renamed from: X.0qbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final /* synthetic */ class C1560580qbV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BlockType.values().length];
        LIZ = iArr;
        iArr[BlockType.LAZY_UPDATE.ordinal()] = 1;
        iArr[BlockType.CLEAN_BLOCKLIST.ordinal()] = 2;
        iArr[BlockType.LOW_STORAGE.ordinal()] = 3;
        iArr[BlockType.OCCASION_UPDATE.ordinal()] = 4;
    }
}
