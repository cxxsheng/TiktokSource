package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.tag.template.constant.TemplateTagElementType;

/* renamed from: X.14Fd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20275814Fd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TemplateTagElementType.values().length];
        try {
            iArr[TemplateTagElementType.TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.tag.tem.v.TemplateTagViewFactory$produceTemplateStaticTag$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TemplateTagElementType.MULTI_TEXTS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.tag.tem.v.TemplateTagViewFactory$produceTemplateStaticTag$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TemplateTagElementType.IMAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.tag.tem.v.TemplateTagViewFactory$produceTemplateStaticTag$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TemplateTagElementType.MULTI_IMAGES.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.tag.tem.v.TemplateTagViewFactory$produceTemplateStaticTag$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
