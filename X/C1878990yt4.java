package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yt4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878990yt4 {
    public final List<InterfaceC1879000yt5> LIZ = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1879000yt5() { // from class: X.0yt3
        @Override // X.InterfaceC1879000yt5
        public final C1878960yt1 LIZ(C1878960yt1 c1878960yt1) {
            try {
                String str = c1878960yt1.LIZ + '_' + c1878960yt1.LIZJ + '_' + c1878960yt1.LIZLLL;
                if (EComABUtils.getArsEventMapList().contains(str)) {
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c1878960yt1.LIZ = str;
                    return c1878960yt1;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.act5.int108.eve26", "int", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return c1878960yt1;
        }
    });
}
