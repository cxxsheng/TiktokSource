package X;

import com.bytedance.android.livesdk.interactivity.service.messagelist.IMessageListManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0r6E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1579630r6E {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMessageListManager.MessageChangeType.values().length];
        try {
            iArr[IMessageListManager.MessageChangeType.INIT_LIST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.messagelist.MessageListViewDelegate$subscribeMessageChangeEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMessageListManager.MessageChangeType.INSERT_BOTTOM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.se.messagelist.MessageListViewDelegate$subscribeMessageChangeEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMessageListManager.MessageChangeType.INSERT_ITEM.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.int.se.messagelist.MessageListViewDelegate$subscribeMessageChangeEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMessageListManager.MessageChangeType.RELOAD_ALL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.int.se.messagelist.MessageListViewDelegate$subscribeMessageChangeEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMessageListManager.MessageChangeType.REMOVE_RANGE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.int.se.messagelist.MessageListViewDelegate$subscribeMessageChangeEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
