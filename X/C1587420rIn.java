package X;

import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.base.model.message.IPinMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.room.api.report.ReportObject;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.interactivity.api.entity.DisplayTimeRecorder;
import com.bytedance.android.livesdk.interactivity.api.entity.SpannableType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.textmessage.utils.MessageDisplayAppLogger;
import com.bytedance.android.livesdk.interactivity.textmessage.viewholder.TextMessageRenderViewHolder;
import com.bytedance.android.livesdk.message.model.RoomMessageExtra;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rIn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587420rIn extends AbstractC1587520rIx<IRoomMessage> implements InterfaceC1587490rIu {
    public final String LJJIJ;

    @Override // X.AbstractC1587520rIx
    public final int LJIIL() {
        return LJJIZ();
    }

    @Override // X.AbstractC1587520rIx
    public final boolean LJJIII() {
        return ((IRoomMessage) this.LIZIZ).getForcedGuarantee();
    }

    @Override // X.AbstractC1587520rIx
    public final Boolean LJJIIZ() {
        return Boolean.valueOf(((IRoomMessage) this.LIZIZ).getSystemTopMsg());
    }

    @Override // X.AbstractC1587520rIx
    public Spannable LJFF() {
        return C1587660rJB.LIZIZ(LJJIZ(), ((IRoomMessage) this.LIZIZ).getContent());
    }

    @Override // X.AbstractC1587520rIx
    public final Long LJI() {
        T t2 = this.LIZIZ;
        if (t2 != 0 && ((IRoomMessage) t2).isGiftTypeMessage()) {
            return 1L;
        }
        return 0L;
    }

    @Override // X.AbstractC1587520rIx
    public final C1586890rHw LJJI() {
        C1586890rHw c1586890rHw = new C1586890rHw();
        c1586890rHw.LIZIZ(C1596190rWw.LJFF(((IRoomMessage) this.LIZIZ).getContent()));
        return c1586890rHw;
    }

    @Override // X.AbstractC1587520rIx
    public final void LJJIJIIJI() {
        if (LJJIFFI() == null) {
            return;
        }
        LIZ(LJJIFFI(), ReportObject.User, false);
    }

    @Override // X.AbstractC1587520rIx
    public final Long LJII() {
        C2553109sk c2553109sk;
        Long lLJI;
        T t2 = this.LIZIZ;
        long jLongValue = 0;
        if (t2 != 0 && ((IRoomMessage) t2).isGiftTypeMessage()) {
            IRoomMessage roomMessage = (IRoomMessage) this.LIZIZ;
            Intrinsics.checkNotNullParameter(roomMessage, "roomMessage");
            InterfaceC2424709Vi roomMessageExtra = roomMessage.getRoomMessageExtra();
            if (roomMessageExtra != null && (c2553109sk = ((RoomMessageExtra) roomMessageExtra).b) != null && (lLJI = c2553109sk.LJI()) != null) {
                jLongValue = lLJI.longValue();
            }
            return Long.valueOf(jLongValue);
        }
        return 0L;
    }

    @Override // X.AbstractC1587520rIx
    public final Long LJIIIIZZ() throws NumberFormatException {
        C2553109sk c2553109sk;
        String strLIZLLL;
        T t2 = this.LIZIZ;
        long j = 0;
        if (t2 != 0 && ((IRoomMessage) t2).isGiftTypeMessage()) {
            IRoomMessage roomMessage = (IRoomMessage) this.LIZIZ;
            Intrinsics.checkNotNullParameter(roomMessage, "roomMessage");
            InterfaceC2424709Vi roomMessageExtra = roomMessage.getRoomMessageExtra();
            if (roomMessageExtra != null && (c2553109sk = ((RoomMessageExtra) roomMessageExtra).b) != null && (strLIZLLL = c2553109sk.LIZLLL()) != null) {
                j = Long.parseLong(strLIZLLL);
            }
            return Long.valueOf(j);
        }
        return 0L;
    }

    public final int LJJIZ() {
        if (TextUtils.equals(((IRoomMessage) this.LIZIZ).getBizScene(), "mirco_game_open")) {
            return C1587660rJB.LIZ(R.color.__res_0x7f0620e7);
        }
        if ("VS".equals(this.LJJIJ)) {
            return C1587660rJB.LIZ(R.color.__res_0x7f06238f);
        }
        return C1587660rJB.LIZ(R.color.__res_0x7f061ff4);
    }

    @Override // X.AbstractC1587520rIx
    public final IBaseUser LJJIFFI() {
        IText displayText;
        T t2 = this.LIZIZ;
        IBaseUser user = null;
        if (t2 == 0 || ((IRoomMessage) t2).getBaseMessage() == null || !((IRoomMessage) this.LIZIZ).supportDisplayText() || (displayText = ((IRoomMessage) this.LIZIZ).getBaseMessage().getDisplayText()) == null) {
            return null;
        }
        List<ITextPiece> pieces = displayText.getPieces();
        if (pieces.isEmpty()) {
            return null;
        }
        Iterator<ITextPiece> it = pieces.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ITextPiece next = it.next();
            if (next.getType() == PieceType.USER.getPieceType() && next.getUserValue() != null) {
                user = next.getUserValue().getUser();
                if (user != null) {
                    return user;
                }
            }
        }
        if (((IRoomMessage) this.LIZIZ).getBaseMessage() != null) {
            return ((IRoomMessage) this.LIZIZ).getBaseMessage().getUser();
        }
        return user;
    }

    @Override // X.AbstractC1587520rIx
    public final DisplayTimeRecorder LJJIJLIJ() {
        if (((IRoomMessage) this.LIZIZ).getRoomMessageType() == 2) {
            return new DisplayTimeRecorder(this.LIZIZ, new InterfaceC1577550r2s() { // from class: X.0r2p
                @Override // X.InterfaceC1577550r2s
                public final void LIZIZ(C1577320r2V c1577320r2V) {
                    MessageDisplayAppLogger.LIZLLL(this.LIZ.LJIILLIIL(), c1577320r2V.LIZIZ - c1577320r2V.LIZ);
                }

                @Override // X.InterfaceC1577550r2s
                public final void LIZ(int i) {
                    if (i != 1) {
                        return;
                    }
                    long jLJIILLIIL = this.LIZ.LJIILLIIL();
                    C1587420rIn c1587420rIn = this.LIZ;
                    MessageDisplayAppLogger.LJ(jLJIILLIIL, "hit_paid_relationship_gointo_overtime", "", ((IPinMessage) c1587420rIn.LIZIZ).getBuriedPoint(), c1587420rIn.LJ);
                }
            });
        }
        if (((IRoomMessage) this.LIZIZ).getRoomMessageType() == 6) {
            return new DisplayTimeRecorder(this.LIZIZ, new InterfaceC1577550r2s() { // from class: X.0r2q
                @Override // X.InterfaceC1577550r2s
                public final void LIZIZ(C1577320r2V c1577320r2V) {
                }

                @Override // X.InterfaceC1577550r2s
                public final void LIZ(int i) {
                    if (i != 1) {
                        return;
                    }
                    long jLJIILLIIL = this.LIZ.LJIILLIIL();
                    C1587420rIn c1587420rIn = this.LIZ;
                    MessageDisplayAppLogger.LJ(jLJIILLIIL, "ticket_purchase", "", ((IPinMessage) c1587420rIn.LIZIZ).getBuriedPoint(), c1587420rIn.LJ);
                }
            });
        }
        if (!TextUtils.isEmpty(((IRoomMessage) this.LIZIZ).getBizScene())) {
            return new DisplayTimeRecorder(this.LIZIZ, new InterfaceC1577550r2s() { // from class: X.0r2r
                @Override // X.InterfaceC1577550r2s
                public final void LIZIZ(C1577320r2V c1577320r2V) {
                }

                @Override // X.InterfaceC1577550r2s
                public final void LIZ(int i) {
                    String str;
                    if (i != 1) {
                        return;
                    }
                    if (!TextUtils.isEmpty(this.LIZ.LJFF) && !"0".equals(this.LIZ.LJFF)) {
                        str = this.LIZ.LJFF;
                    } else {
                        str = "";
                    }
                    String bizScene = ((IRoomMessage) this.LIZ.LIZIZ).getBizScene();
                    if (bizScene != null && !TextUtils.isEmpty(bizScene)) {
                        long jLJIILLIIL = this.LIZ.LJIILLIIL();
                        C1587420rIn c1587420rIn = this.LIZ;
                        MessageDisplayAppLogger.LJ(jLJIILLIIL, bizScene, str, ((IPinMessage) c1587420rIn.LIZIZ).getBuriedPoint(), c1587420rIn.LJ);
                    }
                    IRoomMessage iRoomMessage = (IRoomMessage) this.LIZ.LIZIZ;
                    if (iRoomMessage != null && TextUtils.equals(iRoomMessage.getBizScene(), "aggregate_msg")) {
                        MessageDisplayAppLogger.LIZ((IRoomMessage) this.LIZ.LIZIZ);
                    }
                    if (TextUtils.equals(((IRoomMessage) this.LIZ.LIZIZ).getBizScene(), "mirco_game_open")) {
                        RxBus.LIZJ().LIZ(new C1469570oEi("show"));
                    }
                }
            });
        }
        return null;
    }

    @Override // X.AbstractC1587520rIx
    public final Spannable LJ() {
        String strRelease;
        InterfaceC2424709Vi roomMessageExtra;
        C2553109sk c2553109sk;
        T t2 = this.LIZIZ;
        IBaseUser user = null;
        if (t2 != 0 && ((IRoomMessage) t2).isGiftTypeMessage() && PublicScreenABHelper.LJ()) {
            IRoomMessage iRoomMessage = (IRoomMessage) this.LIZIZ;
            if (iRoomMessage == null || (roomMessageExtra = iRoomMessage.getRoomMessageExtra()) == null || (c2553109sk = ((RoomMessageExtra) roomMessageExtra).b) == null || (strRelease = c2553109sk.LIZIZ()) == null) {
                strRelease = "";
            }
            if (!strRelease.isEmpty()) {
                String[] strArrSplit = strRelease.split(Constants.COLON_SEPARATOR);
                if (strArrSplit.length > 1) {
                    strRelease = strArrSplit[1];
                }
            }
            if (!TextUtils.isEmpty(strRelease)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(" ");
                strRelease = StringBuilderCache.release(sb);
            }
            if (((IRoomMessage) this.LIZIZ).getBaseMessage() != null) {
                user = ((IRoomMessage) this.LIZIZ).getBaseMessage().getUser();
            }
            SpannableType spannableType = SpannableType.GAME;
            return C1587660rJB.LIZJ(user, " ", strRelease, C1587760rJL.LIZIZ(spannableType, this.LJ, this.LJIIIIZZ), C1587760rJL.LIZ(spannableType, this.LJ), null);
        }
        T t3 = this.LIZIZ;
        if (t3 != 0 && TextUtils.equals(((IRoomMessage) t3).getBizScene(), "mirco_game_open")) {
            if (((IRoomMessage) this.LIZIZ).getBaseMessage() != null) {
                user = ((IRoomMessage) this.LIZIZ).getBaseMessage().getUser();
            }
            return C1587660rJB.LJ(user, "  ", ((IRoomMessage) this.LIZIZ).getContent(), C1587760rJL.LIZIZ(SpannableType.GAME, true, this.LJIIIIZZ), LJJIZ(), null);
        }
        return C1587660rJB.LIZIZ(LJJIZ(), ((IRoomMessage) this.LIZIZ).getContent());
    }

    @Override // X.AbstractC1587520rIx
    public final void LJJIJIIJIL() {
        String str;
        if (this.LIZIZ.isFromFirstRequest() && ((IPinMessage) this.LIZIZ).getBuriedPoint() != null) {
            String str2 = ((IPinMessage) this.LIZIZ).getBuriedPoint().get("history_chat_aggre_pattern");
            if ("general_similar".equals(str2)) {
                C281420Atl.LIZ("low_quality_group");
            } else if ("interested_ecom_goods".equals(str2)) {
                C281420Atl.LIZ("ecom_group");
            }
        }
        if (!TextUtils.isEmpty(this.LJFF) && !"0".equals(this.LJFF)) {
            str = this.LJFF;
        } else {
            str = "";
        }
        String bizScene = ((IRoomMessage) this.LIZIZ).getBizScene();
        if (bizScene != null && !TextUtils.isEmpty(bizScene)) {
            MessageDisplayAppLogger.LIZJ(LJIILLIIL(), bizScene, str, ((IPinMessage) this.LIZIZ).getBuriedPoint(), this.LJ);
            if (TextUtils.equals(((IRoomMessage) this.LIZIZ).getBizScene(), "mirco_game_open")) {
                RxBus.LIZJ().LIZ(new C1469570oEi("click"));
            }
        }
    }

    @Override // X.AbstractC1587520rIx
    public final void LJIIJ(HashMap<String, String> map) {
        map.put("biz_scene", ((IRoomMessage) this.LIZIZ).getBizScene());
        if (((IRoomMessage) this.LIZIZ).isGiftTypeMessage() && ((IRoomMessage) this.LIZIZ).getRoomMessageExtra() != null && ((RoomMessageExtra) ((IRoomMessage) this.LIZIZ).getRoomMessageExtra()).b != null) {
            map.put("gift_id", ((RoomMessageExtra) ((IRoomMessage) this.LIZIZ).getRoomMessageExtra()).b.LJ().toString());
            map.put(PushMessageHelper.MESSAGE_TYPE, "WebcastGiftMessage");
        }
    }

    public C1587420rIn(IRoomMessage iRoomMessage, MessageSceneType messageSceneType) {
        super(iRoomMessage, messageSceneType);
        this.LJJIJ = null;
    }

    @Override // X.AbstractC1587520rIx
    public final void LJJIJL(View view, TextMessageRenderViewHolder textMessageRenderViewHolder, InterfaceC1385405Np interfaceC1385405Np) {
        T t2 = this.LIZIZ;
        if (t2 != 0 && !((IPublicScreenMessage) t2).getOrInitPublicAreaCommon().getForbidProfile()) {
            super.LJJIJL(view, textMessageRenderViewHolder, interfaceC1385405Np);
        } else {
            LJJIL("none");
        }
    }

    @Override // X.InterfaceC1587490rIu
    public final void LIZ(IBaseUser iBaseUser, ReportObject reportObject, boolean z) {
        T t2 = this.LIZIZ;
        if (t2 != 0 && ((IPinMessage) t2).canPin()) {
            LJJIL("default");
            return;
        }
        T t3 = this.LIZIZ;
        if (t3 != 0 && !((IPublicScreenMessage) t3).getOrInitPublicAreaCommon().getForbidProfile()) {
            UserProfileEvent userProfileEvent = new UserProfileEvent(iBaseUser);
            userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
            RxBus.LIZJ().LIZ(userProfileEvent);
            LJJIL("default_user");
            return;
        }
        LJJIL("none");
    }
}
