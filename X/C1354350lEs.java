package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.repository.api.CommonDataState;

/* renamed from: X.0lEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1354350lEs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommonDataState.values().length];
        try {
            iArr[CommonDataState.NOT_DOWNLOAD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.generic.v.pag.hol.GenericEffectViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommonDataState.DOWNLOAD_FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.generic.v.pag.hol.GenericEffectViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommonDataState.UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.st.generic.v.pag.hol.GenericEffectViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommonDataState.DOWNLOAD_SUCCESS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.st.generic.v.pag.hol.GenericEffectViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommonDataState.DOWNLOADING.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.st.generic.v.pag.hol.GenericEffectViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
