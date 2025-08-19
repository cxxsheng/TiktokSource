package X;

import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.lvideo.EntEntityBlockType;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Hi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2388309Hi {
    public static final boolean LIZ(InterfaceC2383809Fp interfaceC2383809Fp) {
        List<EntItemStruct> itemList;
        Intrinsics.checkNotNullParameter(interfaceC2383809Fp, "<this>");
        if (!(interfaceC2383809Fp instanceof EntTheaterBlockStruct)) {
            return false;
        }
        EntTheaterBlockStruct entTheaterBlockStruct = (EntTheaterBlockStruct) interfaceC2383809Fp;
        Integer blockType = entTheaterBlockStruct.getBlockType();
        int value = EntEntityBlockType.BANNER.getValue();
        if (blockType == null || blockType.intValue() != value || (itemList = entTheaterBlockStruct.getItemList()) == null || itemList.isEmpty()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(InterfaceC2383809Fp interfaceC2383809Fp) {
        List<EntItemStruct> itemList;
        Intrinsics.checkNotNullParameter(interfaceC2383809Fp, "<this>");
        if (!(interfaceC2383809Fp instanceof EntTheaterBlockStruct)) {
            return false;
        }
        EntTheaterBlockStruct entTheaterBlockStruct = (EntTheaterBlockStruct) interfaceC2383809Fp;
        if (C2388409Hj.LIZ(entTheaterBlockStruct) != EntEntityBlockType.HISTORY || (itemList = entTheaterBlockStruct.getItemList()) == null || itemList.isEmpty()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(InterfaceC2383809Fp interfaceC2383809Fp) {
        List<EntItemStruct> itemList;
        Intrinsics.checkNotNullParameter(interfaceC2383809Fp, "<this>");
        if (!(interfaceC2383809Fp instanceof EntTheaterBlockStruct)) {
            return false;
        }
        EntTheaterBlockStruct entTheaterBlockStruct = (EntTheaterBlockStruct) interfaceC2383809Fp;
        if (C2388409Hj.LIZ(entTheaterBlockStruct) != EntEntityBlockType.KING_KONG || (itemList = entTheaterBlockStruct.getItemList()) == null || itemList.isEmpty()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(EntItemStruct entItemStruct) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        if (entItemStruct == null || (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) == null) {
            return false;
        }
        iLiveOuterServiceLLLLLLIL.LJZL();
        C941340aUj c941340aUj = C941340aUj.LIZ;
        if (c941340aUj == null || !c941340aUj.isLivePlayingData(entItemStruct)) {
            return false;
        }
        Integer itemType = entItemStruct.getItemType();
        int value = EntBannerItemType.LIVE.getValue();
        if (itemType == null || itemType.intValue() != value) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(EntItemStruct entItemStruct) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        if (entItemStruct == null || (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) == null) {
            return false;
        }
        iLiveOuterServiceLLLLLLIL.LJZL();
        C941340aUj c941340aUj = C941340aUj.LIZ;
        if (c941340aUj == null || !c941340aUj.isLiveReplayData(entItemStruct)) {
            return false;
        }
        Integer itemType = entItemStruct.getItemType();
        int value = EntBannerItemType.LIVE.getValue();
        if (itemType == null || itemType.intValue() != value) {
            return false;
        }
        return true;
    }
}
