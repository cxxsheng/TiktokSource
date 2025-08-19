package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.text.NativeTextTemplateModel;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mJ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395410mJ6 {
    public static List<GenericTemplate> LIZ;
    public static final HashMap<String, NativeTextTemplateModel> LIZIZ = new HashMap<>();
    public static final int LIZJ = 18;
    public static final int LIZLLL = 140;

    public static String LIZIZ(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.length() == 0) {
            return data;
        }
        List listLines = StringsKt__StringsKt.lines(data);
        int size = listLines.size();
        int i = LIZJ;
        if (size > i) {
            data = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.take(listLines, i), "\n", null, null, 0, null, null, 62, null);
        }
        int length = data.length();
        int i2 = LIZLLL;
        if (length > i2) {
            String strSubstring = data.substring(0, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstring);
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return data;
    }

    public static boolean LIZ(String text, String id) {
        String text2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(id, "id");
        HashMap<String, NativeTextTemplateModel> map = LIZIZ;
        if (map.containsKey(id)) {
            NativeTextTemplateModel nativeTextTemplateModel = map.get(id);
            if (nativeTextTemplateModel != null) {
                text2 = nativeTextTemplateModel.getText();
            } else {
                text2 = null;
            }
            return Intrinsics.areEqual(text2, text);
        }
        return false;
    }
}
