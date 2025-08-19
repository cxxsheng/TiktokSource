package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.struct.NearbyUnderTakeBubbleStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bs2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994230bs2 implements InterfaceC994300bs9 {
    public static C994230bs2 LIZJ;
    public final NearbyUnderTakeBubbleStruct LIZ;
    public final NearbyPageType LIZIZ;

    @Override // X.InterfaceC994300bs9
    public final void LIZ() {
        Integer triggerType = this.LIZ.getTriggerType();
        if (triggerType == null || 3 != triggerType.intValue() || !C980830bWQ.LIZJ(this.LIZIZ)) {
            return;
        }
        try {
            NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = (NearbyGeneralBubbleStruct) C09E0.LIZ().fromJson(this.LIZ.getBubbleStruct(), NearbyGeneralBubbleStruct.class);
            Intrinsics.checkNotNull(nearbyGeneralBubbleStruct);
            C979490bUG.LIZ(new C994240bs3(nearbyGeneralBubbleStruct), this.LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.un.ha.nea168", "h", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C994230bs2(NearbyUnderTakeBubbleStruct nearbyUnderTakeBubbleStruct, NearbyPageType nearbyPageType) {
        this.LIZ = nearbyUnderTakeBubbleStruct;
        this.LIZIZ = nearbyPageType;
    }
}
