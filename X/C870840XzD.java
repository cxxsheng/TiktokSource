package X;

import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoAiDesc;
import com.ss.android.ugc.aweme.feed.model.search.VideoNoteItem;
import com.ss.android.ugc.aweme.feed.model.search.VideoNotesV2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0XzD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870840XzD {
    public static final boolean LIZ(Aweme aweme) {
        String desc;
        SearchExtraStruct searchExtraStruct;
        VideoAiDesc videoAiDesc;
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (videoAiDesc = searchExtraStruct.getVideoAiDesc()) != null) {
            desc = videoAiDesc.getDesc();
        } else {
            desc = null;
        }
        return AwemeRawAdExtensions.LJIIZILJ(desc);
    }

    public static final boolean LIZIZ(Aweme aweme) {
        Boolean boolValueOf;
        SearchExtraStruct searchExtraStruct;
        VideoNotesV2 videoNotesV2;
        List<VideoNoteItem> notes;
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (videoNotesV2 = searchExtraStruct.getVideoNotesV2()) != null && (notes = videoNotesV2.getNotes()) != null) {
            boolean z = false;
            if (!(notes instanceof Collection) || !notes.isEmpty()) {
                Iterator<T> it = notes.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (AwemeRawAdExtensions.LJIIZILJ(((VideoNoteItem) it.next()).getDescForSearch())) {
                        z = true;
                        break;
                    }
                }
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        return NullableExtensionsKt.LIZ(boolValueOf);
    }
}
