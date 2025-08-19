package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.ItemChangeType;

/* renamed from: X.0MQO, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0MQO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ItemChangeType.values().length];
        try {
            iArr[ItemChangeType.ITEM_CHANGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pic.ri.lis.con4.PickerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ItemChangeType.NOTIFY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.pic.ri.lis.con4.PickerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
