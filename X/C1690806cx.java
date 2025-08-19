package X;

import com.bytedance.android.live.componentsmarket.impl.components.title.model.BaseTitleViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.06cx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1690806cx {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BaseTitleViewModel.ComponentsType.values().length];
        try {
            iArr[BaseTitleViewModel.ComponentsType.IS_MEDIA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.com47.im.com7.tit1.mo.BaseTitleViewModel$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BaseTitleViewModel.ComponentsType.IS_VS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.com47.im.com7.tit1.mo.BaseTitleViewModel$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
