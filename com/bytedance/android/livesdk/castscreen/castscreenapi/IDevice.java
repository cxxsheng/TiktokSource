package com.bytedance.android.livesdk.castscreen.castscreenapi;

/* loaded from: classes34.dex */
public interface IDevice {

    /* renamed from: com.bytedance.android.livesdk.castscreen.castscreenapi.IDevice$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int $default$getPort(IDevice iDevice) {
            return 0;
        }

        public static String $default$protocol(IDevice iDevice) {
            return "lelink";
        }

        public static String $default$sdkName(IDevice iDevice) {
            return "LeBo";
        }
    }

    boolean equalsDevice(IDevice iDevice);

    String getIp();

    String getName();

    int getPort();

    boolean isSelected();

    boolean isValid();

    String protocol();

    String sdkName();

    void setSelected(boolean z);
}
