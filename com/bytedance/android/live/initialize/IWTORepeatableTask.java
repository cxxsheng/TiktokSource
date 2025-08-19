package com.bytedance.android.live.initialize;

/* loaded from: classes37.dex */
public interface IWTORepeatableTask extends IWTOTask {

    public static final class DefaultImpls {
        public static boolean cancelable(IWTORepeatableTask iWTORepeatableTask) {
            return true;
        }

        public static boolean isEffective(IWTORepeatableTask iWTORepeatableTask) {
            return true;
        }
    }

    WTOSceneType taskSceneType();

    WTOThreadWorkType taskThreadWorkType();
}
