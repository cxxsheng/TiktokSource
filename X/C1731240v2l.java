package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABAllMsgCellViewHolderExpNormal;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABAllMsgCellViewHolderExpPrecise;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImDoShineMsgSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731240v2l {
    public static final boolean LIZJ(Message eachMsg) {
        boolean z;
        boolean z2;
        C0MZ4 c0mz4LIZ;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 503) {
            z = true;
        } else {
            z = false;
        }
        if (!C1731290v2q.LJIIJJI(eachMsg) || ((c0mz4LIZ = ImDoShineMsgSettings.LIZ(eachMsg.getMsgType())) != null && c0mz4LIZ.LJ())) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean zLIZ = C574620MYv.LIZ(eachMsg);
        if (!z && z2 && zLIZ) {
            return true;
        }
        return false;
    }

    public static final int LIZLLL(Class<? extends C0MXR<?>> cls) {
        Integer num;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Map<Class<?>, Pair<Integer, Integer>> map = C577570MeG.LIZ;
        Pair pair = (Pair) ((LinkedHashMap) C577570MeG.LIZ).get(cls);
        if (pair != null && (num = (Integer) pair.getSecond()) != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int LJ(Class<? extends C0MXR<?>> cls) {
        Integer num;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Map<Class<?>, Pair<Integer, Integer>> map = C577570MeG.LIZ;
        Pair pair = (Pair) ((LinkedHashMap) C577570MeG.LIZ).get(cls);
        if (pair != null && (num = (Integer) pair.getFirst()) != null) {
            return num.intValue();
        }
        return 0;
    }

    public static List LIZIZ(Message msg, SplitDataEx splitDataEx, List list) {
        C1702780uIr c1702780uIr;
        Integer numLIZIZ;
        AbstractC1704780uM5 abstractC1704780uM5;
        List listListOf;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (splitDataEx == null) {
            splitDataEx = C574440MYd.LIZJ(msg);
        }
        if (splitDataEx != null && (numLIZIZ = (c1702780uIr = C1702440uIJ.LIZ).LIZIZ(splitDataEx)) != null) {
            AbstractC578430Mfe abstractC578430MfeLIZJ = c1702780uIr.LIZJ(numLIZIZ.intValue(), 0);
            if ((abstractC578430MfeLIZJ instanceof AbstractC1704780uM5) && (abstractC1704780uM5 = (AbstractC1704780uM5) abstractC578430MfeLIZJ) != null && !ABAllMsgCellViewHolderExpPrecise.INSTANCE.isEnable() && !ABAllMsgCellViewHolderExpNormal.INSTANCE.isEnable() && !abstractC1704780uM5.LJ()) {
                if (list != null) {
                    list.add(numLIZIZ);
                }
                if (abstractC1704780uM5.LIZ()) {
                    listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(abstractC1704780uM5.getLayoutId()), Integer.valueOf(R.layout.__res_0x7f0d1970)});
                } else {
                    listListOf = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(abstractC1704780uM5.getLayoutId()));
                }
                if (listListOf != null) {
                    return listListOf;
                }
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C575270MaY LIZ(android.content.Context r17, com.bytedance.im.core.model.Message r18, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1731240v2l.LIZ(android.content.Context, com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, java.lang.String):X.0MaY");
    }

    public static void LJFF(Context context, BaseContent baseContent, Message message, String str, String str2, int i) {
        String str3;
        ShowType showType;
        String enterFrom = str2;
        String str4 = str;
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            enterFrom = "chat";
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (message != null) {
            if (str4 == null) {
                str3 = "chat_forward";
            } else {
                str3 = str4;
            }
            C575270MaY c575270MaYLIZ = LIZ(context, message, baseContent, str3);
            if (c575270MaYLIZ != null) {
                c575270MaYLIZ.LIZJ.getExtras().putBoolean("show_toast", true);
                c575270MaYLIZ.LIZJ.getExtras().putSerializable("share_cur_content", c575270MaYLIZ.LIZIZ);
                ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
                long msgId = message.getMsgId();
                SharePackage sharePackage = c575270MaYLIZ.LIZJ;
                if (C1839400xrD.LIZ()) {
                    showType = ShowType.SHORT_NEW;
                } else {
                    showType = ShowType.SHORT;
                }
                boolean z = c575270MaYLIZ.LIZLLL;
                EnterRelationParams.GroupTypeFilter groupTypeFilter = c575270MaYLIZ.LJ;
                if (str4 == null) {
                    str4 = "forward";
                }
                iLegacyServiceLJFF.LJJIJIIJI(context, msgId, sharePackage, showType, z, false, groupTypeFilter, enterFrom, str4);
            }
        }
    }
}
