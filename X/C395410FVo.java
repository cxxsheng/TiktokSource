package X;

import Y.AContinuationS663S0100000_12;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0FVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395410FVo {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(IMUser iMUser, IMUser iMUser2) {
        if (iMUser != null && iMUser.isEnterprise()) {
            return true;
        }
        if (iMUser2 != null && iMUser2.isEnterprise()) {
            return true;
        }
        return false;
    }

    public static void LIZ(IMUser iMUser, String str, List list) {
        String string;
        String str2;
        boolean z;
        boolean z2;
        String conversationId;
        List listEmptyList;
        int i = 0;
        if (str != null && str.length() != 0 && list != null && !list.isEmpty() && iMUser != null) {
            int iMin = Math.min(list.size(), 10);
            if (str == null) {
                string = GeckoXAdapter.INVALID_BUCKET_ID;
            } else {
                string = Keva.getRepo("keva_repo_name_illegalchatcontentchecker").getString(str, GeckoXAdapter.INVALID_BUCKET_ID);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string);
            if (longOrNull != null) {
                long jLongValue = longOrNull.longValue();
                int i2 = 0;
                while (i2 < iMin) {
                    Message message = (Message) list.get(i2);
                    if (message != null && message.getMsgId() <= jLongValue) {
                        break;
                    }
                    if (str != null && message != null && message.getConversationType() != IMEnum.ConversationType.GROUP_CHAT && message.getExt() != null) {
                        String str3 = message.getExt().get("illegal_shot");
                        String strValueOf = String.valueOf(message.getSender());
                        if (strValueOf != null && (conversationId = message.getConversationId()) != null && conversationId.length() != 0) {
                            List<String> listSplit = new Regex(Constants.COLON_SEPARATOR).split(conversationId, i);
                            if (!listSplit.isEmpty()) {
                                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                                while (listIterator.hasPrevious()) {
                                    if (listIterator.previous().length() != 0) {
                                        listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                                        break;
                                    }
                                }
                            }
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            String[] strArr = (String[]) listEmptyList.toArray(new String[i]);
                            int length = strArr.length;
                            for (int i3 = 2; i3 < length; i3++) {
                                str2 = strArr[i3];
                                if (!TextUtils.equals(str2, strValueOf)) {
                                    break;
                                }
                            }
                        }
                        str2 = null;
                        String strValueOf2 = String.valueOf(str2);
                        String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
                        if (TextUtils.equals(str3, "from") && TextUtils.equals(strValueOf, curUserId)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (TextUtils.equals(str3, "to") && TextUtils.equals(strValueOf2, curUserId)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z || z2) {
                            ImTask.callInBackground("IllegalMessageChecker_checkIllegalMessage", new Callable<Object>() { // from class: X.0FVq
                                @Override // java.util.concurrent.Callable
                                public final Object call() throws InterruptedException {
                                    Thread.sleep(500L);
                                    return null;
                                }
                            }).continueWith((Continuation) new Continuation() { // from class: X.0FVp
                                @Override // bolts.Continuation
                                public final Object then(Task task) {
                                    return ScreenUtils.captureScreenshot();
                                }
                            }, Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS663S0100000_12(iMUser, 11), ImThreadManager.LIZ());
                            break;
                        }
                    }
                    i2++;
                    i = 0;
                }
                Message message2 = (Message) CollectionsKt___CollectionsKt.first(list);
                if (str != null && message2 != null) {
                    String string2 = Keva.getRepo("keva_repo_name_illegalchatcontentchecker").getString(str, GeckoXAdapter.INVALID_BUCKET_ID);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    long j = Long.parseLong(string2);
                    long msgId = message2.getMsgId();
                    if (msgId > j) {
                        Keva.getRepo("keva_repo_name_illegalchatcontentchecker").storeString(str, String.valueOf(msgId));
                    }
                }
            }
        }
    }
}
