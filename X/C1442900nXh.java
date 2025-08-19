package X;

import com.bytedance.android.live.broadcast.api.model.component.ComponentConfig;
import com.bytedance.android.live.broadcast.api.model.component.ComponentDescription;
import com.bytedance.android.live.broadcast.api.model.component.LiveTopicComponent;
import java.util.Map;

/* renamed from: X.0nXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442900nXh implements InterfaceC1443210nYC {
    public final String LIZ;
    public final LiveTopicComponent LIZIZ;
    public final Map<Integer, ComponentConfig> LIZJ;

    @Override // X.InterfaceC1443210nYC
    public final boolean LIZ(int i) {
        LiveTopicComponent liveTopicComponent;
        ComponentConfig componentConfig;
        Map<String, ComponentDescription> map;
        ComponentDescription componentDescription;
        Integer num;
        Map<Integer, ComponentConfig> map2 = this.LIZJ;
        if ((map2 != null && (componentConfig = map2.get(Integer.valueOf(i))) != null && (map = componentConfig.componentDescMap) != null && (componentDescription = map.get(this.LIZ)) != null && (num = componentDescription.needHide) != null && num.intValue() == 1) || (liveTopicComponent = this.LIZIZ) == null || !liveTopicComponent.isValidTopic()) {
            return true;
        }
        return false;
    }

    public C1442900nXh(String str, LiveTopicComponent liveTopicComponent, Map<Integer, ComponentConfig> map) {
        this.LIZ = str;
        this.LIZIZ = liveTopicComponent;
        this.LIZJ = map;
    }
}
