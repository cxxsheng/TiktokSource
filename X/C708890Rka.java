package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.ugc.aweme.creative.MusicClipData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708890Rka implements InterfaceC545290LKa {
    public final InfiniAudioModel LIZ;

    public C708890Rka(InfiniAudioModel audioData) {
        Intrinsics.checkNotNullParameter(audioData, "audioData");
        this.LIZ = audioData;
    }

    @Override // X.InterfaceC545290LKa
    public final void LIZ(Intent intent, InfiniComposer infiniComposer) {
        Audio audio;
        Audio audio2;
        MusicClipData bgmClipRange;
        EditMusicModel editMusicModel;
        Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
        if (intent != null) {
            if (infiniComposer.getAudio() == null) {
                infiniComposer.audio(new Audio());
            }
            Serializable serializableExtra = intent.getSerializableExtra("extra_edit_music_model");
            if ((serializableExtra instanceof EditMusicModel) && (editMusicModel = (EditMusicModel) serializableExtra) != null) {
                this.LIZ.restoreFromDraft(editMusicModel);
                Audio audio3 = infiniComposer.getAudio();
                if (audio3 != null) {
                    audio3.setEnableLoop(editMusicModel.getEnableMusicLoop());
                }
            }
            if (intent.hasExtra("is_music_enable")) {
                this.LIZ.setMusicEnable(intent.getBooleanExtra("is_music_enable", true));
            }
            if (intent.hasExtra("is_music_muted")) {
                this.LIZ.setMuted(intent.getBooleanExtra("is_music_muted", true));
            }
            if (intent.hasExtra("music_start") && (bgmClipRange = this.LIZ.getMusicModel().getBgmClipRange()) != null) {
                bgmClipRange.setStart(intent.getFloatExtra("music_start", 0.0f));
            }
            String stringExtra = intent.getStringExtra("extra_async_load_music_id");
            if (stringExtra != null && (audio2 = infiniComposer.getAudio()) != null) {
                audio2.setAutoLoadMusicId(stringExtra);
            }
            if (C701690RXo.LJ().LIZ != null && (audio = infiniComposer.getAudio()) != null) {
                audio.setPreparedMusic(C701690RXo.LJ().LIZ);
            }
        }
    }
}
