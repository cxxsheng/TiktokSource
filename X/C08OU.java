package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08OU, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08OU implements QModel {
    public final String a;
    public final UrlModel b;
    public final String c;
    public final String d;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C08OU(String str, UrlModel urlModel, String str2, String str3, AwemeRawAd rawAd) {
        Intrinsics.checkNotNullParameter(rawAd, "rawAd");
        this.a = str;
        this.b = urlModel;
        this.c = str2;
        this.d = str3;
    }
}
