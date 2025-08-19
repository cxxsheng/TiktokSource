package Y;

import X.C0XNL;
import X.C2218281Bl9;
import X.C2218311BlC;
import X.C2218641Blj;
import X.InterfaceC1347290l3U;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeDialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.widget.RatingBar;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.math.BigDecimal;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes43.dex */
public class ACListenerS58S0200000_47 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS58S0200000_47 aCListenerS58S0200000_47, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS58S0200000_47, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS58S0200000_47.class.getName());
            LIZ$0(aCListenerS58S0200000_47, view);
        }
    }

    public static final void onClick$1(ACListenerS58S0200000_47 aCListenerS58S0200000_47, View view) {
        RatingBar ratingBar = (RatingBar) aCListenerS58S0200000_47.l0;
        ImageView imageView = (ImageView) aCListenerS58S0200000_47.l1;
        if (ratingBar.a) {
            int i = (int) ratingBar.g;
            if (new BigDecimal(Float.toString(ratingBar.g)).subtract(new BigDecimal(Integer.toString(i))).floatValue() == 0.0f) {
                i--;
            }
            if (ratingBar.indexOfChild(view) > i) {
                ratingBar.setStar(ratingBar.indexOfChild(view) + 1);
                return;
            }
            if (ratingBar.indexOfChild(view) == i) {
                if (ratingBar.k == RatingBar.StepSize.Full) {
                    return;
                }
                if (imageView.getDrawable().getCurrent().getConstantState().equals(ratingBar.j.getConstantState())) {
                    ratingBar.setStar(ratingBar.indexOfChild(view) + 1);
                    return;
                } else {
                    ratingBar.setStar(ratingBar.indexOfChild(view) + 0.5f);
                    return;
                }
            }
            ratingBar.setStar(ratingBar.indexOfChild(view) + 1.0f);
            return;
        }
        InterfaceC1347290l3U interfaceC1347290l3U = ratingBar.d;
        if (interfaceC1347290l3U == null) {
            return;
        }
        interfaceC1347290l3U.onClick();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$0(ACListenerS58S0200000_47 aCListenerS58S0200000_47, View view) {
        View viewRealView;
        DialogFragment dialogFragment;
        WebView webView;
        IKitViewService kitView;
        aCListenerS58S0200000_47.getClass();
        ALog.d("search_bullet", "SearchSynthesisBulletActivity.onClick: 1416 ");
        ((SearchSynthesisBulletActivity) aCListenerS58S0200000_47.l0).d.LJIIL = true;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aCListenerS58S0200000_47.l0;
        C2218281Bl9 c2218281Bl9 = searchSynthesisBulletActivity.d;
        c2218281Bl9.LJIILL = false;
        String simpleName = null;
        c2218281Bl9.LJIJI = null;
        c2218281Bl9.LJIJJLI = true;
        String curUserId = searchSynthesisBulletActivity.r4().getCurUserId();
        Intrinsics.checkNotNull(curUserId);
        C2218311BlC.LJIIIIZZ(curUserId, false);
        String curUserId2 = ((SearchSynthesisBulletActivity) aCListenerS58S0200000_47.l0).r4().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
        C2218311BlC.LJI(curUserId2, false);
        ((SearchSynthesisBulletActivity) aCListenerS58S0200000_47.l0).l5();
        SearchNovelHelper searchNovelHelperO4 = ((SearchSynthesisBulletActivity) aCListenerS58S0200000_47.l0).o4();
        if (searchNovelHelperO4 != null) {
            SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) aCListenerS58S0200000_47.l0;
            searchNovelHelperO4.LJIIJ(searchSynthesisBulletActivity2, searchSynthesisBulletActivity2.k);
            searchNovelHelperO4.LJ = "no_init";
        }
        SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = (SearchSynthesisBulletActivity) aCListenerS58S0200000_47.l0;
        searchSynthesisBulletActivity3.d.LJIILJJIL = false;
        BulletContainerView bulletContainerView = searchSynthesisBulletActivity3.getBulletContainerView();
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
            webView.reload();
        }
        TranscodeDialog transcodeDialog = TranscodeDialog.LIZ;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity4 = (SearchSynthesisBulletActivity) aCListenerS58S0200000_47.l0;
        transcodeDialog.getClass();
        TranscodeDialog.LIZLLL(searchSynthesisBulletActivity4);
        C2218641Blj.LJIIIZ(((SearchSynthesisBulletActivity) aCListenerS58S0200000_47.l0).d.LJIIIZ);
        Fragment fragment = (Fragment) ((Ref.ObjectRef) aCListenerS58S0200000_47.l1).element;
        if (fragment != null && fragment.isVisible() && (dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS58S0200000_47.l1).element) != null) {
            dialogFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS58S0200000_47.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.SearchSynthesisBulletActivity$showNovelTranscodeCloseBottomPanel$content$1$1$1", "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity$showNovelTranscodeCloseBottomPanel$content$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS58S0200000_47(Object obj, SearchSynthesisBulletActivity searchSynthesisBulletActivity, Ref.ObjectRef<DuxBasicPanel> objectRef) {
        this.$t = objectRef;
        this.l0 = obj;
        this.l1 = searchSynthesisBulletActivity;
    }
}
