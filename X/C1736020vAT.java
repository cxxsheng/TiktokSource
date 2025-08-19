package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialInfo;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialKeywordConf;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0vAT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736020vAT {
    public static Set<String> LIZ;

    public static boolean LIZIZ(SessionInfo sessionInfo, IMUser iMUser) {
        if (sessionInfo == null || iMUser == null || iMUser.isEnterprise()) {
            return false;
        }
        if (sessionInfo.isGroupChat()) {
            return true;
        }
        if (sessionInfo.getSingleChatFromUser() == null) {
            return false;
        }
        return !r0.isEnterprise();
    }

    public static SpecialInfo LIZ(String keyword, boolean z, boolean z2) {
        List<SpecialKeywordConf> listLJLI;
        List<SpecialInfo> listLIZJ;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (keyword.length() > 200) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("keyword before filterNotContainWords--->「");
            sb.append(keyword);
            sb.append("」 is more than 200 before check.");
            IMLog.LIZ(StringBuilderCache.release(sb));
            return null;
        }
        Pattern pattern = C1736030vAU.LIZ;
        String strLIZ = C1736010vAS.LIZ(keyword);
        if (strLIZ.length() == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("keyword after filterEmojiAndPunctuation --->「");
            sb2.append(strLIZ);
            sb2.append("」 is empty.");
            IMLog.LIZ(StringBuilderCache.release(sb2));
        }
        if (strLIZ.length() > 20) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("keyword after filterNotContainWords--->「");
            sb3.append(strLIZ);
            sb3.append("」 is more than 20 after check.");
            IMLog.LIZ(StringBuilderCache.release(sb3));
            return null;
        }
        String content = C1736010vAS.LIZIZ(strLIZ);
        Intrinsics.checkNotNullParameter(content, "content");
        ResourceConfig resourceConfig = IMResourceManager.LIZLLL;
        if (resourceConfig != null && (listLJLI = resourceConfig.LJLI()) != null) {
            SpecialInfo specialInfo = null;
            for (SpecialKeywordConf specialKeywordConf : listLJLI) {
                List<String> listLIZIZ = specialKeywordConf.LIZIZ();
                if (listLIZIZ != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                    Iterator<T> it = listLIZIZ.iterator();
                    while (it.hasNext()) {
                        arrayList.add(C1754270vdu.LIZIZ().LJZ((String) it.next()));
                    }
                    if (!arrayList.isEmpty() && arrayList.contains(content) && (listLIZJ = specialKeywordConf.LIZJ()) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : listLIZJ) {
                            if (C1748690vUu.LIZ(C1736060vAX.LIZ((SpecialInfo) obj, z2))) {
                                arrayList2.add(obj);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            if (arrayList2.size() == 1) {
                                CollectionsKt___CollectionsKt.first((List<? extends Object>) arrayList2);
                            }
                            Iterator it2 = arrayList2.iterator();
                            int iLIZLLL = 0;
                            while (it2.hasNext()) {
                                iLIZLLL += ((SpecialInfo) it2.next()).LIZLLL();
                            }
                            int iNextInt = Random.Default.nextInt(iLIZLLL);
                            Iterator it3 = arrayList2.iterator();
                            int iLIZLLL2 = 0;
                            while (true) {
                                if (it3.hasNext()) {
                                    specialInfo = (SpecialInfo) it3.next();
                                    iLIZLLL2 += specialInfo.LIZLLL();
                                    if (iNextInt < iLIZLLL2) {
                                        break;
                                    }
                                } else {
                                    specialInfo = (SpecialInfo) CollectionsKt___CollectionsKt.first((List) arrayList2);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            if (specialInfo != null) {
                specialInfo.g = content;
                specialInfo.f = z;
                return specialInfo;
            }
        }
        return null;
    }
}
