package X;

import com.bytedance.android.ec.window.base.common.taskgraph.context.NodeType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1G3S, reason: invalid class name */
/* loaded from: classes47.dex */
public /* synthetic */ class C1G3S {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NodeType.values().length];
        try {
            iArr[NodeType.SOURCE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.com.tas34.con5.pro13.im.DotGenerator$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NodeType.SINK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.wi.ba.com.tas34.con5.pro13.im.DotGenerator$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NodeType.NORMAL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.e.wi.ba.com.tas34.con5.pro13.im.DotGenerator$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NodeType.LINK.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.e.wi.ba.com.tas34.con5.pro13.im.DotGenerator$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NodeType.COLLECTOR.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.e.wi.ba.com.tas34.con5.pro13.im.DotGenerator$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
