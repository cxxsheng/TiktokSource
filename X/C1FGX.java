package X;

import java.util.List;

/* renamed from: X.1FGX, reason: invalid class name */
/* loaded from: classes47.dex */
public interface C1FGX {
    List<String> getAudioPathList();

    String getAudioText();

    int getAudioTrackDuration();

    String getAudioTrackFilePath();

    int getAudioTrackIndex();

    int getEndTime();

    boolean getHasReadTextAudio();

    String getNleAudioTrackUuid();

    List<String> getReadTextList();

    String getSpeakerID();

    int getStartTime();

    String getTemplateBindTTSId();

    String getTemplateOriginalSlotId();

    List<String> getTtsChallenges();

    String getVoiceEffectId();

    boolean isSelfTone();

    void setAudioText(String str);

    void setAudioTrackDuration(int i);

    void setAudioTrackFilePath(String str);

    void setAudioTrackIndex(int i);

    void setHasReadTextAudio(boolean z);

    void setNleAudioTrackUuid(String str);

    void setSelectTabName(String str);

    void setSelfTone(boolean z);

    void setSpeakerID(String str);

    void setTtsChallenges(List<String> list);

    void setVoiceEffectId(String str);
}
