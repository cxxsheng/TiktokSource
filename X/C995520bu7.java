package X;

import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bu7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995520bu7 extends ILynxClientDelegate.Base {
    public final NearbyC2BulletCard a;
    public Integer b;
    public NearbyC2FmpManager c;

    public C995520bu7(NearbyC2BulletCard nearbyC2BulletCard) {
        Intrinsics.checkNotNullParameter(nearbyC2BulletCard, "nearbyC2BulletCard");
        this.a = nearbyC2BulletCard;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onPageStart(IKitViewService iKitViewService, String str) {
        super.onPageStart(iKitViewService, str);
        this.a.n = true;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        Long l;
        Map<Integer, Long> map3;
        int iIntValue;
        long jLongValue;
        super.onTimingUpdate(map, map2, str);
        Long l2 = null;
        if (map2 != null) {
            l = map2.get("draw_end");
        } else {
            l = null;
        }
        if (l instanceof Long) {
            l2 = l;
        }
        NearbyC2FmpManager nearbyC2FmpManager = this.c;
        if (nearbyC2FmpManager != null && (map3 = nearbyC2FmpManager.LJJL) != null) {
            Integer num = this.b;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
            map3.put(numValueOf, Long.valueOf(jLongValue));
        }
    }
}
