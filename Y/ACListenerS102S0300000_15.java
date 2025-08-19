package Y;

import X.AbstractC660460Pof;
import X.C0C7H;
import X.C270860Acj;
import X.C309490Bxw;
import X.C660190PoE;
import X.C660540Pon;
import X.C660550Poo;
import X.C660560Pop;
import X.InterfaceC649100PRh;
import X.InterfaceC655010Pfs;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.MineFirstLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.OrderFirstLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.selected.KtvRoomSelectedMusicViewHolder;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class ACListenerS102S0300000_15 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$1(ACListenerS102S0300000_15 aCListenerS102S0300000_15, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        InterfaceC655010Pfs interfaceC655010Pfs = ((MineFirstLevelTabFragment) aCListenerS102S0300000_15.l0).baseOrderSongViewModel;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.mU0((List) aCListenerS102S0300000_15.l1, (C270860Acj) aCListenerS102S0300000_15.l2);
        }
    }

    public static final void onClick$2(ACListenerS102S0300000_15 aCListenerS102S0300000_15, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        InterfaceC655010Pfs interfaceC655010Pfs = ((OrderFirstLevelTabFragment) aCListenerS102S0300000_15.l0).baseOrderSongViewModel;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.mU0((List) aCListenerS102S0300000_15.l1, (C270860Acj) aCListenerS102S0300000_15.l2);
        }
    }

    public static final void onClick$0(ACListenerS102S0300000_15 aCListenerS102S0300000_15, DialogInterface dialogInterface, int i) {
        AbstractC660460Pof abstractC660460Pof = C660190PoE.LIZLLL;
        if (abstractC660460Pof instanceof C660540Pon) {
            ((Function0) aCListenerS102S0300000_15.l0).invoke();
        } else if (abstractC660460Pof instanceof C660560Pop) {
            C660190PoE.LIZLLL = C660550Poo.LIZ;
            ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).cancelVideoPublish(C660190PoE.LJFF);
            ((Function3) aCListenerS102S0300000_15.l1).invoke(Boolean.FALSE, "cancel publish", "passive");
            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, (Context) aCListenerS102S0300000_15.l2, R.string.__res_0x7f11afa6, 0, false, false, 28, (Object) null);
        }
        dialogInterface.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$3(ACListenerS102S0300000_15 aCListenerS102S0300000_15, DialogInterface dialogInterface, int i) {
        String str;
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        KtvMusic music;
        String strLIZIZ;
        ((InterfaceC649100PRh) aCListenerS102S0300000_15.l0).LIZLLL((MusicPanel) aCListenerS102S0300000_15.l1);
        if (((KtvRoomSelectedMusicViewHolder) aCListenerS102S0300000_15.l2).t2()) {
            str = "anchor";
        } else {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && num.intValue() == 2) {
                str = "guest";
            } else {
                str = "user";
            }
        }
        MusicPanel musicPanel = ((KtvRoomSelectedMusicViewHolder) aCListenerS102S0300000_15.l2).E;
        HashMap mapHashMapOf = null;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && (strLIZIZ = C309490Bxw.LIZIZ(music)) != null && strLIZIZ.length() != 0) {
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("song_type", strLIZIZ));
        }
        String strLJIJJ = ((MusicPanel) aCListenerS102S0300000_15.l1).getMusic().LJIJJ();
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        long jLJIILIIL = ((MusicPanel) aCListenerS102S0300000_15.l1).getMusic().LJIILIIL();
        OrderInfo orderInfoLJJ = ((MusicPanel) aCListenerS102S0300000_15.l1).getMusic().LJJ();
        if (orderInfoLJJ == null || (interactiveSongUserInfo = orderInfoLJJ.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
            idString = "";
        }
        String fromRequestType = ((MusicPanel) aCListenerS102S0300000_15.l1).getFromRequestType();
        String artistIdsString = ((MusicPanel) aCListenerS102S0300000_15.l1).getArtistIdsString();
        String strLJIIJ = ((MusicPanel) aCListenerS102S0300000_15.l1).getMusic().LJIIJ();
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        KtvLoggerHelper.LJJJJLL("delete", strLJIJJ, jLJIILIIL, idString, str, fromRequestType, artistIdsString, strLJIIJ, Intrinsics.areEqual(((MusicPanel) aCListenerS102S0300000_15.l1).isFromPlayAll(), Boolean.TRUE), mapHashMapOf, (MusicPanel) aCListenerS102S0300000_15.l1);
        dialogInterface.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS102S0300000_15(Object obj, MineFirstLevelTabFragment mineFirstLevelTabFragment, List<MusicPanel> list, C270860Acj c270860Acj) {
        this.$t = c270860Acj;
        this.l0 = obj;
        this.l1 = mineFirstLevelTabFragment;
        this.l2 = list;
    }
}
