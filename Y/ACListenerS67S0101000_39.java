package Y;

import X.C197348123b;
import X.C197407125i;
import X.InterfaceC197421125w;
import android.content.DialogInterface;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class ACListenerS67S0101000_39 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS67S0101000_39(int i, CloudGameDialogHelper cloudGameDialogHelper, int i2) {
        this.$t = i2;
        this.l0 = cloudGameDialogHelper;
        this.i1 = i;
    }

    public static final void onClick$0(ACListenerS67S0101000_39 aCListenerS67S0101000_39, DialogInterface dialogInterface, int i) {
        InterfaceC197421125w interfaceC197421125w = ((CloudGameDialogHelper) aCListenerS67S0101000_39.l0).a.LIZ;
        if (interfaceC197421125w != null) {
            CloudGameCloseReason.Companion companion = CloudGameCloseReason.Companion;
            CloudGameCloseStatus cloudGameCloseStatus = CloudGameCloseStatus.USER_STOP;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error_code: ");
            sb.append(aCListenerS67S0101000_39.i1);
            interfaceC197421125w.LJJIIZ(companion.fromFail("map_polling_error", cloudGameCloseStatus, StringBuilderCache.release(sb), false));
        }
    }

    public static final void onClick$1(ACListenerS67S0101000_39 aCListenerS67S0101000_39, DialogInterface dialogInterface, int i) throws JSONException {
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        InterfaceC197421125w interfaceC197421125w;
        C197407125i c197407125iLIZ;
        InterfaceC197421125w interfaceC197421125w2 = ((CloudGameDialogHelper) aCListenerS67S0101000_39.l0).a.LIZ;
        if (interfaceC197421125w2 != null && (iXPlayApiForLiveLJFF = interfaceC197421125w2.LJFF()) != null && iXPlayApiForLiveLJFF.waitingFirstFrame() && (interfaceC197421125w = ((CloudGameDialogHelper) aCListenerS67S0101000_39.l0).a.LIZ) != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w)) != null) {
            c197407125iLIZ.LJJLIIIIJ("bad_net_user_quit");
        }
        InterfaceC197421125w interfaceC197421125w3 = ((CloudGameDialogHelper) aCListenerS67S0101000_39.l0).a.LIZ;
        if (interfaceC197421125w3 != null) {
            CloudGameCloseReason.Companion companion = CloudGameCloseReason.Companion;
            CloudGameCloseStatus cloudGameCloseStatus = CloudGameCloseStatus.USER_STOP;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("connectType(");
            sb.append(aCListenerS67S0101000_39.i1);
            sb.append(')');
            interfaceC197421125w3.LJJIIZ(companion.fromFail("bad_net_user_quit", cloudGameCloseStatus, StringBuilderCache.release(sb), false));
        }
    }
}
