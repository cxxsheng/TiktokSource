package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;

/* renamed from: X.0YAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public /* synthetic */ class C874070YAo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NormalAnchorInfo.ComponentType.values().length];
        try {
            iArr[NormalAnchorInfo.ComponentType.ICON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.an.PoiEcomStrongAnchorContentModule$PoiEcomStrongAnchorContentPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NormalAnchorInfo.ComponentType.ARROW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.mod.an.PoiEcomStrongAnchorContentModule$PoiEcomStrongAnchorContentPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NormalAnchorInfo.ComponentType.TEXT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ba.mod.an.PoiEcomStrongAnchorContentModule$PoiEcomStrongAnchorContentPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NormalAnchorInfo.ComponentType.TAG.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ba.mod.an.PoiEcomStrongAnchorContentModule$PoiEcomStrongAnchorContentPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NormalAnchorInfo.ComponentType.SPLIT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ba.mod.an.PoiEcomStrongAnchorContentModule$PoiEcomStrongAnchorContentPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
