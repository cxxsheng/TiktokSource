package X;

import com.bytedance.im.core.proto.MessageStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0MjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580680MjH {
    public static final MessageStatus LIZ(MessageStatus originStatus, Map<String, String> map, ShareMergeContent shareMergeContent) {
        List listSplit$default;
        List listSplit$default2;
        Intrinsics.checkNotNullParameter(originStatus, "originStatus");
        if (C192500hs.LIZ && shareMergeContent != null && shareMergeContent.isCopyReady()) {
            MessageStatus messageStatus = MessageStatus.RECALLED;
            if (originStatus == messageStatus) {
                return messageStatus;
            }
            if (map == null) {
                return originStatus;
            }
            String strLIZ = C0FQE.LIZ();
            String str = map.get("s:visible");
            if (str != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && !listSplit$default2.contains(strLIZ)) {
                return MessageStatus.INVISIBLE;
            }
            String str2 = map.get("s:invisible");
            if (str2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && listSplit$default.contains(strLIZ)) {
                return MessageStatus.DELETED;
            }
            return MessageStatus.AVAILABLE;
        }
        return originStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c7 A[Catch: all -> 0x01d2, TryCatch #0 {all -> 0x01d2, blocks: (B:65:0x018e, B:68:0x019a, B:70:0x01c7, B:71:0x01ca), top: B:89:0x018e }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.im.core.model.Message LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.MergeMsgInfo r10, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem r11, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent r12) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C580680MjH.LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.MergeMsgInfo, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent):com.bytedance.im.core.model.Message");
    }
}
