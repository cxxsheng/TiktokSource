package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.preview.internal.main.MaterialAndPreviewCombiner;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0MBO, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0MBO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MaterialAndPreviewCombiner.State.values().length];
        try {
            iArr[MaterialAndPreviewCombiner.State.MATERIAL_LIST_SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.med4.pre2.in.mai.MaterialAndPreviewCombiner$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MaterialAndPreviewCombiner.State.HIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.med4.pre2.in.mai.MaterialAndPreviewCombiner$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
