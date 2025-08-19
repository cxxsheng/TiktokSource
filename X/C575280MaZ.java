package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNewDoShineDefaultTextChangeSwitchSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.XPlanOeVideoContent;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0MaZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575280MaZ {
    public static final List<Integer> LIZ;
    public static final List<Integer> LIZIZ;
    public static final int[] LIZJ;
    public static final int[] LIZLLL;

    static {
        List<Integer> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(8, 12, 105, 77, 509, 83, 110, 154, 168);
        LIZ = listMutableListOf;
        List<Integer> listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(27, 30, 2, 111, 116, 141, 153);
        LIZIZ = listMutableListOf2;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listMutableListOf);
        arrayList.addAll(listMutableListOf2);
        LIZJ = CollectionsKt___CollectionsKt.toIntArray(arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(listMutableListOf);
        arrayList2.addAll(listMutableListOf2);
        arrayList2.add(114);
        LIZLLL = CollectionsKt___CollectionsKt.toIntArray(arrayList2);
    }

    public static boolean LJFF(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!C1707020uPh.LIZ()) {
            return true;
        }
        return C1754270vdu.LIZIZ().LJJJJI(msg);
    }

    public static boolean LJI(Message msg) {
        XPlanOeVideoContent xPlanOeVideoContent;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C1731290v2q.LJIILJJIL(msg)) {
            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(msg, true);
            if ((baseContentLJLIL instanceof XPlanOeVideoContent) && (xPlanOeVideoContent = (XPlanOeVideoContent) baseContentLJLIL) != null && xPlanOeVideoContent.getStoryVideoContent() != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static Message LIZLLL(Aweme aweme) {
        String aid;
        boolean z;
        Message messageLIZJ;
        String storyWrappedAwemeId;
        String strReplace$default;
        IIMAwemeIdProvider iIMAwemeIdProvider = C0M32.LIZ;
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (aid.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Message messageLJIILIIL = null;
        if (z) {
            return null;
        }
        if (iIMAwemeIdProvider == null || (messageLIZJ = iIMAwemeIdProvider.LJIILIIL(aid)) == null) {
            IMLog.i("getMsgByIndex no cached");
            messageLIZJ = LIZJ(aweme, false);
            if (messageLIZJ == null) {
                if (aweme != null && (storyWrappedAwemeId = aweme.getStoryWrappedAwemeId()) != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(storyWrappedAwemeId, "story_", "", false, 4, (Object) null)) != null) {
                    str = strReplace$default;
                }
                if (iIMAwemeIdProvider != null) {
                    messageLJIILIIL = iIMAwemeIdProvider.LJIILIIL(str);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getMsgByIndex by storyWrappedAwemeId ,index ");
                sb.append(str);
                sb.append(", msg ");
                sb.append(messageLJIILIIL);
                IMLog.i(StringBuilderCache.release(sb));
                messageLIZJ = messageLJIILIIL;
                if (messageLIZJ == null) {
                    IMLog.i("getMsgByIndex getMsgByV1 final error");
                }
            }
        }
        return messageLIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.im.core.model.Message LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r4, boolean r5) {
        /*
            if (r4 == 0) goto L8
            java.lang.String r3 = r4.getGroupId()
            if (r3 != 0) goto La
        L8:
            java.lang.String r3 = ""
        La:
            int r0 = r3.length()
            if (r0 != 0) goto L15
            r0 = 1
        L11:
            r2 = 0
            if (r0 == 0) goto L17
            return r2
        L15:
            r0 = 0
            goto L11
        L17:
            com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider r1 = X.C0M32.LIZ
            if (r5 == 0) goto L4d
            if (r1 == 0) goto L2b
            com.bytedance.im.core.model.Message r0 = r1.LJIIJ(r3)
            if (r0 != 0) goto L54
            if (r1 == 0) goto L2b
            com.bytedance.im.core.model.Message r2 = r1.LJIILJJIL(r3)
        L29:
            if (r2 != 0) goto L4c
        L2b:
            if (r4 == 0) goto L4c
            int r1 = r4.getAwemeType()
            r0 = 6000(0x1770, float:8.408E-42)
            if (r1 != r0) goto L4c
            java.lang.String r0 = "get msg no cached"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r0 = "IMAwemeIdProvider get msg no cached"
            r1.<init>(r0)
            com.bytedance.crash.Ensure.ensureNotReachHere(r1)
            com.bytedance.ies.im.core.client.MessageOperatorImpl r0 = X.C1745320vPT.LIZ()
            com.bytedance.im.core.model.Message r2 = r0.LJI(r3)
        L4c:
            return r2
        L4d:
            if (r1 == 0) goto L2b
            com.bytedance.im.core.model.Message r2 = r1.LJIILJJIL(r3)
            goto L29
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C575280MaZ.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):com.bytedance.im.core.model.Message");
    }

    public static List LIZ(List list, int[] filterMsgType, Message message) {
        TextContent textContent;
        String itemId;
        Intrinsics.checkNotNullParameter(filterMsgType, "filterMsgType");
        if (list != null && !list.isEmpty()) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            ArrayList arrayList = new ArrayList();
            for (Object obj : mutableList) {
                Message message2 = (Message) obj;
                if (ArraysKt___ArraysKt.contains(filterMsgType, message2.getMsgType()) && !message2.isRecalled() && !message2.isDeleted() && !CommonExtKt.LJJJLL(message2) && (message2.getMsgType() != 83 || C1731290v2q.LJIIJ(message2))) {
                    if (!C1731290v2q.LJIIJJI(message2) || LJI(message2)) {
                        if (30 != message2.getMsgType() || !CommonExtKt.LJJIJ(message2) || !ImNewDoShineDefaultTextChangeSwitchSetting.LIZ()) {
                            if (C574620MYv.LIZJ(message2, false) && ((message != null && message.getMsgId() == message2.getMsgId()) || LJFF(message2))) {
                                BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message2, true);
                                if (!(baseContentLJLIL instanceof ImBulletViewContent) || ((itemId = ((ImBulletViewContent) baseContentLJLIL).getItemId()) != null && itemId.length() != 0)) {
                                    if (!C1712290uYC.LIZ(baseContentLJLIL, Long.valueOf(message2.getCreatedAt())) && (!(baseContentLJLIL instanceof TextContent) || (textContent = (TextContent) baseContentLJLIL) == null || !textContent.isDefault())) {
                                        if (!(baseContentLJLIL instanceof NewShootTogetherContent) && !(baseContentLJLIL instanceof ShootTogetherContent)) {
                                            arrayList.add(obj);
                                        } else {
                                            boolean zShouldInsertToFeed = ((ShootTogetherContent) baseContentLJLIL).shouldInsertToFeed();
                                            if (zShouldInsertToFeed) {
                                                arrayList.add(obj);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        return new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(com.bytedance.im.core.model.Message r18, android.text.TextPaint r19, java.lang.Integer r20) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C575280MaZ.LJ(com.bytedance.im.core.model.Message, android.text.TextPaint, java.lang.Integer):java.lang.String");
    }
}
