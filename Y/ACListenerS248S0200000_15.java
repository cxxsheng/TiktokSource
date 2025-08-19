package Y;

import X.C270280Abn;
import X.InterfaceC649100PRh;
import X.InterfaceC655010Pfs;
import android.content.DialogInterface;
import com.bytedance.android.live.ktv.common.music.control.KtvMusicControlManager;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.CutMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.FloatingBottomView;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdkapi.model.ModeType;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class ACListenerS248S0200000_15 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS248S0200000_15(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }

    public static final void onClick$2(ACListenerS248S0200000_15 aCListenerS248S0200000_15, DialogInterface dialogInterface, int i) {
        ((InterfaceC649100PRh) aCListenerS248S0200000_15.l0).LIZLLL((MusicPanel) aCListenerS248S0200000_15.l1);
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS248S0200000_15 aCListenerS248S0200000_15, DialogInterface dialogInterface, int i) {
        ModeType modeTypeN41;
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        Lazy<KtvMusicControlManager> lazy = KtvMusicControlManager.LIZLLL;
        KtvMusicControlManager ktvMusicControlManagerLIZ = C270280Abn.LIZ();
        MusicPanel musicPanel = (MusicPanel) aCListenerS248S0200000_15.l0;
        InterfaceC655010Pfs baseOrderSongViewModel = ((FloatingBottomView) aCListenerS248S0200000_15.l1).getBaseOrderSongViewModel();
        if (baseOrderSongViewModel == null || (modeTypeN41 = baseOrderSongViewModel.n41()) == null) {
            modeTypeN41 = ModeType.KTV_MODE;
        }
        ktvMusicControlManagerLIZ.LIZLLL(new CutMusicControlNode(musicPanel, false, modeTypeN41), null);
        ((FloatingBottomView) aCListenerS248S0200000_15.l1).getClass();
        String strLJ = FloatingBottomView.LJ(FloatingBottomView.LIZJ());
        String strLJIJJ = ((MusicPanel) aCListenerS248S0200000_15.l0).getMusic().LJIJJ();
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        long jLJIILIIL = ((MusicPanel) aCListenerS248S0200000_15.l0).getMusic().LJIILIIL();
        OrderInfo orderInfoLJJ = ((MusicPanel) aCListenerS248S0200000_15.l0).getMusic().LJJ();
        if (orderInfoLJJ == null || (interactiveSongUserInfo = orderInfoLJJ.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
            idString = "";
        }
        String fromRequestType = ((MusicPanel) aCListenerS248S0200000_15.l0).getFromRequestType();
        String artistIdsString = ((MusicPanel) aCListenerS248S0200000_15.l0).getArtistIdsString();
        String strLJIIJ = ((MusicPanel) aCListenerS248S0200000_15.l0).getMusic().LJIIJ();
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        KtvLoggerHelper.LJJJJLL("delete", strLJIJJ, jLJIILIIL, idString, strLJ, fromRequestType, artistIdsString, strLJIIJ, Intrinsics.areEqual(((MusicPanel) aCListenerS248S0200000_15.l0).isFromPlayAll(), Boolean.TRUE), null, (MusicPanel) aCListenerS248S0200000_15.l0);
        dialogInterface.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$0(Y.ACListenerS248S0200000_15 r7, android.content.DialogInterface r8, int r9) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS248S0200000_15.onClick$0(Y.ACListenerS248S0200000_15, android.content.DialogInterface, int):void");
    }
}
