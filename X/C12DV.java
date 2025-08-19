package X;

import com.ss.android.ugc.aweme.plugin.xground.player.api.ITransfer$SendListener;

/* renamed from: X.12DV, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12DV implements ITransfer$SendListener {
    public final /* synthetic */ C12DW LIZ;

    public C12DV(C12DW c12dw) {
        this.LIZ = c12dw;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.ITransfer$SendListener
    public final void onSendResult(boolean z, int i, String str, String str2) {
        C12DW c12dw = this.LIZ;
        if (c12dw != null) {
            c12dw.onSendResult(z, i, str, str2);
        }
    }
}
