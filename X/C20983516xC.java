package X;

import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.16xC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public /* synthetic */ class C20983516xC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PkAutoMatchManager.AutoMatchRequestSource.values().length];
        try {
            iArr[PkAutoMatchManager.AutoMatchRequestSource.FromSeasonRank.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.vm.linkout.PkAutoMatchManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
