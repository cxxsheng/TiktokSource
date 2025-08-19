package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.IntegerExperiment;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.experiment.RecommendFeedTimeoutExp;
import com.ss.android.ugc.aweme.feed.experiment.RecommendFeedTimeoutExpConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.FeedUnreadIndexHolder;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.13zc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20234113zc extends C801900VQz implements InterfaceC20234313ze {
    public final InterfaceC20168913p6 a;
    public boolean b;
    public Runnable c;
    public long d;
    public int e;

    static {
        new Object() { // from class: X.13zd
        };
    }

    public final void LIZIZ() {
        Lazy lazy = RecommendFeedTimeoutExp.LIZ;
        if (!((Boolean) RecommendFeedTimeoutExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        C20168813p5 c20168813p5 = RecommendFeedTimeoutExpConfig.LIZ;
        final C20168813p5 c20168813p52 = (C20168813p5) RecommendFeedTimeoutExpConfig.LIZIZ.getValue();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.d;
        if (j <= 0) {
            this.d = jCurrentTimeMillis;
        } else {
            if (Math.abs(jCurrentTimeMillis - j) < c20168813p52.LIZ() * 1000) {
                return;
            }
            this.d = jCurrentTimeMillis;
            ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.13p4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CopyOnWriteArrayList copyOnWriteArrayList;
                    Object objCreateFailure;
                    FeedUnreadIndexHolder feedUnreadIndexHolder = FeedUnreadIndexHolder.LIZ;
                    String strLIZIZ = c20168813p52.LIZIZ();
                    feedUnreadIndexHolder.getClass();
                    int iLIZLLL = FeedUnreadIndexHolder.LIZLLL(strLIZIZ);
                    if (iLIZLLL < 0) {
                        return;
                    }
                    List listLIZIZ = FeedUnreadIndexHolder.LIZIZ(c20168813p52.LIZIZ());
                    Object obj = null;
                    if (listLIZIZ != null && (copyOnWriteArrayList = new CopyOnWriteArrayList(listLIZIZ)) != null && !copyOnWriteArrayList.isEmpty() && iLIZLLL < copyOnWriteArrayList.size()) {
                        try {
                            objCreateFailure = copyOnWriteArrayList.subList(iLIZLLL, copyOnWriteArrayList.size());
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.ReplaceUnreadChecker$checkTimeoutReplaceProcess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (!Result.m1872isFailureimpl(objCreateFailure)) {
                            obj = objCreateFailure;
                        }
                        List list = (List) obj;
                        if (list != null && !list.isEmpty()) {
                            C20168813p5 c20168813p53 = c20168813p52;
                            long j2 = jCurrentTimeMillis;
                            C20234113zc c20234113zc = this;
                            int i = 0;
                            for (Object obj2 : list) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                Aweme aweme = (Aweme) obj2;
                                if (i >= c20168813p53.LIZJ()) {
                                    return;
                                }
                                Long l = (Long) aweme.getOtherParam("data_get_time");
                                if (l != null) {
                                    long jLongValue = l.longValue();
                                    if (jLongValue > 0 && Math.abs(j2 - jLongValue) >= c20168813p53.LJFF() * 60 * 1000) {
                                        InterfaceC20168913p6 interfaceC20168913p6 = c20234113zc.a;
                                        HashMap map = new HashMap();
                                        map.put("only_normal_video", String.valueOf(c20168813p53.LJ()));
                                        interfaceC20168913p6.lM("feed_time_out", 0, 14, map);
                                        return;
                                    }
                                }
                                i = i2;
                            }
                        }
                    }
                }
            });
        }
    }

    public C20234113zc(InterfaceC20168913p6 replaceUnreadRequest) {
        Intrinsics.checkNotNullParameter(replaceUnreadRequest, "replaceUnreadRequest");
        this.a = replaceUnreadRequest;
    }

    @Override // X.InterfaceC20234313ze
    public final void LIZ(LocationResult locationResult) {
        Runnable runnable = new Runnable() { // from class: X.14KN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C20234113zc c20234113zc = this.a;
                c20234113zc.getClass();
                int i = 1;
                int intValue = ABManager.getInstance().getIntValue(true, "location_replace_unread_server", 31744, 0);
                if (intValue >= 3) {
                    IntegerExperiment integerExperiment = new IntegerExperiment() { // from class: X.0UHC
                        @Override // com.bytedance.dataplatform.ExperimentConfig
                        public final boolean isEnable() {
                            return true;
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.bytedance.dataplatform.IntegerExperiment, com.bytedance.dataplatform.ExperimentConfig
                        public final Integer getDefault() {
                            return 0;
                        }

                        @Override // com.bytedance.dataplatform.IntegerExperiment, com.bytedance.dataplatform.ExperimentConfig
                        public final Integer getDefault() {
                            return 0;
                        }
                    };
                    Integer num = (Integer) ExperimentManager.getExperimentValue("location_feed_unread_opt", Integer.class, 0, true, integerExperiment.isSticky(), true, integerExperiment.isBind2User(), new ClientDataSource("com.ss.android.ugc.aweme.feed.experiment.LocationReplaceUnreadOptExperiment", 0.0d, "feed_common", new String[]{"did_feed_opt_reverse_1223", "location_feed_unread_opt", "nagative_feedback_feed_opt", "refresh_feed_unread_opt_v2", "search_feed_unread_opt", "user_applog_flush_opt_num"}, new ClientGroup("3481085", 0.33d, 0), new ClientGroup("3481086", 0.33d, 1), new ClientGroup("3481087", 0.33d, 2)));
                    Intrinsics.checkNotNull(num);
                    intValue = num.intValue();
                }
                if (intValue > 0 && intValue <= 2) {
                    InterfaceC20168913p6 interfaceC20168913p6 = c20234113zc.a;
                    HashMap map = new HashMap();
                    if (intValue < 2) {
                        i = 0;
                    }
                    map.put("only_normal_video", String.valueOf(i));
                    interfaceC20168913p6.lM("location", 0, 12, map);
                }
            }
        };
        if (this.b) {
            runnable.run();
        } else {
            this.c = runnable;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSearchEvent(C1162900gG5 c1162900gG5) {
        Runnable runnable = new Runnable() { // from class: X.14KO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C20234113zc c20234113zc = this.a;
                c20234113zc.getClass();
                int i = 1;
                int intValue = ABManager.getInstance().getIntValue(true, "search_replace_unread_server", 31744, 0);
                if (intValue >= 3) {
                    IntegerExperiment integerExperiment = new IntegerExperiment() { // from class: X.0UHE
                        @Override // com.bytedance.dataplatform.ExperimentConfig
                        public final boolean isEnable() {
                            return true;
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.bytedance.dataplatform.IntegerExperiment, com.bytedance.dataplatform.ExperimentConfig
                        public final Integer getDefault() {
                            return 0;
                        }

                        @Override // com.bytedance.dataplatform.IntegerExperiment, com.bytedance.dataplatform.ExperimentConfig
                        public final Integer getDefault() {
                            return 0;
                        }
                    };
                    Integer num = (Integer) ExperimentManager.getExperimentValue("search_feed_unread_opt", Integer.class, 0, true, integerExperiment.isSticky(), true, integerExperiment.isBind2User(), new ClientDataSource("com.ss.android.ugc.aweme.feed.experiment.SearchReplaceUnreadOptExperiment", 0.0d, "feed_common", new String[]{"did_feed_opt_reverse_1223", "location_feed_unread_opt", "nagative_feedback_feed_opt", "refresh_feed_unread_opt_v2", "search_feed_unread_opt", "user_applog_flush_opt_num"}, new ClientGroup("3481072", 0.33d, 0), new ClientGroup("3481073", 0.33d, 1), new ClientGroup("3481074", 0.33d, 2)));
                    Intrinsics.checkNotNull(num);
                    intValue = num.intValue();
                }
                if (intValue > 0 && intValue <= 2) {
                    InterfaceC20168913p6 interfaceC20168913p6 = c20234113zc.a;
                    HashMap map = new HashMap();
                    if (intValue < 2) {
                        i = 0;
                    }
                    map.put("only_normal_video", String.valueOf(i));
                    interfaceC20168913p6.lM("search", 0, 11, map);
                }
            }
        };
        if (this.b) {
            runnable.run();
        } else {
            this.c = runnable;
        }
    }

    @Override // X.C801900VQz, com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        AccountProxyService.userService().removeUserChangeListener(this);
        InterfaceC20168913p6 interfaceC20168913p6 = this.a;
        HashMap map = new HashMap();
        map.put("only_normal_video", ProfileManager.VERSION);
        interfaceC20168913p6.lM("login", 0, 8, map);
    }
}
