package X;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import com.bytedance.android.live.base.model.data.activityemoji.ActivityEmojiGroup;
import com.bytedance.android.live.base.model.data.activityemoji.EffectiveActivityEmojiGroup;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;

/* renamed from: X.0r9H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581520r9H implements InterfaceC1582650rB6<AbstractC1581920r9v, InterfaceC1582330rAa> {
    public AbstractC1582200rAN LIZIZ;
    public boolean LIZLLL;
    public View LJ;
    public boolean LJFF;
    public final InputSectionType LIZ = InputSectionType.EMOJI;
    public final C1582750rBG LIZJ = new InterfaceC1582330rAa() { // from class: X.0rBG
        @Override // X.InterfaceC1582330rAa
        public final void LIZ(EditText editText) {
            KeyEvent keyEvent = new KeyEvent(0, 67);
            if (editText != null) {
                editText.dispatchKeyEvent(keyEvent);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:63:0x0147  */
        @Override // X.InterfaceC1582330rAa
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZIZ(com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji r8, java.lang.String r9, android.widget.EditText r10) {
            /*
                Method dump skipped, instructions count: 377
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1582750rBG.LIZIZ(com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji, java.lang.String, android.widget.EditText):void");
        }
    };

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
        EffectiveActivityEmojiGroup effectiveActivityEmojiGroupLIZJ;
        ActivityEmojiGroup emojiGroup;
        AbstractC1582200rAN abstractC1582200rAN = this.LIZIZ;
        if (abstractC1582200rAN == null) {
            return;
        }
        int i = InputPanelSectionContainer.f6609m;
        int iLJJJIL = InputPanelSectionContainer.f6609m;
        if (abstractC1582200rAN.LJJJIL() != 0) {
            iLJJJIL = abstractC1582200rAN.LJJJIL();
        }
        View view = this.LJ;
        if (view != null) {
            LayoutParamExtensionsKt.LJIIJ(view, iLJJJIL);
        }
        if (this.LJFF && abstractC1582200rAN.LJJJJLI() && (effectiveActivityEmojiGroupLIZJ = C1578090r3k.LIZJ()) != null && (emojiGroup = effectiveActivityEmojiGroupLIZJ.getEmojiGroup()) != null) {
            long id = emojiGroup.getId();
            HashMap map = new HashMap();
            map.put("emoticons_id", String.valueOf(id));
            MiddlewareLiveLogger.inst().sendLog("livesdk_activity_emoji_group_show", map, C274780Aj3.class, IRoom.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    @Override // X.InterfaceC1582650rB6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJII(final X.AbstractC1582200rAN r15) {
        /*
            r14 = this;
            java.lang.String r0 = "panelBridge"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            r14.LIZIZ = r15
            boolean r0 = r14.LIZLLL
            if (r0 != 0) goto Lb5
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext> r0 = com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            if (r0 == 0) goto Lb5
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext> r0 = com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext r0 = (com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext) r0
            android.content.Context r5 = r0.context()
            if (r5 == 0) goto Lb5
            int r4 = com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer.f6609m
            X.0rDF r8 = new X.0rDF
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZ()
            r3 = 1
            if (r0 == 0) goto Ld6
            boolean r0 = com.bytedance.android.livesdk.utils.OrientationUtils.LJIIL()
            if (r0 != 0) goto Ld3
            r9 = 1
        L33:
            com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext r0 = r15.LJJIL()
            r2 = 0
            if (r0 == 0) goto Ld0
            com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig r0 = r0.LJFF
            if (r0 == 0) goto Ld0
            com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig$State r1 = r0.LIZIZ
        L40:
            com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig$State r6 = com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig.State.ForceOpen
            if (r1 != r6) goto Lbe
            r10 = 1
        L45:
            boolean r11 = r15.LJJJJLI()
            kotlin.Lazy r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper.LIZ
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r7 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r7 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r7
            if (r7 == 0) goto Lbc
            r0 = 0
            X.0rPs r0 = r7.getRoomDataContext(r2, r0)
            if (r0 == 0) goto Lbc
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
        L69:
            boolean r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper.LIZIZ(r0)
            if (r0 == 0) goto L81
            com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext r0 = r15.LJJIL()
            if (r0 == 0) goto Lba
            com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig r0 = r0.LJFF
            if (r0 == 0) goto Lba
            com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig$State r1 = r0.LJIL
        L7b:
            if (r1 == r6) goto Lb8
            com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig$State r0 = com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig.State.ForeClose
            if (r1 != r0) goto Lb8
        L81:
            r12 = 0
        L82:
            X.0r9G r13 = new X.0r9G
            r13.<init>()
            r8.<init>(r9, r10, r11, r12, r13)
            X.0qzU r0 = r15.LJJJI()
            if (r0 == 0) goto L96
            X.0qzL r0 = r0.LJI
            if (r0 == 0) goto L96
            java.lang.String r2 = r0.LJIILLIIL
        L96:
            r8.LJFF = r2
            java.lang.Class<com.bytedance.android.livesdk.interactivity.api.IExpressionService> r0 = com.bytedance.android.livesdk.interactivity.api.IExpressionService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.interactivity.api.IExpressionService r0 = (com.bytedance.android.livesdk.interactivity.api.IExpressionService) r0
            android.view.View r0 = r0.createExpressionPanelV3(r5, r8)
            r14.LJ = r0
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r0 = -1
            r1.<init>(r0, r4)
            android.view.View r0 = r14.LJ
            if (r0 == 0) goto Lb3
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
        Lb3:
            r14.LIZLLL = r3
        Lb5:
            android.view.View r0 = r14.LJ
            return r0
        Lb8:
            r12 = 1
            goto L82
        Lba:
            r1 = r2
            goto L7b
        Lbc:
            r0 = r2
            goto L69
        Lbe:
            com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig$State r0 = com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig.State.ForeClose
            if (r1 != r0) goto Lc4
            r10 = 0
            goto L45
        Lc4:
            X.0qzU r0 = r15.LJJJI()
            if (r0 == 0) goto Lcd
            r10 = 1
            goto L45
        Lcd:
            r10 = 0
            goto L45
        Ld0:
            r1 = r2
            goto L40
        Ld3:
            r9 = 0
            goto L33
        Ld6:
            boolean r9 = r15.LJJLI()
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1581520r9H.LJII(X.0rAN):android.view.View");
    }
}
