package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.nunki.impl.param.v2.NunkiStrategyParam;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.13pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20172813pj {
    public static final Map<String, InterfaceC20172213pd> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        linkedHashMap.put("nunki_group_quick_v2", new InterfaceC20172213pd() { // from class: X.13pt
            @Override // X.InterfaceC20172213pd
            public final NunkiStrategyParam LIZ() {
                NunkiStrategyParam nunkiStrategyParam = C20172913pk.LIZ;
                return (NunkiStrategyParam) ABManager.getInstance().getValueSafely(true, "nunki_group_quick_v2", 31744, NunkiStrategyParam.class, C20172913pk.LIZ);
            }
        });
        linkedHashMap.put("nunki_group_anchor_v2", new InterfaceC20172213pd() { // from class: X.13pp
            @Override // X.InterfaceC20172213pd
            public final NunkiStrategyParam LIZ() {
                NunkiStrategyParam nunkiStrategyParam = C20173013pl.LIZ;
                return (NunkiStrategyParam) ABManager.getInstance().getValueSafely(true, "nunki_group_anchor_v2", 31744, NunkiStrategyParam.class, C20173013pl.LIZ);
            }
        });
        linkedHashMap.put("nunki_group_setting_response_v2", new InterfaceC20172213pd() { // from class: X.13pi
            @Override // X.InterfaceC20172213pd
            public final NunkiStrategyParam LIZ() {
                NunkiStrategyParam nunkiStrategyParam = C20172613ph.LIZ;
                return (NunkiStrategyParam) ABManager.getInstance().getValueSafely(true, "nunki_group_setting_response_v2", 31744, NunkiStrategyParam.class, C20172613ph.LIZ);
            }
        });
        linkedHashMap.put("setting_response_delay_v2", new InterfaceC20172213pd() { // from class: X.13pg
            @Override // X.InterfaceC20172213pd
            public final NunkiStrategyParam LIZ() {
                NunkiStrategyParam nunkiStrategyParam = C20172413pf.LIZ;
                return (NunkiStrategyParam) ABManager.getInstance().getValueSafely(true, "setting_response_delay_v2", 31744, NunkiStrategyParam.class, C20172413pf.LIZ);
            }
        });
        linkedHashMap.put("nunki_group_degrade_v2", new InterfaceC20172213pd() { // from class: X.13pr
            @Override // X.InterfaceC20172213pd
            public final NunkiStrategyParam LIZ() {
                NunkiStrategyParam nunkiStrategyParam = C20173213pn.LIZ;
                return (NunkiStrategyParam) ABManager.getInstance().getValueSafely(true, "nunki_group_degrade_v2", 31744, NunkiStrategyParam.class, C20173213pn.LIZ);
            }
        });
        linkedHashMap.put("nunki_group_async_v2", new InterfaceC20172213pd() { // from class: X.13pq
            @Override // X.InterfaceC20172213pd
            public final NunkiStrategyParam LIZ() {
                NunkiStrategyParam nunkiStrategyParam = C20173113pm.LIZ;
                return (NunkiStrategyParam) ABManager.getInstance().getValueSafely(true, "nunki_group_async_v2", 31744, NunkiStrategyParam.class, C20173113pm.LIZ);
            }
        });
        linkedHashMap.put("nunki_group_delay_5000_v2", new InterfaceC20172213pd() { // from class: X.13ps
            @Override // X.InterfaceC20172213pd
            public final NunkiStrategyParam LIZ() {
                NunkiStrategyParam nunkiStrategyParam = C20173313po.LIZ;
                return (NunkiStrategyParam) ABManager.getInstance().getValueSafely(true, "nunki_group_delay_5000_v2", 31744, NunkiStrategyParam.class, C20173313po.LIZ);
            }
        });
    }
}
