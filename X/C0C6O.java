package X;

import com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateSubtitleType;
import kotlin.Pair;

/* renamed from: X.0C6O, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0C6O {
    void Oa(String str);

    void Ye(IAudioSubtitleContent iAudioSubtitleContent, UpdateSubtitleType updateSubtitleType, InterfaceC316000CKd interfaceC316000CKd);

    void anchorAudioSubtitleSwitchSetting(boolean z, String str, InterfaceC316000CKd interfaceC316000CKd);

    void guestAudioSubtitleSwitchSetting(boolean z);

    boolean isRecording();

    void ne(Pair<Float, Float> pair);

    void r3();
}
