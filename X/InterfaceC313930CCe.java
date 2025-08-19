package X;

import android.content.Context;
import com.bytedance.android.livesdk.message.linker.LinkmicInfoWithRtcInfoData;

/* renamed from: X.0CCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC313930CCe extends InterfaceC314030CCo {
    public static final C313880CBz LJIIJ = C313880CBz.LIZ;

    void LLLLZLLIL(int i, LinkmicInfoWithRtcInfoData linkmicInfoWithRtcInfoData);

    InterfaceC639450Ovs c();

    void d1(String str, int i, int i2, String str2);

    void finishAudioTalk();

    int getSelfSilenceType();

    void switchScene(int i, int i2, int i3, String str);

    void switchVoiceSceneWithCheck(Context context, String str);
}
