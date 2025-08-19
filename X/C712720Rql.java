package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Rql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C712720Rql {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NLEResType.values().length];
        try {
            iArr[NLEResType.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext3.inf.InfiniGenericTemplateExtractor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLEResType.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.ext3.inf.InfiniGenericTemplateExtractor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
