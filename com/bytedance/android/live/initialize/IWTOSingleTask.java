package com.bytedance.android.live.initialize;

import java.util.List;

/* loaded from: classes6.dex */
public interface IWTOSingleTask extends IWTOTask {

    /* loaded from: classes47.dex */
    public static final class DefaultImpls {
        public static boolean cancelable(IWTOSingleTask iWTOSingleTask) {
            return true;
        }

        public static boolean isEffective(IWTOSingleTask iWTOSingleTask) {
            return true;
        }
    }

    List<Integer> taskDependencies();
}
