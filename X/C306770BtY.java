package X;

import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.browser.jsbridge.base.StartGuestBattleParamModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkGuestBattleApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.battle.GuestBattleWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.IGuestBattleConfigContent;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfoResponse;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* renamed from: X.0BtY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306770BtY {
    public final GuestBattleWidget LIZ;

    public C306770BtY(GuestBattleWidget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LIZ = widget;
        AbstractC307990BvW abstractC307990BvWLJLLLL = widget.getStore().LJLLLL(C306850Btg.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0BtT
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                this.LIZ.LIZ.getClass();
                if (C306710BtS.LIZIZ) {
                    C306710BtS.LJII();
                }
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(C306840Btf.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0BtW
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                this.LIZ.LIZ.getClass();
                C306710BtS.LJI();
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(C306880Btj.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0BtU
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                this.LIZ.LIZ.getClass();
                if (C306710BtS.LIZIZ) {
                    C306710BtS.LJII();
                }
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(C306870Bti.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0BtX
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                this.LIZ.LIZ.getClass();
                C306710BtS.LJI();
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(C306890Btk.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Btb
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                String str;
                Intrinsics.checkNotNullParameter(store, "store");
                GuestBattleWidget guestBattleWidget = this.LIZ.LIZ;
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                guestBattleWidget.B8(str);
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(new C0CAT() { // from class: X.0Bte
        }, new InterfaceC308020BvZ() { // from class: X.0Btd
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                if (obj != null) {
                    this.LIZ.LIZ.getClass();
                }
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(C306900Btl.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0BtM
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                C306660BtN c306660BtN;
                IGuestBattleConfigContent iGuestBattleConfigContent;
                boolean z;
                Intrinsics.checkNotNullParameter(store, "store");
                if (obj != null && (iGuestBattleConfigContent = (c306660BtN = (C306660BtN) obj).LIZ) != null) {
                    C306770BtY c306770BtY = this.LIZ;
                    if (iGuestBattleConfigContent.is_anchor_involved() != 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int last_battle_duration_by_anchor = (int) iGuestBattleConfigContent.getLast_battle_duration_by_anchor();
                    if (c306770BtY.LIZ.getRoom() != null && c306770BtY.LIZ.getRoom().getAnchorABMap() != null && !Intrinsics.areEqual(ProfileManager.VERSION, c306770BtY.LIZ.getRoom().getAnchorABMap().get("live_linkmic_battle_optimize"))) {
                        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LINK_MIC_GUEST_BATTLE_ANCHOR_ENABLE;
                        Boolean bool = Boolean.FALSE;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, bool);
                    } else {
                        PluginProperty<Boolean> pluginProperty2 = LiveInfraPluginProperties.LINK_MIC_GUEST_BATTLE_ANCHOR_ENABLE;
                        Boolean boolValueOf = Boolean.valueOf(z);
                        pluginProperty2.getClass();
                        C289910BHu.LJ(pluginProperty2, boolValueOf);
                    }
                    if (last_battle_duration_by_anchor > 0) {
                        PluginProperty<Integer> pluginProperty3 = LiveInfraPluginProperties.GUEST_BATTLE_SELECT_DURATION;
                        Integer numValueOf = Integer.valueOf(last_battle_duration_by_anchor);
                        pluginProperty3.getClass();
                        C289910BHu.LJ(pluginProperty3, numValueOf);
                    }
                    int loserNum = (int) iGuestBattleConfigContent.getLoserNum();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#GuestBattleDebug# [handleGuestBattleSetting] from: ");
                    sb.append(c306660BtN.LIZIZ);
                    sb.append(", loserNum: ");
                    sb.append(loserNum);
                    sb.append(", anchorIn: ");
                    sb.append(z);
                    sb.append(", battleDuration: ");
                    sb.append(last_battle_duration_by_anchor);
                    ALogger.d("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
                    if (loserNum > 0) {
                        PluginProperty<Integer> pluginProperty4 = LiveInfraPluginProperties.GUEST_BATTLE_LOSER_NUM;
                        Integer numValueOf2 = Integer.valueOf(loserNum);
                        pluginProperty4.getClass();
                        C289910BHu.LJ(pluginProperty4, numValueOf2);
                        C306580BtF.k.getClass();
                        C306580BtF c306580BtFLIZIZ = C306570BtE.LIZIZ();
                        if (c306580BtFLIZIZ == null) {
                            return;
                        }
                        C951570alE c951570alE = c306580BtFLIZIZ.h;
                        KProperty<?>[] kPropertyArr = C306580BtF.l;
                        ((InterfaceC1162304Zu) c951570alE.LIZ(c306580BtFLIZIZ, kPropertyArr[6])).setValue(Integer.valueOf(loserNum));
                        ((InterfaceC1162304Zu) c306580BtFLIZIZ.i.LIZ(c306580BtFLIZIZ, kPropertyArr[7])).setValue(Integer.valueOf(loserNum));
                    }
                    PluginProperty<Integer> pluginProperty5 = LiveInfraPluginProperties.GUEST_BATTLE_SCORE_TYPE;
                    Integer numValueOf3 = Integer.valueOf(iGuestBattleConfigContent.getScoreType());
                    pluginProperty5.getClass();
                    C289910BHu.LJ(pluginProperty5, numValueOf3);
                }
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(C306860Bth.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Bta
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                InterfaceC307540Bun store2 = this.LIZ.LIZ.getStore();
                if (store2 != null) {
                    store2.onDestory();
                }
            }
        });
        AbstractC307990BvW abstractC307990BvWLJLLLL2 = widget.getStore().LJLLLL(C306050BsO.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0BtQ
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) throws JSONException {
                boolean z;
                int iBl1;
                int iIntValue;
                int iIntValue2;
                int iIntValue3;
                boolean z2;
                int iIntValue4;
                int iIntValue5;
                String strJ5;
                Object obj2;
                String str;
                Intrinsics.checkNotNullParameter(store, "store");
                if (new SSettingKey<Boolean>() { // from class: X.0BtR
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    C308930Bx2.LJFF();
                    ALogger.i("GuestBattle", "StartGuestBattle migrated to Lynx side, native do not request start.");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("StartGuestBattleMethod ");
                sb.append(obj);
                ALogger.w("GuestBattleV", StringBuilderCache.release(sb));
                if (obj == null) {
                    return;
                }
                StartGuestBattleParamModel startGuestBattleParamModel = (StartGuestBattleParamModel) obj;
                Integer openType = startGuestBattleParamModel.getOpenType();
                String str2 = "";
                if (openType != null && openType.intValue() == 1) {
                    Integer duration = startGuestBattleParamModel.getDuration();
                    if (duration != null) {
                        iIntValue2 = duration.intValue();
                    } else {
                        iIntValue2 = 900;
                    }
                    Integer loserNum = startGuestBattleParamModel.getLoserNum();
                    if (loserNum != null) {
                        iIntValue3 = loserNum.intValue();
                    } else {
                        iIntValue3 = 1;
                    }
                    Integer numIsAnchorInvolved = startGuestBattleParamModel.isAnchorInvolved();
                    if (numIsAnchorInvolved != null && numIsAnchorInvolved.intValue() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Integer scoreType = startGuestBattleParamModel.getScoreType();
                    if (scoreType != null) {
                        iIntValue4 = scoreType.intValue();
                    } else {
                        iIntValue4 = -1;
                    }
                    Integer uiType = startGuestBattleParamModel.getUiType();
                    if (uiType != null) {
                        iIntValue5 = uiType.intValue();
                    } else {
                        iIntValue5 = 0;
                    }
                    PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.GUEST_BATTLE_SELECT_DURATION;
                    Integer numValueOf = Integer.valueOf(iIntValue2);
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, numValueOf);
                    PluginProperty<Integer> pluginProperty2 = LiveInfraPluginProperties.GUEST_BATTLE_LOSER_NUM;
                    Integer numValueOf2 = Integer.valueOf(iIntValue3);
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, numValueOf2);
                    PluginProperty<Boolean> pluginProperty3 = LiveInfraPluginProperties.LINK_MIC_GUEST_BATTLE_ANCHOR_ENABLE;
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    pluginProperty3.getClass();
                    C289910BHu.LJ(pluginProperty3, boolValueOf);
                    PluginProperty<Integer> pluginProperty4 = LiveInfraPluginProperties.GUEST_BATTLE_SCORE_TYPE;
                    Integer numValueOf3 = Integer.valueOf(iIntValue4);
                    pluginProperty4.getClass();
                    C289910BHu.LJ(pluginProperty4, numValueOf3);
                    PluginProperty<Integer> pluginProperty5 = LiveInfraPluginProperties.GUEST_BATTLE_UI_TYPE;
                    Integer numValueOf4 = Integer.valueOf(iIntValue5);
                    pluginProperty5.getClass();
                    C289910BHu.LJ(pluginProperty5, numValueOf4);
                    C306580BtF.k.getClass();
                    InterfaceC306560BtD interfaceC306560BtDLIZJ = C306570BtE.LIZJ();
                    if (interfaceC306560BtDLIZJ == null || (strJ5 = interfaceC306560BtDLIZJ.J5(iIntValue2, iIntValue3, iIntValue4, iIntValue5, z2)) == null) {
                        strJ5 = "";
                    }
                    if (strJ5.length() > 0) {
                        C308930Bx2.LJ(strJ5);
                    }
                    String requestPage = this.LIZ.LIZ.s;
                    Intrinsics.checkNotNullParameter(requestPage, "requestPage");
                    HashMap map = new HashMap();
                    String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                    currentUserIdStr.toString();
                    map.put("user_id", currentUserIdStr);
                    map.put("user_cnt", String.valueOf(C309430Bxq.LJJJI()));
                    map.put("game_name", "bomb");
                    map.put("game_time", String.valueOf(iIntValue2));
                    map.put("action_type", "new_game");
                    String str3 = ProfileManager.VERSION;
                    if (!z2) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    map.put("is_anchor_in", obj2);
                    TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                    if (!TalkRoomLogUtils.LJJIIZ()) {
                        str3 = "0";
                    }
                    map.put("if_enlarge", str3);
                    map.put("heart_break_cnt", String.valueOf(iIntValue3));
                    map.put("out_cnt", String.valueOf(iIntValue3));
                    if (iIntValue5 == 1) {
                        str = "flexible";
                    } else {
                        str = "classic";
                    }
                    map.put("play_layout", str);
                    map.put("request_page", requestPage);
                    TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
                    TalkRoomLogUtils.LLIIIZ(map);
                    map.put("compete_mode", String.valueOf(iIntValue4));
                    MiddlewareLiveLogger.inst().sendLog("livesdk_connection_game_window_start", map, IRoom.class);
                    return;
                }
                Integer numLIZ = LiveInfraPluginProperties.GUEST_BATTLE_SELECT_DURATION.LIZ();
                Integer numLIZ2 = LiveInfraPluginProperties.GUEST_BATTLE_LOSER_NUM.LIZ();
                if (LiveInfraPluginProperties.LINK_MIC_GUEST_BATTLE_ANCHOR_ENABLE.LIZ().booleanValue() && C306670BtO.LIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                C306580BtF.k.getClass();
                if (C306570BtE.LIZIZ() != null) {
                    iBl1 = C306580BtF.bl1();
                } else {
                    iBl1 = 0;
                }
                Integer numLIZ3 = LiveInfraPluginProperties.GUEST_BATTLE_UI_TYPE.LIZ();
                if (numLIZ3 != null) {
                    iIntValue = numLIZ3.intValue();
                } else {
                    iIntValue = 0;
                }
                InterfaceC306560BtD interfaceC306560BtDLIZJ2 = C306570BtE.LIZJ();
                if (interfaceC306560BtDLIZJ2 != null) {
                    Intrinsics.checkNotNull(numLIZ);
                    int iIntValue6 = numLIZ.intValue();
                    Intrinsics.checkNotNull(numLIZ2);
                    String strJ52 = interfaceC306560BtDLIZJ2.J5(iIntValue6, numLIZ2.intValue(), iBl1, iIntValue, z);
                    if (strJ52 != null) {
                        str2 = strJ52;
                    }
                }
                if (str2.length() <= 0) {
                    return;
                }
                C308930Bx2.LJ(str2);
            }
        });
        abstractC307990BvWLJLLLL2.LJLLLL(C305990BsI.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0BtZ
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FinishGuestBattleMethod ");
                sb.append(obj);
                ALogger.w("GuestBattleV", StringBuilderCache.release(sb));
                this.LIZ.LIZ.th(2);
            }
        });
        abstractC307990BvWLJLLLL2.LJLLLL(C306030BsM.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Bwz
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ResumeGuestBattleMethod ");
                sb.append(obj);
                ALogger.w("GuestBattleV", StringBuilderCache.release(sb));
                GuestBattleWidget guestBattleWidget = this.LIZ.LIZ;
                AbstractC308950Bx4 abstractC308950Bx4LIZ = guestBattleWidget.n.LIZ();
                abstractC308950Bx4LIZ.getClass();
                if (!(abstractC308950Bx4LIZ instanceof C309400Bxn)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("battle already resumed ");
                    sb2.append(guestBattleWidget.uh());
                    ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb2));
                    return;
                }
                ALogger.i("[GuestBattle]GuestBattleWidget", "GuestBattle.Request.Resume.Send");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Single<C12M5<IGuestBattleInfoResponse>> singleResumeBattle = ((LinkGuestBattleApi) LiveClient.get().getService(LinkGuestBattleApi.class)).resumeBattle(guestBattleWidget.getRoom().getId(), (int) guestBattleWidget.k);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                ((InterfaceC1419010mvA) singleResumeBattle.compose(new C945080aal()).as(C1634230sWI.LJ(C1295704vQ.LIZIZ(guestBattleWidget.context)))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(guestBattleWidget, jCurrentTimeMillis, 54), 153), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(guestBattleWidget, jCurrentTimeMillis, 55), 153));
            }
        });
        abstractC307990BvWLJLLLL2.LJLLLL(C306010BsK.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Bx0
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PauseGuestBattleMethod ");
                sb.append(obj);
                ALogger.w("GuestBattleV", StringBuilderCache.release(sb));
                GuestBattleWidget guestBattleWidget = this.LIZ.LIZ;
                AbstractC308950Bx4 abstractC308950Bx4LIZ = guestBattleWidget.n.LIZ();
                abstractC308950Bx4LIZ.getClass();
                if (abstractC308950Bx4LIZ instanceof C309400Bxn) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("battle already paused ");
                    sb2.append(guestBattleWidget.uh());
                    ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb2));
                    return;
                }
                ALogger.i("[GuestBattle]GuestBattleWidget", "GuestBattle.Request.Pause.Send");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Single<C12M5<IGuestBattleInfoResponse>> singlePauseBattle = ((LinkGuestBattleApi) LiveClient.get().getService(LinkGuestBattleApi.class)).pauseBattle(guestBattleWidget.getRoom().getId());
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                ((InterfaceC1419010mvA) singlePauseBattle.compose(new C945080aal()).as(C1634230sWI.LJ(C1295704vQ.LIZIZ(guestBattleWidget.context)))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(guestBattleWidget, jCurrentTimeMillis, 52), 153), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(guestBattleWidget, jCurrentTimeMillis, 53), 153));
            }
        });
        abstractC307990BvWLJLLLL2.LJLLLL(new C0CAT() { // from class: X.0Btm
        }, new InterfaceC308020BvZ() { // from class: X.0Btc
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                String str;
                Intrinsics.checkNotNullParameter(store, "store");
                if (obj != null) {
                    str = (String) obj;
                } else {
                    str = "";
                }
                this.LIZ.LIZ.H4(str);
            }
        });
    }
}
