package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.revlink.impl.behavior.IconResMode;
import com.bytedance.android.live.revlink.impl.behavior.PkPanelType;
import com.bytedance.android.livesdk.config.ToolBarButtonEntranceConfig;
import com.bytedance.android.livesdk.link.model.IAnchorBottomToolbarExt;
import com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IAnchorBottomToolbar;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.17A1, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17A1 {
    public final C17A8 LIZ;

    public static boolean LIZIZ() {
        ToolBarButtonEntranceConfig toolBarButtonEntranceConfigEq0;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1644400smh interfaceC1644400smh = (InterfaceC1644400smh) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1644400smh.class);
        if (interfaceC1644400smh != null && (toolBarButtonEntranceConfigEq0 = interfaceC1644400smh.eq0()) != null) {
            return toolBarButtonEntranceConfigEq0.getEnable();
        }
        return false;
    }

    public C17A1() {
        PkPanelType pkPanelType = PkPanelType.PK;
        C17A5 c17a5 = new C17A5(IconResMode.DRAWABLE, null, Integer.valueOf(R.drawable.__res_0x7f08716f));
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118f77);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        this.LIZ = new C17A8(pkPanelType, c17a5, strLJJIII, "");
    }

    public static IAnchorLinkmicEntranceInfo LIZJ() {
        IRoom room;
        IRoomOthersData roomOthers;
        IAnchorBottomToolbar anchorBottomToolbar;
        IAnchorBottomToolbarExt iAnchorBottomToolbarExt;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.getRoom()) == null || (roomOthers = room.getRoomOthers()) == null || (anchorBottomToolbar = roomOthers.getAnchorBottomToolbar()) == null || (iAnchorBottomToolbarExt = (IAnchorBottomToolbarExt) anchorBottomToolbar.castToOrNull(IAnchorBottomToolbarExt.class)) == null) {
            return null;
        }
        return iAnchorBottomToolbarExt.getAnchorLinkmicentrance();
    }

    public static boolean LJI() {
        String leadPkFreqKey;
        IAnchorLinkmicEntranceInfo iAnchorLinkmicEntranceInfoLIZJ = LIZJ();
        if (iAnchorLinkmicEntranceInfoLIZJ != null) {
            leadPkFreqKey = iAnchorLinkmicEntranceInfoLIZJ.getLeadPkFreqKey();
        } else {
            leadPkFreqKey = null;
        }
        if (leadPkFreqKey == null || leadPkFreqKey.length() == 0) {
            return false;
        }
        return !Intrinsics.areEqual(AnonymousClass1768.LJZ.getValue(null, AnonymousClass1768.LIZ[95]), leadPkFreqKey);
    }

    public static void LJII() {
        String leadPkFreqKey;
        IAnchorLinkmicEntranceInfo iAnchorLinkmicEntranceInfoLIZJ = LIZJ();
        if (iAnchorLinkmicEntranceInfoLIZJ != null) {
            leadPkFreqKey = iAnchorLinkmicEntranceInfoLIZJ.getLeadPkFreqKey();
        } else {
            leadPkFreqKey = null;
        }
        if (C1419620mw9.LIZ(leadPkFreqKey)) {
            if (leadPkFreqKey == null) {
                leadPkFreqKey = "";
            }
            KProperty<Object>[] kPropertyArr = AnonymousClass1768.LIZ;
            AnonymousClass1768.LJZ.setValue(null, AnonymousClass1768.LIZ[95], leadPkFreqKey);
        }
    }

    public final C17A8 LIZLLL() {
        IAnchorLinkmicEntranceInfo iAnchorLinkmicEntranceInfoLIZJ;
        String text;
        PkPanelType pkPanelType;
        if (LJIIIZ() && (iAnchorLinkmicEntranceInfoLIZJ = LIZJ()) != null) {
            int panelType = iAnchorLinkmicEntranceInfoLIZJ.getPanelType();
            IImageModel icon = iAnchorLinkmicEntranceInfoLIZJ.getIcon();
            if (icon != null && (text = iAnchorLinkmicEntranceInfoLIZJ.getText()) != null) {
                String wordType = iAnchorLinkmicEntranceInfoLIZJ.getWordType();
                if (panelType == 1) {
                    pkPanelType = PkPanelType.Anchor;
                } else {
                    pkPanelType = PkPanelType.PK;
                }
                return new C17A8(pkPanelType, new C17A5(IconResMode.IMAGE_MODEL, icon, null), text, wordType);
            }
        }
        return this.LIZ;
    }

    public static boolean LJIIIZ() {
        IAnchorLinkmicEntranceInfo iAnchorLinkmicEntranceInfoLIZJ;
        IRoom room;
        if (!LIZIZ() || (iAnchorLinkmicEntranceInfoLIZJ = LIZJ()) == null) {
            return false;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if ((interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null && room.isLiveTypeAudio()) || !C1419620mw9.LIZ(iAnchorLinkmicEntranceInfoLIZJ.getText()) || !LIZ(iAnchorLinkmicEntranceInfoLIZJ.getIcon()) || !LIZ(iAnchorLinkmicEntranceInfoLIZJ.getPkIcon()) || !LIZ(iAnchorLinkmicEntranceInfoLIZJ.getAnchorIcon()) || !LIZ(iAnchorLinkmicEntranceInfoLIZJ.getLink2PkImage()) || !LIZ(iAnchorLinkmicEntranceInfoLIZJ.getPk2LinkImage()) || !LIZ(iAnchorLinkmicEntranceInfoLIZJ.getLeadPkImage())) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(IImageModel iImageModel) {
        String str;
        List<String> urls;
        if (iImageModel != null && (urls = iImageModel.getUrls()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
        } else {
            str = null;
        }
        return C1419620mw9.LIZ(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJ(PkPanelType type) {
        String str;
        String text;
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == PkPanelType.PK) {
            str = (String) AnonymousClass1768.LJZI.getValue(null, AnonymousClass1768.LIZ[96]);
            if (str.length() == 0) {
                str = "PK";
            }
        } else {
            str = (String) AnonymousClass1768.LJZL.getValue(null, AnonymousClass1768.LIZ[97]);
            if (str.length() == 0) {
                str = "连主播";
            }
        }
        IAnchorLinkmicEntranceInfo iAnchorLinkmicEntranceInfoLIZJ = LIZJ();
        if (iAnchorLinkmicEntranceInfoLIZJ == null) {
            return str;
        }
        C17AG c17ag = PkPanelType.Companion;
        Integer numValueOf = Integer.valueOf(iAnchorLinkmicEntranceInfoLIZJ.getPanelType());
        c17ag.getClass();
        if (C17AG.LIZ(numValueOf) == type && (text = iAnchorLinkmicEntranceInfoLIZJ.getText()) != null) {
            return text;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJFF(PkPanelType type) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == PkPanelType.PK) {
            str = (String) AnonymousClass1768.LL.getValue(null, AnonymousClass1768.LIZ[98]);
        } else {
            str = (String) AnonymousClass1768.LLD.getValue(null, AnonymousClass1768.LIZ[99]);
        }
        IAnchorLinkmicEntranceInfo iAnchorLinkmicEntranceInfoLIZJ = LIZJ();
        if (iAnchorLinkmicEntranceInfoLIZJ == null) {
            return str;
        }
        C17AG c17ag = PkPanelType.Companion;
        Integer numValueOf = Integer.valueOf(iAnchorLinkmicEntranceInfoLIZJ.getPanelType());
        c17ag.getClass();
        if (C17AG.LIZ(numValueOf) == type) {
            return iAnchorLinkmicEntranceInfoLIZJ.getWordType();
        }
        return str;
    }

    public static void LJIIIIZZ(PkPanelType type, String text, String wordType) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(wordType, "wordType");
        if (text.length() == 0) {
            return;
        }
        Integer numValueOf = Integer.valueOf(type.toConstInt());
        Preference preference = AnonymousClass1768.LJLZ;
        KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
        preference.setValue(null, kPropertyArr[94], numValueOf);
        if (type == PkPanelType.PK) {
            AnonymousClass1768.LJZI.setValue(null, kPropertyArr[96], text);
            AnonymousClass1768.LL.setValue(null, kPropertyArr[98], wordType);
        }
        if (type == PkPanelType.Anchor) {
            AnonymousClass1768.LJZL.setValue(null, kPropertyArr[97], text);
            AnonymousClass1768.LLD.setValue(null, kPropertyArr[99], wordType);
        }
    }
}
