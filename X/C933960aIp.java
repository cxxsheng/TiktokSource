package X;

import android.os.Bundle;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.widget.livetabrecom.LiveExitGuidePreviewShowKeva;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0aIp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933960aIp extends C1BQV implements IEnterTabPredict {
    @Override // X.C1BQV
    public final boolean LJJJJLI() {
        return true;
    }

    @Override // X.C1BQV
    public final void LJJJZ() {
        LJJLI();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final IEnterTabPredict.SCENE[] LJJIIJ() {
        return new IEnterTabPredict.SCENE[]{IEnterTabPredict.SCENE.SCENE_BEFORE_FORMER_PAGE_STOP, IEnterTabPredict.SCENE.SCENE_ON_PAGE_SCROLL_START};
    }

    public static void LJJLI() {
        C950490ajU c950490ajU = C932460aGP.LJ;
        if (c950490ajU != null) {
            C932210aG0.LIZ(c950490ajU);
        }
        String str = C932460aGP.LJFF;
        if (str.length() > 0) {
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            LiveChannelLogger.LIZIZ = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C933960aIp(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final void LJJII(IEnterTabPredict.SCENE predictScene) {
        Intrinsics.checkNotNullParameter(predictScene, "predictScene");
        int i = C933970aIq.LIZ[predictScene.ordinal()];
        if (i != 1 && i != 2) {
            return;
        }
        LJJLI();
    }

    @Override // X.C1BQV, X.C1BN7
    public final Map<String, String> LJJIJIIJI(C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LLLLLL();
            String str = LiveChannelLogger.LJFF;
            if ((!StringsKt__StringsKt.isBlank(str)) && str != null) {
                linkedHashMap.put("tablive_guide_id", str);
            }
            String str2 = LiveChannelLogger.LJI;
            if ((!StringsKt__StringsKt.isBlank(str2)) && str2 != null) {
                linkedHashMap.put("tablive_guide_anchor_id", str2);
            }
        }
        return linkedHashMap;
    }

    @Override // X.C1BQV
    public final void LJJJJLL(float f) {
        super.LJJJJLL(f);
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LLLLLL();
            if (f > 0.0f) {
                String str = C932210aG0.LIZ;
                C932210aG0.LJ = "slide";
            } else if (StringsKt__StringsKt.isBlank(C932210aG0.LJ)) {
                C932210aG0.LJ = "click";
            }
        }
        LJJLI();
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZLLL(String enterType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_homepage_tablive", (Map<String, String>) params, "com.ss.android.ugc.aweme.xtab.singlefeed.LiveHomeTab", "com.ss.android.ugc.aweme.xtab.singlefeed.LiveHomeTab", "onEnterMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    @Override // X.C1BQV, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LLLLLL();
            linkedHashMap.put("guide_content", LiveChannelLogger.LIZIZ);
        }
        return linkedHashMap;
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LLLILZLLLI(String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_tablive", (Map<String, String>) params, "com.ss.android.ugc.aweme.xtab.singlefeed.LiveHomeTab", "com.ss.android.ugc.aweme.xtab.singlefeed.LiveHomeTab", "onRefreshMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJI(Bundle bundle, String enterType) {
        String string;
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LLLLLL();
            ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL2 != null) {
                iLiveOuterServiceLLLLLLIL2.LLJJIJIIJIL();
                Lazy lazy = LiveExitGuidePreviewShowKeva.LIZ;
                ((Keva) LiveExitGuidePreviewShowKeva.LIZ.getValue()).storeLong("exit_guide_preview_tab_enter_time", System.currentTimeMillis());
            }
            if (bundle != null) {
                string = bundle.getString("enter_method");
            } else {
                string = null;
            }
            C928080a9L.LIZ(string);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJ(Bundle bundle, String exitType) {
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LLLLLL();
            ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL2 != null) {
                iLiveOuterServiceLLLLLLIL2.LLLLIL();
            }
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            LiveChannelLogger.LJ = "";
            LiveChannelLogger.LJIILIIL("");
            LiveChannelLogger.LJIIL("");
            String str = C932210aG0.LIZ;
            C932210aG0.LJ = "click";
        }
    }
}
