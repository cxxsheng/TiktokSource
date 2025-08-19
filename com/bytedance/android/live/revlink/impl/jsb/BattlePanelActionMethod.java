package com.bytedance.android.live.revlink.impl.jsb;

import X.AbstractC20930516oe;
import X.C1408090mdY;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C17NC;
import X.C20863616dr;
import X.C20864516e0;
import X.C20867316eS;
import X.C20876516fw;
import X.C20900116jk;
import X.C20901916k2;
import X.C20902216k5;
import X.C20903616kJ;
import X.C20939316q4;
import X.C20982016wx;
import X.C20985616xX;
import X.C20991216yR;
import X.C20991416yT;
import X.C20991716yW;
import X.C210103173q;
import X.C210231178o;
import X.C21076317Ta;
import X.C21198317qk;
import X.C21247817yj;
import X.InterfaceC1162204Zt;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1647280srL;
import X.InterfaceC20862616dh;
import X.InterfaceC20862716di;
import X.InterfaceC20887716hk;
import X.InterfaceC20901816k1;
import X.InterfaceC20906416kl;
import X.InterfaceC20907116ks;
import X.InterfaceC20912116lg;
import X.InterfaceC20964616u9;
import X.InterfaceC20986216xd;
import X.InterfaceC20986416xf;
import X.InterfaceC21248317yo;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.browser.jsbridge.base.BattlePanelActionResultModel;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.AnchorLinkDebugDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInLinkSettingDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkFeedbackSwitchDialog;
import com.bytedance.android.live.revlink.impl.pk.vote.InteractVoteStartDialog;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class BattlePanelActionMethod extends C17NC<InterfaceC20986216xd, BattlePanelActionResultModel> {
    public final InterfaceC20901816k1 a;
    public final C21247817yj b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BattlePanelType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BattlePanelType[] $VALUES;
        public static final BattlePanelType Close;
        public static final BattlePanelType DebugInfoPanel;
        public static final BattlePanelType FeedbackPanel;
        public static final BattlePanelType InvitePanel;
        public static final BattlePanelType ModeChoosePanel;
        public static final BattlePanelType QuitTopConfirmDialog;
        public static final BattlePanelType SettingPanel;
        public static final BattlePanelType TeamPkMatchPanel;
        public static final BattlePanelType VoteStartPanel;
        public final int type;

        public static EnumEntries<BattlePanelType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static BattlePanelType[] values() {
            return (BattlePanelType[]) $VALUES.clone();
        }

        static {
            BattlePanelType battlePanelType = new BattlePanelType("DebugInfoPanel", 0, -1);
            DebugInfoPanel = battlePanelType;
            BattlePanelType battlePanelType2 = new BattlePanelType("TeamPkMatchPanel", 1, 1);
            TeamPkMatchPanel = battlePanelType2;
            BattlePanelType battlePanelType3 = new BattlePanelType("InvitePanel", 2, 2);
            InvitePanel = battlePanelType3;
            BattlePanelType battlePanelType4 = new BattlePanelType("ModeChoosePanel", 3, 3);
            ModeChoosePanel = battlePanelType4;
            BattlePanelType battlePanelType5 = new BattlePanelType("SettingPanel", 4, 4);
            SettingPanel = battlePanelType5;
            BattlePanelType battlePanelType6 = new BattlePanelType("Close", 5, 5);
            Close = battlePanelType6;
            BattlePanelType battlePanelType7 = new BattlePanelType("FeedbackPanel", 6, 6);
            FeedbackPanel = battlePanelType7;
            BattlePanelType battlePanelType8 = new BattlePanelType("VoteStartPanel", 7, 7);
            VoteStartPanel = battlePanelType8;
            BattlePanelType battlePanelType9 = new BattlePanelType("QuitTopConfirmDialog", 8, 8);
            QuitTopConfirmDialog = battlePanelType9;
            BattlePanelType[] battlePanelTypeArr = {battlePanelType, battlePanelType2, battlePanelType3, battlePanelType4, battlePanelType5, battlePanelType6, battlePanelType7, battlePanelType8, battlePanelType9};
            $VALUES = battlePanelTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(battlePanelTypeArr);
        }

        public static BattlePanelType valueOf(String str) {
            return (BattlePanelType) Enum.valueOf(BattlePanelType.class, str);
        }

        public BattlePanelType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    @Override // X.C17NC
    public final C21247817yj LJIIIIZZ() {
        return this.b;
    }

    public BattlePanelActionMethod(InterfaceC20901816k1 interfaceC20901816k1) {
        this.a = interfaceC20901816k1;
        InterfaceC20986216xd.LJIJJ.getClass();
        this.b = C21076317Ta.LIZLLL;
    }

    @Override // X.C17NC
    public final void LJIIIZ(InterfaceC21248317yo interfaceC21248317yo, CallContext callContext) throws JSONException {
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20906416kl interfaceC20906416klLLLIIL;
        InterfaceC20906416kl interfaceC20906416klLLLIIL2;
        int iLIZJ;
        char c;
        InterfaceC20964616u9 interfaceC20964616u9O1;
        InterfaceC20907116ks interfaceC20907116ksQ0;
        InterfaceC20887716hk interfaceC20887716hkO;
        InterfaceC20912116lg interfaceC20912116lgLIZ;
        String strI80;
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        C20991216yR c20991216yRLJLJLJ;
        C20991416yT c20991416yTLJJIFFI;
        List<C20991716yW> listLJIIIZ;
        InterfaceC20912116lg interfaceC20912116lgU1;
        MutableLiveData mutableLiveDataIa0;
        InterfaceC20912116lg interfaceC20912116lgU12;
        AbstractC20930516oe abstractC20930516oeOv0;
        String str;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Object obj;
        String string;
        String string2;
        InterfaceC20986216xd param = (InterfaceC20986216xd) interfaceC21248317yo;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        int eventName = param.getEventName();
        String str2 = "";
        Object value = null;
        jSONObject = null;
        JSONObject jSONObject = null;
        value = null;
        value = null;
        if (eventName == BattlePanelType.TeamPkMatchPanel.getType()) {
            JsonObject extra = param.getExtra();
            if (extra != null && (string2 = extra.toString()) != null) {
                jSONObject = new JSONObject(string2);
            }
            InterfaceC20862616dh.a2.getClass();
            C20985616xX c20985616xXLIZ = C20864516e0.LIZ();
            if (c20985616xXLIZ != null) {
                if (jSONObject != null && (obj = jSONObject.get("match_info")) != null && (string = obj.toString()) != null) {
                    str2 = string;
                }
                c20985616xXLIZ.al1(str2);
            }
        } else if (eventName == BattlePanelType.InvitePanel.getType()) {
            InterfaceC20862616dh.a2.getClass();
            C20985616xX c20985616xXLIZ2 = C20864516e0.LIZ();
            if (c20985616xXLIZ2 != null) {
                C20876516fw c20876516fwLJJIIJ = C20901916k2.LJJIIJ();
                if (c20876516fwLJJIIJ != null && (interfaceC1162204ZtCl1 = c20876516fwLJJIIJ.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue() && !C20985616xX.Zk1(c20985616xXLIZ2)) {
                    C21198317qk.LIZ(R.string.__res_0x7f11a70e, 0);
                } else {
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
                    if (interfaceC1487320ohL != null) {
                        interfaceC1487320ohL.getDataCenter();
                    }
                    C20902216k5 c20902216k5LJJIIZ = C20901916k2.LJJIIZ();
                    if (c20902216k5LJJIIZ != null && c20902216k5LJJIIZ.LJII()) {
                        C21198317qk.LIZ(R.string.__res_0x7f119c89, 0);
                    } else {
                        C20900116jk c20900116jkLJIIL = C20901916k2.LJIIL();
                        if (c20900116jkLJIIL != null && c20900116jkLJIIL.LJIIIIZZ()) {
                            C21198317qk.LIZ(R.string.__res_0x7f118f34, 0);
                        } else if (C20903616kJ.LIZ()) {
                            C20900116jk c20900116jkLJIIL2 = C20901916k2.LJIIL();
                            if (c20900116jkLJIIL2 != null && (interfaceC20912116lgLIZ = c20900116jkLJIIL2.LIZ()) != null && interfaceC20912116lgLIZ.ZS()) {
                                Object[] objArr = new Object[1];
                                InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
                                if (interfaceC20912116lgLJJJJ != null) {
                                    strI80 = interfaceC20912116lgLJJJJ.i80();
                                } else {
                                    strI80 = null;
                                }
                                objArr[0] = strI80;
                                C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f118f33, objArr), 0);
                            } else if (C20903616kJ.LIZIZ()) {
                                C21198317qk.LIZ(R.string.__res_0x7f118f30, 0);
                            } else {
                                C21198317qk.LIZ(R.string.__res_0x7f118f32, 0);
                            }
                        }
                        C20939316q4 c20939316q4LJJIIJZLJL = C20901916k2.LJJIIJZLJL();
                        if (c20939316q4LJJIIJZLJL != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("panel_type", "linking_invite");
                            linkedHashMap.put("error_code", 0);
                            linkedHashMap.put("error_msg", "");
                            InterfaceC20901816k1 interfaceC20901816k12 = c20939316q4LJJIIJZLJL.d;
                            if (interfaceC20901816k12 != null && (interfaceC20912116lgU12 = interfaceC20901816k12.U1()) != null && (abstractC20930516oeOv0 = interfaceC20912116lgU12.Ov0()) != null && (str = abstractC20930516oeOv0.LIZJ) != null) {
                                str2 = str;
                            }
                            linkedHashMap.put("pk_stage", str2);
                            InterfaceC20901816k1 interfaceC20901816k13 = c20939316q4LJJIIJZLJL.d;
                            if (interfaceC20901816k13 != null && (interfaceC20912116lgU1 = interfaceC20901816k13.U1()) != null && (mutableLiveDataIa0 = interfaceC20912116lgU1.Ia0()) != null) {
                                value = mutableLiveDataIa0.getValue();
                            }
                            linkedHashMap.put("pk_time_left", String.valueOf(value));
                            InterfaceC20901816k1 interfaceC20901816k14 = c20939316q4LJJIIJZLJL.d;
                            if (interfaceC20901816k14 != null && (interfaceC20862716diLJJZZIII = interfaceC20901816k14.LJJZZIII()) != null && (c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ()) != null && (c20991416yTLJJIFFI = c20991216yRLJLJLJ.LJJIFFI()) != null && (listLJIIIZ = c20991416yTLJJIFFI.LJIIIZ()) != null) {
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIZ, 10));
                                Iterator<T> it = listLJIIIZ.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(Boolean.valueOf(((C20991716yW) it.next()).LJFF));
                                }
                                linkedHashMap.put("mute_list", arrayList);
                            }
                            c20939316q4LJJIIJZLJL.LJJJI(C20867316eS.LIZ(0L), "show_link_invite_panel", linkedHashMap);
                        }
                        InterfaceC20906416kl interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI();
                        if (interfaceC20906416klLJJIFFI != null) {
                            interfaceC20906416klLJJIFFI.I1();
                        }
                    }
                }
            }
        } else if (eventName == BattlePanelType.SettingPanel.getType()) {
            InterfaceC20862616dh.a2.getClass();
            C20985616xX c20985616xXLIZ3 = C20864516e0.LIZ();
            if (c20985616xXLIZ3 != null) {
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1487320ohL interfaceC1487320ohL2 = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
                if (interfaceC1487320ohL2 != null) {
                    C210103173q c210103173q = AnchorInLinkSettingDialog.Companion;
                    IRoom value2 = interfaceC1487320ohL2.getRoomContext().getRoom().getValue();
                    boolean zLJ = C20982016wx.LJ();
                    c210103173q.getClass();
                    C1408090mdY.LIZ(c20985616xXLIZ3.b, C210103173q.LIZ(value2, false, zLJ));
                }
            }
        } else if (eventName == BattlePanelType.Close.getType()) {
            InterfaceC20901816k1 interfaceC20901816k15 = this.a;
            if (interfaceC20901816k15 != null && (interfaceC20887716hkO = interfaceC20901816k15.O()) != null) {
                iLIZJ = interfaceC20887716hkO.LIZJ();
            } else {
                iLIZJ = 0;
            }
            if (C20863616dr.LIZ(iLIZJ, 4)) {
                c = 1;
            } else {
                c = 7;
            }
            if (c == 1) {
                InterfaceC20862616dh.a2.getClass();
                if (C20864516e0.LIZ() != null) {
                    InterfaceC1647280srL pkService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
                    if (pkService != null) {
                        pkService.W2(false);
                    }
                    InterfaceC20964616u9 interfaceC20964616u9LJJIJIL = C20901916k2.LJJIJIL();
                    if (interfaceC20964616u9LJJIJIL != null) {
                        interfaceC20964616u9LJJIJIL.ld(0, "quit_link");
                    }
                }
            } else {
                InterfaceC20901816k1 interfaceC20901816k16 = this.a;
                if (interfaceC20901816k16 != null && (interfaceC20907116ksQ0 = interfaceC20901816k16.q0()) != null) {
                    interfaceC20907116ksQ0.Fg(7, null, false, "ceiling_view_leave", true);
                }
                InterfaceC20901816k1 interfaceC20901816k17 = this.a;
                if (interfaceC20901816k17 != null && (interfaceC20964616u9O1 = interfaceC20901816k17.O1()) != null) {
                    interfaceC20964616u9O1.ld(0, "quit_link");
                }
            }
        } else if (eventName == BattlePanelType.FeedbackPanel.getType()) {
            InterfaceC20862616dh.a2.getClass();
            C20985616xX c20985616xXLIZ4 = C20864516e0.LIZ();
            if (c20985616xXLIZ4 != null) {
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1487320ohL interfaceC1487320ohL3 = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
                if (interfaceC1487320ohL3 != null) {
                    C210231178o c210231178o = PkFeedbackSwitchDialog.Companion;
                    IRoom value3 = interfaceC1487320ohL3.getRoomContext().getRoom().getValue();
                    DataCenter dataCenter = interfaceC1487320ohL3.getDataCenter();
                    c210231178o.getClass();
                    C1408090mdY.LIZ(c20985616xXLIZ4.b, C210231178o.LIZ(value3, dataCenter));
                }
            }
        } else if (eventName == BattlePanelType.VoteStartPanel.getType()) {
            InterfaceC20862616dh.a2.getClass();
            C20985616xX c20985616xXLIZ5 = C20864516e0.LIZ();
            if (c20985616xXLIZ5 != null) {
                InteractVoteStartDialog.Companion.getClass();
                InteractVoteStartDialog interactVoteStartDialog = new InteractVoteStartDialog();
                interactVoteStartDialog.setVoteStartListener(new InterfaceC20986416xf() { // from class: X.16oA
                    @Override // X.InterfaceC20986416xf
                    public final void LIZ(long j, IVoteSetting voteSetting) {
                        C20884516hE c20884516hELLJZIJLIL;
                        InterfaceC20901816k1 interfaceC20901816k18;
                        InterfaceC20912116lg interfaceC20912116lgU13;
                        PkAnchorLauncher pkAnchorLauncherZk1;
                        Intrinsics.checkNotNullParameter(voteSetting, "voteSetting");
                        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
                        if (interfaceC20901816k1LJIIJ != null && (c20884516hELLJZIJLIL = interfaceC20901816k1LJIIJ.LLJZIJLIL()) != null && (interfaceC20901816k18 = c20884516hELLJZIJLIL.LIZ) != null && (interfaceC20912116lgU13 = interfaceC20901816k18.U1()) != null && (pkAnchorLauncherZk1 = interfaceC20912116lgU13.zk1()) != null) {
                            pkAnchorLauncherZk1.LJJIFFI(j, voteSetting);
                        }
                    }
                });
                C1408090mdY.LIZ(c20985616xXLIZ5.b, interactVoteStartDialog);
            }
        } else if (eventName == BattlePanelType.DebugInfoPanel.getType()) {
            InterfaceC20862616dh.a2.getClass();
            C20985616xX c20985616xXLIZ6 = C20864516e0.LIZ();
            if (c20985616xXLIZ6 != null) {
                C1408090mdY.LIZ(c20985616xXLIZ6.b, new AnchorLinkDebugDialog());
            }
        } else if (eventName == BattlePanelType.ModeChoosePanel.getType()) {
            InterfaceC20901816k1 interfaceC20901816k18 = this.a;
            if (interfaceC20901816k18 != null && (interfaceC20906416klLLLIIL2 = interfaceC20901816k18.LLLIIL()) != null) {
                interfaceC20906416klLLLIIL2.Va(param.getExtra());
            }
        } else if (eventName == BattlePanelType.QuitTopConfirmDialog.getType() && (interfaceC20901816k1 = this.a) != null && (interfaceC20906416klLLLIIL = interfaceC20901816k1.LLLIIL()) != null) {
            interfaceC20906416klLLLIIL.w8();
        }
        BattlePanelActionResultModel battlePanelActionResultModel = new BattlePanelActionResultModel();
        battlePanelActionResultModel.LIZ(BattlePanelActionResultModel.Code.Success);
        finishWithResult(battlePanelActionResultModel);
    }
}
