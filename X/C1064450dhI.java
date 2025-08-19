package X;

import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dhI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064450dhI implements InterfaceC1051350dMA {
    public final /* synthetic */ MixItemInteractListener a;
    public final /* synthetic */ Aweme b;
    public final /* synthetic */ String c;

    @Override // X.InterfaceC1051350dMA
    public final InterfaceC1051350dMA SE() {
        return null;
    }

    @Override // X.InterfaceC1051350dMA
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC1051350dMA
    public final InterfaceC1051350dMA referrerTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1051350dMA
    public final void nh(C03B7 params, String eventName) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.a.LJIJI(params, this.b, eventName, this.c);
    }

    public C1064450dhI(MixItemInteractListener mixItemInteractListener, Aweme aweme, String str) {
        this.a = mixItemInteractListener;
        this.b = aweme;
        this.c = str;
    }
}
