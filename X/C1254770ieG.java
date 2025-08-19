package X;

import com.bytedance.timon.scenecontext.api.SceneInfoType;

/* renamed from: X.0ieG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1254770ieG {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[SceneInfoType.values().length];
        LIZ = iArr;
        SceneInfoType sceneInfoType = SceneInfoType.view;
        iArr[sceneInfoType.ordinal()] = 1;
        SceneInfoType sceneInfoType2 = SceneInfoType.dialog;
        iArr[sceneInfoType2.ordinal()] = 2;
        SceneInfoType sceneInfoType3 = SceneInfoType.popupWindow;
        iArr[sceneInfoType3.ordinal()] = 3;
        int[] iArr2 = new int[SceneInfoType.values().length];
        LIZIZ = iArr2;
        iArr2[sceneInfoType.ordinal()] = 1;
        iArr2[SceneInfoType.fragment.ordinal()] = 2;
        iArr2[SceneInfoType.activity.ordinal()] = 3;
        iArr2[sceneInfoType2.ordinal()] = 4;
        iArr2[sceneInfoType3.ordinal()] = 5;
        int[] iArr3 = new int[SceneInfoType.values().length];
        LIZJ = iArr3;
        iArr3[sceneInfoType.ordinal()] = 1;
    }
}
