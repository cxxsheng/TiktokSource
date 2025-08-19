package X;

import com.ss.android.ugc.aweme.memories.data.model.MemoriesThemeVideoComposeInfo;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.ComposerClipInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756910Tfq {
    public static MemoriesThemeVideoComposeInfo LIZ(LocalThemeVideoFileInfo localThemeVideoFileInfo, InfiniComposer composer) {
        AVMusic preparedMusic;
        Intrinsics.checkNotNullParameter(localThemeVideoFileInfo, "<this>");
        Intrinsics.checkNotNullParameter(composer, "composer");
        List<PackComposer> packs = composer.getPacks();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = packs.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((PackComposer) it.next()).getClips());
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(ComposerClipInfo.Companion.toComposerClipInfo((ClipComposer) it2.next()));
        }
        Audio audio = composer.getAudio();
        if (audio != null) {
            preparedMusic = audio.getPreparedMusic();
        } else {
            preparedMusic = null;
        }
        return new MemoriesThemeVideoComposeInfo(localThemeVideoFileInfo, arrayList2, preparedMusic);
    }
}
