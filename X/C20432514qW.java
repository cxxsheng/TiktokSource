package X;

import android.util.Pair;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.model.ConversationApplyNotifyInfo;
import com.bytedance.im.core.proto.ApplyStatusCode;
import com.bytedance.im.core.proto.ConversationApplyInfo;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.14qW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20432514qW extends AbstractC20433014qb implements InterfaceC20413114nO, InterfaceC20414714ne {
    public static final /* synthetic */ int LJFF = 0;
    public volatile Pair<Long, ConversationApplyInfo> LIZLLL;
    public final Set<InterfaceC20433214qd> LIZJ = new CopyOnWriteArraySet();
    public volatile long LJ = -1;

    public C20432514qW() {
        C20433614qh.LJIJ().LLLLLJIL(this);
        C20433614qh.LJIJ().W2(this);
    }

    public final void LIZLLL() {
        Object obj;
        LIZJ("markReadAllAudit");
        C20433614qh.LIZLLL().LLJLILLLLZIIL();
        if (this.LIZLLL != null) {
            obj = this.LIZLLL.second;
        } else {
            obj = null;
        }
        this.LIZLLL = new Pair<>(0L, obj);
    }

    public static void LIZJ(String str) {
        C20437714rM.LJII("ConversationAuditModel ", str, null);
    }

    @Override // X.InterfaceC20414714ne
    public final void LIZ(boolean z) {
        if (!z) {
            this.LJ = -1L;
            this.LIZLLL = null;
        }
    }

    @Override // X.InterfaceC20413114nO
    public final boolean LIZIZ(NewMessageNotify newMessageNotify) {
        Map<String, String> mapLJFF;
        Map<String, String> mapLJFF2;
        MessageBody messageBody = newMessageNotify.message;
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_CONVERSATION_APPLY_NOTIFY.getValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ConversationAuditModel handle:");
            sb.append(messageBody.message_type);
            LIZJ(StringBuilderCache.release(sb));
            ConversationApplyNotifyInfo conversationApplyNotifyInfo = (ConversationApplyNotifyInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), messageBody.content, ConversationApplyNotifyInfo.class);
            if (conversationApplyNotifyInfo != null) {
                Long lValueOf = Long.valueOf(conversationApplyNotifyInfo.LJIIL());
                Long lValueOf2 = Long.valueOf(conversationApplyNotifyInfo.LIZJ());
                Integer numValueOf = Integer.valueOf(conversationApplyNotifyInfo.LIZLLL());
                ApplyStatusCode applyStatusCodeFromValue = ApplyStatusCode.fromValue(conversationApplyNotifyInfo.LIZIZ());
                Long lValueOf3 = Long.valueOf(conversationApplyNotifyInfo.LIZ());
                Long lValueOf4 = Long.valueOf(conversationApplyNotifyInfo.LJ());
                Long lValueOf5 = Long.valueOf(conversationApplyNotifyInfo.LJII());
                Long lValueOf6 = Long.valueOf(conversationApplyNotifyInfo.LJIIIIZZ());
                String strLJIIJ = conversationApplyNotifyInfo.LJIIJ();
                Long lValueOf7 = Long.valueOf(conversationApplyNotifyInfo.LJI());
                String strLJIIIZ = conversationApplyNotifyInfo.LJIIIZ();
                if (conversationApplyNotifyInfo.LJFF() == null) {
                    mapLJFF2 = new HashMap<>();
                } else {
                    mapLJFF2 = conversationApplyNotifyInfo.LJFF();
                }
                final ConversationApplyInfo conversationApplyInfo = new ConversationApplyInfo(lValueOf, lValueOf2, numValueOf, applyStatusCodeFromValue, lValueOf3, lValueOf4, lValueOf5, lValueOf6, strLJIIJ, lValueOf7, strLJIIIZ, mapLJFF2, "");
                final long jLJIIJJI = conversationApplyNotifyInfo.LJIIJJI();
                C20433614qh.LJIIL().runInMainThread(new Runnable(conversationApplyInfo, jLJIIJJI) { // from class: X.14qX
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ ConversationApplyInfo a;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C20432514qW c20432514qW = this.b;
                        ConversationApplyInfo conversationApplyInfo2 = this.a;
                        if (c20432514qW.LIZLLL == null) {
                            c20432514qW.LIZLLL = new Pair<>(0L, null);
                        }
                        long jLongValue = ((Long) c20432514qW.LIZLLL.first).longValue();
                        ConversationApplyInfo conversationApplyInfo3 = (ConversationApplyInfo) c20432514qW.LIZLLL.second;
                        if (conversationApplyInfo3 != null && conversationApplyInfo2.create_time.longValue() > conversationApplyInfo3.create_time.longValue()) {
                            c20432514qW.LIZLLL = new Pair<>(Long.valueOf(jLongValue), conversationApplyInfo2);
                            C20433614qh.LJIJI().LLLLZ(GsonProtectorUtils.toJson(GsonUtil.getGson(), conversationApplyInfo2));
                        }
                        if (!((CopyOnWriteArraySet) c20432514qW.LIZJ).isEmpty()) {
                            Iterator it = ((CopyOnWriteArraySet) c20432514qW.LIZJ).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC20433214qd) it.next()).LIZ();
                            }
                        }
                    }
                });
            }
            return true;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_CONVERSATION_AUDIT_ACK_NOTIFY.getValue()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ConversationAuditModel handle:");
            sb2.append(messageBody.message_type);
            LIZJ(StringBuilderCache.release(sb2));
            ConversationApplyNotifyInfo conversationApplyNotifyInfo2 = (ConversationApplyNotifyInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), messageBody.content, ConversationApplyNotifyInfo.class);
            if (conversationApplyNotifyInfo2 != null) {
                Long lValueOf8 = Long.valueOf(conversationApplyNotifyInfo2.LJIIL());
                Long lValueOf9 = Long.valueOf(conversationApplyNotifyInfo2.LIZJ());
                Integer numValueOf2 = Integer.valueOf(conversationApplyNotifyInfo2.LIZLLL());
                ApplyStatusCode applyStatusCodeFromValue2 = ApplyStatusCode.fromValue(conversationApplyNotifyInfo2.LIZIZ());
                Long lValueOf10 = Long.valueOf(conversationApplyNotifyInfo2.LIZ());
                Long lValueOf11 = Long.valueOf(conversationApplyNotifyInfo2.LJ());
                Long lValueOf12 = Long.valueOf(conversationApplyNotifyInfo2.LJII());
                Long lValueOf13 = Long.valueOf(conversationApplyNotifyInfo2.LJIIIIZZ());
                String strLJIIJ2 = conversationApplyNotifyInfo2.LJIIJ();
                Long lValueOf14 = Long.valueOf(conversationApplyNotifyInfo2.LJI());
                String strLJIIIZ2 = conversationApplyNotifyInfo2.LJIIIZ();
                if (conversationApplyNotifyInfo2.LJFF() == null) {
                    mapLJFF = new HashMap<>();
                } else {
                    mapLJFF = conversationApplyNotifyInfo2.LJFF();
                }
                final ConversationApplyInfo conversationApplyInfo2 = new ConversationApplyInfo(lValueOf8, lValueOf9, numValueOf2, applyStatusCodeFromValue2, lValueOf10, lValueOf11, lValueOf12, lValueOf13, strLJIIJ2, lValueOf14, strLJIIIZ2, mapLJFF, "");
                C20433614qh.LJIIL().runInMainThread(new Runnable(conversationApplyInfo2) { // from class: X.14qZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C20432514qW c20432514qW = this.a;
                        if (!((CopyOnWriteArraySet) c20432514qW.LIZJ).isEmpty()) {
                            Iterator it = ((CopyOnWriteArraySet) c20432514qW.LIZJ).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC20433214qd) it.next()).LIZIZ();
                            }
                        }
                    }
                });
            }
            return true;
        }
        return false;
    }
}
