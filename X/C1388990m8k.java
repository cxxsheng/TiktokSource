package X;

import android.net.Uri;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.FlashbackSubtype;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.LongPressConfData;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.MemoriesSkylight;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalMemoryInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0m8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388990m8k {
    public static final FlashbackSubtype LIZIZ(IconInfo iconInfo) {
        Integer intOrNull;
        String str;
        Intrinsics.checkNotNullParameter(iconInfo, "<this>");
        C1388980m8j c1388980m8j = FlashbackSubtype.Companion;
        Map<String, String> mapLJIIJ = iconInfo.LJIIJ();
        if (mapLJIIJ != null && (str = mapLJIIJ.get("subtype")) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        } else {
            intOrNull = null;
        }
        c1388980m8j.getClass();
        return C1388980m8j.LIZ(intOrNull);
    }

    public static final IconInfo LIZJ(MemoriesSkylight memoriesSkylight) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(memoriesSkylight, "<this>");
        IconInfo iconInfo = new IconInfo();
        iconInfo.LJJIIZ(memoriesSkylight.getClickTimes());
        iconInfo.LJJIJLIJ(memoriesSkylight.getShowDays());
        iconInfo.LJJIL(Boolean.TRUE);
        Integer version = memoriesSkylight.getVersion();
        if (version != null) {
            iIntValue = version.intValue();
        } else {
            iIntValue = 0;
        }
        iconInfo.LJJJIL(iIntValue);
        iconInfo.LJJIJIL("210800");
        iconInfo.LJJJ(memoriesSkylight.getTitle());
        iconInfo.LJJIZ("去看看");
        iconInfo.LJJII(memoriesSkylight.getCover());
        iconInfo.LJJIII(memoriesSkylight.getCoverDark());
        iconInfo.LJJJI(TopWindowType.PastMemory.getType());
        iconInfo.LJJIJL(memoriesSkylight.getSchema());
        iconInfo.LJJIJIIJIL(memoriesSkylight.getLongPressConf());
        iconInfo.LJJIIJ(memoriesSkylight.getBackgroundUrl());
        iconInfo.LJJIIJZLJL(memoriesSkylight.getBackgroundUrlDark());
        iconInfo.LJJIJIIJI(memoriesSkylight.getGeneralPostThemeId());
        return iconInfo;
    }

    public static final LaunchConfig LJ(String str) {
        boolean z;
        String queryParameter;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri == null || (queryParameter = uri.getQueryParameter("data")) == null || queryParameter.length() == 0) {
                return null;
            }
            try {
                String strDecode = Uri.decode(queryParameter);
                if (strDecode == null || strDecode.length() == 0) {
                    return null;
                }
                return (LaunchConfig) C0WXH.LIZ(strDecode, LaunchConfig.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.vie.con26.mem1.fla15", "trpalaucon", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "Tools-Client.album.memories", Log.getStackTraceString(e));
                return null;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.rel.vie.con26.mem1.fla15", "trpalaucon", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "Tools-Client.album.memories", Log.getStackTraceString(e2));
        }
        return null;
    }

    public static final IconInfo LIZLLL(LocalMemoryInfo localMemoryInfo) {
        List<LongPressConfData> listLJIILLIIL;
        Intrinsics.checkNotNullParameter(localMemoryInfo, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("avatar_need_resize_option", ProfileManager.VERSION);
        linkedHashMap.put("avatar_width", String.valueOf(localMemoryInfo.getCoverWH().getFirst().intValue()));
        linkedHashMap.put("avatar_height", String.valueOf(localMemoryInfo.getCoverWH().getSecond().intValue()));
        linkedHashMap.put("from_local", ProfileManager.VERSION);
        IconInfo iconInfo = new IconInfo();
        iconInfo.LJJIIZ(localMemoryInfo.getClick());
        iconInfo.LJJIJLIJ(localMemoryInfo.getShowDay());
        iconInfo.LJJIL(Boolean.TRUE);
        iconInfo.LJJJIL(localMemoryInfo.getVersion());
        iconInfo.LJJIJIL("210800");
        iconInfo.LJJJ(localMemoryInfo.getTitle());
        iconInfo.LJJIZ("去看看");
        iconInfo.LJJII(localMemoryInfo.getCover());
        iconInfo.LJJIII(localMemoryInfo.getCover());
        iconInfo.LJJJI(TopWindowType.PastMemory.getType());
        iconInfo.LJJIJL(localMemoryInfo.getSchema());
        iconInfo.LJJIIZI(linkedHashMap);
        if (localMemoryInfo.getCanClose() && ((listLJIILLIIL = iconInfo.LJIILLIIL()) == null || listLJIILLIIL.isEmpty())) {
            iconInfo.LJJIJIIJIL(CollectionsKt__CollectionsJVMKt.listOf(new LongPressConfData(localMemoryInfo.getCloseItemTxt(), localMemoryInfo.getCloseItemIcon(false), localMemoryInfo.getCloseItemIcon(true), null, 1)));
        }
        return iconInfo;
    }

    public static final void LIZ(IconInfo iconInfo, int i, FlashbackSubtype subType) {
        Intrinsics.checkNotNullParameter(iconInfo, "<this>");
        Intrinsics.checkNotNullParameter(subType, "subType");
        IMemoriesService iMemoriesServiceLIZIZ = C0JZ5.LIZIZ();
        if (iMemoriesServiceLIZIZ != null) {
            int pastMemoryLaunchTime = iMemoriesServiceLIZIZ.launchService().getPastMemoryLaunchTime(String.valueOf(i));
            boolean z = true;
            if (pastMemoryLaunchTime >= 1) {
                z = false;
            }
            iconInfo.LJJIL(Boolean.valueOf(z));
        }
        if (iconInfo.LJIIJ() == null) {
            iconInfo.LJJIIZI(new LinkedHashMap());
        }
        Map<String, String> mapLJIIJ = iconInfo.LJIIJ();
        if (mapLJIIJ != null) {
            mapLJIIJ.put("subtype", String.valueOf(subType.getSubtype()));
        }
    }
}
