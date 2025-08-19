package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.mob.copytask.infiniclipscopytask.CopyTaskResCode;

/* renamed from: X.0TVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C752100TVl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CopyTaskResCode.values().length];
        try {
            iArr[CopyTaskResCode.CheckFileExistError.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.mob.cop.CopyShootClipsToDraftTask$runJob$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CopyTaskResCode.HasNotEnoughSpace.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.mob.cop.CopyShootClipsToDraftTask$runJob$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CopyTaskResCode.AllFileHasInTargetDic.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.mob.cop.CopyShootClipsToDraftTask$runJob$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CopyTaskResCode.CopyFileFailed.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.mob.cop.CopyShootClipsToDraftTask$runJob$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CopyTaskResCode.TaskCanceled.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.inf.mob.cop.CopyShootClipsToDraftTask$runJob$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
