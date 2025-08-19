package X;

import android.content.Context;
import com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.hybridSetting.entity.CheckFilter;
import com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig;
import com.bytedance.android.monitorV2.hybridSetting.entity.SwitchConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1GWO, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GWO implements IHybridSettingManager {
    public static volatile C1GWO LJFF;
    public BidInfo LIZ;
    public SwitchConfig LIZIZ;
    public Map<String, Integer> LIZJ;
    public Set<String> LIZLLL;
    public CheckFilter LJ;

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final int getDuration() {
        return 0;
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final HybridSettingInitConfig getInitConfig() {
        return null;
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final long getSettingId() {
        return 0L;
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final long getUpdateTime() {
        return 0L;
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final void init(Context context, boolean z) {
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final void loopUpdate() {
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final void parseSettings() {
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final void updateForDuration(int i) {
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final List<C2338481GYx> getRexList() {
        return new ArrayList();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final Map<String, Integer> getAllEventSample() {
        if (this.LIZJ == null) {
            this.LIZJ = new HashMap();
        }
        return this.LIZJ;
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final BidInfo getBidInfo() {
        if (this.LIZ == null) {
            this.LIZ = new BidInfo();
        }
        return this.LIZ;
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final CheckFilter getCheckFilter() {
        if (this.LJ == null) {
            this.LJ = new CheckFilter();
        }
        return this.LJ;
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final Set<String> getHostWhiteSet() {
        if (this.LIZLLL == null) {
            this.LIZLLL = new HashSet();
        }
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final SwitchConfig getSwitch() {
        if (this.LIZIZ == null) {
            this.LIZIZ = new SwitchConfig();
        }
        return this.LIZIZ;
    }
}
