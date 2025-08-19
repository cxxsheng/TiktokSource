package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.playlet.profiletab.viewholder.PlayletTabListItemViewHolder;

/* renamed from: X.0u6B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1694920u6B {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlayletTabListItemViewHolder.MaskType.values().length];
        try {
            iArr[PlayletTabListItemViewHolder.MaskType.JUSTPLAY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.profiletab.vie.PlayletTabListItemViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayletTabListItemViewHolder.MaskType.LASTPLAY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla2.profiletab.vie.PlayletTabListItemViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayletTabListItemViewHolder.MaskType.NOTHING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pla2.profiletab.vie.PlayletTabListItemViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
