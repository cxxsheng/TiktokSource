package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0uiW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718690uiW {
    public final SessionInfo LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;

    public final void LIZ() {
        Integer numValueOf;
        String conversationId;
        String conversationId2;
        String conversationId3;
        if (this.LIZJ != 0) {
            this.LIZLLL = System.currentTimeMillis();
            SessionInfo sessionInfo = this.LIZ;
            if (sessionInfo != null) {
                numValueOf = Integer.valueOf(sessionInfo.getChatType());
            } else {
                numValueOf = null;
            }
            if (ImInputDrawerExp.LIZ(numValueOf)) {
                ImTask.callInBackground("InputUIMonitor_enterFirstFrame", new Callable() { // from class: X.0uiX
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String conversationId4;
                        String conversationId5;
                        String conversationId6;
                        HashMap map = new HashMap();
                        map.put("is_exp", this.a.LIZIZ);
                        C1718690uiW c1718690uiW = this.a;
                        map.put("duration", String.valueOf(c1718690uiW.LIZLLL - c1718690uiW.LIZJ));
                        C1718690uiW c1718690uiW2 = this.a;
                        map.put("exp_duration", String.valueOf(c1718690uiW2.LIZLLL - c1718690uiW2.LJ));
                        SessionInfo sessionInfo2 = this.a.LIZ;
                        if (sessionInfo2 != null) {
                            conversationId4 = sessionInfo2.getConversationId();
                        } else {
                            conversationId4 = null;
                        }
                        for (Map.Entry entry : ((LinkedHashMap) C1717280ugF.LIZIZ(String.valueOf(C1754620veT.LJ(conversationId4)))).entrySet()) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                        SessionInfo sessionInfo3 = this.a.LIZ;
                        if (sessionInfo3 != null) {
                            conversationId5 = sessionInfo3.getConversationId();
                        } else {
                            conversationId5 = null;
                        }
                        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId5);
                        if (conversationLJII != null) {
                            for (Map.Entry entry2 : C1717280ugF.LJ(conversationLJII).entrySet()) {
                                map.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        SessionInfo sessionInfo4 = this.a.LIZ;
                        if (sessionInfo4 != null) {
                            conversationId6 = sessionInfo4.getConversationId();
                        } else {
                            conversationId6 = null;
                        }
                        map.putAll(C1711950uXe.LIZ(conversationId6, null));
                        C1866710yZG.LJFF("im_input_monitor_event", map);
                        IMModuleTag iMModuleTag = IMModuleTag.InputMonitor;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("InputDrawer monitor:exp_duration=");
                        sb.append((String) map.get("exp_duration"));
                        sb.append(",duration=");
                        sb.append((String) map.get("duration"));
                        sb.append(",is_exp=");
                        sb.append((String) map.get("is_exp"));
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        C1718690uiW c1718690uiW3 = this.a;
                        c1718690uiW3.LIZJ = 0L;
                        c1718690uiW3.LIZLLL = 0L;
                        c1718690uiW3.LJ = 0L;
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            HashMap map = new HashMap();
            map.put("is_exp", this.LIZIZ);
            map.put("duration", String.valueOf(this.LIZLLL - this.LIZJ));
            map.put("exp_duration", String.valueOf(this.LIZLLL - this.LJ));
            SessionInfo sessionInfo2 = this.LIZ;
            if (sessionInfo2 != null) {
                conversationId = sessionInfo2.getConversationId();
            } else {
                conversationId = null;
            }
            for (Map.Entry entry : ((LinkedHashMap) C1717280ugF.LIZIZ(String.valueOf(C1754620veT.LJ(conversationId)))).entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            SessionInfo sessionInfo3 = this.LIZ;
            if (sessionInfo3 != null) {
                conversationId2 = sessionInfo3.getConversationId();
            } else {
                conversationId2 = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId2);
            if (conversationLJII != null) {
                for (Map.Entry entry2 : C1717280ugF.LJ(conversationLJII).entrySet()) {
                    map.put(entry2.getKey(), entry2.getValue());
                }
            }
            SessionInfo sessionInfo4 = this.LIZ;
            if (sessionInfo4 != null) {
                conversationId3 = sessionInfo4.getConversationId();
            } else {
                conversationId3 = null;
            }
            map.putAll(C1711950uXe.LIZ(conversationId3, null));
            C1866710yZG.LJFF("im_input_monitor_event", map);
            IMModuleTag iMModuleTag = IMModuleTag.InputMonitor;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InputDrawer monitor:exp_duration=");
            sb.append((String) map.get("exp_duration"));
            sb.append(",duration=");
            sb.append((String) map.get("duration"));
            sb.append(",is_exp=");
            sb.append((String) map.get("is_exp"));
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            this.LIZJ = 0L;
            this.LIZLLL = 0L;
            this.LJ = 0L;
        }
    }

    public C1718690uiW(SessionInfo sessionInfo) {
        Integer numValueOf;
        String str;
        this.LIZ = sessionInfo;
        if (sessionInfo != null) {
            numValueOf = Integer.valueOf(sessionInfo.getChatType());
        } else {
            numValueOf = null;
        }
        if (ImInputDrawerExp.LIZ(numValueOf)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        this.LIZIZ = str;
    }
}
