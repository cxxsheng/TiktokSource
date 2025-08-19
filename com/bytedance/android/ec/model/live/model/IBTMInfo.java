package com.bytedance.android.ec.model.live.model;

/* loaded from: classes7.dex */
public interface IBTMInfo {
    String get3DBtm(Integer num);

    String getAddCartBtm(Integer num);

    String getButtonBtm(Integer num);

    String getGivenProductBtm(Integer num);

    String getItemBtm(Integer num);

    String getMatchingBtm(Integer num);

    String getPlayBackBtm(Integer num);

    String getSimpleSkuBtm(Integer num);

    String getStepperBtm(Integer num);

    public static final class DefaultImpls {
        public static /* synthetic */ String get3DBtm$default(IBTMInfo iBTMInfo, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    num = null;
                }
                return iBTMInfo.get3DBtm(num);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get3DBtm");
        }

        public static /* synthetic */ String getAddCartBtm$default(IBTMInfo iBTMInfo, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    num = null;
                }
                return iBTMInfo.getAddCartBtm(num);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAddCartBtm");
        }

        public static /* synthetic */ String getButtonBtm$default(IBTMInfo iBTMInfo, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    num = null;
                }
                return iBTMInfo.getButtonBtm(num);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getButtonBtm");
        }

        public static /* synthetic */ String getGivenProductBtm$default(IBTMInfo iBTMInfo, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    num = null;
                }
                return iBTMInfo.getGivenProductBtm(num);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGivenProductBtm");
        }

        public static /* synthetic */ String getItemBtm$default(IBTMInfo iBTMInfo, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    num = null;
                }
                return iBTMInfo.getItemBtm(num);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getItemBtm");
        }

        public static /* synthetic */ String getMatchingBtm$default(IBTMInfo iBTMInfo, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    num = null;
                }
                return iBTMInfo.getMatchingBtm(num);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMatchingBtm");
        }

        public static /* synthetic */ String getPlayBackBtm$default(IBTMInfo iBTMInfo, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    num = null;
                }
                return iBTMInfo.getPlayBackBtm(num);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPlayBackBtm");
        }

        public static /* synthetic */ String getSimpleSkuBtm$default(IBTMInfo iBTMInfo, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    num = null;
                }
                return iBTMInfo.getSimpleSkuBtm(num);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSimpleSkuBtm");
        }

        public static /* synthetic */ String getStepperBtm$default(IBTMInfo iBTMInfo, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    num = null;
                }
                return iBTMInfo.getStepperBtm(num);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStepperBtm");
        }
    }
}
