package X;

import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nlemediajava.constant.NodeChangeType;

/* renamed from: X.0eW5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1095940eW5 {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[NodeChangeType.values().length];
        iArr[NodeChangeType.CHANGE_TYPE_ADD.ordinal()] = 1;
        iArr[NodeChangeType.CHANGE_TYPE_UPDATE.ordinal()] = 2;
        iArr[NodeChangeType.CHANGE_TYPE_DELETE.ordinal()] = 3;
        LIZ = iArr;
        int[] iArr2 = new int[NLETrackType.values().length];
        iArr2[NLETrackType.AUDIO.ordinal()] = 1;
        iArr2[NLETrackType.VIDEO.ordinal()] = 2;
        LIZIZ = iArr2;
    }
}
