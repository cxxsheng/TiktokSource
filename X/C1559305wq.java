package X;

import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.05wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1559305wq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ILiveRoomControllerProvider.ProviderSource.values().length];
        try {
            iArr[ILiveRoomControllerProvider.ProviderSource.PREVIEW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.ECLiveRoomProviderV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
