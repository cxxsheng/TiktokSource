package X;

import com.bytedance.lynx.hybrid.resource.model.ResourceFrom;
import com.bytedance.lynx.hybrid.resource.model.ResourceType;

/* renamed from: X.0qfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final /* synthetic */ class C1562930qfI {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[ResourceType.values().length];
        LIZ = iArr;
        iArr[ResourceType.ASSET.ordinal()] = 1;
        int[] iArr2 = new int[ResourceFrom.values().length];
        LIZIZ = iArr2;
        ResourceFrom resourceFrom = ResourceFrom.GECKO;
        iArr2[resourceFrom.ordinal()] = 1;
        ResourceFrom resourceFrom2 = ResourceFrom.BUILTIN;
        iArr2[resourceFrom2.ordinal()] = 2;
        ResourceFrom resourceFrom3 = ResourceFrom.CDN;
        iArr2[resourceFrom3.ordinal()] = 3;
        ResourceFrom resourceFrom4 = ResourceFrom.LOCAL_FILE;
        iArr2[resourceFrom4.ordinal()] = 4;
        int[] iArr3 = new int[ResourceFrom.values().length];
        LIZJ = iArr3;
        iArr3[resourceFrom.ordinal()] = 1;
        iArr3[resourceFrom2.ordinal()] = 2;
        iArr3[resourceFrom3.ordinal()] = 3;
        iArr3[resourceFrom4.ordinal()] = 4;
    }
}
