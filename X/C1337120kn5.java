package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.music.ab.MusicDetailNewEntryFrequencyConfig;
import com.ss.android.ugc.aweme.music.model.DetailPageType;
import com.ss.android.ugc.aweme.music.model.IDetailActivityResource;
import com.ss.android.ugc.aweme.music.model.MusicActivityResourceInfo;
import com.ss.android.ugc.aweme.music.util.KevaUtils;
import com.ss.android.ugc.aweme.music.v2.header.FrequencyType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.trends.ab.TrendsDetailNewEntryFrequencyConfig;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kn5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337120kn5 implements InterfaceC1335280kk7 {
    public final IDetailActivityResource LIZ;
    public final DetailPageType LIZIZ;
    public MusicActivityResourceInfo LIZJ;

    @Override // X.InterfaceC1335280kk7
    public final MusicActivityResourceInfo LIZJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1335280kk7
    public final void onShow() {
        MusicActivityResourceInfo musicActivityResourceInfo = this.LIZJ;
        if (musicActivityResourceInfo == null) {
            return;
        }
        LJFF(musicActivityResourceInfo, FrequencyType.FIRST);
        LJFF(musicActivityResourceInfo, FrequencyType.SECOND);
    }

    @Override // X.InterfaceC1335280kk7
    public final void LIZ() {
        MusicActivityResourceInfo musicActivityResourceInfo = this.LIZJ;
        if (musicActivityResourceInfo == null) {
            return;
        }
        Gson gson = KevaUtils.LIZ;
        FrequencyType frequencyType = FrequencyType.SECOND;
        C1337250knI.LIZLLL(0, LJ(musicActivityResourceInfo, frequencyType, true), "detail_page_activity_sp");
        C1337250knI.LIZLLL(-1L, LJ(musicActivityResourceInfo, frequencyType, false), "detail_page_activity_sp");
    }

    @Override // X.InterfaceC1335280kk7
    public final boolean LIZIZ() {
        List<MusicActivityResourceInfo> activityResourceInfos = this.LIZ.getActivityResourceInfos();
        if (activityResourceInfos == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : activityResourceInfos) {
            if (StringExtKt.isNotNullOrEmpty(((MusicActivityResourceInfo) obj).getLink())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MusicActivityResourceInfo musicActivityResourceInfo = (MusicActivityResourceInfo) it.next();
            if (musicActivityResourceInfo.getSkipFrequencyControl()) {
                this.LIZJ = musicActivityResourceInfo;
                return true;
            }
            if (LIZLLL(musicActivityResourceInfo, FrequencyType.FIRST) && LIZLLL(musicActivityResourceInfo, FrequencyType.SECOND)) {
                this.LIZJ = musicActivityResourceInfo;
                return true;
            }
        }
        return false;
    }

    public C1337120kn5(IDetailActivityResource activityResource, DetailPageType detailPageType) {
        Intrinsics.checkNotNullParameter(activityResource, "activityResource");
        Intrinsics.checkNotNullParameter(detailPageType, "detailPageType");
        this.LIZ = activityResource;
        this.LIZIZ = detailPageType;
    }

    public final boolean LIZLLL(MusicActivityResourceInfo musicActivityResourceInfo, FrequencyType type) {
        int secondLimitCount;
        Gson gson = KevaUtils.LIZ;
        int iLIZIZ = C1337250knI.LIZIZ(0, LJ(musicActivityResourceInfo, type, true), "detail_page_activity_sp");
        int i = C0UI1.LIZ[this.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                secondLimitCount = MusicDetailNewEntryFrequencyConfig.LIZ(type);
            } else {
                secondLimitCount = MusicDetailNewEntryFrequencyConfig.LIZ(type);
            }
        } else {
            TrendsDetailNewEntryFrequencyConfig.Config config = TrendsDetailNewEntryFrequencyConfig.LIZ;
            Intrinsics.checkNotNullParameter(type, "type");
            if (type == FrequencyType.FIRST) {
                secondLimitCount = TrendsDetailNewEntryFrequencyConfig.LIZ.getFirstLimitCount();
            } else {
                secondLimitCount = TrendsDetailNewEntryFrequencyConfig.LIZ.getSecondLimitCount();
            }
        }
        if (iLIZIZ < secondLimitCount) {
            return true;
        }
        if (type == FrequencyType.SECOND) {
            return false;
        }
        if (System.currentTimeMillis() <= C1337250knI.LIZJ(-1L, LJ(musicActivityResourceInfo, type, false), "detail_page_activity_sp")) {
            return false;
        }
        C1337250knI.LIZLLL(-1L, LJ(musicActivityResourceInfo, type, false), "detail_page_activity_sp");
        C1337250knI.LIZLLL(0, LJ(musicActivityResourceInfo, type, true), "detail_page_activity_sp");
        return true;
    }

    public final void LJFF(MusicActivityResourceInfo musicActivityResourceInfo, FrequencyType type) {
        int secondLimitDays;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Gson gson = KevaUtils.LIZ;
        long jLIZJ = C1337250knI.LIZJ(-1L, LJ(musicActivityResourceInfo, type, false), "detail_page_activity_sp");
        if (jLIZJ >= 0 && jLIZJ >= jCurrentTimeMillis) {
            C1337250knI.LIZLLL(Integer.valueOf(C1337250knI.LIZIZ(0, LJ(musicActivityResourceInfo, type, true), "detail_page_activity_sp") + 1), LJ(musicActivityResourceInfo, type, true), "detail_page_activity_sp");
            return;
        }
        int i = C0UI1.LIZ[this.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                secondLimitDays = MusicDetailNewEntryFrequencyConfig.LIZIZ(type);
            } else {
                secondLimitDays = MusicDetailNewEntryFrequencyConfig.LIZIZ(type);
            }
        } else {
            TrendsDetailNewEntryFrequencyConfig.Config config = TrendsDetailNewEntryFrequencyConfig.LIZ;
            Intrinsics.checkNotNullParameter(type, "type");
            if (type == FrequencyType.FIRST) {
                secondLimitDays = TrendsDetailNewEntryFrequencyConfig.LIZ.getFirstLimitDays();
            } else {
                secondLimitDays = TrendsDetailNewEntryFrequencyConfig.LIZ.getSecondLimitDays();
            }
        }
        C1337250knI.LIZLLL(Long.valueOf(TimeUnit.DAYS.toMillis(secondLimitDays) + jCurrentTimeMillis), LJ(musicActivityResourceInfo, type, false), "detail_page_activity_sp");
        C1337250knI.LIZLLL(1, LJ(musicActivityResourceInfo, type, true), "detail_page_activity_sp");
    }

    public final String LJ(MusicActivityResourceInfo musicActivityResourceInfo, FrequencyType frequencyType, boolean z) {
        String str;
        String uid;
        if (z) {
            str = "count";
        } else {
            str = "time";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.name());
        sb.append('_');
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            uid = curUser.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append('_');
        sb.append(musicActivityResourceInfo.getConfigurationType());
        sb.append('_');
        sb.append(musicActivityResourceInfo.getConfigurationId());
        sb.append('_');
        sb.append(frequencyType.ordinal());
        sb.append('_');
        sb.append(str);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
