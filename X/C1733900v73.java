package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v73, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733900v73 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Object any, Map cacheData) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(any, "any");
        Intrinsics.checkNotNullParameter(cacheData, "cacheData");
        if (any instanceof Message) {
            Message messageM589clone = ((Message) any).m589clone();
            Intrinsics.checkNotNullExpressionValue(messageM589clone, "clone(...)");
            Field[] declaredFields = messageM589clone.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            for (Field field : ArraysKt___ArraysKt.toMutableList(declaredFields)) {
                String str = (String) ((LinkedHashMap) cacheData).get(field.getName());
                if (str != null) {
                    List<String> list = C1294160jfn.LIZ;
                    Object objLIZIZ = C1294150jfm.LIZIZ(str, field);
                    if (objLIZIZ != null) {
                        field.setAccessible(true);
                        field.set(messageM589clone, objLIZIZ);
                    }
                }
            }
            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(messageM589clone, true);
            if (baseContentLJLIL != null) {
                C1731290v2q.LJIILIIL(messageM589clone);
                try {
                    C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                    c1743650vMmLIZIZ.LIZ.LIZIZ = messageM589clone.getConversationId();
                    c1743650vMmLIZIZ.LJIIJ(baseContentLJLIL);
                    c1743650vMmLIZIZ.LIZ.LJFF = messageM589clone.getExt();
                    c1743650vMmLIZIZ.LIZ.LJII = messageM589clone.getLocalExt();
                    c1743650vMmLIZIZ.LIZ.LJ = messageM589clone.getAttachments();
                    c1743650vMmLIZIZ.LJII();
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.deb.imd24", "ame", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(Object any, Map cacheData) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Set<String> setKeySet;
        String str;
        Intrinsics.checkNotNullParameter(any, "any");
        Intrinsics.checkNotNullParameter(cacheData, "cacheData");
        Field[] declaredFields = any.getClass().getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        for (Field field : ArraysKt___ArraysKt.toMutableList(declaredFields)) {
            String str2 = (String) ((LinkedHashMap) cacheData).get(field.getName());
            if (str2 != null) {
                List<String> list = C1294160jfn.LIZ;
                Object objLIZIZ = C1294150jfm.LIZIZ(str2, field);
                if (objLIZIZ != null) {
                    field.setAccessible(true);
                    field.set(any, objLIZIZ);
                }
            }
        }
        try {
            if (any instanceof Message) {
                Message message = (Message) any;
                Intrinsics.checkNotNullParameter(message, "<this>");
                C1731290v2q.LJIILIIL(message);
                String strLIZLLL = C1731290v2q.LIZLLL(message);
                if (strLIZLLL != null) {
                    AwemePreloadMemoryCacheModel.a.LIZJ(strLIZLLL);
                }
                message.setContentObj(null);
                UpdateMessageParam.LJIIIIZZ.getClass();
                UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                builder.LIZ = true;
                CommonExtKt.LJJLIIIJ(message, builder.LIZ());
                return true;
            }
            if (any instanceof Conversation) {
                String conversationId = ((Conversation) any).getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                C1754620veT.LIZ(conversationId).LJIILIIL((Conversation) any);
                String conversationId2 = ((Conversation) any).getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId2);
                Map<String, String> ext = ((Conversation) any).getExt();
                Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
                conversationModelImplLIZ.LJIILJJIL(ext, null);
                String conversationId3 = ((Conversation) any).getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId3, "getConversationId(...)");
                ConversationModelImpl conversationModelImplLIZ2 = C1754620veT.LIZ(conversationId3);
                Map<String, String> localExt = ((Conversation) any).getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                conversationModelImplLIZ2.LJJ(localExt, null);
                Map<String, String> localKV = ((Conversation) any).getLocalKV();
                if (localKV != null && (setKeySet = localKV.keySet()) != null) {
                    for (String str3 : setKeySet) {
                        String conversationId4 = ((Conversation) any).getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId4, "getConversationId(...)");
                        ConversationModelImpl conversationModelImplLIZ3 = C1754620veT.LIZ(conversationId4);
                        Intrinsics.checkNotNull(str3);
                        Map<String, String> localKV2 = ((Conversation) any).getLocalKV();
                        if (localKV2 == null || (str = localKV2.get(str3)) == null) {
                            str = "";
                        }
                        conversationModelImplLIZ3.LJIJ(str3, str, null, true);
                    }
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.deb.imd23", "u", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
