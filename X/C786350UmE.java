package X;

import Y.AConsumerS106S0100000_19;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.ugc.aweme.CoCreatorStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786350UmE {
    public static final HashMap<String, Long> LIZ = new HashMap<>();

    public static void LIZ(Aweme aweme, List list, Function0 fail, Function1 success) {
        String aid;
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(fail, "fail");
        HashMap<String, Long> map = LIZ;
        String strRelease = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        map.put(aid, Long.valueOf(System.currentTimeMillis()));
        IAdSupportService iAdSupportServiceLJIJ = LiveAdSupportService.LJIJ();
        int size = list.size();
        int i = 0;
        String strRelease2 = "";
        String strRelease3 = "";
        String strRelease4 = "";
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            CoCreatorStruct coCreatorStruct = (CoCreatorStruct) obj;
            if (i != size - 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(coCreatorStruct.uid);
                sb.append(',');
                strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease2);
                sb2.append("2,");
                strRelease2 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease3);
                sb3.append(iAdSupportServiceLJIJ.LJIIIIZZ(aweme));
                sb3.append(',');
                strRelease3 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease4);
                sb4.append(iAdSupportServiceLJIJ.LJIIL(aweme));
                sb4.append(',');
                strRelease4 = StringBuilderCache.release(sb4);
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease);
                sb5.append(coCreatorStruct.uid);
                strRelease = StringBuilderCache.release(sb5);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strRelease2);
                sb6.append('2');
                strRelease2 = StringBuilderCache.release(sb6);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(strRelease3);
                sb7.append(iAdSupportServiceLJIJ.LJIIIIZZ(aweme));
                strRelease3 = StringBuilderCache.release(sb7);
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(strRelease4);
                sb8.append(iAdSupportServiceLJIJ.LJIIL(aweme));
                strRelease4 = StringBuilderCache.release(sb8);
            }
            i = i2;
        }
        LiveOuterService.LLLLLLIL().LLLIILIL().LJI().checkUserLiveStatus(strRelease, strRelease2, strRelease3, strRelease4, null, ProfileManager.VERSION, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.feed.cocreate.live.CoCreateLiveStatusFetcher$doFetchRoomStatus$2
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second, "union_video", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(success, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 454), 128), new AConsumerS106S0100000_19((Function1) new ALambdaS888S0100000_4(fail, (Function0<Unit>) 199), 128));
    }
}
