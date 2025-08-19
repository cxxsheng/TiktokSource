package X;

import android.content.Context;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.impl.common.MarkdownConfigManager;
import com.larus.business.markdown.impl.markwon.MarkwonStruct;
import io.noties.markwon.Prop;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Et5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299641Et5 {
    public static final Prop<Integer> LIZ = new Prop<>("max_content_width");
    public static final Prop<CharSequence> LIZIZ = new Prop<>("md-reuse-char-sequence");
    public static final Prop<Map<?, ?>> LIZJ = new Prop<>("md-payload");

    public static final MarkwonStruct LIZ(Context context, MarkdownConfigManager markdownConfigManager, Integer num, CustomMarkDownInfo customMarkDownInfo, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(markdownConfigManager, "markdownConfigManager");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        return new MarkwonStruct(context, markdownConfigManager, false, customMarkDownInfo, num, map);
    }

    public static final MarkwonStruct LIZIZ(Context context, MarkdownConfigManager markdownConfigManager, Integer num, CustomMarkDownInfo customMarkDownInfo, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(markdownConfigManager, "markdownConfigManager");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        return new MarkwonStruct(context, markdownConfigManager, true, customMarkDownInfo, num, map);
    }
}
