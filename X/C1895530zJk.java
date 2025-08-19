package X;

import com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.OpenLiveVideoTalkFragmentNew;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0zJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1895530zJk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OpenLiveVideoTalkFragmentNew.LayoutType.values().length];
        try {
            iArr[OpenLiveVideoTalkFragmentNew.LayoutType.BigWindow.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.di.fra.OpenLiveVideoTalkFragmentNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OpenLiveVideoTalkFragmentNew.LayoutType.Dynamic.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.int3.aud14.di.fra.OpenLiveVideoTalkFragmentNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
