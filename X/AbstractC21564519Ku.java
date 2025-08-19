package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19Ku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21564519Ku implements IFeedAnchorFrameworkService {
    public final Map<Integer, InterfaceC21564619Kv> a = new LinkedHashMap();
    public final C21564719Kw b = new InterfaceC21639419fh() { // from class: X.19Kw
        @Override // X.InterfaceC21639419fh
        public final void LIZLLL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
            Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
            Intrinsics.checkNotNullParameter(anchorView, "anchorView");
            Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
            Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        }

        @Override // X.InterfaceC21639419fh
        public final void LIZJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
            Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
            Intrinsics.checkNotNullParameter(anchorView, "anchorView");
            Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
            Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
            InterfaceC21564619Kv interfaceC21564619KvLIZLLL = this.a.LIZLLL(videoItemParams);
            if (interfaceC21564619KvLIZLLL != null) {
                interfaceC21564619KvLIZLLL.LJI();
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    public abstract InterfaceC21564619Kv LJIIIIZZ(View view, VideoItemParams videoItemParams);

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return this.b;
    }

    public final InterfaceC21564619Kv LIZLLL(VideoItemParams videoItemParams) {
        return (InterfaceC21564619Kv) ((LinkedHashMap) this.a).get(Integer.valueOf(videoItemParams.hashCode()));
    }

    public static HashMap LIZJ(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strValueOf = String.valueOf(commonAnchorBasicInfoStruct.type);
        if (Intrinsics.areEqual(strValueOf, "2")) {
            strValueOf = "poi";
        }
        Pair[] pairArr = new Pair[2];
        JSONObject jSONObjectLJI = PoiMobUtilsV2.LJI(videoItemParams.getAweme());
        if (jSONObjectLJI == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJI)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        pairArr[0] = TuplesKt.to("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        pairArr[1] = TuplesKt.to("anchor_type", strValueOf);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZLLL(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return LIZJ(videoItemParams, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        InterfaceC21564619Kv interfaceC21564619KvLIZLLL = LIZLLL(videoItemParams);
        if (interfaceC21564619KvLIZLLL != null) {
            interfaceC21564619KvLIZLLL.onClick(anchorView);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View anchorView, QUIModuleBusinessScene mUiModuleBusinessScene, boolean z) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJII(videoItemParams, anchorView, mUiModuleBusinessScene);
        InterfaceC21564619Kv interfaceC21564619KvLIZLLL = LIZLLL(videoItemParams);
        if (interfaceC21564619KvLIZLLL != null) {
            interfaceC21564619KvLIZLLL.onShow();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View clickView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return LIZJ(videoItemParams, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LIZIZ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIJJI(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        InterfaceC21564619Kv interfaceC21564619KvLIZLLL = LIZLLL(videoItemParams);
        if (interfaceC21564619KvLIZLLL != null) {
            interfaceC21564619KvLIZLLL.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJI(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIIZ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        InterfaceC21564619Kv interfaceC21564619KvLIZLLL = LIZLLL(videoItemParams);
        if (interfaceC21564619KvLIZLLL != null) {
            interfaceC21564619KvLIZLLL.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIIIZZ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        InterfaceC21564619Kv interfaceC21564619KvLIZLLL = LIZLLL(videoItemParams);
        if (interfaceC21564619KvLIZLLL != null) {
            interfaceC21564619KvLIZLLL.onDestroyView();
        }
        this.a.remove(Integer.valueOf(videoItemParams.hashCode()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0t16] */
    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View anchorView, final VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        InterfaceC21564619Kv interfaceC21564619KvLIZLLL = LIZLLL(videoItemParams);
        InterfaceC21564619Kv interfaceC21564619Kv = interfaceC21564619KvLIZLLL;
        if (interfaceC21564619KvLIZLLL == null) {
            InterfaceC21564619Kv interfaceC21564619KvLJIIIIZZ = LJIIIIZZ(anchorView, videoItemParams);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append('_');
            sb.append(new AtomicInteger().incrementAndGet());
            interfaceC21564619KvLJIIIIZZ.setSessionId(StringBuilderCache.release(sb));
            this.a.put(Integer.valueOf(videoItemParams.hashCode()), interfaceC21564619KvLJIIIIZZ);
            interfaceC21564619Kv = interfaceC21564619KvLJIIIIZZ;
        }
        interfaceC21564619Kv.LIZIZ(videoItemParams);
        interfaceC21564619Kv.LJIIJ(videoItemParams.getAweme(), videoItemParams.LJJIJIIJIL(), videoItemParams.feedItemFragment);
        interfaceC21564619Kv.LIZ(mUiModuleBusinessScene);
        interfaceC21564619Kv.LJIIIZ(new AnonymousClass1682() { // from class: X.0t16
            @Override // X.AnonymousClass1682
            public void onEvent(int i, Aweme aweme) {
                C1318760kJT c1318760kJT = videoItemParams.mDataCenter;
                if (c1318760kJT == null) {
                    return;
                }
                c1318760kJT.bl1(new C21629419e5(i, aweme), "feed_internal_event");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str) {
        C946520ad5.LJI(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return false;
    }
}
