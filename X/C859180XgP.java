package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.newprivacylist.PrivacyListFooterViewHolder;

/* renamed from: X.0XgP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C859180XgP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PrivacyListFooterViewHolder.ConfigViewType.values().length];
        try {
            iArr[PrivacyListFooterViewHolder.ConfigViewType.Empty.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.new57.PrivacyListFooterViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PrivacyListFooterViewHolder.ConfigViewType.Error.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.new57.PrivacyListFooterViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
