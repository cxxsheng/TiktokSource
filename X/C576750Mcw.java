package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ABLongArticle;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.IIMFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.edit.ImAbMessageModifyCodeSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mcw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576750Mcw {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Message message) {
        int msgType = message.getMsgType();
        if (msgType != 105) {
            if (msgType == 168 && !ABLongArticle.LIZ()) {
                return true;
            }
            return false;
        }
        BaseContent baseContent = (BaseContent) GsonUtil.LJII(CommentShareContent.class, message.getContent());
        if (baseContent != null && baseContent.getType() == 10501 && !ABLongArticle.LIZ()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent LIZ(com.bytedance.im.core.model.Message r12) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C576750Mcw.LIZ(com.bytedance.im.core.model.Message):com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent");
    }

    public static boolean LIZJ(Message eachMsg) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() != -2 && !eachMsg.isContentEmpty()) {
            if (!C577020MdN.LIZIZ(eachMsg)) {
                if (!C577020MdN.LIZ(eachMsg)) {
                    IIMFlavorService iIMFlavorServiceLIZIZ = DefaultFlavorService.LIZIZ();
                    eachMsg.getMsgType();
                    iIMFlavorServiceLIZIZ.LJJJLIIL();
                    DefaultFlavorService.LIZIZ().LJJJIL(eachMsg);
                    if (!CommonExtKt.LJJLIIIIJ(eachMsg.getMsgType()) || !C1731290v2q.LJIIL(eachMsg)) {
                        if (eachMsg.getExt().get("a:android_min_version") != null) {
                            String str = eachMsg.getExt().get("a:android_min_version");
                            if (C1740710vI2.LJII() < C522410KUa.LJ(str)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("getItemData ext not support ");
                                sb.append(str);
                                IMLog.i(StringBuilderCache.release(sb));
                                return true;
                            }
                        }
                        C576760Mcx c576760McxLIZ = C576770Mcy.LIZ(eachMsg, null);
                        if (c576760McxLIZ != null) {
                            Long lLIZ = c576760McxLIZ.LIZ();
                            long jLJII = C1740710vI2.LJII();
                            if (lLIZ != null) {
                                jLongValue = lLIZ.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            if (jLJII < jLongValue) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("getItemData minVersion not support ");
                                sb2.append(lLIZ);
                                IMLog.i(StringBuilderCache.release(sb2));
                                return true;
                            }
                        }
                        if (ImAbMessageModifyCodeSettings.LIZ() && CommonExtKt.LJIILJJIL(eachMsg) && eachMsg.getMsgType() != 83 && eachMsg.getMsgType() != 7) {
                            return true;
                        }
                        if ((eachMsg.getMsgType() != 137 || !C560200LrL.LIZ(eachMsg.getConversationId())) && !LIZIZ(eachMsg)) {
                            if (eachMsg.getMsgType() == 15) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("SayHello, uuid=");
                                sb3.append(eachMsg.getUuid());
                                sb3.append(", id=");
                                sb3.append(eachMsg.getMsgId());
                                sb3.append(", ");
                                sb3.append(eachMsg.getContentAndContentObjForLog());
                                IMLog.i(StringBuilderCache.release(sb3));
                                return false;
                            }
                            return false;
                        }
                    }
                }
            } else {
                return false;
            }
        }
        return true;
    }
}
