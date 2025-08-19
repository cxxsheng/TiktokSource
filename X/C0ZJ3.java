package X;

import X.C1181680gkN;
import X.C898510Z6o;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.NiceNetworkModule;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;

/* renamed from: X.0ZJ3, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0ZJ3<REQUEST extends C1181680gkN<RESPONSE>, RESPONSE extends C898510Z6o> extends NiceNetworkModule<RESPONSE, REQUEST> {
    public final SearchToken k = SearchToken.LIZJ;
    public RESPONSE l;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule
    public final Object wv() {
        return this.l;
    }
}
