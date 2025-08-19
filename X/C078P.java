package X;

import Y.AComparatorS57S0000000_3;
import com.bytedance.android.live.commonui.UNABLE_NAME_EQUALS;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarConstraints;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarSlot;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarReasonTag;
import com.bytedance.android.livesdk.config.LIVE_AUDIENCE_MINI_APP_COMMERCE_BOTH_EXISTED;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.078P, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C078P implements InterfaceC18534077p {
    public static final List<ExtendedToolbarButton> LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new ExtendedToolbarButton[]{ToolbarButton.INTERACTION_ROOM.extended(), ToolbarButton.PK.extended(), ToolbarButton.INTERACTION.extended(), ToolbarButton.INTERACTION_AUDIENCE.extended()});
    public DataCenter LIZ;
    public final ToolbarConstraints LIZIZ;
    public final AnonymousClass0787 LIZJ;
    public final Map<ExtendedToolbarButton, ToolbarSlot> LIZLLL;
    public final Map<ExtendedToolbarButton, ToolbarSlot> LJ;

    @Override // X.InterfaceC18534077p
    public final Map<ExtendedToolbarButton, ToolbarSlot> LIZIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC18534077p
    public final ToolbarConstraints LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC18534077p
    public final Map<ExtendedToolbarButton, ToolbarSlot> LJII() {
        return this.LIZLLL;
    }

    public final int LJIIJJI() {
        return this.LJ.size();
    }

    public final boolean LJIILL() {
        Integer value;
        if (DataCenterExtensionsKt.isAnchor(this.LIZ, false) || (value = C917970Zt2.LJ.getValue()) == null || value.intValue() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC18534077p
    public final ArrayList<ExtendedToolbarButton> LIZLLL() {
        if (((LinkedHashMap) this.LJ).keySet() == null) {
            return null;
        }
        ArrayList<ExtendedToolbarButton> arrayList = new ArrayList<>(((LinkedHashMap) this.LJ).keySet());
        Collections.sort(arrayList, new AComparatorS57S0000000_3(13));
        return arrayList;
    }

    @Override // X.InterfaceC18534077p
    public final String LJ() {
        if (((LinkedHashMap) this.LJ).keySet().isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        ArrayList<ExtendedToolbarButton> arrayListLIZLLL = LIZLLL();
        if (arrayListLIZLLL != null) {
            Iterator<ExtendedToolbarButton> it = arrayListLIZLLL.iterator();
            while (it.hasNext()) {
                sb.append(it.next().LJFF());
                sb.append(" ");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final int LJIILIIL() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        LiveToolbarData liveToolbarData;
        int iIntValue = 0;
        int i = 5;
        if (!DataCenterExtensionsKt.isPortrait(this.LIZ, true)) {
            if (DataCenterExtensionsKt.room(this.LIZ).isMergeVSRoom()) {
                return 5;
            }
            return 7;
        }
        if (DataCenterExtensionsKt.isAnchor(this.LIZ, false)) {
            i = 6;
        }
        if (!DataCenterExtensionsKt.isAnchor(this.LIZ, false) && Intrinsics.areEqual(C917970Zt2.LJIIJJI.getValue(), Boolean.TRUE)) {
            i = 4;
        }
        if (LJIILL()) {
            List<ExtendedToolbarButton> list = LJFF;
            if ((list instanceof Collection) && list.isEmpty()) {
                i--;
            } else {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (this.LJ.containsKey(it.next())) {
                        break;
                    }
                }
                i--;
            }
        }
        DataCenterExtensionsKt.isAnchor(this.LIZ, false);
        if (VrUtils.LIZJ(this.LIZ) && !C1884107Jk.LIZIZ(DataCenterExtensionsKt.room(this.LIZ))) {
            i = 3;
        }
        if (C669060Q6b.LIZ.getValue().booleanValue() && !DataCenterExtensionsKt.isAnchor(this.LIZ, false)) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZ, 0L, 2);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (liveToolbarData = value.toolbarData) != null) {
                iIntValue = liveToolbarData.getMaxCount().intValue();
            }
            return Math.max(iIntValue, i);
        }
        return i;
    }

    @Override // X.InterfaceC18534077p
    public final int LJIIIIZZ(ExtendedToolbarButton btn) {
        Intrinsics.checkNotNullParameter(btn, "btn");
        ArrayList<ExtendedToolbarButton> arrayListLIZLLL = LIZLLL();
        if (arrayListLIZLLL != null) {
            return arrayListLIZLLL.indexOf(btn);
        }
        return -1;
    }

    public final void LJIILJJIL(ExtendedToolbarButton extendedToolbarButton) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtDl1 = roomContextLIZLLL.Dl1()) != null && interfaceC1162204ZtDl1.getValue().booleanValue()) {
            C07GT c07gtLIZLLL = C07GT.LIZLLL();
            int iLJIIIIZZ = LJIIIIZZ(extendedToolbarButton);
            c07gtLIZLLL.getClass();
            C07GT.LJI("livesdk_toolbar_icon_off", extendedToolbarButton, iLJIIIIZZ);
        }
    }

    public C078P(DataCenter dataCenter) {
        ToolbarConstraints toolbarConstraints;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        StringBuilder sb = new StringBuilder();
        sb.append(DataCenterExtensionsKt.isAnchor(dataCenter, false));
        Integer value = C917970Zt2.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        sb.append(value.intValue());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Map<String, WeakReference<ToolbarConstraints>> map = ToolbarConstraints.LJFF;
        Reference reference = (Reference) ((LinkedHashMap) map).get(string);
        if (reference != null && (toolbarConstraints = (ToolbarConstraints) reference.get()) != null) {
            toolbarConstraints.LIZJ = dataCenter;
        } else {
            try {
                if (DataCenterExtensionsKt.isAnchor(dataCenter, false)) {
                    toolbarConstraints = new ToolbarConstraints() { // from class: X.077R
                        public final List<ToolbarSlot> LJI;

                        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarConstraints
                        public final List<ToolbarSlot> LIZ() {
                            return this.LJI;
                        }

                        {
                            ToolbarSlot[] toolbarSlotArr = new ToolbarSlot[11];
                            ToolbarSlot toolbarSlot = new ToolbarSlot();
                            toolbarSlot.LJFF(1000);
                            toolbarSlot.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("CHANNEL_COMMENT"));
                            toolbarSlotArr[0] = toolbarSlot;
                            ToolbarSlot toolbarSlot2 = new ToolbarSlot();
                            toolbarSlot2.LJFF(1000);
                            toolbarSlot2.LJ().add(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"GAME_GUESS", "OPEN_PLATFORM_LYNX_GAME"}));
                            toolbarSlotArr[1] = toolbarSlot2;
                            ToolbarSlot toolbarSlot3 = new ToolbarSlot();
                            toolbarSlot3.LJFF(602);
                            toolbarSlot3.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("AUTO_CAR"));
                            toolbarSlotArr[2] = toolbarSlot3;
                            ToolbarSlot toolbarSlot4 = new ToolbarSlot();
                            toolbarSlot4.LJFF(1000);
                            toolbarSlot4.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("INTERACT_GAME"));
                            toolbarSlotArr[3] = toolbarSlot4;
                            ToolbarSlot toolbarSlot5 = new ToolbarSlot();
                            toolbarSlot5.LJFF(1000);
                            toolbarSlot5.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("BROADCAST_EFFECT"));
                            toolbarSlotArr[4] = toolbarSlot5;
                            ToolbarSlot toolbarSlot6 = new ToolbarSlot();
                            toolbarSlot6.LJFF(601);
                            List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"COMMERCE", "LITTLE_GAME", "TRANSFORM_WIDGET", "GROUP_PURCHASE", "WELFARE", "GAME_PROMOTE", "TICKET_SALE_ANCHOR"});
                            C18520077b c18520077b = new SettingKey<Boolean>() { // from class: X.077b
                                {
                                    Boolean bool = Boolean.TRUE;
                                }
                            };
                            if (c18520077b.getValue().booleanValue()) {
                                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listListOf);
                                mutableList.remove("GAME_PROMOTE");
                                listListOf = CollectionsKt___CollectionsKt.toList(mutableList);
                            }
                            toolbarSlot6.LJ().add(listListOf);
                            toolbarSlotArr[5] = toolbarSlot6;
                            ToolbarSlot toolbarSlot7 = new ToolbarSlot();
                            toolbarSlot7.LJFF(602);
                            toolbarSlot7.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("OPEN_PLATFORM_MINI_APP"));
                            toolbarSlotArr[6] = toolbarSlot7;
                            ToolbarSlot toolbarSlot8 = new ToolbarSlot();
                            toolbarSlot8.LJFF(603);
                            if (c18520077b.getValue().booleanValue()) {
                                toolbarSlot8.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("GAME_PROMOTE"));
                            }
                            toolbarSlotArr[7] = toolbarSlot8;
                            ToolbarSlot toolbarSlot9 = new ToolbarSlot();
                            toolbarSlot9.LJFF(1000);
                            toolbarSlot9.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("CLOSE_ROOM"));
                            toolbarSlotArr[8] = toolbarSlot9;
                            ToolbarSlot toolbarSlot10 = new ToolbarSlot();
                            toolbarSlot10.LJFF(1000);
                            toolbarSlot10.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("MORE"));
                            toolbarSlotArr[9] = toolbarSlot10;
                            ToolbarSlot toolbarSlot11 = new ToolbarSlot();
                            toolbarSlot11.LJFF(600);
                            toolbarSlot11.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("LIVE_IM_ENTRANCE"));
                            toolbarSlotArr[10] = toolbarSlot11;
                            this.LJI = CollectionsKt__CollectionsKt.listOf((Object[]) toolbarSlotArr);
                        }
                    };
                } else {
                    toolbarConstraints = new ToolbarConstraints() { // from class: X.077P
                        public final List<ToolbarSlot> LJI;

                        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarConstraints
                        public final List<ToolbarSlot> LIZ() {
                            return this.LJI;
                        }

                        {
                            List<String> listListOf;
                            ToolbarSlot[] toolbarSlotArr = new ToolbarSlot[27];
                            ToolbarSlot toolbarSlot = new ToolbarSlot();
                            toolbarSlot.LJFF(1000);
                            toolbarSlot.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("CHAT_CHANNEL_LANDSCAPE"));
                            toolbarSlotArr[0] = toolbarSlot;
                            ToolbarSlot toolbarSlot2 = new ToolbarSlot();
                            toolbarSlot2.LJFF(1000);
                            toolbarSlot2.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("ROOM_CHANNEL_LANDSCAPE"));
                            toolbarSlotArr[1] = toolbarSlot2;
                            ToolbarSlot toolbarSlot3 = new ToolbarSlot();
                            toolbarSlot3.LJFF(1000);
                            toolbarSlot3.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("VS_FAST_PLAY"));
                            toolbarSlotArr[2] = toolbarSlot3;
                            ToolbarSlot toolbarSlot4 = new ToolbarSlot();
                            toolbarSlot4.LJFF(1000);
                            toolbarSlot4.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("CAST_FEED_BACK"));
                            toolbarSlotArr[3] = toolbarSlot4;
                            ToolbarSlot toolbarSlot5 = new ToolbarSlot();
                            toolbarSlot5.LJFF(1000);
                            toolbarSlot5.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("CAST_REFRESH"));
                            toolbarSlotArr[4] = toolbarSlot5;
                            ToolbarSlot toolbarSlot6 = new ToolbarSlot();
                            toolbarSlot6.LJFF(1000);
                            toolbarSlot6.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("VS_VIDEO_QUALITY"));
                            toolbarSlotArr[5] = toolbarSlot6;
                            ToolbarSlot toolbarSlot7 = new ToolbarSlot();
                            toolbarSlot7.LJFF(LivePhotoEditExperiments.DEFAULT);
                            toolbarSlot7.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("GAME_GUESS"));
                            toolbarSlotArr[6] = toolbarSlot7;
                            ToolbarSlot toolbarSlot8 = new ToolbarSlot();
                            toolbarSlot8.LJFF(490);
                            toolbarSlot8.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("OPEN_PLATFORM_LYNX_GAME"));
                            toolbarSlotArr[7] = toolbarSlot8;
                            ToolbarSlot toolbarSlot9 = new ToolbarSlot();
                            toolbarSlot9.LJFF(499);
                            toolbarSlot9.LJ().add(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"INTERACTION_AUDIENCE", "INTERACTION"}));
                            toolbarSlotArr[8] = toolbarSlot9;
                            ToolbarSlot toolbarSlot10 = new ToolbarSlot();
                            toolbarSlot10.LJFF(501);
                            LIVE_AUDIENCE_MINI_APP_COMMERCE_BOTH_EXISTED live_audience_mini_app_commerce_both_existed = LIVE_AUDIENCE_MINI_APP_COMMERCE_BOTH_EXISTED.INSTANCE;
                            if (live_audience_mini_app_commerce_both_existed.getValue().booleanValue()) {
                                toolbarSlot10.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("OPEN_PLATFORM_MINI_APP"));
                            }
                            toolbarSlotArr[9] = toolbarSlot10;
                            ToolbarSlot toolbarSlot11 = new ToolbarSlot();
                            toolbarSlot11.LJFF(502);
                            if (live_audience_mini_app_commerce_both_existed.getValue().booleanValue()) {
                                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"REPLAY_TICKET_SALE", "TICKET_SALE", "COMMERCE", "LITTLE_GAME", "OPEN_PLATFORM_GAME", "COMMERCE_LIVE_AD", "GROUP_PURCHASE_AUDIENCE", "EASTER_EGG", "WELFARE", "OPEN_PLATFORM_MINI_GAME", "GAME_PROMOTE_AUDIENCE"});
                            } else {
                                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"REPLAY_TICKET_SALE", "TICKET_SALE", "COMMERCE", "LITTLE_GAME", "OPEN_PLATFORM_MINI_APP", "OPEN_PLATFORM_GAME", "COMMERCE_LIVE_AD", "GROUP_PURCHASE_AUDIENCE", "EASTER_EGG", "WELFARE", "OPEN_PLATFORM_MINI_GAME", "GAME_PROMOTE_AUDIENCE"});
                            }
                            toolbarSlot11.LJ().add(listListOf);
                            toolbarSlotArr[10] = toolbarSlot11;
                            ToolbarSlot toolbarSlot12 = new ToolbarSlot();
                            toolbarSlot12.LJFF(400);
                            toolbarSlot12.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("COUPON_EXCHANGE"));
                            toolbarSlot12.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("CASH_EXCHANGE"));
                            toolbarSlot12.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("AUTO_CAR"));
                            toolbarSlot12.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("AIRDROP_GIFT"));
                            toolbarSlot12.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("FAST_GIFT"));
                            toolbarSlotArr[11] = toolbarSlot12;
                            ToolbarSlot toolbarSlot13 = new ToolbarSlot();
                            toolbarSlot13.LJFF(999);
                            toolbarSlot13.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("GIFT"));
                            toolbarSlotArr[12] = toolbarSlot13;
                            ToolbarSlot toolbarSlot14 = new ToolbarSlot();
                            toolbarSlot14.LJFF(996);
                            toolbarSlot14.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("VR_MODE"));
                            toolbarSlotArr[13] = toolbarSlot14;
                            ToolbarSlot toolbarSlot15 = new ToolbarSlot();
                            toolbarSlot15.LJFF(997);
                            toolbarSlot15.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("MULTI_CAMERA_LINKED_ROOM"));
                            toolbarSlotArr[14] = toolbarSlot15;
                            ToolbarSlot toolbarSlot16 = new ToolbarSlot();
                            toolbarSlot16.LJFF(990);
                            toolbarSlot16.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("QUICK_SCREEN_SHOT"));
                            toolbarSlotArr[15] = toolbarSlot16;
                            ToolbarSlot toolbarSlot17 = new ToolbarSlot();
                            toolbarSlot17.LJFF(985);
                            toolbarSlot17.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("ROOM_CHANNEL"));
                            toolbarSlotArr[16] = toolbarSlot17;
                            ToolbarSlot toolbarSlot18 = new ToolbarSlot();
                            toolbarSlot18.LJFF(501);
                            toolbarSlot18.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("VS_MESSAGE_BOARD"));
                            toolbarSlotArr[17] = toolbarSlot18;
                            ToolbarSlot toolbarSlot19 = new ToolbarSlot();
                            toolbarSlot19.LJFF(980);
                            toolbarSlot19.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("VS_ACTIVITY_ONE"));
                            toolbarSlotArr[18] = toolbarSlot19;
                            ToolbarSlot toolbarSlot20 = new ToolbarSlot();
                            toolbarSlot20.LJFF(1000);
                            toolbarSlot20.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("VS_CAST_SCREEN"));
                            toolbarSlotArr[19] = toolbarSlot20;
                            ToolbarSlot toolbarSlot21 = new ToolbarSlot();
                            toolbarSlot21.LJFF(1000);
                            toolbarSlot21.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("SHARE"));
                            toolbarSlotArr[20] = toolbarSlot21;
                            ToolbarSlot toolbarSlot22 = new ToolbarSlot();
                            toolbarSlot22.LJFF(1000);
                            toolbarSlot22.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("MORE"));
                            toolbarSlotArr[21] = toolbarSlot22;
                            ToolbarSlot toolbarSlot23 = new ToolbarSlot();
                            toolbarSlot23.LJFF(501);
                            toolbarSlot23.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("LIVE_IM_ENTRANCE"));
                            toolbarSlotArr[22] = toolbarSlot23;
                            ToolbarSlot toolbarSlot24 = new ToolbarSlot();
                            toolbarSlot24.LJFF(1000);
                            toolbarSlot24.LJ().add(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"DOUYIN_CLOSE", "CLOSE_ROOM"}));
                            toolbarSlotArr[23] = toolbarSlot24;
                            ToolbarSlot toolbarSlot25 = new ToolbarSlot();
                            toolbarSlot25.LJFF(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                            toolbarSlot25.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("SWITCH_VIDEO_QUALITY"));
                            toolbarSlotArr[24] = toolbarSlot25;
                            ToolbarSlot toolbarSlot26 = new ToolbarSlot();
                            toolbarSlot26.LJFF(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                            toolbarSlot26.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("LANDSCAPE_MULTI_TAB"));
                            toolbarSlotArr[25] = toolbarSlot26;
                            ToolbarSlot toolbarSlot27 = new ToolbarSlot();
                            toolbarSlot27.LJFF(1999);
                            toolbarSlot27.LJ().add(CollectionsKt__CollectionsJVMKt.listOf("VS_SELECT_EPISODE"));
                            toolbarSlotArr[26] = toolbarSlot27;
                            this.LJI = CollectionsKt__CollectionsKt.listOf((Object[]) toolbarSlotArr);
                        }
                    };
                }
                toolbarConstraints.LIZJ = dataCenter;
                ToolbarConstraints.Companion.LIZ(toolbarConstraints);
                ToolbarConstraints.Companion.LIZIZ(toolbarConstraints);
                map.put(string, new WeakReference<>(toolbarConstraints));
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.too51", "locon85", "java/io/IOException", ProfileManager.VERSION);
                ALogger.e("ToolbarConstraints", e);
                toolbarConstraints = new ToolbarConstraints();
            }
        }
        this.LIZIZ = toolbarConstraints;
        this.LIZJ = new AnonymousClass0787(this.LIZ, this);
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
    }

    public final void LJIIIZ(ExtendedToolbarButton extendedToolbarButton) {
        ExtendedToolbarButton extendedToolbarButtonMappingFold;
        C1673606aB c1673606aB;
        if (LJIIJJI() >= LJIILIIL() || (extendedToolbarButtonMappingFold = ToolbarButton.mappingFold(extendedToolbarButton)) == null) {
            return;
        }
        ToolbarButton toolbarButton = null;
        if (Intrinsics.areEqual(extendedToolbarButtonMappingFold, ToolbarButton.INTERACTION_MORE.extended())) {
            if ((extendedToolbarButton instanceof C1673606aB) && (c1673606aB = (C1673606aB) extendedToolbarButton) != null) {
                toolbarButton = c1673606aB.i;
            }
            C1673506aA.LJFF().LIZLLL(toolbarButton, new C1815506x4(false));
            C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C1815506x4(false));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fold -> unfold, ");
            sb.append(extendedToolbarButton);
            sb.append(", folded:");
            sb.append(extendedToolbarButtonMappingFold);
            C078U.LIZ(StringBuilderCache.release(sb));
            return;
        }
        if (Intrinsics.areEqual(extendedToolbarButtonMappingFold, ToolbarButton.GAME_PROMOTE_AUDIENCE_MORE.extended())) {
            C1673506aA.LJFF().LIZLLL(ToolbarButton.GAME_PROMOTE_AUDIENCE, new C1815506x4(false));
            return;
        }
        if (Intrinsics.areEqual(extendedToolbarButtonMappingFold, ToolbarButton.ROOM_CHANNEL.extended())) {
            C1673506aA.LJFF().LIZLLL(ToolbarButton.ROOM_CHANNEL, new C1815506x4(false));
            return;
        }
        if (Intrinsics.areEqual(extendedToolbarButtonMappingFold, ToolbarButton.LIVE_IM_ENTRANCE.extended())) {
            C1673506aA.LJFF().LIZLLL(ToolbarButton.LIVE_IM_ENTRANCE, new C1815506x4(false));
            return;
        }
        if (Intrinsics.areEqual(extendedToolbarButtonMappingFold, ToolbarButton.VS_MESSAGE_BOARD.extended())) {
            C1673506aA.LJFF().LIZLLL(ToolbarButton.VS_MESSAGE_BOARD, new C1815506x4(false));
            return;
        }
        Iterator it = ((ArrayList) this.LIZIZ.LJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            ToolbarSlot toolbarSlot = (ToolbarSlot) next;
            if (toolbarSlot.LIZIZ(extendedToolbarButton.LJFF()) || toolbarSlot.LIZIZ(extendedToolbarButtonMappingFold.LJFF())) {
                if (next == null) {
                    return;
                }
                C1673506aA.LIZJ().LJ(extendedToolbarButtonMappingFold);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fold -> unfold, ");
                sb2.append(extendedToolbarButton);
                sb2.append(", folded:");
                sb2.append(extendedToolbarButtonMappingFold);
                C078U.LIZ(StringBuilderCache.release(sb2));
                return;
            }
        }
    }

    @Override // X.InterfaceC18534077p
    public final void LJI(C078V tbm, ExtendedToolbarButton buttonRemove) {
        Intrinsics.checkNotNullParameter(tbm, "tbm");
        Intrinsics.checkNotNullParameter(buttonRemove, "buttonRemove");
        AnonymousClass0787 anonymousClass0787 = this.LIZJ;
        anonymousClass0787.getClass();
        if (Intrinsics.areEqual(buttonRemove, ToolbarButton.FAST_GIFT.extended()) && anonymousClass0787.LIZIZ()) {
            if (C1548605v7.LIZIZ() && AnonymousClass0787.LIZ(tbm)) {
                return;
            }
            if (C1548605v7.LIZJ() && !AnonymousClass0787.LIZ(tbm)) {
                return;
            }
        }
        LJIIL(tbm, buttonRemove, false);
    }

    public final void LJIILLIIL(ExtendedToolbarButton extendedToolbarButton, ToolbarSlot toolbarSlot) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(extendedToolbarButton.LJFF());
        sb.append(" showed");
        C078U.LIZ(StringBuilderCache.release(sb));
        this.LJ.put(extendedToolbarButton, toolbarSlot);
        C078V c078vLJFF = C1673506aA.LJFF();
        Intrinsics.checkNotNull(c078vLJFF, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        c078vLJFF.LJJIIJ(extendedToolbarButton, 0);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtDl1 = roomContextLIZLLL.Dl1()) != null && interfaceC1162204ZtDl1.getValue().booleanValue()) {
            C07GT c07gtLIZLLL = C07GT.LIZLLL();
            int iLJIIIIZZ = LJIIIIZZ(extendedToolbarButton);
            c07gtLIZLLL.getClass();
            C07GT.LJI("livesdk_toolbar_icon_show", extendedToolbarButton, iLJIIIIZZ);
        }
    }

    @Override // X.InterfaceC18534077p
    public final void LIZ(ExtendedToolbarButton buttonRemove, C078V tbm) {
        int i;
        Intrinsics.checkNotNullParameter(tbm, "tbm");
        Intrinsics.checkNotNullParameter(buttonRemove, "buttonRemove");
        if (tbm.LIZ && buttonRemove.a) {
            if (((LinkedHashMap) this.LIZLLL).get(buttonRemove) == null && ((LinkedHashMap) this.LJ).get(buttonRemove) == null) {
                C078V c078vLJFF = C1673506aA.LJFF();
                Intrinsics.checkNotNull(c078vLJFF, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
                c078vLJFF.LJJIIJ(buttonRemove, 8);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(buttonRemove.LJFF());
                sb.append(" not showing, duplicate dismiss req, skip mutex");
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                LJIILJJIL(buttonRemove);
                this.LIZJ.LIZJ(buttonRemove, tbm);
                return;
            }
            if (LJIILL() && LJFF.contains(buttonRemove)) {
                this.LJ.remove(buttonRemove);
                this.LIZLLL.remove(buttonRemove);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(buttonRemove);
                sb2.append(" dismissed directly");
                C078U.LIZ(StringBuilderCache.release(sb2));
                tbm.LJJIIJ(buttonRemove, 8);
                LJIILJJIL(buttonRemove);
                this.LIZJ.LIZJ(buttonRemove, tbm);
                return;
            }
            C1888507Lc c1888507LcLJIILLIIL = tbm.LJIILLIIL(buttonRemove);
            if (c1888507LcLJIILLIIL != null) {
                i = c1888507LcLJIILLIIL.LIZ;
            } else {
                i = -1;
            }
            LJIIJ(i, "dismiss by self");
            LJIIL(tbm, buttonRemove, false);
            return;
        }
        tbm.LJJIIJ(buttonRemove, 8);
        LJIILJJIL(buttonRemove);
        this.LIZJ.LIZJ(buttonRemove, tbm);
    }

    public final void LJIIJ(int i, String str) {
        String string;
        if (!C18550078f.LIZ.getValue().booleanValue()) {
            return;
        }
        String strLJ = LJ();
        if (((LinkedHashMap) this.LIZLLL).keySet().isEmpty()) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            Iterator it = ((LinkedHashMap) this.LIZLLL).keySet().iterator();
            while (it.hasNext()) {
                sb.append(((ExtendedToolbarButton) it.next()).LJFF());
                sb.append(" ");
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        ToolbarReasonTag toolbarReasonTag = ToolbarReasonTag.MUTEX_ERROR;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(' ');
        sb2.append(str);
        sb2.append(" slot_size:");
        sb2.append(LJIILIIL());
        sb2.append(" Showings:");
        sb2.append(strLJ);
        sb2.append("  WouldShow:");
        sb2.append(string);
        C1623170sES.LIZ(i, toolbarReasonTag, StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02ff  */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    @Override // X.InterfaceC18534077p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r23, X.C078V r24) {
        /*
            Method dump skipped, instructions count: 1282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C078P.LJFF(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton, X.078V):void");
    }

    public final void LJIJ(C078V tbm, ExtendedToolbarButton button2Show, ToolbarSlot toolbarSlot) {
        if (this.LJ.containsKey(button2Show) && tbm.LJIJJ(button2Show)) {
            return;
        }
        LJIILLIIL(button2Show, toolbarSlot);
        AnonymousClass0787 anonymousClass0787 = this.LIZJ;
        anonymousClass0787.getClass();
        Intrinsics.checkNotNullParameter(tbm, "tbm");
        Intrinsics.checkNotNullParameter(button2Show, "button2Show");
        if (AnonymousClass0787.LIZJ.contains(button2Show) && anonymousClass0787.LIZIZ() && !C1548605v7.LIZ()) {
            if (C1548605v7.LIZJ()) {
                InterfaceC18534077p interfaceC18534077p = anonymousClass0787.LIZIZ;
                ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.FAST_GIFT.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
                interfaceC18534077p.LJI(tbm, extendedToolbarButtonExtended);
                return;
            }
            if (!C1548605v7.LIZIZ()) {
                return;
            }
            InterfaceC18534077p interfaceC18534077p2 = anonymousClass0787.LIZIZ;
            ExtendedToolbarButton extendedToolbarButtonExtended2 = ToolbarButton.FAST_GIFT.extended();
            Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended2, "extended(...)");
            interfaceC18534077p2.LJFF(extendedToolbarButtonExtended2, tbm);
        }
    }

    public final void LJIIZILJ(C078V tbm, ExtendedToolbarButton button2Show, ToolbarSlot toolbarSlot) {
        AnonymousClass0787 anonymousClass0787 = this.LIZJ;
        anonymousClass0787.getClass();
        Intrinsics.checkNotNullParameter(tbm, "tbm");
        Intrinsics.checkNotNullParameter(button2Show, "button2Show");
        ToolbarButton toolbarButton = ToolbarButton.FAST_GIFT;
        if (Intrinsics.areEqual(button2Show, toolbarButton.extended()) && C1548605v7.LIZ()) {
            InterfaceC18534077p interfaceC18534077p = anonymousClass0787.LIZIZ;
            ExtendedToolbarButton extendedToolbarButtonExtended = toolbarButton.extended();
            Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
            interfaceC18534077p.LJI(tbm, extendedToolbarButtonExtended);
            return;
        }
        if (Intrinsics.areEqual(button2Show, toolbarButton.extended()) && anonymousClass0787.LIZIZ()) {
            if (C1548605v7.LIZIZ() && !AnonymousClass0787.LIZ(tbm)) {
                InterfaceC18534077p interfaceC18534077p2 = anonymousClass0787.LIZIZ;
                ExtendedToolbarButton extendedToolbarButtonExtended2 = toolbarButton.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended2, "extended(...)");
                interfaceC18534077p2.LJI(tbm, extendedToolbarButtonExtended2);
                return;
            }
            if (C1548605v7.LIZJ() && AnonymousClass0787.LIZ(tbm)) {
                InterfaceC18534077p interfaceC18534077p3 = anonymousClass0787.LIZIZ;
                ExtendedToolbarButton extendedToolbarButtonExtended3 = toolbarButton.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended3, "extended(...)");
                interfaceC18534077p3.LJI(tbm, extendedToolbarButtonExtended3);
                return;
            }
        }
        AnonymousClass0787 anonymousClass07872 = this.LIZJ;
        anonymousClass07872.getClass();
        if (Intrinsics.areEqual(button2Show, toolbarButton.extended()) && !anonymousClass07872.LIZIZ()) {
            Boolean value = UNABLE_NAME_EQUALS.INSTANCE.getValue();
            Boolean bool = Boolean.FALSE;
            if (Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomGiftService(null, 0L).LIZ(), bool)) {
                InterfaceC18534077p interfaceC18534077p4 = anonymousClass07872.LIZIZ;
                ExtendedToolbarButton extendedToolbarButtonExtended4 = toolbarButton.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended4, "extended(...)");
                interfaceC18534077p4.LJI(tbm, extendedToolbarButtonExtended4);
                return;
            }
        }
        LJIILLIIL(button2Show, toolbarSlot);
    }

    public final void LJIIL(C078V c078v, ExtendedToolbarButton extendedToolbarButton, boolean z) {
        Object next;
        int iLIZ;
        int iLIZ2;
        LJIILJJIL(extendedToolbarButton);
        String strLJFF = extendedToolbarButton.LJFF();
        this.LJ.remove(extendedToolbarButton);
        C078V c078vLJFF = C1673506aA.LJFF();
        Intrinsics.checkNotNull(c078vLJFF, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        c078vLJFF.LJJIIJ(extendedToolbarButton, 8);
        if (!z) {
            this.LIZLLL.remove(extendedToolbarButton);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJFF);
            sb.append(" dismissed by itself");
            C078U.LIZ(StringBuilderCache.release(sb));
            this.LIZJ.LIZJ(extendedToolbarButton, c078v);
            if (LJIIJJI() < LJIILIIL()) {
                Set setKeySet = ((LinkedHashMap) this.LIZLLL).keySet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : setKeySet) {
                    if (!this.LJ.containsKey(obj)) {
                        if (!((LinkedHashMap) this.LJ).containsValue(((LinkedHashMap) this.LIZLLL).get(obj))) {
                            arrayList.add(obj);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                if (!it.hasNext()) {
                    next = null;
                } else {
                    next = it.next();
                    if (it.hasNext()) {
                        C078T c078t = (C078T) ((LinkedHashMap) this.LIZIZ.LIZLLL).get(((ExtendedToolbarButton) next).LJFF());
                        if (c078t != null) {
                            iLIZ = c078t.LIZ();
                        } else {
                            iLIZ = Integer.MIN_VALUE;
                        }
                        do {
                            Object next2 = it.next();
                            C078T c078t2 = (C078T) ((LinkedHashMap) this.LIZIZ.LIZLLL).get(((ExtendedToolbarButton) next2).LJFF());
                            if (c078t2 != null) {
                                iLIZ2 = c078t2.LIZ();
                            } else {
                                iLIZ2 = Integer.MIN_VALUE;
                            }
                            if (iLIZ < iLIZ2) {
                                next = next2;
                                iLIZ = iLIZ2;
                            }
                        } while (it.hasNext());
                    }
                }
                ExtendedToolbarButton extendedToolbarButton2 = (ExtendedToolbarButton) next;
                if (extendedToolbarButton2 != null) {
                    LJFF(extendedToolbarButton2, c078v);
                    C078U.LIZ(extendedToolbarButton2.LJFF() + " recovered, hide by other previously");
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLJFF);
        sb2.append(" dismissed by other button");
        C078U.LIZ(StringBuilderCache.release(sb2));
    }
}
