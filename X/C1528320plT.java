package X;

import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Scene;

/* renamed from: X.0plT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final /* synthetic */ class C1528320plT {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[ResourceFrom.values().length];
        LIZ = iArr;
        iArr[ResourceFrom.GECKO.ordinal()] = 1;
        iArr[ResourceFrom.CDN.ordinal()] = 2;
        iArr[ResourceFrom.BUILTIN.ordinal()] = 3;
        int[] iArr2 = new int[Scene.values().length];
        LIZIZ = iArr2;
        iArr2[Scene.WEB_MAIN_DOCUMENT.ordinal()] = 1;
        iArr2[Scene.WEB_CHILD_RESOURCE.ordinal()] = 2;
        iArr2[Scene.LYNX_FONT.ordinal()] = 3;
    }
}
