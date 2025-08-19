package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetFeedItemType;

/* renamed from: X.18Q5, reason: invalid class name */
/* loaded from: classes40.dex */
public /* synthetic */ class C18Q5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NetFeedItemType.values().length];
        try {
            iArr[NetFeedItemType.TRACK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.idl3.med.NetFeedItemExtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
