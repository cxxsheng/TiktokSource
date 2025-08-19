package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;

/* renamed from: X.0e56, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1079210e56 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LongPressPanelClickEvent.values().length];
        try {
            iArr[LongPressPanelClickEvent.ON_DIALOG_SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.flo.car.ph.pl.LongPressPresenter$onLongPress$dialogConfig$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressPanelClickEvent.DISMISS_DIALOG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.ph.de.flo.car.ph.pl.LongPressPresenter$onLongPress$dialogConfig$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
