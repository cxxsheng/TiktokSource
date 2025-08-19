package X;

import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.selectpanel.MixedLoader;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845220y0b extends AbstractC1845120y0R<MixedLoader, Object, IMContact> {
    public final MixedLoader LIZ;

    @Override // X.AbstractC1845120y0R
    public final Loader LIZJ() {
        return this.LIZ;
    }

    public C1845220y0b(String source, int i) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = new MixedLoader(source, i);
    }
}
