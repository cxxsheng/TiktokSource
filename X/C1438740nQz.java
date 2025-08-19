package X;

import Y.ACListenerS554S0100000_30;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerEvent;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;

/* renamed from: X.0nQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final /* synthetic */ class C1438740nQz implements InterfaceC1433480nIV {
    public final /* synthetic */ C1439550nSI LIZ;
    public final /* synthetic */ ChangeStickerEvent LIZIZ;

    public /* synthetic */ C1438740nQz(C1439550nSI c1439550nSI, ChangeStickerEvent changeStickerEvent) {
        this.LIZ = c1439550nSI;
        this.LIZIZ = changeStickerEvent;
    }

    @Override // X.InterfaceC1433480nIV
    public final void LIZ(C1433360nIJ c1433360nIJ) throws Resources.NotFoundException {
        String string;
        C1439550nSI c1439550nSI = this.LIZ;
        ChangeStickerEvent changeStickerEvent = this.LIZIZ;
        c1439550nSI.getClass();
        if (changeStickerEvent.LJ.getBoolean("force_replace_other")) {
            c1433360nIJ.onConfirm();
            return;
        }
        C0BVD c0bvdLIZ = C0BVD.LIZ();
        Context context = c1439550nSI.getContext();
        c0bvdLIZ.getClass();
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        builder.LIZ.LJIIJJI = false;
        Bundle bundle = changeStickerEvent.LJ;
        if (bundle != null) {
            string = bundle.getString("replace_dialog_content");
        } else {
            string = null;
        }
        String string2 = c1439550nSI.context.getResources().getString(R.string.__res_0x7f11918c);
        if (string == null || string.isEmpty()) {
            string = string2;
        }
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LIZLLL = string;
        c297850BfA.LJIIIZ = new DialogInterface.OnShowListener() { // from class: X.0B8w
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                HashMap map = new HashMap();
                map.put("action_type", "show");
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_interactive_extension_conflict_popup", map, IRoom.class);
            }
        };
        builder.LIZIZ(1, R.string.__res_0x7f119185, new ACListenerS554S0100000_30(c1433360nIJ, 18));
        builder.LIZIZ(0, R.string.__res_0x7f11918e, new ACListenerS554S0100000_30(c1433360nIJ, 20));
        builder.LIZLLL(1, false);
        builder.LIZLLL(0, true);
        builder.LJII();
    }
}
