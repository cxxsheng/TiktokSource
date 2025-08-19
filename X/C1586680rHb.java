package X;

import android.view.View;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IEmojiChatMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.interactivity.api.entity.DisplayTimeRecorder;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1586680rHb extends AbstractC1586930rI0 {
    public final IEmojiChatMessage LJIIJJI;
    public final boolean LJIIL;
    public final long LJIILIIL;
    public final C1586730rHg LJIILJJIL;
    public final PublicScreenConfig$MessageModelType LJIILL;
    public final C1587040rIB LJIILLIIL;
    public PSMessageAction LJIIZILJ;

    @Override // X.AbstractC1588420rKP
    public final PSMessageAction LIZ() {
        return this.LJIIZILJ;
    }

    @Override // X.AbstractC1586930rI0, X.AbstractC1588420rKP
    public final InterfaceC1588820rL3<? extends AbstractC1588420rKP, ? extends AbstractC1589150rLa> LIZIZ() {
        return this.LJIILLIIL;
    }

    @Override // X.AbstractC1588420rKP
    public final long LIZLLL() {
        return this.LJIILIIL;
    }

    @Override // X.AbstractC1588420rKP
    public final PublicScreenConfig$MessageModelType LJFF() {
        return this.LJIILL;
    }

    @Override // X.AbstractC1588420rKP
    public final boolean LJIIIIZZ() {
        return this.LJIIL;
    }

    @Override // X.AbstractC1586930rI0
    public final C1586730rHg LJIIJJI() {
        return this.LJIILJJIL;
    }

    @Override // X.AbstractC1588420rKP
    public final IPublicAreaCommon LIZJ() {
        return this.LJIIJJI.getOrInitPublicAreaCommon();
    }

    @Override // X.AbstractC1588420rKP
    public final IBaseUser LJI() {
        return this.LJIIJJI.getUserInfo();
    }

    @Override // X.AbstractC1588420rKP
    public final DisplayTimeRecorder LJIIJ() {
        return new DisplayTimeRecorder(this.LJIIJJI, new InterfaceC1577550r2s() { // from class: X.0r2v
            @Override // X.InterfaceC1577550r2s
            public final void LIZIZ(C1577320r2V record) {
                Intrinsics.checkNotNullParameter(record, "record");
            }

            @Override // X.InterfaceC1577550r2s
            public final void LIZ(int i) {
                if (i == 1) {
                    C1576360r0x.LIZJ(this.LIZ.LJIIJJI.isFromOtherIntercomRoom());
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cf  */
    @Override // X.AbstractC1586930rI0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILIIL(android.view.View r15) {
        /*
            r14 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r2 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r2
            r13 = 0
            java.lang.String r8 = ""
            if (r2 == 0) goto L2e
            r0 = 0
            X.0rPs r0 = r2.getRoomDataContext(r13, r0)
            if (r0 == 0) goto L2e
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L2e
            java.lang.String r1 = r0.getAnchorId()
            if (r1 != 0) goto L2f
        L2e:
            r1 = r8
        L2f:
            com.bytedance.android.live.base.model.message.IEmojiChatMessage r0 = r14.LJIIJJI
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUserInfo()
            r4 = 1
            if (r0 == 0) goto Ld1
            java.lang.String r0 = r0.getIdString()
            if (r0 == 0) goto Ld1
            int r0 = r0.length()
            if (r0 <= 0) goto Ld1
            r0 = 1
        L45:
            java.lang.String r3 = "0"
            if (r0 == 0) goto Lcf
            com.bytedance.android.live.base.model.message.IEmojiChatMessage r0 = r14.LJIIJJI
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUserInfo()
            if (r0 == 0) goto Lcd
            java.lang.String r0 = r0.getIdString()
        L55:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Lcf
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 != 0) goto Lcf
            r11 = 1
        L62:
            com.bytedance.android.live.base.model.message.IEmojiChatMessage r0 = r14.LJIIJJI
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUserInfo()
            java.lang.String r12 = X.C1587960rJf.LIZ(r0, r11)
            java.lang.String r0 = "getProperUserName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r0)
            X.0qzO r2 = new X.0qzO
            r2.<init>(r12)
            com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource r0 = com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource.LongPressMessage
            r2.LJIIJJI = r0
            X.0qzS r5 = new X.0qzS
            java.lang.String r6 = "message"
            com.bytedance.android.live.base.model.message.IEmojiChatMessage r0 = r14.LJIIJJI
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUserInfo()
            if (r0 == 0) goto L8d
            java.lang.String r0 = r0.getIdString()
            if (r0 == 0) goto L8d
            r8 = r0
        L8d:
            r7 = 2
            com.bytedance.android.live.base.model.message.IEmojiChatMessage r0 = r14.LJIIJJI
            long r9 = r0.getMessageId()
            com.bytedance.android.live.base.model.message.IEmojiChatMessage r0 = r14.LJIIJJI
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUserInfo()
            if (r0 == 0) goto La0
            java.lang.String r13 = r0.getWebcastId()
        La0:
            r5.<init>(r6, r7, r8, r9, r11, r12, r13)
            com.bytedance.android.live.base.model.message.IEmojiChatMessage r0 = r14.LJIIJJI
            boolean r0 = r0.isFromOtherIntercomRoom()
            r5.LJIIJ = r0
            com.bytedance.android.live.base.model.message.IEmojiChatMessage r0 = r14.LJIIJJI
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUserInfo()
            r5.LJIIIZ = r0
            com.bytedance.android.live.base.model.message.IEmojiChatMessage r0 = r14.LJIIJJI
            java.lang.String r1 = r0.getMessageMethod()
            java.lang.String r0 = "message_type"
            r5.LIZ(r0, r1)
            java.lang.String r0 = "is_reply_user_show"
            r5.LIZ(r0, r3)
            r2.LJ = r5
            com.bytedance.android.livesdk.rxbus.RxBus r0 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            r0.LIZ(r2)
            return r4
        Lcd:
            r0 = r13
            goto L55
        Lcf:
            r11 = 0
            goto L62
        Ld1:
            r0 = 0
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1586680rHb.LJIILIIL(android.view.View):boolean");
    }

    @Override // X.AbstractC1586930rI0
    public final boolean LJIILJJIL(View view, InterfaceC1581150r8g interfaceC1581150r8g) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (interfaceC1581150r8g instanceof InterfaceC1586860rHt) {
            IEmojiChatMessage iEmojiChatMessage = this.LJIIJJI;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C1587060rID.LIZ(linkedHashMap, iEmojiChatMessage);
            C1587060rID.LIZIZ(iEmojiChatMessage.getMessageMethod(), "schema", linkedHashMap);
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1586930rI0
    public final void LJIIL(View view, InterfaceC1586920rHz interfaceC1586920rHz, InterfaceC1385405Np interfaceC1385405Np) {
        Intrinsics.checkNotNullParameter(view, "view");
        IBaseUser userInfo = this.LJIIJJI.getUserInfo();
        if (userInfo == null) {
            return;
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(userInfo);
        IEmojiChatMessage iEmojiChatMessage = this.LJIIJJI;
        userProfileEvent.mClickFromMessage = iEmojiChatMessage;
        userProfileEvent.setFromOtherIntercomRoom(iEmojiChatMessage.isFromOtherIntercomRoom());
        RxBus.LIZJ().LIZ(userProfileEvent);
        IEmojiChatMessage iEmojiChatMessage2 = this.LJIIJJI;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1587060rID.LIZ(linkedHashMap, iEmojiChatMessage2);
        C1587060rID.LIZIZ(iEmojiChatMessage2.getMessageMethod(), "default_user", linkedHashMap);
    }

    public C1586680rHb(IEmojiChatMessage message, C1586890rHw renderText, boolean z, boolean z2) {
        PSMessageAction pSMessageAction;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(renderText, "renderText");
        this.LJIIJJI = message;
        this.LJIIL = z;
        this.LJ = Long.valueOf(message.getMessageId());
        this.LJFF = message.getMessageMethod();
        this.LJI = Long.valueOf(message.getTimestamp());
        ICommonMessageData baseMessage = message.getBaseMessage();
        if (baseMessage != null) {
            baseMessage.isDispatch();
        }
        this.LJIILIIL = message.getReceiveTime();
        this.LJIILJJIL = new C1586730rHg(renderText, z2, 2);
        this.LJIILL = PublicScreenConfig$MessageModelType.EMOJI_CHAT;
        this.LJIILLIIL = C1587040rIB.LIZ;
        if (z) {
            pSMessageAction = PSMessageAction.SYSTEM;
        } else {
            pSMessageAction = PSMessageAction.CHAT;
        }
        this.LJIIZILJ = pSMessageAction;
    }
}
