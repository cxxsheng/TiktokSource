package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.selectpanel.RecentLoader;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845300y0j extends AbstractC1845120y0R<RecentLoader, Conversation, IMContact> {
    public final RecentLoader LIZ;

    @Override // X.AbstractC1845120y0R
    public final Loader LIZJ() {
        return this.LIZ;
    }

    public C1845300y0j(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = new RecentLoader(source);
    }
}
