package X;

import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ug3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717160ug3 {
    public static final List<Message> LIZ = new ArrayList();
    public static C1717180ug5 LIZIZ;
    public static String LIZJ;

    public static List LIZ(AbstractC1714740uc9 mMessageModel) throws IOException {
        List<C1717170ug4> listLIZ;
        Intrinsics.checkNotNullParameter(mMessageModel, "mMessageModel");
        ArrayList arrayList = new ArrayList();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(mMessageModel.LIZIZ());
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().isDebugAllMockContentItemShow()) {
            String strLIZ = C1717190ug6.LIZ(ApplicationUtil.INSTANCE.getApplication());
            if (strLIZ != null) {
                try {
                    C1717180ug5 c1717180ug5 = LIZIZ;
                    if (c1717180ug5 == null) {
                        c1717180ug5 = (C1717180ug5) GsonUtil.LIZ(strLIZ, C1717180ug5.class);
                        LIZIZ = c1717180ug5;
                    }
                    if (c1717180ug5 != null && (listLIZ = c1717180ug5.LIZ()) != null) {
                        for (C1717170ug4 c1717170ug4 : listLIZ) {
                            InterfaceC557060LmH.LIZ.getClass();
                            C0MPA.LIZ();
                            Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                            builderLIZ.conversation(conversationLJII);
                            builderLIZ.msgType(c1717170ug4.LIZJ());
                            builderLIZ.content(c1717170ug4.LIZIZ());
                            Message messageBuild = builderLIZ.build();
                            if (c1717170ug4.LIZLLL() != 0) {
                                messageBuild.setSender(c1717170ug4.LIZLLL());
                            }
                            arrayList.add(messageBuild);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ri.lis.ChatListDataForTest", "addMockData", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        } else if (C1750190vXK.LIZ().isMockContentForceShow()) {
            arrayList.addAll(LIZ);
            return arrayList;
        }
        return arrayList;
    }
}
