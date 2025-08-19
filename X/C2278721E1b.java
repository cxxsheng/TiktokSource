package X;

import com.bytedance.android.format.model.FormatLivePlayInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2278721E1b {
    public static final boolean LIZIZ(FormatLivePlayInfo.TextData textData) {
        if (textData == null) {
            return true;
        }
        String word = textData.getWord();
        if ((word == null || word.length() <= 0) && !LIZ(textData)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZ(FormatLivePlayInfo.TextData textData) {
        List<FormatLivePlayInfo.WordTimestamp> wordAlignment;
        Intrinsics.checkNotNullParameter(textData, "<this>");
        String audioUrl = textData.getAudioUrl();
        if (audioUrl == null || audioUrl.length() <= 0 || (wordAlignment = textData.getWordAlignment()) == null || !(!wordAlignment.isEmpty())) {
            return false;
        }
        return true;
    }
}
