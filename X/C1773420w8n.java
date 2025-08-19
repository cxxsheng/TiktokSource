package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773420w8n implements InterfaceC1773390w8k {
    public final String LIZ;
    public final C1773730w9I LIZIZ;

    @Override // X.InterfaceC1773390w8k
    public final String LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1773390w8k
    public final C1773730w9I getAweme() {
        return this.LIZIZ;
    }

    public C1773420w8n(CreateBaseAwemeResponse origin) {
        CreateAwemeResponse createAwemeResponse;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin.getActivityH5Url();
        C1773730w9I c1773730w9I = null;
        if ((origin instanceof CreateAwemeResponse) && (createAwemeResponse = (CreateAwemeResponse) origin) != null && (aweme = createAwemeResponse.aweme) != null) {
            c1773730w9I = new C1773730w9I(aweme);
        }
        this.LIZIZ = c1773730w9I;
    }
}
