package com.bytedance.android.livehostapi.business.castscreen.bean;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public interface ILiveCastSourceUIDevice {
    JSONObject commonParams();

    String deviceName();

    String firstProtocol();

    String getDLNAVendorName();

    Object getRawDevice();

    String getSinkOSVersion();

    String ip();

    boolean isBDLinkDevice();

    boolean isBdleSupport4K();

    boolean isBdleSupportAutoResolution();

    boolean isCloudDevice();

    boolean isHisenseDLNADevice();

    boolean isSupportBdleCustomizedService();

    boolean isSupportLaunchXsgDLNADevice();

    boolean isSupportStretch();

    int port();

    String protocols();

    int sinkOSVersionCompareTo(String str);

    boolean supportDanmaku();

    boolean supportLive();

    void updateBDLink4KConfig(boolean z);

    void updateLiveDeviceProtocols();

    /* renamed from: com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice$-CC, reason: invalid class name */
    /* loaded from: classes44.dex */
    public final /* synthetic */ class CC {
        public static boolean $default$isBdleSupport4K(ILiveCastSourceUIDevice iLiveCastSourceUIDevice) {
            return false;
        }

        public static boolean $default$isBdleSupportAutoResolution(ILiveCastSourceUIDevice iLiveCastSourceUIDevice) {
            return false;
        }

        public static boolean $default$isSupportBdleCustomizedService(ILiveCastSourceUIDevice iLiveCastSourceUIDevice) {
            return false;
        }

        public static boolean $default$isSupportStretch(ILiveCastSourceUIDevice iLiveCastSourceUIDevice) {
            return false;
        }

        public static String $default$firstProtocol(ILiveCastSourceUIDevice iLiveCastSourceUIDevice) {
            String str = (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) iLiveCastSourceUIDevice.protocols(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
            if (str == null) {
                return "";
            }
            return str;
        }
    }
}
