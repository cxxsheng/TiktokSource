package X;

import android.content.Context;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveChannelMultiTabView;
import java.util.ArrayList;

/* renamed from: X.0aFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931990aFe implements InterfaceC674580QRh {
    public final /* synthetic */ LiveChannelMultiTabView LIZ;

    @Override // X.InterfaceC674580QRh
    public final int LIZ() {
        return ((ArrayList) this.LIZ.e).size();
    }

    public final Context LIZIZ() {
        InterfaceC931920aFX interfaceC931920aFX = this.LIZ.f;
        if (interfaceC931920aFX != null) {
            return interfaceC931920aFX.getContext();
        }
        return null;
    }

    public C931990aFe(LiveChannelMultiTabView liveChannelMultiTabView) {
        this.LIZ = liveChannelMultiTabView;
    }
}
