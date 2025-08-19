package com.byted.cast.sdk.utils;

import android.os.Build;

/* loaded from: classes49.dex */
public class CompatibleManager {
    public static final String[] MODEL_LIST_FC_MODE_NEED_UPDATE_IN_TORCH = {"GT-I9260"};
    public static final String[] MODEL_LIST_UNSUPPORTED_TORCH = {"GT-I9260"};
    public STATE mIsNeedUpdateFCModeWithTorch;
    public STATE mIsSupportTorch;

    public static class CompatibleManagerHolder {
        public static final CompatibleManager instance = new CompatibleManager();
    }

    public enum STATE {
        UNKNOWN,
        YES,
        NO
    }

    public static CompatibleManager getInstance() {
        return CompatibleManagerHolder.instance;
    }

    public CompatibleManager() {
        STATE state = STATE.UNKNOWN;
        this.mIsNeedUpdateFCModeWithTorch = state;
        this.mIsSupportTorch = state;
    }

    private STATE _isNeedUpdateFCModeWithTorch() {
        for (String str : MODEL_LIST_FC_MODE_NEED_UPDATE_IN_TORCH) {
            if (str.equalsIgnoreCase(Build.MODEL)) {
                return STATE.YES;
            }
        }
        return STATE.NO;
    }

    private STATE _isSupportTorch() {
        for (String str : MODEL_LIST_UNSUPPORTED_TORCH) {
            if (str.equalsIgnoreCase(Build.MODEL)) {
                return STATE.NO;
            }
        }
        return STATE.YES;
    }

    public boolean isNeedUpdateFCModeWithTorch() {
        if (this.mIsNeedUpdateFCModeWithTorch == STATE.UNKNOWN) {
            this.mIsNeedUpdateFCModeWithTorch = _isNeedUpdateFCModeWithTorch();
        }
        if (this.mIsNeedUpdateFCModeWithTorch == STATE.YES) {
            return true;
        }
        return false;
    }

    public boolean isSupportTorch() {
        if (this.mIsSupportTorch == STATE.UNKNOWN) {
            this.mIsSupportTorch = _isSupportTorch();
        }
        if (this.mIsSupportTorch == STATE.YES) {
            return true;
        }
        return false;
    }
}
