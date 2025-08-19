package X;

import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceType;

/* renamed from: X.0prq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final /* synthetic */ class C1532270prq {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[ResourceFrom.values().length];
        LIZ = iArr;
        iArr[ResourceFrom.GECKO.ordinal()] = 1;
        iArr[ResourceFrom.BUILTIN.ordinal()] = 2;
        iArr[ResourceFrom.CDN.ordinal()] = 3;
        iArr[ResourceFrom.LOCAL_FILE.ordinal()] = 4;
        iArr[ResourceFrom.PRELOAD.ordinal()] = 5;
        int[] iArr2 = new int[ResourceType.values().length];
        LIZIZ = iArr2;
        iArr2[ResourceType.ASSET.ordinal()] = 1;
        iArr2[ResourceType.DISK.ordinal()] = 2;
    }
}
