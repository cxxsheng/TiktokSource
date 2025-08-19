package com.bytedance.android.ec.core.utils;

import android.content.Context;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import kotlin.jvm.JvmStatic;

/* loaded from: classes50.dex */
public final class SharedUtils {
    public static int DEEPFEED_PRODUCT_FIRST_CARD_HEIGHT;
    public static int INFEED_PRODUCT_FIRST_CARD_HEIGHT;
    public static int NINE_TENTHS_SCREEN_HEIGHT;
    public static int PORTFOLIO_BASE_WIDTH;
    public static int PREFERRED_DIALOG_HEIGHT;
    public static int PREFERRED_DIALOG_HEIGHT_EIGHTY;
    public static int SCREEN_HEIGHT;
    public static int SCREEN_WIDTH;
    public static int SCREEN_WIDTH_WITH_PADDING;
    public static int SCREEN_WIDTH_WITH_PADDING_40;
    public static boolean baichuanSDKInit;
    public static boolean collectsModified;
    public static final Companion Companion = new Companion();
    public static long roomId = -1;
    public static boolean firstInitSDK = true;

    public static final boolean getBaichuanSDKInit() {
        return Companion.getBaichuanSDKInit();
    }

    public static final boolean getFirstInitSDK() {
        return Companion.getFirstInitSDK();
    }

    @JvmStatic
    public static final int getHeightByPercent(Integer num, int i) {
        return Companion.getHeightByPercent(num, i);
    }

    public static final void setBaichuanSDKInit(boolean z) {
        Companion.setBaichuanSDKInit(z);
    }

    public static final void setFirstInitSDK(boolean z) {
        Companion.setFirstInitSDK(z);
    }

    @JvmStatic
    public static final void setScreenWidth(Context context) {
        Companion.setScreenWidth(context);
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getBaichuanSDKInit$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getFirstInitSDK$annotations() {
        }

        public final boolean getBaichuanSDKInit() {
            return SharedUtils.baichuanSDKInit;
        }

        public final boolean getFirstInitSDK() {
            return SharedUtils.firstInitSDK;
        }

        private final Context getApplicationContext() {
            return ECAppInfoService.INSTANCE.getApplicationContext();
        }

        public final int getDEEPFEED_PRODUCT_FIRST_CARD_HEIGHT() {
            if (SharedUtils.DEEPFEED_PRODUCT_FIRST_CARD_HEIGHT == 0) {
                setScreenWidth(getApplicationContext());
            }
            return SharedUtils.DEEPFEED_PRODUCT_FIRST_CARD_HEIGHT;
        }

        public final int getINFEED_PRODUCT_FIRST_CARD_HEIGHT() {
            if (SharedUtils.INFEED_PRODUCT_FIRST_CARD_HEIGHT == 0) {
                setScreenWidth(getApplicationContext());
            }
            return SharedUtils.INFEED_PRODUCT_FIRST_CARD_HEIGHT;
        }

        public final int getNINE_TENTHS_SCREEN_HEIGHT() {
            if (SharedUtils.NINE_TENTHS_SCREEN_HEIGHT == 0) {
                setScreenWidth(getApplicationContext());
            }
            return SharedUtils.NINE_TENTHS_SCREEN_HEIGHT;
        }

        public final int getPORTFOLIO_BASE_WIDTH() {
            if (SharedUtils.PORTFOLIO_BASE_WIDTH == 0) {
                setScreenWidth(getApplicationContext());
            }
            return SharedUtils.PORTFOLIO_BASE_WIDTH;
        }

        public final int getPREFERRED_DIALOG_HEIGHT() {
            if (SharedUtils.PREFERRED_DIALOG_HEIGHT == 0) {
                setScreenWidth(getApplicationContext());
            }
            return SharedUtils.PREFERRED_DIALOG_HEIGHT;
        }

        public final int getPREFERRED_DIALOG_HEIGHT_EIGHTY() {
            if (SharedUtils.PREFERRED_DIALOG_HEIGHT_EIGHTY == 0) {
                setScreenWidth(getApplicationContext());
            }
            return SharedUtils.PREFERRED_DIALOG_HEIGHT_EIGHTY;
        }

        public final int getSCREEN_HEIGHT() {
            if (SharedUtils.SCREEN_HEIGHT == 0) {
                setScreenWidth(getApplicationContext());
            }
            return SharedUtils.SCREEN_HEIGHT;
        }

        public final int getSCREEN_WIDTH() {
            if (SharedUtils.SCREEN_WIDTH == 0) {
                setScreenWidth(getApplicationContext());
            }
            return SharedUtils.SCREEN_WIDTH;
        }

        public final void setBaichuanSDKInit(boolean z) {
            SharedUtils.baichuanSDKInit = z;
        }

        public final void setDEEPFEED_PRODUCT_FIRST_CARD_HEIGHT(int i) {
            SharedUtils.DEEPFEED_PRODUCT_FIRST_CARD_HEIGHT = i;
        }

        public final void setFirstInitSDK(boolean z) {
            SharedUtils.firstInitSDK = z;
        }

        public final void setINFEED_PRODUCT_FIRST_CARD_HEIGHT(int i) {
            SharedUtils.INFEED_PRODUCT_FIRST_CARD_HEIGHT = i;
        }

        public final void setNINE_TENTHS_SCREEN_HEIGHT(int i) {
            SharedUtils.NINE_TENTHS_SCREEN_HEIGHT = i;
        }

        public final void setPORTFOLIO_BASE_WIDTH(int i) {
            SharedUtils.PORTFOLIO_BASE_WIDTH = i;
        }

        public final void setPREFERRED_DIALOG_HEIGHT(int i) {
            SharedUtils.PREFERRED_DIALOG_HEIGHT = i;
        }

        public final void setPREFERRED_DIALOG_HEIGHT_EIGHTY(int i) {
            SharedUtils.PREFERRED_DIALOG_HEIGHT_EIGHTY = i;
        }

        public final void setSCREEN_HEIGHT(int i) {
            SharedUtils.SCREEN_HEIGHT = i;
        }

        public final void setSCREEN_WIDTH(int i) {
            SharedUtils.SCREEN_WIDTH = i;
        }

        @JvmStatic
        public final void setScreenWidth(Context context) {
            int screenWidth;
            if (context == null || (screenWidth = com.bytedance.common.utility.UIUtils.getScreenWidth(context)) == 0) {
                return;
            }
            setSCREEN_WIDTH(screenWidth);
            setSCREEN_HEIGHT(ScreenUtils.getScreenHeight(context));
            SharedUtils.SCREEN_WIDTH_WITH_PADDING = getSCREEN_WIDTH() - ((int) com.bytedance.common.utility.UIUtils.dip2Px(context, 32.0f));
            SharedUtils.SCREEN_WIDTH_WITH_PADDING_40 = getSCREEN_WIDTH() - ((int) com.bytedance.common.utility.UIUtils.dip2Px(context, 40.0f));
            setPORTFOLIO_BASE_WIDTH((getSCREEN_WIDTH() - ((int) com.bytedance.common.utility.UIUtils.dip2Px(context, 44.0f))) / 2);
            setPREFERRED_DIALOG_HEIGHT((int) (ScreenUtils.getScreenHeight(context) * 0.73d));
            setPREFERRED_DIALOG_HEIGHT_EIGHTY((int) (ScreenUtils.getScreenHeight(context) * 0.8d));
            setNINE_TENTHS_SCREEN_HEIGHT((int) (ScreenUtils.getScreenHeight(context) * 0.9d));
            setINFEED_PRODUCT_FIRST_CARD_HEIGHT((int) (ScreenUtils.getScreenHeight(context) * 0.89d));
            setDEEPFEED_PRODUCT_FIRST_CARD_HEIGHT((int) (ScreenUtils.getScreenHeight(context) * 0.86d));
        }

        @JvmStatic
        public final int getHeightByPercent(Integer num, int i) {
            if (num != null && num.intValue() > 0 && getSCREEN_HEIGHT() > 0) {
                return (int) (getSCREEN_HEIGHT() * (num.intValue() / 100.0f));
            }
            return i;
        }
    }
}
