package X;

import android.content.Context;
import android.os.Message;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.im.core.client.MessageModelImpl;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.base.step.AbsSubStepChain;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.ChatListHandlerContext;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.business.UpdateMessageStep;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.StrangeGreetEmojiViewModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatPushLoadingExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0ub2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1714050ub2 extends AbsSubStepChain<C1713660uaP, ChatListHandlerContext, C1714780ucD> {
    public static List LJIILLIIL() {
        return CollectionsKt__CollectionsKt.mutableListOf(new AbstractC1714170ubE<C1713660uaP>() { // from class: X.0uaX
            @Override // X.AbstractC1714550ubq
            public final boolean LJIIIZ() {
                return ConversationExtKt.LLJZ(C1723450uqC.LIZ().LJII(LJIILL().getConversationId()), null);
            }

            @Override // X.AbstractC1714550ubq
            public final C1713620uaL<C1713660uaP> LJIIJ() {
                ((MessageModelImpl) LJIILJJIL()).LJJIIZI("refresh-ThreadExternalInfoStep", LJII().LIZ);
                return new C1713620uaL<>(null, false, 3);
            }
        }, new UpdateMessageStep(), new AbstractC1714170ubE<C1713660uaP>() { // from class: X.0uaS
            @Override // X.AbstractC1714550ubq
            public final boolean LJIIIZ() {
                if ((!LJII().LIZ.isEmpty()) && LJIILL().isSingleChat()) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1714550ubq
            public final C1713620uaL<C1713660uaP> LJIIJ() {
                StrangeGreetEmojiViewModel strangeGreetEmojiViewModelLIZ;
                MutableLiveData<Boolean> mutableLiveDataYk1;
                if (!LJIILL().getLoadingByHalfScreen() && LJII().LIZ.size() == 1) {
                    Message message = StepTaskUtil.LIZ;
                    StepTaskUtil.LIZJ(LJII().LIZ.get(0), LJIILIIL());
                    StepTaskUtil.LIZIZ(LJIILIIL(), LJII().LIZ);
                }
                if (LJII().LIZ.size() > 1) {
                    Message message2 = StepTaskUtil.LIZ;
                    int i = LJII().LIZIZ;
                    Context contextLJIILIIL = LJIILIIL();
                    if (i == 0 && (strangeGreetEmojiViewModelLIZ = C2119008Bt.LIZ(contextLJIILIIL)) != null && (mutableLiveDataYk1 = strangeGreetEmojiViewModelLIZ.Yk1()) != null) {
                        mutableLiveDataYk1.postValue(Boolean.FALSE);
                    }
                }
                return new C1713620uaL<>(null, false, 3);
            }
        }, new AbstractC1714170ubE<C1713660uaP>() { // from class: X.0ub8
            @Override // X.AbstractC1714550ubq
            public final boolean LJIIIZ() {
                return !LJIILL().isConsultChat();
            }

            @Override // X.AbstractC1714550ubq
            public final C1713620uaL<C1713660uaP> LJIIJ() {
                int i = LJII().LIZIZ;
                if (i != 5) {
                    if (i == 8) {
                        LJI().M = 0;
                    }
                } else {
                    if (LJI().L > 0 && LJI().L != LJIILJJIL().LJFF()) {
                        LJIILJJIL().LJJII(LJI().L);
                        LJI().L = 0;
                    }
                    LJI().M = 0;
                }
                return new C1713620uaL<>(null, false, 3);
            }
        }, new AbstractC1714170ubE<C1713660uaP>() { // from class: X.0ubF
            @Override // X.AbstractC1714550ubq
            public final C1713620uaL<C1713660uaP> LJIIJ() {
                return new C1713620uaL<>(null, false, 3);
            }

            @Override // X.AbstractC1714550ubq
            public final boolean LJIIIZ() {
                if (ImEnterChatPushLoadingExp.LIZ() && LJIILL().getPreloadMsgSerialId() > 0) {
                    return true;
                }
                return false;
            }
        }, new AbstractC1714170ubE<C1713660uaP>() { // from class: X.0ubB
            /* JADX WARN: Code restructure failed: missing block: B:50:0x0101, code lost:
            
                r2 = "";
                r6 = "";
             */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00dd  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0109 A[PHI: r3
              0x0109: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:52:0x0105, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0101 A[EDGE_INSN: B:55:0x0101->B:50:0x0101 BREAK  A[LOOP:0: B:17:0x0063->B:49:0x00fd], SYNTHETIC] */
            @Override // X.AbstractC1714550ubq
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1713620uaL<X.C1713660uaP> LJIIJ() {
                /*
                    r10 = this;
                    X.14qf r1 = X.C1723450uqC.LIZ()
                    com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r10.LJIILL()
                    java.lang.String r0 = r0.getConversationId()
                    com.bytedance.im.core.model.Conversation r9 = r1.LJII(r0)
                    r4 = 0
                    if (r9 == 0) goto L104
                    java.util.Map r1 = r9.getLocalKV()
                    if (r1 == 0) goto L104
                    java.lang.String r0 = "enterpriseUID"
                    java.lang.Object r3 = r1.get(r0)
                    java.lang.String r3 = (java.lang.String) r3
                L21:
                    java.util.Map r1 = r9.getLocalKV()
                    if (r1 == 0) goto L109
                    java.lang.String r0 = "customerUID"
                    java.lang.Object r2 = r1.get(r0)
                    java.lang.String r2 = (java.lang.String) r2
                L2f:
                    boolean r0 = android.text.TextUtils.isEmpty(r3)
                    r3 = 0
                    if (r0 != 0) goto Lf6
                    boolean r0 = android.text.TextUtils.isEmpty(r2)
                    if (r0 != 0) goto Lf6
                    com.ss.android.ugc.aweme.im.service.model.IMUser$Companion r1 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion
                    com.ss.android.ugc.aweme.profile.model.User r0 = X.C0FQE.LIZIZ()
                    com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r1.fromUser(r0)
                    java.lang.String r0 = r0.getUid()
                    boolean r0 = android.text.TextUtils.equals(r2, r0)
                    if (r0 == 0) goto Lf6
                    X.0uc6 r0 = r10.LJI()
                    com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.ChatListHandlerContext r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.ChatListHandlerContext) r0
                    X.0uc9 r0 = r0.LIZJ()
                    java.util.List r8 = r0.LIZLLL()
                    int r6 = r8.size()
                    r2 = 0
                L63:
                    java.lang.String r5 = ""
                    if (r2 >= r6) goto L101
                    java.lang.Object r7 = r8.get(r2)
                    com.bytedance.im.core.model.Message r7 = (com.bytedance.im.core.model.Message) r7
                    r0 = 20
                    if (r2 > r0) goto L101
                    boolean r0 = r7.isSelf()
                    if (r0 != 0) goto Lfd
                    java.util.List r1 = com.ss.android.ugc.aweme.im.abtest.BizMessageMobListSetting.LIZ()
                    int r0 = r7.getMsgType()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    boolean r0 = r1.contains(r0)
                    if (r0 != 0) goto Lfd
                    long r0 = r7.getMsgId()
                    java.lang.String r2 = java.lang.String.valueOf(r0)
                    java.util.Map r1 = r7.getExt()
                    java.lang.String r0 = "a:saiyan_im_send_method"
                    java.lang.Object r6 = r1.get(r0)
                    java.lang.String r6 = (java.lang.String) r6
                    boolean r0 = android.text.TextUtils.isEmpty(r6)
                    if (r0 == 0) goto Lb8
                    java.util.Map r1 = r7.getExt()
                    java.lang.String r0 = "a:access"
                    java.lang.Object r1 = r1.get(r0)
                    java.lang.String r1 = (java.lang.String) r1
                    java.lang.String r0 = "aweme_openapi"
                    boolean r0 = android.text.TextUtils.equals(r1, r0)
                    if (r0 == 0) goto Lb8
                    r6 = r1
                Lb8:
                    boolean r0 = android.text.TextUtils.isEmpty(r6)
                    if (r0 == 0) goto Ld3
                    java.util.Map r1 = r7.getExt()
                    java.lang.String r0 = "a:biz"
                    java.lang.Object r1 = r1.get(r0)
                    java.lang.String r1 = (java.lang.String) r1
                    java.lang.String r0 = "leads_cs_life_app"
                    boolean r0 = android.text.TextUtils.equals(r1, r0)
                    if (r0 == 0) goto Ld3
                    r6 = r1
                Ld3:
                    boolean r0 = android.text.TextUtils.isEmpty(r6)
                    if (r0 == 0) goto Ldb
                    java.lang.String r6 = "unKnown"
                Ldb:
                    if (r9 == 0) goto Lf6
                    java.util.Map r1 = r9.getLocalKV()
                    if (r1 == 0) goto Leb
                    if (r6 == 0) goto Le6
                    r5 = r6
                Le6:
                    java.lang.String r0 = "last_business_message_id_send_method"
                    r1.put(r0, r5)
                Leb:
                    java.util.Map r1 = r9.getLocalKV()
                    if (r1 == 0) goto Lf6
                    java.lang.String r0 = "last_business_message_id"
                    r1.put(r0, r2)
                Lf6:
                    X.0uaL r1 = new X.0uaL
                    r0 = 3
                    r1.<init>(r4, r3, r0)
                    return r1
                Lfd:
                    int r2 = r2 + 1
                    goto L63
                L101:
                    r2 = r5
                    r6 = r5
                    goto Ldb
                L104:
                    r3 = r4
                    if (r9 == 0) goto L109
                    goto L21
                L109:
                    r2 = r4
                    goto L2f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1714140ubB.LJIIJ():X.0uaL");
            }
        });
    }
}
