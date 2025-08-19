package X;

import com.bytedance.ies.nle.editor_jni.NLECanvasType;
import com.bytedance.ies.nle.editor_jni.NLEHSLColorType;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nlemediajava.constant.NodeChangeType;

/* renamed from: X.0eW6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1095950eW6 {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;
    public static final /* synthetic */ int[] LIZLLL;

    static {
        int[] iArr = new int[NLETrackType.values().length];
        iArr[NLETrackType.AUDIO.ordinal()] = 1;
        iArr[NLETrackType.MV.ordinal()] = 2;
        iArr[NLETrackType.VIDEO.ordinal()] = 3;
        iArr[NLETrackType.EFFECT.ordinal()] = 4;
        iArr[NLETrackType.FILTER.ordinal()] = 5;
        LIZ = iArr;
        int[] iArr2 = new int[NLECanvasType.values().length];
        iArr2[NLECanvasType.COLOR.ordinal()] = 1;
        iArr2[NLECanvasType.GRADIENT_COLOR.ordinal()] = 2;
        iArr2[NLECanvasType.IMAGE.ordinal()] = 3;
        iArr2[NLECanvasType.VIDEO_FRAME.ordinal()] = 4;
        LIZIZ = iArr2;
        int[] iArr3 = new int[NLEHSLColorType.values().length];
        iArr3[NLEHSLColorType.RED.ordinal()] = 1;
        iArr3[NLEHSLColorType.ORANGE.ordinal()] = 2;
        iArr3[NLEHSLColorType.YELLOW.ordinal()] = 3;
        iArr3[NLEHSLColorType.GREEN.ordinal()] = 4;
        iArr3[NLEHSLColorType.CYAN.ordinal()] = 5;
        iArr3[NLEHSLColorType.BLUE.ordinal()] = 6;
        iArr3[NLEHSLColorType.PURPLE.ordinal()] = 7;
        iArr3[NLEHSLColorType.MAGENTA.ordinal()] = 8;
        LIZJ = iArr3;
        int[] iArr4 = new int[NodeChangeType.values().length];
        iArr4[NodeChangeType.CHANGE_TYPE_ADD.ordinal()] = 1;
        iArr4[NodeChangeType.CHANGE_TYPE_DELETE.ordinal()] = 2;
        iArr4[NodeChangeType.CHANGE_TYPE_UPDATE.ordinal()] = 3;
        LIZLLL = iArr4;
    }
}
