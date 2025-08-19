package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeReferenceSupportBlackExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;

/* renamed from: X.0Mj5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580560Mj5 {
    public static final /* synthetic */ int LIZ = 0;

    public static Unit LIZ(List list) {
        TextContent textContent;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Message message = (Message) it.next();
                if (C1709040uSx.LJIIIZ(message) || C1709040uSx.LJIILL(message)) {
                    C432301fS c432301fS = ShareMergeReferenceSupportBlackExperiment.LIZ;
                    int msgType = message.getMsgType();
                    if (ShareMergeReferenceSupportBlackExperiment.LIZJ) {
                        List<Integer> listLIZIZ = ((C432301fS) ShareMergeReferenceSupportBlackExperiment.LIZIZ.getValue()).LIZIZ();
                        if (listLIZIZ == null) {
                            listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (listLIZIZ.contains(Integer.valueOf(msgType)) && (message.getContentObj() instanceof TextContent)) {
                            Object contentObj = message.getContentObj();
                            if (contentObj instanceof TextContent) {
                                textContent = (TextContent) contentObj;
                                if (textContent != null) {
                                    try {
                                        ArrayList<RichTextInfo> richTextInfos = textContent.getRichTextInfos();
                                        if (richTextInfos != null) {
                                            Boxing.boxBoolean(CollectionsKt__MutableCollectionsKt.removeAll((List) richTextInfos, (Function1) AFLambdaS367S0000000_13.get$arr$(159)));
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sha5.ref.ShareAIRefresher", "doref", "java/lang/Exception", ProfileManager.VERSION);
                                        IMLog2.LIZLLL(IMModuleTag.PETAI, "wwwww ShareAIRefresher remove all jump user profile failed", e);
                                    }
                                }
                            } else {
                                textContent = null;
                            }
                            message.setContent(C0WXH.LIZJ(textContent));
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
