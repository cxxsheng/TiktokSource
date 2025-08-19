package X;

import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.normal.PadChannelNormalSection;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.10B7, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10B7 {
    public static final Map<String, PadChannelNormalSection> LIZ = new LinkedHashMap();
    public static final Map<String, PadChannelMultiRowGridSection> LIZIZ = new LinkedHashMap();

    public static boolean LIZ(int i) {
        if (i != PadChannelSectionType.FEED.getType() && i != PadChannelSectionType.HIGHLIGHT_FEED.getType() && i != PadChannelSectionType.FILTER.getType()) {
            return false;
        }
        return true;
    }
}
