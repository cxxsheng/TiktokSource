package X;

import com.ss.android.ugc.aweme.im.sdk.relations.core.core.WhiteListLoader;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Map;

/* renamed from: X.0y0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845340y0n extends AbstractC1845120y0R<WhiteListLoader, IMUser, IMContact> {
    public final WhiteListLoader LIZ;

    @Override // X.AbstractC1845120y0R
    public final Loader LIZJ() {
        return this.LIZ;
    }

    public C1845340y0n(Map<String, String> map) {
        this.LIZ = new WhiteListLoader(map);
    }
}
