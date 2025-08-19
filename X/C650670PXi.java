package X;

import com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0PXi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C650670PXi {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AbsKtvControlWidget.WidgetType.values().length];
        try {
            iArr[AbsKtvControlWidget.WidgetType.KTV_AUDIENCE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.descriptors.KtvControlWidgetDescriptor$createKtvControlWidget$widgetLoader$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AbsKtvControlWidget.WidgetType.KTV_ANCHOR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ui.fra1.descriptors.KtvControlWidgetDescriptor$createKtvControlWidget$widgetLoader$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AbsKtvControlWidget.WidgetType.KTV_COMPONENT_V2_UI_WIDGET.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.ui.fra1.descriptors.KtvControlWidgetDescriptor$createKtvControlWidget$widgetLoader$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AbsKtvControlWidget.WidgetType.CHORUS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.ch.ui.fra1.descriptors.KtvControlWidgetDescriptor$createKtvControlWidget$widgetLoader$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AbsKtvControlWidget.WidgetType.MULTI_CHORUS.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.ch.ui.fra1.descriptors.KtvControlWidgetDescriptor$createKtvControlWidget$widgetLoader$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AbsKtvControlWidget.WidgetType.KTV_COMPONENT_V2_AUDIENCE_LOGIC.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.ch.ui.fra1.descriptors.KtvControlWidgetDescriptor$createKtvControlWidget$widgetLoader$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AbsKtvControlWidget.WidgetType.KTV_COMPONENT_V2_ANCHOR_LOGIC.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.li.ch.ui.fra1.descriptors.KtvControlWidgetDescriptor$createKtvControlWidget$widgetLoader$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
