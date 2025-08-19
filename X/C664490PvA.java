package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.view.PositionNameTv;
import com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C664490PvA extends AbstractC663290PtE<C664550PvG> {
    public C664550PvG d;
    public TextView e;
    public PositionNameTv f;
    public SeatPosTagLabelTextView g;
    public TextView h;
    public View i;
    public long j;

    public void LJIJI() {
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.amm);
        this.f = (PositionNameTv) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1bo_res_0x7f0ab204);
        this.g = (SeatPosTagLabelTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1dq_res_0x7f0ab256);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1aj_res_0x7f0ab1d7);
    }

    public final void LJJ() {
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        String idString;
        long jLongValue;
        Map<String, Long> mapLJ;
        Long l;
        C664550PvG c664550PvG = this.d;
        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null && (idString = user.getIdString()) != null) {
            InterfaceC307300BuP interfaceC307300BuPLIZ = C307040Btz.LIZ();
            if (interfaceC307300BuPLIZ != null && (mapLJ = interfaceC307300BuPLIZ.LJ()) != null && (l = mapLJ.get(idString)) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            this.j = jLongValue;
        }
        LJJI(this.j);
    }

    public final void LJJIII() {
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        int i;
        C664550PvG c664550PvG = this.d;
        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null) {
            if (iLinkPlayerInfoBridge.isHost()) {
                C664550PvG c664550PvG2 = this.d;
                if (c664550PvG2 != null) {
                    i = c664550PvG2.LIZLLL;
                } else {
                    i = -1;
                }
                if (C670250QAq.LJFF(i)) {
                    TextView textView = this.h;
                    if (textView != null) {
                        textView.setVisibility(0);
                        return;
                    }
                    return;
                }
            }
            TextView textView2 = this.h;
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
        }
    }

    public final boolean LJIJJ() {
        Object obj;
        String idString;
        String ownerUserIdString;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        IRoom value;
        C0CI6 c0ci62;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        IBaseUser user2;
        C0CI6 c0ci63;
        Map<String, Object> map;
        C664550PvG c664550PvG = this.d;
        String idString2 = null;
        if (c664550PvG != null && (c0ci63 = c664550PvG.LJIIJ) != null && (map = c0ci63.LIZLLL) != null) {
            obj = map.get("EXT_KEY_ANCHOR_ID");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        C664550PvG c664550PvG2 = this.d;
        if (c664550PvG2 != null && (c0ci62 = c664550PvG2.LJIIJ) != null && (iLinkPlayerInfoBridge2 = c0ci62.LIZ) != null && (user2 = iLinkPlayerInfoBridge2.getUser()) != null) {
            idString = user2.getIdString();
        } else {
            idString = null;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        C664550PvG c664550PvG3 = this.d;
        if (c664550PvG3 != null && (c0ci6 = c664550PvG3.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
            idString2 = user.getIdString();
        }
        if (!Intrinsics.areEqual(ownerUserIdString, idString2) && !Intrinsics.areEqual(idString, obj)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI() {
        /*
            r5 = this;
            boolean r0 = X.C0Q6W.LJJJJJ()
            r4 = 8
            r2 = 1
            if (r0 == 0) goto L35
            com.bytedance.android.live.liveinteract.view.PositionNameTv r0 = r5.f
            if (r0 == 0) goto L32
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L32
            com.bytedance.android.live.liveinteract.view.PositionNameTv r1 = r5.f
            if (r1 == 0) goto L32
            boolean r0 = r5.LJIJJ()
            if (r0 == 0) goto L33
            X.0PvG r0 = r5.d
            if (r0 == 0) goto L33
            X.0CI6 r0 = r0.LJIIJ
            if (r0 == 0) goto L33
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            if (r0 == 0) goto L33
            boolean r0 = r0.isEnlarged()
            if (r0 != 0) goto L33
        L2f:
            r1.setVisibility(r4)
        L32:
            return
        L33:
            r4 = 0
            goto L2f
        L35:
            X.0PvG r1 = r5.d
            if (r1 == 0) goto L4c
            X.0PvM r0 = r1.LJIILIIL
            if (r0 == 0) goto L49
            boolean r0 = r0.LIZ
            if (r0 != 0) goto L49
        L41:
            android.widget.TextView r0 = r5.e
            if (r0 == 0) goto L48
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r0)
        L48:
            return
        L49:
            int r0 = r1.LIZLLL
            goto L4d
        L4c:
            r0 = 0
        L4d:
            boolean r0 = X.C670250QAq.LJFF(r0)
            if (r0 == 0) goto L41
            X.0Bxd r0 = X.C300510BjS.d
            r0.getClass()
            int r1 = X.C309300Bxd.LJ()
            com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo$EnlargeGuestType r0 = com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Double
            int r0 = r0.ordinal()
            if (r1 != r0) goto Ld8
            r1 = 1
        L65:
            boolean r0 = r5.LJIJJ()
            if (r0 == 0) goto Lb0
            if (r1 == 0) goto Lb0
            X.0PvG r0 = r5.d
            if (r0 == 0) goto Lb0
            X.0CI6 r0 = r0.LJIIJ
            if (r0 == 0) goto Lb0
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            if (r0 == 0) goto Lb0
            boolean r0 = r0.isEnlarged()
            if (r0 != r2) goto Lb0
            android.widget.TextView r0 = r5.e
            if (r0 == 0) goto L86
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r0)
        L86:
            android.widget.TextView r0 = r5.e
            if (r0 == 0) goto Lad
            int r0 = r0.getVisibility()
            if (r0 != 0) goto Lad
            com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView r3 = r5.g
            if (r3 == 0) goto La6
            X.0PvG r0 = r5.d
            if (r0 == 0) goto Lae
            X.0CI6 r0 = r0.LJIIJ
            if (r0 == 0) goto Lae
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r2 = r0.LIZ
        L9e:
            com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene r1 = r5.LJIIZILJ()
            r0 = 0
            r3.LJIJJLI(r4, r2, r1, r0)
        La6:
            com.bytedance.android.live.liveinteract.view.PositionNameTv r0 = r5.f
            if (r0 == 0) goto Lad
            r0.setVisibility(r4)
        Lad:
            return
        Lae:
            r2 = 0
            goto L9e
        Lb0:
            boolean r0 = r5.LJIJJ()
            if (r0 == 0) goto Ld0
            X.0PvG r0 = r5.d
            if (r0 == 0) goto Ld0
            X.0CI6 r0 = r0.LJIIJ
            if (r0 == 0) goto Ld0
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            if (r0 == 0) goto Ld0
            boolean r0 = r0.isEnlarged()
            if (r0 != 0) goto Ld0
            android.widget.TextView r0 = r5.e
            if (r0 == 0) goto L86
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r0)
            goto L86
        Ld0:
            android.widget.TextView r0 = r5.e
            if (r0 == 0) goto L86
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r0)
            goto L86
        Ld8:
            r1 = 0
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664490PvA.LJJIFFI():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0107 A[PHI: r2
      0x0107: PHI (r2v4 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) = 
      (r2v3 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge)
      (r2v9 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge)
     binds: [B:94:0x0104, B:78:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII() {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664490PvA.LJJII():void");
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1bc_res_0x7f0ab1f8);
        LJIJI();
    }

    public void LJJI(long j) {
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        C664550PvG c664550PvG = this.d;
        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null) {
            if (!LJIJJ() && LJIIL() == 0) {
                long expectLeaveTime = iLinkPlayerInfoBridge.getExpectLeaveTime();
                long joinChannelTime = iLinkPlayerInfoBridge.getJoinChannelTime();
                if (expectLeaveTime != 0 && LJIIL() == 0) {
                    long j2 = (expectLeaveTime - joinChannelTime) * 1000;
                    if (j <= 0) {
                        View view = this.i;
                        if (view != null) {
                            view.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    UIUtils.updateLayout(this.i, (int) ((LJIILLIIL().getWidth() * j) / j2), -3);
                    View view2 = this.i;
                    if (view2 == null) {
                        return;
                    }
                    view2.setVisibility(0);
                    return;
                }
                View view3 = this.i;
                if (view3 != null) {
                    view3.setVisibility(8);
                    return;
                }
                return;
            }
            View view4 = this.i;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027 A[PHI: r3 r5 r6
      0x0027: PHI (r3v1 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) = 
      (r3v4 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge)
      (r3v5 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge)
     binds: [B:14:0x0025, B:12:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r5v1 int) = (r5v4 int), (r5v5 int) binds: [B:14:0x0025, B:12:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r6v0 java.util.List<java.lang.Integer>) = (r6v3 java.util.List<java.lang.Integer>), (r6v4 java.util.List<java.lang.Integer>) binds: [B:14:0x0025, B:12:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0057 A[PHI: r3 r5 r6
      0x0057: PHI (r3v3 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) = 
      (r3v1 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge)
      (r3v4 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge)
     binds: [B:16:0x0029, B:14:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r5v3 int) = (r5v1 int), (r5v4 int) binds: [B:16:0x0029, B:14:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r6v2 java.util.List<java.lang.Integer>) = (r6v0 java.util.List<java.lang.Integer>), (r6v3 java.util.List<java.lang.Integer>) binds: [B:16:0x0029, B:14:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(X.C664550PvG r10) {
        /*
            r9 = this;
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            java.lang.Boolean r0 = r0.isAnchor()
            if (r0 == 0) goto L5e
            boolean r4 = r0.booleanValue()
        Le:
            com.bytedance.android.live.liveinteract.view.PositionNameTv r2 = r9.f
            r1 = 1
            if (r2 == 0) goto L30
            if (r10 == 0) goto L59
            X.0CI6 r0 = r10.LJIIJ
            if (r0 == 0) goto L59
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r3 = r0.LIZ
        L1b:
            int r5 = r10.LJFF
            java.util.List<java.lang.Integer> r6 = r10.LJI
            if (r6 != 0) goto L27
        L21:
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
            if (r10 == 0) goto L57
        L27:
            int r0 = r10.LIZLLL
            if (r0 <= 0) goto L57
            r7 = 1
        L2c:
            r8 = 4
            com.bytedance.android.live.liveinteract.view.PositionNameTv.LJIJJ(r2, r3, r4, r5, r6, r7, r8)
        L30:
            r9.LJJIFFI()
            X.0PvG r0 = r9.d
            if (r0 == 0) goto L55
            int r0 = r0.LIZLLL
        L39:
            boolean r0 = X.C670250QAq.LJFF(r0)
            if (r0 == 0) goto L4b
            X.0PvG r0 = r9.d
            if (r0 == 0) goto L54
            X.0PvM r0 = r0.LJIILIIL
            if (r0 == 0) goto L54
            boolean r0 = r0.LIZJ
            if (r0 != r1) goto L54
        L4b:
            com.bytedance.android.live.liveinteract.view.PositionNameTv r1 = r9.f
            if (r1 == 0) goto L54
            r0 = 8
            r1.setVisibility(r0)
        L54:
            return
        L55:
            r0 = -1
            goto L39
        L57:
            r7 = 0
            goto L2c
        L59:
            r3 = 0
            if (r10 != 0) goto L1b
            r5 = 0
            goto L21
        L5e:
            r4 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664490PvA.LJJIIJ(X.0PvG):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664490PvA(MicSeatScene scene, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJIJJLI, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(int i, C664550PvG itemData) {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.d = itemData;
        LJJ();
        LJJII();
        LJJIIJ(this.d);
        LJJIII();
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        if (C311630C3i.LJ(iIntValue)) {
            Integer numLJI2 = C309430Bxq.LJI();
            if (numLJI2 != null) {
                iIntValue2 = numLJI2.intValue();
            } else {
                iIntValue2 = 0;
            }
            C311770C3w.LIZLLL(i, iIntValue2, this);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJIL, reason: merged with bridge method [inline-methods] */
    public void LJIIIZ(C664550PvG itemData, int i, Bundle payload) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.d = itemData;
        for (String str : payload.keySet()) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -2054590407:
                        if (str.equals("payload_key_play_mode_state_update")) {
                            LJJIFFI();
                            break;
                        } else {
                            continue;
                        }
                    case -1313590636:
                        if (str.equals("mic_room_host")) {
                            LJJIII();
                            break;
                        } else {
                            continue;
                        }
                    case -715388833:
                        if (str.equals("payload_key_is_c_position_update")) {
                            break;
                        } else {
                            break;
                        }
                    case -703589172:
                        if (str.equals("payload_key_user_position")) {
                            break;
                        } else {
                            break;
                        }
                    case -396649875:
                        if (str.equals("payload_key_paid_link_time_remain_update")) {
                            itemData.LJIIJ.LIZLLL.remove("EXT_KEY_UPDATE_PAID_TIME_REMAIN");
                            LJJ();
                            break;
                        } else {
                            continue;
                        }
                    case 236305799:
                        if (str.equals("payload_key_feedview_interact_song_golden_mic_online_state")) {
                            LJJII();
                            LJJIIJ(this.d);
                            break;
                        } else {
                            continue;
                        }
                    case 612019593:
                        if (str.equals("payload_key_link_mic_tag_info_update")) {
                            LJJII();
                            LJJIIJ(this.d);
                            break;
                        } else {
                            continue;
                        }
                    case 683963210:
                        if (str.equals("payload_key_room_state_update")) {
                            LJJII();
                            LJJIIJ(this.d);
                            break;
                        } else {
                            continue;
                        }
                    case 1416202744:
                        if (str.equals("payload_key_interact_song_golden_mic_display_state")) {
                            LJJII();
                            break;
                        } else {
                            continue;
                        }
                    case 1524418136:
                        if (str.equals("payload_key_position_name_update")) {
                            LJJIIJ(this.d);
                            break;
                        } else {
                            continue;
                        }
                    case 1856639921:
                        if (str.equals("payload_key_tag_label_action_update")) {
                            boolean z = itemData.LJIIJ.LIZLLL.remove("EXT_KEY_TAG_LABEL_ACTION") instanceof C0CAT;
                            itemData.LJIIJ.LIZLLL.remove("EXT_KEY_TAG_LABEL_ACTION_PAYLOAD");
                            LJJII();
                            break;
                        } else {
                            continue;
                        }
                    case 2014427442:
                        if (str.equals("payload_key_competition_open_status_update")) {
                            LJJII();
                            LJJIIJ(this.d);
                            break;
                        } else {
                            continue;
                        }
                }
                LIZIZ(i, itemData);
            }
        }
    }
}
