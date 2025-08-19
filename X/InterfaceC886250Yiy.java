package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.0Yiy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC886250Yiy {
    int LJIIZILJ();

    SearchResultParam LJJ();

    void LLLIIL();

    Aweme getAwemeInfo();

    @Deprecated(message = "not stable", replaceWith = @ReplaceWith(expression = "getRecommendPosition", imports = {}))
    int getLayoutPosition();

    boolean isAttached();
}
