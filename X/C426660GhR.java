package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;

/* renamed from: X.0GhR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C426660GhR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AwemeDraft.BgType.values().length];
        LIZ = iArr;
        try {
            iArr[AwemeDraft.BgType.all.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.ada.vie.AwemeDraftViewHolder$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AwemeDraft.BgType.half.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.dra.dra4.ada.vie.AwemeDraftViewHolder$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AwemeDraft.BgType.none.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.dra.dra4.ada.vie.AwemeDraftViewHolder$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
