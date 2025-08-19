package X;

import com.bytedance.android.xr.xrsdk_api.model.XrExternalUserInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrParticipantFeature;

/* renamed from: X.0xDB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1814580xDB {
    XrParticipantFeature getEnableConfigMap();

    XrExternalUserInfo getExternalUserDisPlayInfo();

    Integer getPType();

    Integer getParticipantType();

    long getUserImUid();

    String getUserSecUid();

    Integer getUserStatus();

    String getVoipSessionId();

    boolean isAccepted();

    boolean isCameraOff();

    boolean isHost();

    boolean isMicOff();

    boolean isOnTheCall();

    boolean isRecording();
}
