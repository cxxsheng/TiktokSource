package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezlist.ext.ui.loading.EzLoadingFooterViewHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0XgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C859170XgO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EzLoadingFooterViewHolder.ConfigViewType.values().length];
        try {
            iArr[EzLoadingFooterViewHolder.ConfigViewType.Empty.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ezl.ext2.ui.loa5.EzLoadingFooterViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EzLoadingFooterViewHolder.ConfigViewType.Error.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.ezl.ext2.ui.loa5.EzLoadingFooterViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
