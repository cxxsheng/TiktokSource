package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.model.BottomListItemType;

/* renamed from: X.0TeR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C756040TeR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BottomListItemType.values().length];
        try {
            iArr[BottomListItemType.SAVE_CURRENT_ITEM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.quicksave.InfiniQuickSaveComponent$showMultiPacksDownloadDialog$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BottomListItemType.SAVE_SELECT_PART_MATERIAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.quicksave.InfiniQuickSaveComponent$showMultiPacksDownloadDialog$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BottomListItemType.SAVE_ALL_PART_MATERIAL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.quicksave.InfiniQuickSaveComponent$showMultiPacksDownloadDialog$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
