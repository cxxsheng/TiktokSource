package X;

import com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.16gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public /* synthetic */ class C20882416gt {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IPkAudienceLoadService.LoadType.values().length];
        try {
            iArr[IPkAudienceLoadService.LoadType.MessageLoad.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mon.PkEnterRoomTracer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IPkAudienceLoadService.LoadType.RoomSyncLoad.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rev.im.mon.PkEnterRoomTracer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IPkAudienceLoadService.LoadType.SEILoad.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.rev.im.mon.PkEnterRoomTracer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
