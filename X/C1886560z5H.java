package X;

import com.bytedance.android.ec.core.imagex.tmplConv.ECImageXUrlEditorImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0z5H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1886560z5H {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ECImageXUrlEditorImpl.TmplParamType.values().length];
        try {
            iArr[ECImageXUrlEditorImpl.TmplParamType.QUALITY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ima2.tmp1.ECImageXUrlEditorImpl$ECImageXTmplEditableParam$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
