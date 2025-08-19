package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.FreeBox;
import com.ss.android.ugc.aweme.entertainment.util.EntertainmentConst$EntRightType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ItemEntRightDetail;
import com.ss.ugc.aweme.ItemEntRightInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1694160u4x implements InterfaceC1694180u4z {
    public final InterfaceC1694180u4z LIZ;

    @Override // X.InterfaceC1694180u4z
    public void LIZJ() {
    }

    @Override // X.InterfaceC1694180u4z
    public abstract String description();

    @Override // X.InterfaceC1694180u4z
    public final Map<String, String> getParamsMap() {
        String str;
        HashMap map = new HashMap();
        String strLIZIZ = LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            map.put("ce_item_succ_type", LIZIZ());
        }
        String strLIZ = LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            map.put("ce_item_pany_status", LIZ());
        }
        String strLIZIZ2 = LIZIZ();
        if (!Intrinsics.areEqual(strLIZIZ2, "personal_iaafree") && !Intrinsics.areEqual(strLIZIZ2, "personal_iapfree")) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_personal_free", str);
        return map;
    }

    @Override // X.InterfaceC1694180u4z
    public final String getType() {
        String strRelease;
        String strDescription;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(description());
        InterfaceC1694180u4z interfaceC1694180u4z = this.LIZ;
        if (interfaceC1694180u4z != null) {
            interfaceC1694180u4z.LIZJ();
        }
        InterfaceC1694180u4z interfaceC1694180u4z2 = this.LIZ;
        String strDescription2 = null;
        if (interfaceC1694180u4z2 != null && (strDescription = interfaceC1694180u4z2.description()) != null && strDescription.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('_');
            InterfaceC1694180u4z interfaceC1694180u4z3 = this.LIZ;
            if (interfaceC1694180u4z3 != null) {
                strDescription2 = interfaceC1694180u4z3.description();
            }
            sb2.append(strDescription2);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }

    public AbstractC1694160u4x(InterfaceC1694180u4z interfaceC1694180u4z) {
        this.LIZ = interfaceC1694180u4z;
    }

    public final String LIZLLL(Aweme aweme) {
        ItemEntRightInfo itemEntRightInfo;
        List<ItemEntRightDetail> list;
        Integer numValueOf;
        int iIntValue = 0;
        if (aweme != null && C1693080u3D.LJIIIZ(aweme)) {
            return "limit_free";
        }
        if (Intrinsics.areEqual(LIZ(), "lock")) {
            return "lock";
        }
        if (aweme != null && (itemEntRightInfo = aweme.entRightInfo) != null && (list = itemEntRightInfo.entRights) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((ItemEntRightDetail) obj).rightStatus == 1) {
                    arrayList.add(obj);
                }
            }
            ItemEntRightDetail itemEntRightDetail = (ItemEntRightDetail) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            if (itemEntRightDetail != null && (numValueOf = Integer.valueOf(itemEntRightDetail.rightType)) != null) {
                iIntValue = numValueOf.intValue();
            }
        }
        if (iIntValue == EntertainmentConst$EntRightType.IAP.getValue()) {
            return "pany";
        }
        if (iIntValue == EntertainmentConst$EntRightType.IAA.getValue()) {
            return "iaa";
        }
        if (iIntValue == EntertainmentConst$EntRightType.VMEMBER.getValue()) {
            return "vmember";
        }
        if (iIntValue == EntertainmentConst$EntRightType.FREE.getValue()) {
            return FreeBox.TYPE;
        }
        if (iIntValue == EntertainmentConst$EntRightType.IAP_PERSONAL_FREE.getValue()) {
            return "personal_iapfree";
        }
        if (iIntValue == EntertainmentConst$EntRightType.IAA_PERSONAL_FREE.getValue()) {
            return "personal_iaafree";
        }
        if (iIntValue == EntertainmentConst$EntRightType.WATCH_FOR_FREE.getValue()) {
            return "watch_for_free";
        }
        if (iIntValue == EntertainmentConst$EntRightType.NEW_IAA_CLICK_FREE_WATCH_BTN.getValue()) {
            return "feedinner_iaafree";
        }
        if (iIntValue == EntertainmentConst$EntRightType.NEW_IAA_FREE.getValue()) {
            return "new_iaa_free";
        }
        if (iIntValue == EntertainmentConst$EntRightType.SYNCHYSIS_IAAFREE.getValue()) {
            return "synchysis_iaafree";
        }
        if (iIntValue == EntertainmentConst$EntRightType.PLAY_AHEAD.getValue()) {
            return "play_ahead";
        }
        return "unknown";
    }
}
