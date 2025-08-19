package X;

import com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.177F, reason: invalid class name */
/* loaded from: classes39.dex */
public /* synthetic */ class C177F {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchSourceFlag.values().length];
        try {
            iArr[SearchSourceFlag.INVITE_LINKING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.di.vie.PKRivalsRankViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchSourceFlag.MAIN_LINK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rev.im.pk.di.vie.PKRivalsRankViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
