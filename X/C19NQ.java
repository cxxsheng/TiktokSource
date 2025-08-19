package X;

import Y.AObjectS95S0200000_44;
import android.content.Context;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.diversion.api.IDiversionAppService;
import com.ss.android.ugc.aweme.feed.experiment.AppMarketDownloadXiguaSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.19NQ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19NQ extends LandscapeFragmentBasePresenter {
    public LandscapeFeedItem u;
    public final IDiversionAppService v;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
    }

    public final String LLLIL() {
        if (!Process.is64Bit()) {
            return "https://ugapk.com/JDwmx";
        }
        if (Intrinsics.areEqual("general_search", LLJZ().g1)) {
            return "https://z.ixigua.com/ML3r";
        }
        return "https://z.ixigua.com/Mu9W";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19NQ(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        IDiversionAppService.LIZ.getClass();
        this.v = C8298035x.LIZ();
    }

    public final HashMap<String, String> LLLIILIL(int i) {
        String xiguaAuthorUid;
        HashMap<String, String> map = new HashMap<>();
        map.put("event_type", LLJZ().g1);
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme == null || (xiguaAuthorUid = aweme.getXiguaAuthorUid()) == null) {
            xiguaAuthorUid = "";
        }
        map.put("author_id", xiguaAuthorUid);
        map.put("source", String.valueOf(i));
        map.put("is_landscape_status", ProfileManager.VERSION);
        return map;
    }

    @Subscribe
    public final void handleShowDialog(C2265508nS event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        LandscapeFeedItem landscapeFeedItem = this.u;
        String aid = null;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        }
        if (Intrinsics.areEqual(aid, str)) {
            LLLILZJ(event.LIZIZ);
        }
    }

    public final void LLLILZJ(int i) {
        String str;
        String str2;
        String aid;
        String aid2;
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme != null) {
            LandscapeFeedItem landscapeFeedItem2 = this.u;
            if (landscapeFeedItem2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem2 = null;
            }
            final HashMap<String, String> mapLIZJ = C19NR.LIZJ(landscapeFeedItem2.getAweme(), UGCMonitor.EVENT_COMMENT, "landscape");
            Context context = getQContext().context();
            final Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("xigua_feed_repo", 1);
            final C1455905gA c1455905gA = new C1455905gA(context);
            boolean zLIZ = AppMarketDownloadXiguaSettings.LIZ();
            if (C19NR.LIZLLL()) {
                str = "bpea-related_video_download_xigua_app";
            } else if (zLIZ) {
                str = "bpea-related_video_download_xigua_jump_app_store";
            } else {
                str = "bpea-feed_download_xigua";
            }
            C19NX c19nx = new C19NX(str);
            String strLLLILZ = LLLILZ(i, aweme);
            Intrinsics.checkNotNullParameter(strLLLILZ, "<set-?>");
            c19nx.LIZJ = strLLLILZ;
            if (Intrinsics.areEqual("general_search", LLJZ().g1)) {
                str2 = "https://z.ixigua.com/e8ha";
            } else {
                str2 = "https://z.ixigua.com/84r9";
            }
            c19nx.LIZLLL = str2;
            c19nx.LJ = !kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("xigua_not_notice", false);
            c19nx.LJFF = this.v.LJI(context, new C1502605nh("即将打开“西瓜视频”", "打开", "取消", null), true, true);
            String strLLLIL = LLLIL();
            Intrinsics.checkNotNullParameter(strLLLIL, "<set-?>");
            c19nx.LJI = strLLLIL;
            c19nx.LJII = zLIZ;
            c19nx.LJIIIIZZ = C19NR.LIZ(context);
            c19nx.LJIIIZ = c1455905gA;
            C19NJ c19nj = new C19NJ();
            String str3 = LLJZ().g1;
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            c19nj.LIZ = str3;
            LandscapeFeedItem landscapeFeedItem3 = this.u;
            if (landscapeFeedItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem3 = null;
            }
            Aweme aweme2 = landscapeFeedItem3.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            c19nj.LIZIZ = aid;
            c19nj.LIZJ = "xigua";
            HashMap<String, String> mapLLLIILIL = LLLIILIL(i);
            Intrinsics.checkNotNullParameter(mapLLLIILIL, "<set-?>");
            c19nj.LJFF = mapLLLIILIL;
            HashMap<String, String> mapLLLIILIL2 = LLLIILIL(i);
            LandscapeFeedItem landscapeFeedItem4 = this.u;
            if (landscapeFeedItem4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem4 = null;
            }
            String strLLLILZ2 = LLLILZ(i, landscapeFeedItem4.getAweme());
            String strLLLIL2 = LLLIL();
            LandscapeFeedItem landscapeFeedItem5 = this.u;
            if (landscapeFeedItem5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem5 = null;
            }
            Aweme aweme3 = landscapeFeedItem5.getAweme();
            if (aweme3 != null) {
                aid2 = aweme3.getAid();
            } else {
                aid2 = null;
            }
            mapLLLIILIL2.put("scheme", C19NR.LIZIZ(strLLLIL2, strLLLILZ2, aid2, null));
            c19nj.LJ = mapLLLIILIL2;
            Intrinsics.checkNotNullParameter(mapLIZJ, "<set-?>");
            c19nj.LIZLLL = mapLIZJ;
            c19nx.LJIIJ = c19nj;
            c19nx.LJIIJJI = new C19NM() { // from class: X.19NT
                @Override // X.C05DI
                public final void LIZ() {
                    this.LIZ.getClass();
                    if (!ThirdApkUtils.isAppInstall(C440190H7u.LIZ, C19NZ.LIZ().LIZJ())) {
                        C19NQ c19nq = this.LIZ;
                        C1455905gA c1455905gA2 = c1455905gA;
                        c19nq.getClass();
                        AObjectS95S0200000_44 aObjectS95S0200000_44 = new AObjectS95S0200000_44(c19nq, c1455905gA2, 15);
                        c19nq.LLJZIJLIL().y.observe(c19nq.getQContext().lifecycleOwner(), aObjectS95S0200000_44);
                        c19nq.LLJZIJLIL().A.observe(c19nq.getQContext().lifecycleOwner(), aObjectS95S0200000_44);
                        c19nq.LLJZ().C.observe(c19nq.getQContext().lifecycleOwner(), aObjectS95S0200000_44);
                        c19nq.LLJZIJLIL().k.observe(c19nq.getQContext().lifecycleOwner(), aObjectS95S0200000_44);
                        c19nq.LLJZIJLIL().o.observe(c19nq.getQContext().lifecycleOwner(), aObjectS95S0200000_44);
                        c19nq.LLJZ().V0.observe(c19nq.getQContext().lifecycleOwner(), new C1684720tpj(new ALambdaS506S0200000_33((Observer) aObjectS95S0200000_44, (Observer<Boolean>) c19nq, (C19NQ) 35)), true);
                    }
                }
            };
            c19nx.LJIIL = new InterfaceC1502805nj() { // from class: X.14QP
                @Override // X.InterfaceC1502805nj
                public final void LIZ(boolean z) {
                    String str4;
                    HashMap<String, String> map = mapLIZJ;
                    if (z) {
                        str4 = ProfileManager.VERSION;
                    } else {
                        str4 = "0";
                    }
                    map.put("if_remind_open", str4);
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("xigua_not_notice", z);
                }
            };
            this.v.LJ(context, c19nx);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        this.u = (LandscapeFeedItem) qModel;
        LLJZIJLIL().S.observe(getQContext().lifecycleOwner(), new C1684720tpj(new ALambdaS928S0100000_44(this, 163)));
        LLJZIJLIL().R.observe(getQContext().lifecycleOwner(), new C1684720tpj(new ALambdaS904S0100000_20(this, 246)));
        EventBusWrapper.register(this);
    }

    public final String LLLILZ(int i, Aweme aweme) {
        Uri.Builder builderBuildUpon;
        String xiguaAuthorUid;
        String aid = null;
        try {
            if (i == 10) {
                builderBuildUpon = Uri.parse("snssdk32://pgcprofile").buildUpon();
                if (aweme != null) {
                    aid = aweme.getXiguaAuthorUid();
                }
                builderBuildUpon.appendQueryParameter("user_id", aid);
            } else {
                builderBuildUpon = Uri.parse("snssdk32://detail").buildUpon();
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                builderBuildUpon.appendQueryParameter("groupid", aid);
            }
            builderBuildUpon.appendQueryParameter("gd_label", "click_schema_lhft_xg_feed_old");
            builderBuildUpon.appendQueryParameter("did", TeaAgent.getServerDeviceId());
            builderBuildUpon.appendQueryParameter("showcomment", ProfileManager.VERSION);
            builderBuildUpon.appendQueryParameter("event_type", LLJZ().g1);
            if (aweme == null || (xiguaAuthorUid = aweme.getXiguaAuthorUid()) == null) {
                xiguaAuthorUid = "";
            }
            builderBuildUpon.appendQueryParameter("author_id", xiguaAuthorUid);
            builderBuildUpon.appendQueryParameter("source", String.valueOf(i));
            builderBuildUpon.appendQueryParameter("is_landscape_status", ProfileManager.VERSION);
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.xi.pre.xig8", "jusc", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
