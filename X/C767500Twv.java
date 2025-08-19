package X;

import com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer;

/* renamed from: X.0Twv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C767500Twv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[INLEMultiEditorPlayer.LoopMode.values().length];
        iArr[INLEMultiEditorPlayer.LoopMode.LOOP_NONE.ordinal()] = 1;
        iArr[INLEMultiEditorPlayer.LoopMode.LOOP_SINGLE.ordinal()] = 2;
        iArr[INLEMultiEditorPlayer.LoopMode.LOOP_ALL.ordinal()] = 3;
        iArr[INLEMultiEditorPlayer.LoopMode.LOOP_NONE_AND_PLAY_ONE.ordinal()] = 4;
        LIZ = iArr;
    }
}
