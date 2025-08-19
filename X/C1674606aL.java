package X;

import com.bytedance.android.live.room.util.AudienceViewInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.06aL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1674606aL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AudienceViewInfo.values().length];
        try {
            iArr[AudienceViewInfo.TTLIVE_VIEW_AUDIENCE_LIST_ITEM_NEW_STYLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.uti.AudienceViewInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudienceViewInfo.TTLIVE_VIEW_AUDIENCE_LIST_ITEM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.r.uti.AudienceViewInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudienceViewInfo.TTLIVE_LAYOUT_DOUYIN_LOADING_VIEW.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.r.uti.AudienceViewInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
