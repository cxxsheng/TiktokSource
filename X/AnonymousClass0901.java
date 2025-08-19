package X;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.mob.MobDSLKt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS10S1110000_4;
import kotlin.jvm.internal.ALambdaS30S2100000_4;
import kotlin.jvm.internal.ALambdaS55S1000000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0901, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0901 extends LandscapeFragmentBasePresenter implements View.OnClickListener {
    public int u;
    public final AnonymousClass0902 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0902] */
    public AnonymousClass0901(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = 5;
        this.v = new Runnable() { // from class: X.0902
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass0901 anonymousClass0901 = this.a;
                if (anonymousClass0901.u == 1) {
                    LandscapeActivityVM landscapeActivityVMLLJZ = anonymousClass0901.LLJZ();
                    landscapeActivityVMLLJZ.E4 = 1;
                    landscapeActivityVMLLJZ.Cl1(landscapeActivityVMLLJZ.z4 + 1, null);
                    QmiHandler.removeCallbacksAndMessages2(this.a.LLLFF(), null);
                    return;
                }
                Query queryFind = anonymousClass0901.getQuery().find(R.id.p5__res_0x7f0a6b20);
                AnonymousClass0901 anonymousClass09012 = this.a;
                int i = anonymousClass09012.u - 1;
                anonymousClass09012.u = i;
                queryFind.text(String.valueOf(i));
                AnonymousClass0901 anonymousClass09013 = this.a;
                anonymousClass09013.LLLFF().postDelayed(anonymousClass09013.v, 1000L);
            }
        };
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLLIL(this, view);
        } else {
            OperateMonitor.onClick(view, AnonymousClass0901.class.getName());
            LLLIL(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        String desc;
        String fromPage;
        Boolean boolValueOf;
        String aid;
        Aweme aweme;
        Aweme aweme2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFragmentSelect (");
        sb.append(z);
        sb.append(") (");
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null && (aweme2 = landscapeFeedItem.getAweme()) != null) {
            desc = aweme2.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(')');
        StringBuilderCache.release(sb);
        if (LLJZ().hasNext()) {
            if (z) {
                LLLFF().postDelayed(this.v, 1000L);
                return;
            }
            LandscapeFeedItem landscapeFeedItem2 = this.l;
            if (landscapeFeedItem2 != null) {
                fromPage = landscapeFeedItem2.getFromPage();
            } else {
                fromPage = null;
            }
            boolean z2 = true;
            if (this.u > 1) {
                z2 = false;
            }
            LandscapeFeedItem landscapeFeedItem3 = this.l;
            if (landscapeFeedItem3 != null) {
                boolValueOf = Boolean.valueOf(landscapeFeedItem3.getFromCache());
            } else {
                boolValueOf = null;
            }
            MobDSLKt.LIZIZ("landscape_invalid_feed_dismiss", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), new ALambdaS10S1110000_4(fromPage, z2, boolValueOf, 1));
            QmiHandler.removeCallbacksAndMessages2(LLLFF(), null);
            MutableLiveData<String> mutableLiveData = LLJZ().f11117Y;
            LandscapeFeedItem landscapeFeedItem4 = this.l;
            if (landscapeFeedItem4 == null || (aweme = landscapeFeedItem4.getAweme()) == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            mutableLiveData.postValue(aid);
        }
    }

    public final void LLLIILIL(boolean z) {
        if (z) {
            ((TextView) getQuery().find(R.id.p5__res_0x7f0a6b20).view()).setText(String.valueOf(this.u));
            getQuery().find(R.id.p5__res_0x7f0a6b20).visibility(0);
            getQuery().find(R.id.p5__res_0x7f0a6b21).visibility(0);
            getQuery().find(R.id.p6c).visibility(0);
            getQuery().find(R.id.p6b).visibility(0);
            return;
        }
        getQuery().find(R.id.p5__res_0x7f0a6b20).visibility(8);
        getQuery().find(R.id.p5__res_0x7f0a6b21).visibility(8);
        getQuery().find(R.id.p6c).visibility(8);
        getQuery().find(R.id.p6b).visibility(8);
    }

    public static void LLLIL(AnonymousClass0901 anonymousClass0901, View view) {
        String fromPage;
        LandscapeFeedItem landscapeFeedItem = anonymousClass0901.l;
        String simpleName = null;
        if (landscapeFeedItem != null) {
            fromPage = landscapeFeedItem.getFromPage();
        } else {
            fromPage = null;
        }
        MobDSLKt.LIZIZ("landscape_invalid_feed_close", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), new ALambdaS55S1000000_4(fromPage, 7));
        FragmentActivity activity = anonymousClass0901.getFragment().getActivity();
        if (activity != null) {
            activity.finish();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(anonymousClass0901.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.pre.fra.InvalidFeedPresenter", "com_ss_android_ugc_aweme_longervideo_landscape_home_presenter_fragment_InvalidFeedPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        String fromPage;
        String id;
        Intrinsics.checkNotNullParameter(view, "view");
        LandscapeFeedItem landscapeFeedItem = this.l;
        Boolean boolValueOf = null;
        if (landscapeFeedItem != null) {
            fromPage = landscapeFeedItem.getFromPage();
        } else {
            fromPage = null;
        }
        LandscapeFeedItem landscapeFeedItem2 = this.l;
        if (landscapeFeedItem2 != null) {
            id = landscapeFeedItem2.getId();
        } else {
            id = null;
        }
        LandscapeFeedItem landscapeFeedItem3 = this.l;
        if (landscapeFeedItem3 != null) {
            boolValueOf = Boolean.valueOf(landscapeFeedItem3.getFromCache());
        }
        MobDSLKt.LIZIZ("landscape_invalid_feed_show", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), new ALambdaS30S2100000_4(fromPage, id, boolValueOf, 6));
        getQuery().find(R.id.p5_).clickListener(this);
        ((TextView) getQuery().find(R.id.p6e).view()).setText(C356701Jy.LIZ());
        LLLIILIL(LLJZ().hasNext());
        LLJZ().T.observe(getQContext().lifecycleOwner(), new C03GO(new ALambdaS888S0100000_4(this, LivePhotoEditExperiments.DEFAULT)));
    }
}
