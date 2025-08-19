package X;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.service.AccountMobService;
import com.ss.android.ugc.aweme.account.service.IAccountMobService;
import com.ss.android.ugc.aweme.bizlogic.login.feedbutton.BottomLoginGuideActionSettings;
import com.ss.android.ugc.aweme.bizlogic.login.feedbutton.LoginGuideButtonKeva;
import com.ss.android.ugc.aweme.bizlogic.login.feedbutton.LoginGuideButtonPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;

/* renamed from: X.0Vfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class CallableC807850Vfo<V> implements Callable {
    public final /* synthetic */ LoginGuideButtonPresenter a;
    public final /* synthetic */ boolean b;

    public CallableC807850Vfo(LoginGuideButtonPresenter loginGuideButtonPresenter, boolean z) {
        this.a = loginGuideButtonPresenter;
        this.b = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final LoginGuideButtonPresenter loginGuideButtonPresenter = this.a;
        final boolean z = this.b;
        return Boolean.valueOf(handlerMain.post(new Runnable() { // from class: X.0Vfn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                String aid;
                boolean z2;
                boolean z3;
                Aweme aweme;
                String aid2;
                IAccountMobService iAccountMobServiceLIZIZ;
                View view2 = loginGuideButtonPresenter.getQuery().view();
                Object parent = view2.getParent();
                String aid3 = null;
                if (parent instanceof ViewGroup) {
                    view = (View) parent;
                } else {
                    view = null;
                }
                Set<String> set = C807860Vfp.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("observeVM-selected:");
                Aweme aweme2 = loginGuideButtonPresenter.j;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                sb.append('-');
                if (view2.getVisibility() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb.append(z2);
                sb.append('-');
                if (view != null && view.getVisibility() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                sb.append(z3);
                C807860Vfp.LIZ(StringBuilderCache.release(sb));
                if (view2.getVisibility() == 0) {
                    if ((view == null || view.getVisibility() == 0) && (aweme = loginGuideButtonPresenter.j) != null && (aid2 = aweme.getAid()) != null) {
                        LoginGuideButtonPresenter loginGuideButtonPresenter2 = loginGuideButtonPresenter;
                        boolean z4 = z;
                        if (aid2.length() > 0) {
                            Set<String> set2 = C807860Vfp.LIZIZ;
                            if (!set2.contains(aid2)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("observeVM-recordButtonShow:");
                                Aweme aweme3 = loginGuideButtonPresenter2.j;
                                if (aweme3 != null) {
                                    aid3 = aweme3.getAid();
                                }
                                sb2.append(aid3);
                                sb2.append(", isPlayCompleted: ");
                                sb2.append(z4);
                                C807860Vfp.LIZ(StringBuilderCache.release(sb2));
                                set2.add(aid2);
                                Lazy lazy = LoginGuideButtonKeva.LIZ;
                                if (z4) {
                                    Keva kevaLIZ = LoginGuideButtonKeva.LIZ();
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(LoginGuideButtonKeva.LIZIZ());
                                    sb3.append("_play_complete_show_times");
                                    String strRelease = StringBuilderCache.release(sb3);
                                    Keva kevaLIZ2 = LoginGuideButtonKeva.LIZ();
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(LoginGuideButtonKeva.LIZIZ());
                                    sb4.append("_play_complete_show_times");
                                    kevaLIZ.storeInt(strRelease, kevaLIZ2.getInt(StringBuilderCache.release(sb4), 0) + 1);
                                } else {
                                    Keva kevaLIZ3 = LoginGuideButtonKeva.LIZ();
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(LoginGuideButtonKeva.LIZIZ());
                                    sb5.append("_show_times");
                                    String strRelease2 = StringBuilderCache.release(sb5);
                                    Keva kevaLIZ4 = LoginGuideButtonKeva.LIZ();
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append(LoginGuideButtonKeva.LIZIZ());
                                    sb6.append("_show_times");
                                    kevaLIZ3.storeInt(strRelease2, kevaLIZ4.getInt(StringBuilderCache.release(sb6), 0) + 1);
                                }
                                LoginGuideButtonKeva.LIZ().storeInt("show_times", LoginGuideButtonKeva.LIZ().getInt("show_times", 0) + 1);
                                LoginGuideButtonKeva.LIZ().storeInt("key_last_show_day", DateUtils.LIZIZ(System.currentTimeMillis()));
                                C807860Vfp.LIZIZ("show", z4);
                                ((C0VWE) loginGuideButtonPresenter2.r.getValue()).LJIILL(true);
                                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAccountMobService.class, false);
                                if (serviceFromMap != null) {
                                    iAccountMobServiceLIZIZ = (IAccountMobService) serviceFromMap;
                                } else {
                                    iAccountMobServiceLIZIZ = AccountMobService.LIZIZ();
                                }
                                int iLJI = ((C0VWE) loginGuideButtonPresenter2.r.getValue()).LJI();
                                int iLIZLLL = ((C0VWE) loginGuideButtonPresenter2.r.getValue()).LIZLLL();
                                Lazy lazy2 = BottomLoginGuideActionSettings.LIZIZ;
                                iAccountMobServiceLIZIZ.LIZ(new C0VWQ("feed_btn", iLJI, iLIZLLL, ((C807880Vfr) lazy2.getValue()).LIZIZ(), ((C0VWE) loginGuideButtonPresenter2.r.getValue()).LIZJ(), ((C807880Vfr) lazy2.getValue()).LIZLLL()));
                                loginGuideButtonPresenter2.p = z4;
                            }
                        }
                    }
                }
            }
        }));
    }
}
