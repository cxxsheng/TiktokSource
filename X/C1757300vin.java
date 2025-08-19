package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger;

/* renamed from: X.0vin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1757300vin {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ShareContactRequestTrigger.TriggerSource.values().length];
        try {
            iArr[ShareContactRequestTrigger.TriggerSource.ShareAction.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.sharelist.fet1.ShareContactRequestTrigger$tryRefreshRelationList$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
