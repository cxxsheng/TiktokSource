package com.bytedance.android.livesdk.config;

import X.C464401kd;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.livesdk.config.LinkTypeUtils;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class LinkTypeUtils {
    public static final LinkTypeUtils INSTANCE = new LinkTypeUtils();

    public final HashMap<Integer, Integer> getDefaultLinkType() {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(1, 1);
        map.put(2, 2);
        return map;
    }

    public final HashMap<Integer, Integer> getDefaultUseLinkType() {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(1, 1);
        map.put(2, 2);
        return map;
    }

    public final Integer getLinkMode(int i, int i2) {
        C464401kd c464401kd = new SSettingKey<HashMap<Integer, Integer>>() { // from class: X.01kd
            {
                new TypeToken<Map<Integer, ? extends Integer>>() { // from class: X.01kc
                }.getType();
                LinkTypeUtils.INSTANCE.getDefaultUseLinkType();
            }
        };
        Integer num = c464401kd.getValue().get(Integer.valueOf(i2));
        if (num != null && num.intValue() == 1) {
            return new SSettingKey<HashMap<Integer, Integer>>() { // from class: X.01kb
                {
                    new TypeToken<Map<Integer, ? extends Integer>>() { // from class: X.01ka
                    }.getType();
                    LinkTypeUtils.INSTANCE.getDefaultLinkType();
                }
            }.getValue().get(Integer.valueOf(i2));
        }
        Integer num2 = c464401kd.getValue().get(Integer.valueOf(i2));
        if (num2 != null && num2.intValue() == 2) {
            return LiveInfraPluginProperties.LIVE_INTERACT_REMENBER_LINK_TYPE.LIZ().get(Integer.valueOf(i2));
        }
        return Integer.valueOf(i);
    }
}
