package X;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.annie.scheme.convert.HybridTypeNew;
import com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.PageType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538310q1a {
    public static final /* synthetic */ int LIZ = 0;

    public static HybridTypeNew LIZIZ(Uri uri) {
        String queryParameter = uri.getQueryParameter("hybrid_type");
        if (queryParameter != null) {
            if (Intrinsics.areEqual("lynx", queryParameter)) {
                return HybridTypeNew.Lynx;
            }
            return HybridTypeNew.H5;
        }
        if (Intrinsics.areEqual("webcast_lynxview", uri.getHost())) {
            return HybridTypeNew.Lynx;
        }
        return HybridTypeNew.H5;
    }

    @JvmStatic
    public static final CardParamVoNew LIZ(Uri uri, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1538530q1w c1538530q1w = new C1538530q1w(uri.getQueryParameter("url"), uri, bundle, LIZIZ(uri), null);
        CardParamVoNew cardParamVoNew = new CardParamVoNew(PageType.CARD, false, "", false, false, false, false, null, false, false, "", false, false, "", false, "", "", 0, "", false);
        cardParamVoNew.LJIIZILJ(c1538530q1w);
        C1538550q1y.LIZLLL(cardParamVoNew, Boolean.TRUE, "is_fullScreen");
        C1538550q1y.LIZLLL(cardParamVoNew, PageType.CARD, "page_type");
        return cardParamVoNew;
    }
}
