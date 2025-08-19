package Y;

import X.C08S4;
import X.C1339240kqV;
import X.C1339360kqh;
import X.C1339500kqv;
import X.C1347180l3J;
import X.C1347420l3h;
import X.C1347530l3s;
import X.C1347880l4R;
import X.ViewOnClickListenerC1347470l3m;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.FeedBottomMusicAnchorLayout;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class AObjectS14S1400000_28 implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS14S1400000_28 aObjectS14S1400000_28, Object obj) {
        boolean z;
        C1339500kqv c1339500kqv = (C1339500kqv) aObjectS14S1400000_28.l1;
        String str = aObjectS14S1400000_28.s0;
        PixelPlasticContextModel pixelPlasticContextModel = (PixelPlasticContextModel) aObjectS14S1400000_28.l2;
        HashMap map = (HashMap) aObjectS14S1400000_28.l3;
        Map<String, ? extends Object> map2 = (Map) aObjectS14S1400000_28.l4;
        c1339500kqv.getClass();
        IPixelPlasticService iPixelPlasticServicePixelPlasticService = ((IExternalService) obj).pixelPlasticService();
        Activity activity = c1339500kqv.LIZ;
        Aweme aweme = c1339500kqv.LIZIZ;
        if ((aweme == null || !AwemeUtilKt.LJIILIIL(aweme)) && !c1339500kqv.LJIIIZ) {
            z = false;
        } else {
            z = true;
        }
        iPixelPlasticServicePixelPlasticService.launchToAlbum(activity, str, z, pixelPlasticContextModel, null, false, 4, map, map2);
        return null;
    }

    public static final Object invoke$0(AObjectS14S1400000_28 aObjectS14S1400000_28, Object obj) {
        C1347880l4R c1347880l4R = (C1347880l4R) aObjectS14S1400000_28.l1;
        View view = (View) aObjectS14S1400000_28.l2;
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS14S1400000_28.l3;
        Aweme aweme = (Aweme) aObjectS14S1400000_28.l4;
        String str = aObjectS14S1400000_28.s0;
        c1347880l4R.getClass();
        FeedBottomMusicAnchorLayout feedBottomMusicAnchorLayout = (FeedBottomMusicAnchorLayout) view;
        feedBottomMusicAnchorLayout.g = (View) obj;
        feedBottomMusicAnchorLayout.setParams(videoItemParams);
        if (C08S4.LIZ(aweme)) {
            feedBottomMusicAnchorLayout.LIZ(new C1339240kqV(aweme, videoItemParams, str));
            ACListenerS18S0200000_4 aCListenerS18S0200000_4 = new ACListenerS18S0200000_4(videoItemParams, c1347880l4R.a, 362);
            AObjectS507S0100000_28 musicAnchorClick = c1347880l4R.y;
            Intrinsics.checkNotNullParameter(musicAnchorClick, "musicAnchorClick");
            C1347180l3J c1347180l3J = feedBottomMusicAnchorLayout.a;
            c1347180l3J.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1347180l3J.LJFF, aCListenerS18S0200000_4);
            AObjectS507S0100000_28 musicAnchorClick2 = c1347880l4R.y;
            Intrinsics.checkNotNullParameter(musicAnchorClick2, "musicAnchorClick");
            C1339360kqh c1339360kqh = feedBottomMusicAnchorLayout.b;
            c1339360kqh.LJ = musicAnchorClick2;
            ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(aCListenerS18S0200000_4, c1339360kqh, 1258);
            c1339360kqh.LIZLLL = aCListenerS16S0200000_2;
            View view2 = c1339360kqh.LIZIZ;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, aCListenerS16S0200000_2);
            }
            C1347420l3h c1347420l3h = feedBottomMusicAnchorLayout.e;
            c1347420l3h.LJ = musicAnchorClick2;
            c1347420l3h.LJFF(aCListenerS18S0200000_4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(feedBottomMusicAnchorLayout.f.LJFF, aCListenerS18S0200000_4);
            return null;
        }
        if (aweme == null) {
            return null;
        }
        feedBottomMusicAnchorLayout.LIZ(new C1339240kqV(aweme, videoItemParams, str));
        ViewOnClickListenerC1347470l3m musicTitleClick = C1347530l3s.LIZ.LIZIZ(c1347880l4R.x, videoItemParams, c1347880l4R.a);
        AObjectS507S0100000_28 musicAnchorClick3 = c1347880l4R.y;
        Intrinsics.checkNotNullParameter(musicTitleClick, "musicTitleClick");
        Intrinsics.checkNotNullParameter(musicAnchorClick3, "musicAnchorClick");
        C1347180l3J c1347180l3J2 = feedBottomMusicAnchorLayout.a;
        c1347180l3J2.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1347180l3J2.LJFF, musicTitleClick);
        AObjectS507S0100000_28 musicAnchorClick4 = c1347880l4R.y;
        Intrinsics.checkNotNullParameter(musicAnchorClick4, "musicAnchorClick");
        C1339360kqh c1339360kqh2 = feedBottomMusicAnchorLayout.b;
        c1339360kqh2.LJ = musicAnchorClick4;
        ACListenerS16S0200000_2 aCListenerS16S0200000_22 = new ACListenerS16S0200000_2(musicTitleClick, c1339360kqh2, 1258);
        c1339360kqh2.LIZLLL = aCListenerS16S0200000_22;
        View view3 = c1339360kqh2.LIZIZ;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, aCListenerS16S0200000_22);
        }
        C1347420l3h c1347420l3h2 = feedBottomMusicAnchorLayout.e;
        c1347420l3h2.LJ = musicAnchorClick4;
        c1347420l3h2.LJFF(musicTitleClick);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(feedBottomMusicAnchorLayout.f.LJFF, musicTitleClick);
        return null;
    }

    public AObjectS14S1400000_28(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.$t = i;
        this.l1 = obj4;
        this.l2 = obj;
        this.l3 = obj3;
        this.l4 = obj2;
        this.s0 = str;
    }
}
