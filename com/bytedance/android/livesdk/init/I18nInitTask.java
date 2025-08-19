package com.bytedance.android.livesdk.init;

import X.C2361391HPa;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@Task(businessInfo = "WTO_I18nInitTask", value = 1)
/* loaded from: classes25.dex */
public class I18nInitTask extends AbsTask {
    @Override // com.bytedance.android.live.core.launch.AbsTask
    public List<Integer> preTasks() {
        return Arrays.asList(4);
    }

    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        if (!LiveFlavorUtils.isDouyin) {
            C2361391HPa.LIZIZ().LIZLLL(Locale.CHINA);
        }
    }
}
