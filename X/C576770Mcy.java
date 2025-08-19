package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.abtest.MsgDowngradeConfigExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mcy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576770Mcy {
    public static final /* synthetic */ int LIZ = 0;

    public static C576760Mcx LIZ(Message msg, Integer num) {
        Map<String, Map<String, C576760Mcx>> mapLIZ;
        Map<String, C576760Mcx> map;
        String string;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C404130FmC c404130FmC = (C404130FmC) MsgDowngradeConfigExp.LIZIZ.getValue();
        Integer numValueOf = null;
        if (c404130FmC == null || (mapLIZ = c404130FmC.LIZ()) == null || (map = mapLIZ.get(String.valueOf(msg.getMsgType()))) == null || map.isEmpty()) {
            return null;
        }
        if (num == null) {
            BaseContent baseContent = (BaseContent) GsonUtil.LJII(BaseContent.class, msg.getContent());
            if (baseContent != null) {
                numValueOf = Integer.valueOf(baseContent.getType());
            }
            string = String.valueOf(numValueOf);
        } else {
            string = num.toString();
        }
        C576760Mcx c576760Mcx = map.get(string);
        if (c576760Mcx == null) {
            return map.get("-100");
        }
        return c576760Mcx;
    }

    public static C576760Mcx LIZIZ(RefMsgHint refMsgHint, Integer num) {
        Map<String, Map<String, C576760Mcx>> mapLIZ;
        Map<String, C576760Mcx> map;
        String strValueOf;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        C404130FmC c404130FmC = (C404130FmC) MsgDowngradeConfigExp.LIZIZ.getValue();
        Integer numValueOf = null;
        if (c404130FmC == null || (mapLIZ = c404130FmC.LIZ()) == null || (map = mapLIZ.get(String.valueOf(refMsgHint.getRefMsgType()))) == null || map.isEmpty()) {
            return null;
        }
        if (num == null || (strValueOf = num.toString()) == null) {
            BaseContent refMsgContent = refMsgHint.getRefMsgContent();
            if (refMsgContent != null) {
                numValueOf = Integer.valueOf(refMsgContent.getType());
            }
            strValueOf = String.valueOf(numValueOf);
        }
        C576760Mcx c576760Mcx = map.get(strValueOf);
        if (c576760Mcx == null) {
            return map.get("-100");
        }
        return c576760Mcx;
    }
}
