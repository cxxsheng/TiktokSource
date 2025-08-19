package X;

import android.os.Bundle;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$FANSCLUB_VIP_SPLIT_TAB_ENABLE;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.disposables.Disposable;
import org.json.JSONObject;

/* renamed from: X.16gc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20880716gc {
    public Disposable LIZ;

    public static void LIZJ(String str) {
        if (str != null && str.length() > 0) {
            C21198317qk.LIZIZ(str, 0);
        }
    }

    public static void LIZIZ(String str, String str2) {
        IRoom iRoomK6;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
            Bundle bundle = new Bundle();
            if (str == null) {
                str = "";
            }
            bundle.putString("gift_source", str);
            if (str2 == null) {
                str2 = "";
            }
            bundle.putString("gift_show_from", str2);
            ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).openGiftDialog(0, -1L, C1639270seQ.LIZ(iRoomK6.getOwner()), bundle, new JSONObject());
        }
    }

    public static void LIZ(C17X2 c17x2, InterfaceC20880616gb interfaceC20880616gb) {
        String strLIZ;
        FansClubEntranceParams.Page page;
        InterfaceC957220auL interfaceC957220auLSD;
        String toast;
        String giftSource;
        if (!c17x2.LIZLLL) {
            return;
        }
        boolean zLIZJ = c17x2.LIZJ();
        String strLIZIZ = null;
        if (zLIZJ) {
            InterfaceC20880516ga trackDict = interfaceC20880616gb.getTrackDict();
            if (trackDict != null) {
                toast = trackDict.getToast();
            } else {
                toast = null;
            }
            LIZJ(toast);
            InterfaceC20880516ga trackDict2 = interfaceC20880616gb.getTrackDict();
            if (trackDict2 != null) {
                giftSource = trackDict2.getGiftSource();
            } else {
                giftSource = null;
            }
            InterfaceC20880516ga trackDict3 = interfaceC20880616gb.getTrackDict();
            if (trackDict3 != null) {
                strLIZIZ = trackDict3.LIZJ();
            }
            LIZIZ(giftSource, strLIZIZ);
            return;
        }
        InterfaceC20880516ga trackDict4 = interfaceC20880616gb.getTrackDict();
        if (trackDict4 != null) {
            strLIZ = trackDict4.LIZ();
        } else {
            strLIZ = null;
        }
        LIZJ(strLIZ);
        InterfaceC20880516ga trackDict5 = interfaceC20880616gb.getTrackDict();
        if (trackDict5 != null) {
            strLIZIZ = trackDict5.LIZIZ();
        }
        if (LiveConfigSettingKeysCollection$FANSCLUB_VIP_SPLIT_TAB_ENABLE.INSTANCE.getValue().booleanValue()) {
            page = FansClubEntranceParams.Page.FansClub;
        } else {
            page = FansClubEntranceParams.Page.Default;
        }
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        FansClubEntranceParams fansClubEntranceParams = new FansClubEntranceParams(page, false, (String) null, (String) null, FansClubEntranceParams.Entrance.PkFullFeedView, false, strLIZIZ, 30);
        InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
        if (interfaceC1614080rznLIZJ == null || (interfaceC957220auLSD = interfaceC1614080rznLIZJ.SD(fansClubEntranceParams)) == null) {
            return;
        }
        interfaceC957220auLSD.show();
    }
}
