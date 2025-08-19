package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ffn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400160Ffn {
    public static final String LIZ(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ent_preload_key_");
        EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
        String str2 = "";
        if (entertainmentProductStruct == null || (str = entertainmentProductStruct.productIdStr) == null) {
            str = "";
        }
        sb.append(str);
        sb.append('_');
        String aid = aweme.getAid();
        if (aid != null) {
            str2 = aid;
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}
