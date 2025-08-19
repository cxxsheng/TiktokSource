package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.DetailChatDataProtectSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.experiment.ImDiggShareBugFixSetting;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.IMShareRecordStruct;
import com.ss.ugc.aweme.IMShareStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264411DdM {
    public static final /* synthetic */ int LIZ = 0;

    public static Aweme LIZIZ() {
        Aweme aweme = new Aweme();
        AwemeStatus awemeStatus = new AwemeStatus();
        aweme.setCanPlay(false);
        awemeStatus.setDelete(true);
        aweme.setStatus(awemeStatus);
        User user = new User();
        user.setAdFake(false);
        aweme.setAuthor(user);
        aweme.setFakeResponse(true);
        return aweme;
    }

    public static boolean LIZ(String str, String str2) {
        if (str != null && str2 != null) {
            if (!Intrinsics.areEqual(str, str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("story_");
                sb.append(str);
                if (!Intrinsics.areEqual(StringBuilderCache.release(sb), str2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("story_");
                    sb2.append(str2);
                    if (Intrinsics.areEqual(str, StringBuilderCache.release(sb2))) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public static void LJ(C1731730v3Y c1731730v3Y, Aweme aweme) {
        List<IMShareRecordStruct> list;
        List<IMShareRecordStruct> list2;
        IMShareRecordStruct iMShareRecordStruct;
        String str = c1731730v3Y.LJIIIZ;
        if (str != null && str.length() != 0) {
            if (aweme.imShare == null) {
                aweme.imShare = new IMShareStruct();
            }
            IMShareStruct iMShareStruct = aweme.imShare;
            if (iMShareStruct != null && (list = iMShareStruct.shareRecords) != null && !list.isEmpty()) {
                IMShareStruct iMShareStruct2 = aweme.imShare;
                if (iMShareStruct2 != null && (list2 = iMShareStruct2.shareRecords) != null && list2.size() > 0 && (iMShareRecordStruct = list2.get(0)) != null) {
                    String str2 = iMShareRecordStruct.shareId;
                    if (str2 == null || str2.length() == 0) {
                        iMShareRecordStruct.shareId = c1731730v3Y.LJIIIZ;
                        return;
                    }
                    return;
                }
                return;
            }
            IMShareStruct iMShareStruct3 = aweme.imShare;
            if (iMShareStruct3 == null) {
                return;
            }
            IMShareRecordStruct iMShareRecordStruct2 = new IMShareRecordStruct();
            iMShareRecordStruct2.shareId = c1731730v3Y.LJIIIZ;
            ArrayList arrayList = new ArrayList();
            arrayList.add(iMShareRecordStruct2);
            iMShareStruct3.shareRecords = arrayList;
        }
    }

    public static void LIZLLL(List totalAwemeList, List list) {
        Intrinsics.checkNotNullParameter(totalAwemeList, "totalAwemeList");
        if (list != null && !list.isEmpty() && list.size() == totalAwemeList.size()) {
            IMModuleTag iMModuleTag = IMModuleTag.FEED;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme list map to im size ");
            sb.append(totalAwemeList.size());
            sb.append(", ");
            sb.append(list.size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            list.clear();
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme forwardItem = (Aweme) next;
                Aweme aweme = new Aweme();
                C1731730v3Y c1731730v3Y = (C1731730v3Y) totalAwemeList.get(i);
                if (!Intrinsics.areEqual(forwardItem.getAid(), c1731730v3Y.LIZ)) {
                    IMLog2.LIZJ(IMModuleTag.FEED, "aweme and IM aweme not match!");
                }
                C1ISK.LIZIZ.LJIILL(forwardItem);
                if (C21629519e6.LJJLIIIJLJLI(forwardItem)) {
                    forwardItem = forwardItem.m838clone();
                    Intrinsics.checkNotNullExpressionValue(forwardItem, "clone(...)");
                    forwardItem.setRepostGroupId(String.valueOf(c1731730v3Y.LIZIZ));
                    forwardItem.setAid(String.valueOf(c1731730v3Y.LIZIZ));
                    ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().appendDiggInfo(forwardItem, c1731730v3Y);
                } else if (forwardItem.getAwemeType() == 6000) {
                    forwardItem.setAid(String.valueOf(c1731730v3Y.LIZIZ));
                    forwardItem.setGroupId(c1731730v3Y.LIZ);
                    ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().appendMsgInfoForAweme(forwardItem);
                } else {
                    aweme.setAid(String.valueOf(c1731730v3Y.LIZIZ));
                    aweme.setAwemeType(13);
                    aweme.setFakeResponse(forwardItem.isFakeResponse());
                    if (((Boolean) DetailChatDataProtectSetting.LIZ.getValue()).booleanValue() && !TextUtils.isEmpty(c1731730v3Y.LJFF)) {
                        aweme.setProfileUid(c1731730v3Y.LJFF);
                        aweme.setProfileSecUid(c1731730v3Y.LJI);
                        Aweme aweme2 = new Aweme();
                        aweme2.update(forwardItem);
                        aweme2.setProfileUid(c1731730v3Y.LJFF);
                        aweme2.setProfileSecUid(c1731730v3Y.LJI);
                        aweme.setForwardItem(aweme2);
                    } else {
                        aweme.setForwardItem(forwardItem);
                    }
                    IExternalMiscService miscService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService();
                    if (ImDiggShareBugFixSetting.LIZ()) {
                        forwardItem = aweme.getForwardItem();
                        Intrinsics.checkNotNull(forwardItem);
                    }
                    miscService.appendDiggInfo(forwardItem, c1731730v3Y);
                    forwardItem = aweme;
                }
                list.add(forwardItem);
                i = i2;
            }
            return;
        }
        IMLog2.LIZJ(IMModuleTag.FEED, "aweme list and IM aweme list not match!");
    }

    public static void LJFF(IIMAwemeIdProvider iIMAwemeIdProvider, InterfaceC1659530tB6 feedContext, List inputData) {
        Message messageLJFF;
        String string;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        if (C196300iU.LIZ && iIMAwemeIdProvider != null && (messageLJFF = iIMAwemeIdProvider.LJFF()) != null && (string = Long.valueOf(messageLJFF.getIndex()).toString()) != null) {
            String aid = feedContext.getFeedParamP().getAid();
            Iterator it = inputData.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Aweme) next).getAid(), aid)) {
                    if (next != null) {
                        return;
                    }
                }
            }
            IMLog2.LIZJ(IMModuleTag.FEED, "can not find originAid, pass startMessage Index");
            feedContext.getFeedParamP().setAid(string);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x013f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01eb  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.util.List r14, java.util.List r15, java.util.List r16, java.util.List r17) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2264411DdM.LIZJ(java.util.List, java.util.List, java.util.List, java.util.List):void");
    }
}
