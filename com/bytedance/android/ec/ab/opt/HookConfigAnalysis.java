package com.bytedance.android.ec.ab.opt;

import java.util.List;
import java.util.Map;
import me.ele.lancet.base.Origin;

/* loaded from: classes.dex */
public class HookConfigAnalysis {
    public void transferToConfig(Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        OptSettingManager.transferToConfig(map, map2, map3);
        Origin.callVoid();
    }

    public void getFromConfig(String str, int i, List<String> list, List<String> list2, List<String> list3) {
        Origin.callVoid();
        OptSettingManager.getFromConfig(str, i, list, list2, list3);
    }
}
