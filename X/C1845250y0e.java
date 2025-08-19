package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.IMStickTopLoader;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845250y0e extends AbstractC1845120y0R<IMStickTopLoader, Conversation, IMContact> {
    public final IMStickTopLoader LIZ;

    @Override // X.AbstractC1845120y0R
    public final Loader LIZJ() {
        return this.LIZ;
    }

    public C1845250y0e(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = new IMStickTopLoader(source);
    }
}
