package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269900AbB {
    public static final MusicPanel LIZJ(C0PWA from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (from.LIZJ != null) {
            if (!KtvUtilsKt.LJIJJ(from.LIZJ.LJIIIZ(), from.LIZIZ.getMusic(), from.LIZJ.LJJII())) {
                return LIZ(from.LIZJ);
            }
        }
        return from.LIZIZ;
    }

    public static final boolean LIZIZ(long j) {
        C0PS0 c0ps0LIZ;
        KtvContext.L1.getClass();
        if (C0PWP.LJI().Gl1()) {
            int i = C648950PQs.g;
            c0ps0LIZ = C269920AbD.LIZ();
        } else {
            int i2 = C648360POl.g;
            c0ps0LIZ = C269790Ab0.LIZ();
        }
        if (c0ps0LIZ != null) {
            Iterator it = ((ArrayList) c0ps0LIZ.dl1()).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((SongUniqueInfo) next).getSongId() == j) {
                    if (next != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public static final MusicPanel LIZ(C0PV8 seiModel) {
        String strLJI;
        DataCenter dataCenter;
        List list;
        Object next;
        IImageModel iImageModelInstantiate;
        String realNickName;
        String idString;
        Intrinsics.checkNotNullParameter(seiModel, "seiModel");
        KtvMusic ktvMusic = new KtvMusic(0L, "0", "", "", 3, "", null, 0L, 0.0f, null, null, "", null, null, "", false, null, null, null, null, null, null, 0, "", 0L, null, 0, null, null, null, null, null, null);
        ktvMusic.LJJJJI(seiModel.LJIIIZ());
        ktvMusic.LJJJJ((long) seiModel.LJII());
        C269910AbC c269910AbCLJIL = seiModel.LJIL();
        String str = "";
        if (c269910AbCLJIL == null || (strLJI = c269910AbCLJIL.LJI()) == null) {
            strLJI = "";
        }
        ktvMusic.LJJJJL(strLJI);
        OrderInfo orderInfo = new OrderInfo();
        InteractiveSongUserInfo interactiveSongUserInfo = new InteractiveSongUserInfo();
        interactiveSongUserInfo.setIdString(seiModel.LJJII());
        String strLJJII = seiModel.LJJII();
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (dataCenter = interfaceC1591810rPsLJIIJ.getDataCenter()) != null && (list = (List) dataCenter.get("data_online_changed_list", (String) new ArrayList())) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    IBaseUser user = ((LinkPlayerInfo) next).getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, strLJJII)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LinkPlayerInfo linkPlayerInfo = (LinkPlayerInfo) next;
            if (linkPlayerInfo != null) {
                IBaseUser user2 = linkPlayerInfo.getUser();
                if (user2 != null && (realNickName = user2.getRealNickName()) != null) {
                    str = realNickName;
                }
                interactiveSongUserInfo.setNickNameFlex(str);
                IBaseUser user3 = linkPlayerInfo.getUser();
                if (user3 == null || (iImageModelInstantiate = user3.getAvatarThumb()) == null) {
                    iImageModelInstantiate = IImageModel.CC.instantiate();
                }
                interactiveSongUserInfo.setAvatarThumbFlex(iImageModelInstantiate);
            }
        }
        orderInfo.topUser = interactiveSongUserInfo;
        ktvMusic.LJJJJLL(orderInfo);
        String strLJIILL = seiModel.LJIILL();
        if (strLJIILL != null && strLJIILL.length() > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(strLJIILL);
            ktvMusic.LJJJJJL(arrayList);
        }
        ktvMusic.LJJJJLI(seiModel.LJIILL());
        ktvMusic.LJJJJZI(0);
        ktvMusic.LJJJJJ(seiModel.LJIILIIL());
        return new MusicPanel(ktvMusic, 0, null, false, null, null, null, 536870910);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047 A[PHI: r3
      0x0047: PHI (r3v6 com.bytedance.android.livesdk.message.model.MusicPanel) = 
      (r3v2 com.bytedance.android.livesdk.message.model.MusicPanel)
      (r3v10 com.bytedance.android.livesdk.message.model.MusicPanel)
      (r3v12 com.bytedance.android.livesdk.message.model.MusicPanel)
     binds: [B:63:0x0136, B:54:0x0107, B:15:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.livesdk.message.model.MusicPanel LIZLLL(X.C0PV8 r8) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C269900AbB.LIZLLL(X.0PV8):com.bytedance.android.livesdk.message.model.MusicPanel");
    }

    public static final OrderInfo LJFF(C0PV8 seiModel, MusicPanel musicPanel) {
        OrderInfo orderInfo;
        InteractiveSongUserInfo interactiveSongUserInfo;
        String strLJII;
        String strLJFF;
        String strLIZJ;
        String strLIZ;
        int iLIZLLL;
        String strLIZJ2;
        IImageModel iImageModelLIZIZ;
        String strLJFF2;
        String strLJII2;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(seiModel, "seiModel");
        KtvMusic music = musicPanel.getMusic();
        if (music == null || (orderInfo = music.LJJ()) == null) {
            orderInfo = new OrderInfo();
        }
        OrderInfo orderInfoLJJ = musicPanel.getMusic().LJJ();
        InteractiveSongUserInfo interactiveSongUserInfo2 = null;
        String strLIZ2 = null;
        interactiveSongUserInfo2 = null;
        if (orderInfoLJJ != null && orderInfoLJJ.topUser != null) {
            OrderInfo orderInfoLJJ2 = musicPanel.getMusic().LJJ();
            if (orderInfoLJJ2 != null && (interactiveSongUserInfo = orderInfoLJJ2.topUser) != null) {
                C269910AbC c269910AbCLJIL = seiModel.LJIL();
                String str = "";
                if (c269910AbCLJIL == null || (strLJII = c269910AbCLJIL.LJII()) == null) {
                    strLJII = "";
                }
                int iLJ = 0;
                if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strLJII)) {
                    C269910AbC c269910AbCLJIL2 = seiModel.LJIL();
                    if (c269910AbCLJIL2 == null || (strLJII2 = c269910AbCLJIL2.LJII()) == null) {
                        strLJII2 = "";
                    }
                    interactiveSongUserInfo.setIdString(strLJII2);
                }
                C269910AbC c269910AbCLJIL3 = seiModel.LJIL();
                if (c269910AbCLJIL3 != null) {
                    strLJFF = c269910AbCLJIL3.LJFF();
                } else {
                    strLJFF = null;
                }
                if (!StringUtils.isEmpty(strLJFF)) {
                    C269910AbC c269910AbCLJIL4 = seiModel.LJIL();
                    if (c269910AbCLJIL4 == null || (strLJFF2 = c269910AbCLJIL4.LJFF()) == null) {
                        strLJFF2 = "";
                    }
                    interactiveSongUserInfo.setNickNameFlex(strLJFF2);
                }
                C269910AbC c269910AbCLJIL5 = seiModel.LJIL();
                if (c269910AbCLJIL5 != null && c269910AbCLJIL5.LIZIZ() != null) {
                    C269910AbC c269910AbCLJIL6 = seiModel.LJIL();
                    if (c269910AbCLJIL6 != null) {
                        iImageModelLIZIZ = c269910AbCLJIL6.LIZIZ();
                    } else {
                        iImageModelLIZIZ = null;
                    }
                    interactiveSongUserInfo.setAvatarThumbFlex(iImageModelLIZIZ);
                }
                C269910AbC c269910AbCLJIL7 = seiModel.LJIL();
                if (c269910AbCLJIL7 != null) {
                    strLIZJ = c269910AbCLJIL7.LIZJ();
                } else {
                    strLIZJ = null;
                }
                if (!StringUtils.isEmpty(strLIZJ)) {
                    C269910AbC c269910AbCLJIL8 = seiModel.LJIL();
                    if (c269910AbCLJIL8 != null && (strLIZJ2 = c269910AbCLJIL8.LIZJ()) != null) {
                        str = strLIZJ2;
                    }
                    interactiveSongUserInfo.setHighScoreSongCountFlex(str);
                }
                C269910AbC c269910AbCLJIL9 = seiModel.LJIL();
                if (c269910AbCLJIL9 != null && c269910AbCLJIL9.LIZLLL() != 0) {
                    C269910AbC c269910AbCLJIL10 = seiModel.LJIL();
                    if (c269910AbCLJIL10 != null) {
                        iLIZLLL = c269910AbCLJIL10.LIZLLL();
                    } else {
                        iLIZLLL = 0;
                    }
                    interactiveSongUserInfo.setKtvComponentLyricTextSecondLine(iLIZLLL);
                }
                C269910AbC c269910AbCLJIL11 = seiModel.LJIL();
                if (c269910AbCLJIL11 != null && c269910AbCLJIL11.LJ() != 0) {
                    C269910AbC c269910AbCLJIL12 = seiModel.LJIL();
                    if (c269910AbCLJIL12 != null) {
                        iLJ = c269910AbCLJIL12.LJ();
                    }
                    interactiveSongUserInfo.setKtvLyricTextFlex(iLJ);
                }
                C269910AbC c269910AbCLJIL13 = seiModel.LJIL();
                if (c269910AbCLJIL13 != null) {
                    strLIZ = c269910AbCLJIL13.LIZ();
                } else {
                    strLIZ = null;
                }
                if (!StringUtils.isEmpty(strLIZ)) {
                    KtvMusic music2 = musicPanel.getMusic();
                    C269910AbC c269910AbCLJIL14 = seiModel.LJIL();
                    if (c269910AbCLJIL14 != null) {
                        strLIZ2 = c269910AbCLJIL14.LIZ();
                    }
                    music2.LJJJIL(strLIZ2);
                }
                interactiveSongUserInfo2 = interactiveSongUserInfo;
            }
            orderInfo.topUser = interactiveSongUserInfo2;
        }
        return orderInfo;
    }

    public static final MusicPanel LJ(C269910AbC c269910AbC, long j, String str) {
        if (c269910AbC != null && LIZIZ(j)) {
            KtvContext.L1.getClass();
            MusicPanel musicPanelLIZ = C269950AbG.LIZ(C0PWP.LJI());
            if (musicPanelLIZ != null && KtvUtilsKt.LJIJJ(j, musicPanelLIZ.getMusic(), str)) {
                return musicPanelLIZ;
            }
            return null;
        }
        KtvContext.L1.getClass();
        MusicPanel musicPanelLIZ2 = C269950AbG.LIZ(C0PWP.LJI());
        if (musicPanelLIZ2 != null && j == musicPanelLIZ2.getMusic().LJIILIIL()) {
            return musicPanelLIZ2;
        }
        return null;
    }
}
