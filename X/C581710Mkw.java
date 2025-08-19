package X;

import android.net.Uri;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0Mkw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581710Mkw {
    public static final long LIZ() {
        return PlatformAbility.LIZIZ.getSpecAct().getServerTime() * 1000;
    }

    public static final String LIZIZ(String schema, String cShortId, Map<String, String> map) {
        Long longOrNull;
        String str;
        String strLJIL;
        String queryParameter;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(cShortId, "cShortId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wrapperMobEvent() before: ");
        sb.append(schema);
        IMLog.e("pitaya", StringBuilderCache.release(sb));
        Uri uri = Uri.parse(schema);
        String queryParameter2 = uri.getQueryParameter("task_type");
        String conversationId = null;
        if (queryParameter2 != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter2);
        } else {
            longOrNull = null;
        }
        Conversation conversationLJI = C1723450uqC.LIZ().LJI(StringsKt__StringNumberConversionsKt.toLongOrNull(cShortId));
        if (conversationLJI != null) {
            if (conversationLJI.isSingleChat()) {
                str = "private";
            } else {
                str = "group";
            }
            if (conversationLJI.isSingleChat()) {
                strLJIL = ConversationExtKt.LJIL(conversationLJI);
            } else {
                strLJIL = "";
            }
        } else {
            str = null;
            strLJIL = null;
        }
        Uri.Builder builderAppendQueryParameter = uri.buildUpon().appendQueryParameter("chat_type", str).appendQueryParameter("to_user_id", strLJIL).appendQueryParameter("chat_game_type", C1842380xw1.LIZ(longOrNull));
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (IMExtensionsKt.isNonNullOrEmpty(entry.getKey()) && ((queryParameter = uri.getQueryParameter(entry.getKey())) == null || queryParameter.length() == 0)) {
                    builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
        }
        String queryParameter3 = uri.getQueryParameter("c_short_id");
        if (queryParameter3 == null || queryParameter3.length() == 0) {
            builderAppendQueryParameter.appendQueryParameter("c_short_id", cShortId);
        }
        String queryParameter4 = uri.getQueryParameter("cid");
        if (queryParameter4 == null || queryParameter4.length() == 0) {
            if (conversationLJI != null) {
                conversationId = conversationLJI.getConversationId();
            }
            builderAppendQueryParameter.appendQueryParameter("cid", conversationId);
        }
        String string = builderAppendQueryParameter.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("wrapperMobEvent(): ");
        sb2.append(string);
        IMLog.e("pitaya", StringBuilderCache.release(sb2));
        return string;
    }
}
