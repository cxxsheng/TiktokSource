package X;

import com.ss.android.ugc.aweme.im.sdk.relations.core.core.MyFansGroupLoader;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845240y0d extends AbstractC1845120y0R<MyFansGroupLoader, C1836160xlz, IMContact> {
    public final MyFansGroupLoader LIZ;

    @Override // X.AbstractC1845120y0R
    public final Loader LIZJ() {
        return this.LIZ;
    }

    public C1845240y0d(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = new MyFansGroupLoader(source);
    }
}
