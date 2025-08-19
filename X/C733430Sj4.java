package X;

import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733430Sj4 implements C1FGX {
    public final /* synthetic */ TextTemplateStickerModel a;

    @Override // X.C1FGX
    public final List<String> getAudioPathList() {
        return this.a.getAudioPathList();
    }

    @Override // X.C1FGX
    public final String getAudioText() {
        return this.a.getAudioText();
    }

    @Override // X.C1FGX
    public final int getAudioTrackDuration() {
        return this.a.getAudioTrackDuration();
    }

    @Override // X.C1FGX
    public final String getAudioTrackFilePath() {
        return this.a.getAudioTrackFilePath();
    }

    @Override // X.C1FGX
    public final int getAudioTrackIndex() {
        return this.a.getAudioTrackIndex();
    }

    @Override // X.C1FGX
    public final int getEndTime() {
        return this.a.getEndTime();
    }

    @Override // X.C1FGX
    public final boolean getHasReadTextAudio() {
        return this.a.getHasReadTextAudio();
    }

    @Override // X.C1FGX
    public final String getNleAudioTrackUuid() {
        return this.a.getNleAudioTrackUuid();
    }

    @Override // X.C1FGX
    public final List<String> getReadTextList() {
        return this.a.getReadTextList();
    }

    @Override // X.C1FGX
    public final String getSpeakerID() {
        return this.a.getSpeakerID();
    }

    @Override // X.C1FGX
    public final int getStartTime() {
        return this.a.getStartTime();
    }

    @Override // X.C1FGX
    public final String getTemplateBindTTSId() {
        return this.a.getTemplateTTSBindId();
    }

    @Override // X.C1FGX
    public final String getTemplateOriginalSlotId() {
        return this.a.getTemplateOriginalSlotId();
    }

    @Override // X.C1FGX
    public final List<String> getTtsChallenges() {
        return this.a.getTtsChallenges();
    }

    @Override // X.C1FGX
    public final String getVoiceEffectId() {
        return this.a.getVoiceEffectId();
    }

    @Override // X.C1FGX
    public final boolean isSelfTone() {
        return this.a.isSelfTone();
    }

    public C733430Sj4(TextTemplateStickerModel textTemplateStickerModel) {
        this.a = textTemplateStickerModel;
    }

    @Override // X.C1FGX
    public final void setAudioText(String str) {
        this.a.setAudioText(str);
    }

    @Override // X.C1FGX
    public final void setAudioTrackDuration(int i) {
        this.a.setAudioTrackDuration(i);
    }

    @Override // X.C1FGX
    public final void setAudioTrackFilePath(String str) {
        this.a.setAudioTrackFilePath(str);
    }

    @Override // X.C1FGX
    public final void setAudioTrackIndex(int i) {
        this.a.setAudioTrackIndex(-1);
    }

    @Override // X.C1FGX
    public final void setHasReadTextAudio(boolean z) {
        this.a.setHasReadTextAudio(z);
    }

    @Override // X.C1FGX
    public final void setSelfTone(boolean z) {
        this.a.setSelfTone(z);
    }

    @Override // X.C1FGX
    public final void setSpeakerID(String str) {
        this.a.setSpeakerID(str);
    }

    @Override // X.C1FGX
    public final void setTtsChallenges(List<String> list) {
        this.a.setTtsChallenges(list);
    }

    @Override // X.C1FGX
    public final void setVoiceEffectId(String str) {
        this.a.setVoiceEffectId(str);
    }

    @Override // X.C1FGX
    public final void setNleAudioTrackUuid(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.setNleAudioTrackUuid(value);
    }

    @Override // X.C1FGX
    public final void setSelectTabName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.setSelectTabName(value);
    }
}
