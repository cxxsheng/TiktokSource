package X;

import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.services.composer.edit.EditorInstanceCompat;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.EditorInstance;
import com.ss.ugc.aweme.music.Music;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L8T, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L8T {
    public static final EditorInstanceCompat LIZJ(EditorInstance editorInstance) {
        Intrinsics.checkNotNullParameter(editorInstance, "<this>");
        EditorInstanceCompat editorInstanceCompat = new EditorInstanceCompat();
        editorInstanceCompat.setResource(editorInstance.getResource());
        editorInstanceCompat.setRichText(editorInstance.getRichText());
        editorInstanceCompat.setFilterConfig(editorInstance.getFilterConfig());
        editorInstanceCompat.setStickerConfig(editorInstance.getStickerConfig());
        editorInstanceCompat.setCanvasConfig(editorInstance.getCanvasConfig());
        return editorInstanceCompat;
    }

    public static final void LIZIZ(Intent intent, EditorComposer composer) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        String musicId;
        Float start;
        Boolean boolIsMute;
        Boolean boolIsEnable;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(composer, "composer");
        Parcelable parcelableExtra = intent.getParcelableExtra("challenge_center");
        String musicId2 = null;
        if (parcelableExtra == null) {
            parcelableExtra = new ChallengeCenter(new ArrayList(), new HashMap());
            intent.putExtra("challenge_center", parcelableExtra);
        }
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null && aVMusic.challenge != null) {
            ((ChallengeCenter) parcelableExtra).offerChallenges(IChallengeCenter.Type.EFFECT, IChallengeCenter.Status.SHOOT, CollectionsKt__CollectionsJVMKt.listOf(aVMusic.challenge));
        }
        Music music = composer.getMusic();
        if (music != null && (boolIsEnable = music.isEnable()) != null) {
            zBooleanValue = boolIsEnable.booleanValue();
        } else {
            zBooleanValue = true;
        }
        intent.putExtra("is_music_enable", zBooleanValue);
        Music music2 = composer.getMusic();
        if (music2 != null && (boolIsMute = music2.isMute()) != null) {
            zBooleanValue2 = boolIsMute.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        intent.putExtra("is_music_muted", zBooleanValue2);
        Music music3 = composer.getMusic();
        if (music3 != null && Intrinsics.areEqual(music3.isImageBeat(), Boolean.TRUE)) {
            intent.putExtra("is_image_beat", true);
        }
        Music music4 = composer.getMusic();
        if (music4 != null && Intrinsics.areEqual(music4.getLoop(), Boolean.TRUE)) {
            EditMusicModel editMusicModelLJIIJJI = C702560RaN.LJIIJJI(intent);
            editMusicModelLJIIJJI.setEnableMusicLoop(true);
            C702560RaN.LJJIFFI(intent, editMusicModelLJIIJJI);
        }
        Music music5 = composer.getMusic();
        if (music5 != null && (start = music5.getStart()) != null) {
            intent.putExtra("music_start", start.floatValue());
        }
        Music music6 = composer.getMusic();
        if (music6 != null && Intrinsics.areEqual(music6.getPostDownload(), Boolean.TRUE)) {
            Music music7 = composer.getMusic();
            if (music7 != null) {
                musicId = music7.getMusicId();
            } else {
                musicId = null;
            }
            if (!TextUtils.isEmpty(musicId)) {
                intent.putExtra("extra_async_load_music", true);
                Music music8 = composer.getMusic();
                if (music8 != null) {
                    musicId2 = music8.getMusicId();
                }
                intent.putExtra("extra_async_load_music_id", musicId2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x02be, code lost:
    
        r10 = r17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009c A[LOOP:1: B:18:0x0096->B:20:0x009c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x033a  */
    /* JADX WARN: Type inference failed for: r0v113, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r26v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0289 -> B:87:0x02be). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x02ac -> B:86:0x02ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x0325 -> B:11:0x0067). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(android.app.Activity r20, android.content.Intent r21, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r22, com.ss.ugc.aweme.EditorComposer r23, com.ss.ugc.aweme.creation.DataConfig r24, java.lang.String r25, kotlin.coroutines.Continuation r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0L8T.LIZ(android.app.Activity, android.content.Intent, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer, com.ss.ugc.aweme.EditorComposer, com.ss.ugc.aweme.creation.DataConfig, java.lang.String, kotlin.coroutines.Continuation, boolean):java.lang.Object");
    }
}
