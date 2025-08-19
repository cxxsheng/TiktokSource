package X;

import android.content.Context;
import android.view.View;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.share.ShareStyle;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xzU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1844530xzU implements InterfaceC1093990eSw {
    public final C1844300xz7 LIZ;

    @Override // X.InterfaceC1093990eSw
    public boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC1093990eSw
    public void LIZIZ() {
    }

    @Override // X.InterfaceC1093990eSw
    public void LIZJ(boolean z) {
    }

    @Override // X.InterfaceC1093990eSw
    public View LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC1093990eSw
    public void LJ() {
    }

    @Override // X.InterfaceC1093990eSw
    public List<IMContact> LJFF() {
        return null;
    }

    @Override // X.InterfaceC1093990eSw
    public boolean LJI() {
        return false;
    }

    @Override // X.InterfaceC1093990eSw
    public View LJIIIIZZ() {
        return null;
    }

    @Override // X.InterfaceC1093990eSw
    public void dismissDialog() {
    }

    @Override // X.InterfaceC1093990eSw
    public void dismissKeyBoard() {
    }

    @Override // X.InterfaceC1089280eLL
    public void updateShareConfig(SharePanelConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC1089280eLL
    public final int getShareStyle() {
        return ShareStyle.LIZIZ();
    }

    public C1844530xzU(C1844300xz7 payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.LIZ = payload;
    }

    @Override // X.InterfaceC1089280eLL
    public final void LJII(final RemoteImageView ivIcon, boolean z) {
        final int i;
        Intrinsics.checkNotNullParameter(ivIcon, "ivIcon");
        if (z) {
            i = 3;
        } else if (Intrinsics.areEqual(this.LIZ.LIZIZ.getItemType(), "aweme")) {
            i = 1;
        } else {
            i = 0;
        }
        final Context context = this.LIZ.LIZ;
        ShareStyle.LIZ(new Runnable() { // from class: X.0xzV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                SimpleDraweeView simpleDraweeView = ivIcon;
                int i2 = i;
                boolean z2 = true;
                if (ShareStyle.LIZIZ() != 1) {
                    z2 = false;
                }
                C20861016dR.LJI(context2, simpleDraweeView, i2, z2);
            }
        });
    }
}
