package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.GetFileInfoEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1BvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public /* synthetic */ class C2224721BvX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GetFileInfoEntity.FileType.values().length];
        try {
            iArr[GetFileInfoEntity.FileType.FILE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.CommandGetFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GetFileInfoEntity.FileType.DIR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.ba.fil.ha.CommandGetFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
