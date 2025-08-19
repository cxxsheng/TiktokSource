package X;

import com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.177G, reason: invalid class name */
/* loaded from: classes39.dex */
public /* synthetic */ class C177G {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchSourceFlag.values().length];
        try {
            iArr[SearchSourceFlag.INVITE_LINKING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.di.vie.MultiLinkRivalsSearchViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
