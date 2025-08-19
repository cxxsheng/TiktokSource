package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MementoExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS13S1110000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0L89, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L89 {
    public static final String LJ(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public static final boolean LIZJ(ArrayList<Memento> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        if (arrayList.size() != 1) {
            return false;
        }
        Memento memento = arrayList.get(0);
        Intrinsics.checkNotNullExpressionValue(memento, "get(...)");
        if (MementoExtKt.isVideo(memento)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(ArrayList<Memento> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator<Memento> it = arrayList.iterator();
            while (it.hasNext()) {
                if (MementoExtKt.isVideo(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean LIZLLL(ArrayList<Memento> arrayList) {
        Aweme playerAweme;
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        if (arrayList.size() == 1) {
            Memento memento = (Memento) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            if (memento != null) {
                playerAweme = memento.getPlayerAweme();
            } else {
                playerAweme = null;
            }
            if (playerAweme instanceof LocalThemeVideoMemoryAweme) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final VideoComposer LIZ(String creationId, boolean z, ArrayList mementos) {
        Intrinsics.checkNotNullParameter(mementos, "mementos");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (LIZJ(mementos)) {
            Object obj = mementos.get(0);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Memento memento = (Memento) obj;
            Intrinsics.checkNotNullParameter(memento, "memento");
            return VideoComposerDslKt.videoComposer(new ALambdaS13S1110000_12(memento, creationId, z, 5));
        }
        if (LIZIZ(mementos)) {
            return VideoComposerDslKt.videoComposer(new ALambdaS13S1110000_12(creationId, (String) z, (boolean) mementos, (ArrayList<Memento>) 4));
        }
        return VideoComposerDslKt.videoComposer(new ALambdaS13S1110000_12(creationId, (String) z, (boolean) mementos, (ArrayList<Memento>) 6));
    }
}
