package X;

import android.content.Context;
import com.bd.im.model.group.collect.CollectState;
import com.bd.im.model.group.sharedalbum.AlbumState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.IMAbReportBtnOptimizeExperiment;
import com.ss.android.ugc.aweme.im.abtest.IMThreadReportBtnOptimize;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.config.PrivateConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.thread.ThreadRootMsgServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uRY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708170uRY {
    public static final InterfaceC1709500uTh LIZ(final Context context, final SessionInfo sessionInfo, final Message currentMsg, final BaseContent baseContent, final InterfaceC1709500uTh delegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        if (sessionInfo != null && sessionInfo.isFormatChat()) {
            return C1754270vdu.LJ().formatInterceptLongClickConfig(sessionInfo, currentMsg, baseContent, delegate);
        }
        if (ConversationExtKt.LLJJJ(sessionInfo)) {
            return new C1709470uTe(sessionInfo, currentMsg, baseContent, delegate);
        }
        return new InterfaceC1709500uTh(context, sessionInfo, currentMsg, baseContent, delegate) { // from class: X.0uTg
            public final SessionInfo LIZ;
            public final Message LIZIZ;
            public final InterfaceC1709500uTh LIZJ;
            public final boolean LIZLLL;
            public final boolean LJ;
            public final boolean LJFF;
            public final Conversation LJI;
            public final ThreadRootMsgServiceLogic LJII;

            @Override // X.InterfaceC1709500uTh
            public final boolean LJI() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJII() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIJ() {
                return this.LIZJ.LJIIJ();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIILJJIL() {
                return this.LIZJ.LJIILJJIL();
            }

            public final boolean LJJII() {
                if (!this.LIZLLL && !CommonExtKt.LJJJLL(this.LIZIZ)) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LIZ() {
                SessionInfo sessionInfo2;
                if (!this.LIZJ.LIZ() || (((sessionInfo2 = this.LIZ) != null && sessionInfo2.isThreadChat()) || LJJIII())) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LIZJ() {
                SessionInfo sessionInfo2;
                if (!this.LIZJ.LIZJ() || (((sessionInfo2 = this.LIZ) != null && sessionInfo2.isThreadChat()) || LJJIII())) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJ() {
                boolean z = C01N7.LIZ;
                if (!C01N7.LIZ) {
                    return false;
                }
                return Intrinsics.areEqual(this.LIZIZ.getExt().get("a:ai_msg_feedback"), ProfileManager.VERSION);
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                if (!LJJII() && this.LIZJ.LJIIJJI()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIZILJ() {
                boolean z = C01N7.LIZ;
                if (!C01N7.LIZ) {
                    return false;
                }
                return Intrinsics.areEqual(this.LIZIZ.getExt().get("a:ai_msg_feedback"), ProfileManager.VERSION);
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIJJ() {
                if (this.LIZJ.LJIJJ() && !LJJIII()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIJJLI() {
                if (this.LIZJ.LJIJJLI() && !LJJIII()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (!LJJII() && this.LIZJ.LJIL() && !LJJIII()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJJI() {
                if (!LJJII() && this.LIZJ.LJJI() && !LJJIII()) {
                    return true;
                }
                return false;
            }

            public final boolean LJJIII() {
                SessionInfo sessionInfo2;
                if (!ABIMDisableActionExp.LIZ() || !ImBanInfoManager.LIZIZ() || (sessionInfo2 = this.LIZ) == null || sessionInfo2.isConsultChat()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean x0() {
                SessionInfo sessionInfo2;
                if (!this.LIZJ.x0() || ((sessionInfo2 = this.LIZ) != null && sessionInfo2.isThreadChat())) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LIZIZ() {
                SessionInfo sessionInfo2;
                if (LJJII() || !this.LIZJ.LIZIZ() || (((sessionInfo2 = this.LIZ) != null && sessionInfo2.isThreadChat()) || LJJIII())) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (!LJJII() && this.LJ && this.LIZJ.LJFF() && !C1719030uj4.LIZ(this.LJI) && !LJJIII()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIIIZZ() {
                SessionInfo sessionInfo2;
                if (LJJII() || !this.LIZJ.LJIIIIZZ() || (((sessionInfo2 = this.LIZ) != null && sessionInfo2.isThreadChat()) || LJJIII())) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIIZ() {
                String conversationId;
                if (LJJII()) {
                    return false;
                }
                SessionInfo sessionInfo2 = this.LIZ;
                if (sessionInfo2 != null && sessionInfo2.isSingleChat()) {
                    return C1719990ukc.LIZIZ.LJIIIZ(this.LIZIZ, this.LIZ);
                }
                InterfaceC1709440uTb interfaceC1709440uTbConfig = C1838840xqJ.LIZIZ.config();
                SessionInfo sessionInfo3 = this.LIZ;
                if (sessionInfo3 != null) {
                    conversationId = sessionInfo3.getConversationId();
                } else {
                    conversationId = null;
                }
                return interfaceC1709440uTbConfig.LIZIZ(conversationId);
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                SessionInfo sessionInfo2;
                if (LJJII() || !this.LIZJ.LJIIL() || (((sessionInfo2 = this.LIZ) != null && sessionInfo2.isThreadChat()) || MessageExtKt.LJ(this.LIZIZ) || LJJIII())) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIILL() {
                C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                if (c1838840xqJ.LIZ().LJIIL(this.LIZIZ) != CollectState.NO_PERMISSION && c1838840xqJ.LIZ().LJIIIIZZ(Long.valueOf(this.LIZIZ.getConversationShortId())) && !LJJIII()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIJ() {
                C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                c1838840xqJ.LIZLLL().permission();
                if (C559050LpU.LIZ.LIZLLL(this.LIZIZ) != AlbumState.NO_PERMISSION && !c1838840xqJ.LIZ().LJIIIIZZ(Long.valueOf(this.LIZIZ.getConversationShortId())) && !LJJIII()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIJI() {
                SessionInfo sessionInfo2;
                if (LJJII() || !this.LIZJ.LJIJI() || (((sessionInfo2 = this.LIZ) != null && sessionInfo2.isThreadChat()) || LJJIII())) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJJIFFI() {
                SessionInfo sessionInfo2;
                if (LJJII() || !this.LIZJ.LJJIFFI() || (((sessionInfo2 = this.LIZ) != null && sessionInfo2.isThreadChat()) || LJJIII())) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LIZLLL() {
                String conversationId;
                SessionInfo sessionInfo2;
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                SessionInfo sessionInfo3 = this.LIZ;
                if (sessionInfo3 != null) {
                    conversationId = sessionInfo3.getConversationId();
                } else {
                    conversationId = null;
                }
                Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                if (LJJII() || !this.LIZJ.LIZLLL() || (((sessionInfo2 = this.LIZ) != null && sessionInfo2.isThreadChat()) || !ConversationExtKt.LLJZIJLIL(conversationLJII) || !MessageExtKt.LIZIZ(this.LIZIZ) || LJJIII())) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                String conversationId;
                SingleSessionInfo singleSessionInfo;
                if (C01N7.LIZ && Intrinsics.areEqual(this.LIZIZ.getExt().get("a:ai_msg_feedback"), ProfileManager.VERSION)) {
                    return false;
                }
                SessionInfo sessionInfo2 = this.LIZ;
                IMUser fromUser = null;
                if (sessionInfo2 != null) {
                    conversationId = sessionInfo2.getConversationId();
                } else {
                    conversationId = null;
                }
                SessionInfo sessionInfo3 = this.LIZ;
                if ((sessionInfo3 instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo3) != null) {
                    fromUser = singleSessionInfo.getFromUser();
                }
                if (IMAbReportBtnOptimizeExperiment.LJ(fromUser, conversationId)) {
                    if (this.LIZIZ.isSelf() || !CommonExtKt.LJJJJIZL(this.LIZIZ)) {
                        return false;
                    }
                    return true;
                }
                SessionInfo sessionInfo4 = this.LIZ;
                if (sessionInfo4 != null && sessionInfo4.isThreadChat() && ((C1709450uTc) IMThreadReportBtnOptimize.LIZIZ.getValue()).LIZIZ()) {
                    if (this.LIZIZ.isSelf() || !CommonExtKt.LJJJJIZL(this.LIZIZ)) {
                        return false;
                    }
                    return true;
                }
                return this.LIZJ.LJIILLIIL();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJJ() {
                SessionInfo sessionInfo2;
                if ((!LJIIL() && !LJIILJJIL()) || !this.LIZJ.LJJ()) {
                    return false;
                }
                String[] strArr = C0MWX.LIZ;
                if (ArraysKt___ArraysKt.contains(C0MWX.LIZ, String.valueOf(this.LIZIZ.getMsgType())) || (sessionInfo2 = this.LIZ) == null || sessionInfo2.isConsultChat() || MessageExtKt.LJ(this.LIZIZ) || LJJIII()) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
            @Override // X.InterfaceC1709500uTh
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJIILIIL() {
                /*
                    Method dump skipped, instructions count: 285
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1709490uTg.LJIILIIL():boolean");
            }

            {
                boolean z;
                String conversationId;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
                Intrinsics.checkNotNullParameter(delegate, "delegate");
                this.LIZ = sessionInfo;
                this.LIZIZ = currentMsg;
                this.LIZJ = delegate;
                boolean z2 = true;
                if (C1709480uTf.LIZ(baseContent) && !currentMsg.isSelf()) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZLLL = z;
                if ((sessionInfo == null || (!sessionInfo.isGroupChat() && !sessionInfo.isThreadChat())) && !PrivateConfigManager.LJIIIIZZ(sessionInfo)) {
                    z2 = false;
                }
                this.LJ = z2;
                this.LJFF = Intrinsics.areEqual(ProfileManager.VERSION, currentMsg.getExt().get("a:disable_ref_msg"));
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                if (sessionInfo != null) {
                    conversationId = sessionInfo.getConversationId();
                } else {
                    conversationId = null;
                }
                this.LJI = c20433414qfLIZ.LJII(conversationId);
                this.LJII = (ThreadRootMsgServiceLogic) RipsDslKt.getRipsService(context, ThreadRootMsgServiceLogic.class, RipsScene.ChatRoom);
            }
        };
    }
}
