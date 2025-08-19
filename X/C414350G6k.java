package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;

/* renamed from: X.0G6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C414350G6k {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveDataWrapper.STATUS.values().length];
        try {
            iArr[LiveDataWrapper.STATUS.ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.scenes.ADVEditorEffectPanelScene$initObserver$12$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveDataWrapper.STATUS.LOADING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.adv.v2.scenes.ADVEditorEffectPanelScene$initObserver$12$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
