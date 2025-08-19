package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImBelongErrorReportSettings;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525190Kby {
    public static void LIZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!((Boolean) ImBelongErrorReportSettings.LIZLLL.getValue()).booleanValue() || list.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        String strLIZ = C0FQE.LIZ();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((Message) it.next()).getConversationId());
            if (conversationLJII != null && !ConversationExtKt.LJLLLLLL(conversationLJII, strLIZ)) {
                map.put(conversationLJII.getConversationId(), Integer.valueOf(conversationLJII.getConversationType()));
            }
        }
        try {
            for (Map.Entry entry : map.entrySet()) {
                IMModuleTag iMModuleTag = IMModuleTag.BELONG_ERROR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Wrong messages from conversation: ");
                sb.append((String) entry.getKey());
                sb.append("  scene: new_msg!");
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                LIZIZ(((Number) entry.getValue()).intValue(), i, (String) entry.getKey(), strLIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.arr.arr5", "chmsgbel1", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag2 = IMModuleTag.BELONG_ERROR;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("report Error: ");
            sb2.append(e);
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
        }
    }

    public static void LIZIZ(int i, int i2, String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i, "conv_type");
        c1849320y7D.LJJIFFI("conv_ids", str);
        c1849320y7D.LJIL(i2, "source");
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, "new_msg");
        c1849320y7D.LJJIFFI("account_curr_id", str2);
        C1866710yZG.LJFF("im_msg_belong_error", c1849320y7D.builder());
    }
}
