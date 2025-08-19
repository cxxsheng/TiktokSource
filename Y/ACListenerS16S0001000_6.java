package Y;

import X.C312800C7v;
import X.InterfaceC309940Byf;
import android.content.DialogInterface;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService;

/* loaded from: classes52.dex */
public class ACListenerS16S0001000_6 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS16S0001000_6(int i, int i2) {
        this.$t = i2;
        if (i2 != 0) {
            this.i0 = i;
        } else {
            this.i0 = i;
        }
    }

    public static final void onClick$1(ACListenerS16S0001000_6 aCListenerS16S0001000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            interfaceC309940ByfLIZ.S7(aCListenerS16S0001000_6.i0, true, true, null);
        }
    }

    public static final void onClick$0(ACListenerS16S0001000_6 aCListenerS16S0001000_6, DialogInterface dialogInterface, int i) {
        int i2 = aCListenerS16S0001000_6.i0;
        if (i2 == 17) {
            ((IMediaLinkOutService) ServiceManager.getService(IMediaLinkOutService.class)).finishMediaAnchorLink(i2, "close_icon_disconnect");
        } else {
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LJIIIIZZ();
        }
        dialogInterface.dismiss();
    }
}
