package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagCommonModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType;

/* renamed from: X.0McK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public /* synthetic */ class C576370McK {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[TagCommonModel.Type.values().length];
        try {
            iArr[TagCommonModel.Type.NewClub.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.StateHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TagCommonModel.Type.PurseClub.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.StateHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TagCommonModel.Type.EcomSubscribe.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.StateHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TagCommonModel.Type.LiveSubscribe.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.StateHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[SireCellType.values().length];
        try {
            iArr2[SireCellType.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.StateHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[SireCellType.TEXT.ordinal()] = 2;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.StateHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[SireCellType.TEXT_FOLD.ordinal()] = 3;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.StateHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[SireCellType.INVALID.ordinal()] = 4;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.StateHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[SireCellType.SHARE_MERGE_TEXT.ordinal()] = 5;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.StateHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[SireCellType.EXTERNAL_REF_MATE_APPLY.ordinal()] = 6;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.StateHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
