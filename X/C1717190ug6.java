package X;

import android.content.Context;
import android.content.res.AssetManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImMessageService;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ug6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717190ug6 {
    public static String LIZ(Context context) throws IOException {
        String str = C1717160ug3.LIZJ;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        AssetManager assets = context.getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        try {
            InputStream inputStreamOpen = assets.open("offline_fake_message.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
            try {
                TextStreamsKt.forEachLine(bufferedReader, new ALambdaS918S0100000_34(sb, 815));
                CloseableKt.closeFinally(bufferedReader, null);
                String string = sb.toString();
                C1717160ug3.LIZJ = string;
                return string;
            } finally {
                th = th;
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ri.lis.ChatListDataForTest$Companion", "loadJSONFromAsset", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void LIZIZ(Context context, int i, boolean z, String conversationId) {
        List<C1717170ug4> listLIZ;
        long jLJ;
        String uid;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        String strLIZ = LIZ(context);
        if (strLIZ != null) {
            try {
                C1717180ug5 c1717180ug5 = C1717160ug3.LIZIZ;
                if (c1717180ug5 == null) {
                    c1717180ug5 = (C1717180ug5) GsonUtil.LIZ(strLIZ, C1717180ug5.class);
                    C1717160ug3.LIZIZ = c1717180ug5;
                }
                int i2 = i / 100;
                if (conversationId.length() > 0 && i2 > 0 && c1717180ug5 != null && (listLIZ = c1717180ug5.LIZ()) != null) {
                    for (C1717170ug4 c1717170ug4 : listLIZ) {
                        if (c1717170ug4.LIZJ() == i2 && c1717170ug4.LIZ() == i) {
                            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                            InterfaceC557060LmH.LIZ.getClass();
                            C0MPA.LIZ();
                            Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                            builderLIZ.conversation(conversationLJII);
                            builderLIZ.msgType(i2);
                            builderLIZ.content(c1717170ug4.LIZIZ());
                            Message messageBuild = builderLIZ.build();
                            if (!z) {
                                IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversationLJII, "mock_send");
                                if (iMUserLJIJJLI != null && (uid = iMUserLJIJJLI.getUid()) != null) {
                                    jLJ = C522410KUa.LJ(uid);
                                } else {
                                    jLJ = 0;
                                }
                                messageBuild.setSender(jLJ);
                            }
                            if (c1717170ug4.LIZLLL() != 0) {
                                messageBuild.setSender(c1717170ug4.LIZLLL());
                            }
                            IMKevaConfig.Companion.getClass();
                            if (C1750190vXK.LIZ().isMockContentForceShow()) {
                                List<Message> list = C1717160ug3.LIZ;
                                Intrinsics.checkNotNull(messageBuild);
                                ((ArrayList) list).add(messageBuild);
                            } else {
                                IImMessageService messageService = IMInternalProxy.get().getMessageService();
                                Intrinsics.checkNotNull(messageBuild);
                                messageService.LJIILLIIL(messageBuild);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ri.lis.ChatListDataForTest$Companion", "sendMockMessage", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
