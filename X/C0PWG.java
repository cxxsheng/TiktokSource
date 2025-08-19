package X;

import com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0PWG, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0PWG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AbsKtvControlWidget.WidgetType.values().length];
        try {
            iArr[AbsKtvControlWidget.WidgetType.KTV_AUDIO_ROOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.KtvService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
