package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.picker.params.TitleLeftRenderState;

/* renamed from: X.0UIQ, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TitleLeftRenderState.values().length];
        try {
            iArr[TitleLeftRenderState.LEFT_EMPTY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pic.ri.top5.PickerTitleUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
