package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.MusicChangeRecordDurationOpt;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S9V, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S9V {
    public static final boolean LIZIZ(int i, AVMusic aVMusic) {
        if (i > 60000 && aVMusic != null && aVMusic.isPgc()) {
            if (MusicChangeRecordDurationOpt.LIZ()) {
                if (aVMusic.videoDuration <= 60000) {
                    return false;
                }
            } else {
                if (aVMusic.videoDuration >= 60000) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public static final boolean LIZJ(int i, AVMusic aVMusic) {
        if (aVMusic != null && aVMusic.getPresenterDuration() < i - 1000 && LIZIZ(i, aVMusic)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZ(ObjectContainer objectContainer, AVMusic aVMusic, int i) {
        Intrinsics.checkNotNullParameter(objectContainer, "<this>");
        if (aVMusic == null) {
            return false;
        }
        EditMusicViewModel editMusicViewModel = (EditMusicViewModel) objectContainer.LJIILIIL(null, EditMusicViewModel.class);
        if (!LIZIZ(i, aVMusic) || (editMusicViewModel != null && editMusicViewModel.c)) {
            return false;
        }
        return true;
    }
}
