package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;

/* renamed from: X.0G6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C414280G6d {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveDataWrapper.STATUS.values().length];
        try {
            iArr[LiveDataWrapper.STATUS.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.pa.fav3.FavoriteGenericEffectViewModel$2$1$panelWrapper$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveDataWrapper.STATUS.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.ef.pa.fav3.FavoriteGenericEffectViewModel$2$1$panelWrapper$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveDataWrapper.STATUS.SUCCESS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.ef.pa.fav3.FavoriteGenericEffectViewModel$2$1$panelWrapper$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
