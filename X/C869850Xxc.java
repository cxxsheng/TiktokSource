package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.visualsearch.container.vh.viewholder.VisualSearchBaseStaggerQuickViewHolder;

/* renamed from: X.0Xxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public /* synthetic */ class C869850Xxc {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VisualSearchBaseStaggerQuickViewHolder.BtmArea.values().length];
        try {
            iArr[VisualSearchBaseStaggerQuickViewHolder.BtmArea.CARD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.con.vh.vie.VisualSearchBaseStaggerQuickViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VisualSearchBaseStaggerQuickViewHolder.BtmArea.AVATAR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis1.con.vh.vie.VisualSearchBaseStaggerQuickViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VisualSearchBaseStaggerQuickViewHolder.BtmArea.DIGG.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.vis1.con.vh.vie.VisualSearchBaseStaggerQuickViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
