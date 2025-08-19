package X;

import com.bytedance.bdp.app.onecard.extents.api.builtin.impl.storage.service.StorageServiceImpl;

/* renamed from: X.1C3R, reason: invalid class name */
/* loaded from: classes43.dex */
public final /* synthetic */ class C1C3R {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StorageServiceImpl.SetStorageResult.values().length];
        LIZ = iArr;
        iArr[StorageServiceImpl.SetStorageResult.ITEM_LIMIT.ordinal()] = 1;
        iArr[StorageServiceImpl.SetStorageResult.TOTAL_LIMIT.ordinal()] = 2;
        iArr[StorageServiceImpl.SetStorageResult.FAIL.ordinal()] = 3;
        iArr[StorageServiceImpl.SetStorageResult.SUCCESS.ordinal()] = 4;
    }
}
