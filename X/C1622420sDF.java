package X;

import com.bytedance.android.livesdk.arch.state.source.TbRecordState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0sDF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1622420sDF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TbRecordState.Action.values().length];
        try {
            iArr[TbRecordState.Action.OfferWaitingRecord.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.arc.plu.ha.Unfold2MorePanelPluginHandler$onRegister$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TbRecordState.Action.RemoveWaitingRecord.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.arc.plu.ha.Unfold2MorePanelPluginHandler$onRegister$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
