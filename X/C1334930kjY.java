package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.trends.adapter.TrendsDetailRVAdapter;

/* renamed from: X.0kjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1334930kjY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TrendsDetailRVAdapter.Type.values().length];
        try {
            iArr[TrendsDetailRVAdapter.Type.ITEM_TYPE_HEADER_TRENDS_TITLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.ada.TrendsDetailRVAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrendsDetailRVAdapter.Type.ITEM_TYPE_MUSIC_CARD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.tre.ada.TrendsDetailRVAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrendsDetailRVAdapter.Type.ITEM_TYPE_MATERIALS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.tre.ada.TrendsDetailRVAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrendsDetailRVAdapter.Type.ITEM_TYPE_FOOTER.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.tre.ada.TrendsDetailRVAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
