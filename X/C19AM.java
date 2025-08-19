package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.draw.model.DrawTrackModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.rewarded_ad.draw.v1.ui.DrawPendantRootUIModule;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.19AM, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19AM implements C19OA, InterfaceC1141280fhD, InterfaceC787820Uob {
    public final C21537719Am a;
    public final C19OM b;
    public final DrawTrackModel c;
    public final float d;
    public final float e;
    public C993903nq f;
    public C835070Wic g;
    public C920103bw h;
    public Aweme i;
    public RewardedAdTimer j;
    public boolean k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<Aweme, C21489918wg> f4495m;
    public final C21485118vu n;
    public final QUIManager o;

    @Override // X.C19OA
    public final void LJI() {
    }

    @Override // X.C19OA
    public final DrawTrackModel LJFF() {
        return this.c;
    }

    public final Context LIZ() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // X.C19OA
    public final void LJIIJ() {
        RewardedAdTimer rewardedAdTimer = this.j;
        if (rewardedAdTimer == null || rewardedAdTimer.LIZIZ() || !rewardedAdTimer.LIZ()) {
            return;
        }
        rewardedAdTimer.LJFF();
    }

    @Override // X.C19OA
    public final void LIZJ() throws JSONException {
        C21562019Jv.LIZIZ(this);
        C787810Uoa.LJII(this);
        if (!this.k) {
            this.b.LIZIZ(new C21542119Ce(false, this.a.LIZ, 4));
        }
        C21485118vu c21485118vu = this.n;
        Disposable disposable = c21485118vu.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        c21485118vu.LJI = null;
        RewardedAdTimer rewardedAdTimer = this.j;
        if (rewardedAdTimer != null) {
            rewardedAdTimer.LIZLLL();
        }
        this.o.unbind(DrawPendantRootUIModule.class);
    }

    @Override // X.C19OA
    public final void LIZLLL() {
        RewardedAdTimer rewardedAdTimer = this.j;
        if (rewardedAdTimer == null || rewardedAdTimer.LIZIZ() || rewardedAdTimer.LIZ()) {
            return;
        }
        C21489918wg c21489918wgLJIIIZ = LJIIIZ();
        if (c21489918wgLJIIIZ != null && c21489918wgLJIIIZ.LIZIZ()) {
            return;
        }
        rewardedAdTimer.LJ(50L);
    }

    public final C21489918wg LJIIIZ() {
        long j;
        Aweme aweme = this.i;
        if (aweme != null) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f4495m;
            Object c21489918wg = linkedHashMap.get(aweme);
            if (c21489918wg == null) {
                boolean zIsLive = aweme.isLive();
                long jLIZIZ = C20341214bn.LIZIZ(C20341214bn.LIZ(aweme));
                RewardedAdTimer rewardedAdTimer = this.j;
                long j2 = 0;
                if (rewardedAdTimer != null) {
                    j = rewardedAdTimer.LIZ;
                } else {
                    j = 0;
                }
                RewardedAdTimer rewardedAdTimer2 = this.j;
                if (rewardedAdTimer2 != null) {
                    j2 = rewardedAdTimer2.LIZ;
                }
                c21489918wg = new C21489918wg(zIsLive, jLIZIZ, j, j2);
                linkedHashMap.put(aweme, c21489918wg);
            }
            return (C21489918wg) c21489918wg;
        }
        return null;
    }

    public final Spanned LJIILIIL() {
        String strRelease;
        if (this.k) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<font color=\"#FFFFFF\">已领取</font><font color=\"#F0CF6D\">");
            sb.append(this.a.LIZ);
            sb.append("</font><font color=\"#FFFFFF\">金币</font>");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("<font color=\"#FFFFFF\">可领取</font><font color=\"#F0CF6D\">");
            sb2.append(this.a.LIZ);
            sb2.append("</font><font color=\"#FFFFFF\">金币</font>");
            strRelease = StringBuilderCache.release(sb2);
        }
        return Html.fromHtml(strRelease);
    }

    public final Spanned LJIILJJIL() {
        long j;
        String strRelease;
        if (this.k) {
            strRelease = "<font color=\"#FFFFFF\">任务完成！</font>";
        } else {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            RewardedAdTimer rewardedAdTimer = this.j;
            long j2 = 0;
            if (rewardedAdTimer != null) {
                j = rewardedAdTimer.LIZIZ;
            } else {
                j = 0;
            }
            RewardedAdTimer rewardedAdTimer2 = this.j;
            if (rewardedAdTimer2 != null) {
                j2 = rewardedAdTimer2.LIZ;
            }
            long seconds = timeUnit.toSeconds(j - j2) + 1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<font color=\"#FFFFFF\">浏览</font><font color=\"#F0CF6D\">");
            sb.append(seconds);
            sb.append("</font><font color=\"#FFFFFF\">秒</font>");
            strRelease = StringBuilderCache.release(sb);
        }
        return Html.fromHtml(strRelease);
    }

    public final String LJIILL() {
        RewardedAdTimer rewardedAdTimer = this.j;
        if (rewardedAdTimer != null) {
            String string = LIZ().getString(R.string.__res_0x7f112695, Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(rewardedAdTimer.LIZIZ - rewardedAdTimer.LIZ) + 1));
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    @Override // X.C19OA
    public final C19OQ LIZIZ() {
        Integer numValueOf;
        RewardedAdTimer rewardedAdTimer = this.j;
        if (rewardedAdTimer != null) {
            numValueOf = Integer.valueOf(((int) TimeUnit.MILLISECONDS.toSeconds(rewardedAdTimer.LIZIZ - rewardedAdTimer.LIZ)) + 1);
        } else {
            numValueOf = null;
        }
        String string = LIZ().getString(R.string.__res_0x7f112696, numValueOf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i = this.a.LIZ;
        String string2 = LIZ().getString(R.string.__res_0x7f112693);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new C19OQ(string, i, string2);
    }

    @Override // X.InterfaceC1141280fhD
    public final void onComplete() {
        MutableLiveData<Float> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        this.b.LIZIZ(new C21542119Ce(true, this.a.LIZ, 4));
        this.k = true;
        C835070Wic c835070Wic = this.g;
        if (c835070Wic != null) {
            c835070Wic.a.postValue(new C835060Wib(LJIILJJIL(), LJIILIIL()));
        }
        C993903nq c993903nq = this.f;
        if (c993903nq != null) {
            c993903nq.c.setValue(Float.valueOf(1.0f));
        }
        C920103bw c920103bw = this.h;
        if (c920103bw != null && (mutableLiveData2 = c920103bw.a) != null) {
            mutableLiveData2.postValue("已完成");
        }
        C920103bw c920103bw2 = this.h;
        if (c920103bw2 != null && (mutableLiveData = c920103bw2.b) != null) {
            mutableLiveData.postValue(Float.valueOf(8.0f));
        }
        C835070Wic c835070Wic2 = this.g;
        if (c835070Wic2 != null) {
            c835070Wic2.b.postValue(new Object());
        }
    }

    @Override // X.C19OA
    public final void LJII(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJIIZILJ(activity).setVisibility(0);
    }

    @Override // X.C19OA
    public final void LJIIJJI(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJIIZILJ(activity).setVisibility(8);
    }

    @Override // X.C19OA
    public final void LJIIL(String str) {
        String aid;
        C21489918wg c21489918wgLJIIIZ;
        Aweme aweme = this.i;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, str) && (c21489918wgLJIIIZ = LJIIIZ()) != null) {
            c21489918wgLJIIIZ.LJFF = true;
        }
    }

    @Override // X.C19OA
    public final synchronized void LJ(Aweme aweme) {
        long j;
        C21489918wg c21489918wgLJIIIZ = LJIIIZ();
        long j2 = 0;
        if (c21489918wgLJIIIZ != null) {
            RewardedAdTimer rewardedAdTimer = this.j;
            if (rewardedAdTimer != null) {
                j = rewardedAdTimer.LIZ;
            } else {
                j = 0;
            }
            c21489918wgLJIIIZ.LJ += j - c21489918wgLJIIIZ.LIZLLL;
            c21489918wgLJIIIZ.LIZLLL = j;
        }
        this.i = aweme;
        C21489918wg c21489918wgLJIIIZ2 = LJIIIZ();
        if (c21489918wgLJIIIZ2 != null) {
            RewardedAdTimer rewardedAdTimer2 = this.j;
            if (rewardedAdTimer2 != null) {
                j2 = rewardedAdTimer2.LIZ;
            }
            c21489918wgLJIIIZ2.LIZLLL = j2;
            c21489918wgLJIIIZ2.LIZJ = j2;
        }
        this.n.LJ = aweme;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.03vS, java.lang.Object] */
    public final C1041103vS LJIIZILJ(Activity activity) {
        C1041103vS c1041103vS;
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(android.R.id.content);
        Intrinsics.checkNotNull(viewGroup);
        Object tag = viewGroup.getTag(R.id.x2u);
        if ((tag instanceof C1041103vS) && (c1041103vS = (C1041103vS) tag) != null) {
            return c1041103vS;
        }
        ?? r4 = new FrameLayout(activity) { // from class: X.03vS
            public final View getLayoutView() {
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1f50, (ViewGroup) null);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                return viewInflate;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(activity);
                Intrinsics.checkNotNullParameter(activity, "context");
                addView(getLayoutView());
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.dra3.v1.DrawPendantView", "com_ss_android_ugc_aweme_rewarded_ad_draw_v1_DrawPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        DrawPendantRootUIModule drawPendantRootUIModule = new DrawPendantRootUIModule(r4);
        this.o.init((QUIModule) drawPendantRootUIModule, (Context) activity, true);
        this.o.bind(DrawPendantRootUIModule.class, new C1130930fQW());
        viewGroup.addView(drawPendantRootUIModule.a, -2, -2);
        viewGroup.setTag(R.id.x2u, r4);
        return r4;
    }

    @Override // X.C19OA
    public final void LJIIIIZZ(FragmentActivity activity) {
        Disposable disposableSubscribe;
        Observable<Unit> observableAddExternalJsBridgeFactory;
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C21562019Jv.LIZ(this, activity);
        C1041103vS c1041103vSLJIIZILJ = LJIIZILJ(activity);
        this.f = C920303by.LIZIZ(activity);
        this.g = (C835070Wic) ViewModelProviders.of(activity).get(C835070Wic.class);
        C920103bw c920103bw = (C920103bw) ViewModelProviders.of(activity).get(C920103bw.class);
        this.h = c920103bw;
        if (c920103bw != null && (mutableLiveData = c920103bw.a) != null) {
            mutableLiveData.postValue(LJIILL());
        }
        float f = this.d;
        float f2 = this.e;
        c1041103vSLJIIZILJ.setX(f);
        c1041103vSLJIIZILJ.setY(f2);
        c1041103vSLJIIZILJ.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1041103vSLJIIZILJ, R.id.gi9), new ACListenerS40S0100000_2(this, 3639));
        C835070Wic c835070Wic = this.g;
        if (c835070Wic != null) {
            c835070Wic.b.postValue(new Object());
        }
        RewardedAdTimer rewardedAdTimer = new RewardedAdTimer(TimeUnit.SECONDS.toMillis(this.a.LIZIZ));
        this.j = rewardedAdTimer;
        rewardedAdTimer.LIZJ(this);
        C787810Uoa.LJFF(this, ArraysKt___ArraysKt.toList(ConvertPageType.values()));
        C21485118vu c21485118vu = this.n;
        c21485118vu.getClass();
        ILive live = LiveOuterService.LLLLLLIL().getLive();
        if (live != null && (observableAddExternalJsBridgeFactory = live.addExternalJsBridgeFactory("reward", c21485118vu)) != null) {
            disposableSubscribe = observableAddExternalJsBridgeFactory.subscribe();
        } else {
            disposableSubscribe = null;
        }
        c21485118vu.LJI = disposableSubscribe;
    }

    @Override // X.InterfaceC787820Uob
    public final void S1(int i, ConvertPageType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.l == null) {
            this.l = Integer.valueOf(i);
        }
    }

    @Override // X.InterfaceC1141280fhD
    public final void LJIILLIIL(float f, long j) {
        MutableLiveData<String> mutableLiveData;
        C21489918wg c21489918wgLJIIIZ = LJIIIZ();
        if (c21489918wgLJIIIZ != null) {
            c21489918wgLJIIIZ.LJ += j - c21489918wgLJIIIZ.LIZLLL;
            c21489918wgLJIIIZ.LIZLLL = j;
            if (c21489918wgLJIIIZ.LIZIZ()) {
                LJIIJ();
            }
        }
        if (!this.k) {
            C993903nq c993903nq = this.f;
            if (c993903nq != null) {
                c993903nq.c.setValue(Float.valueOf(f));
            }
            C920103bw c920103bw = this.h;
            if (c920103bw != null && (mutableLiveData = c920103bw.a) != null) {
                mutableLiveData.postValue(LJIILL());
            }
            C835070Wic c835070Wic = this.g;
            if (c835070Wic != null) {
                c835070Wic.a.postValue(new C835060Wib(LJIILJJIL(), LJIILIIL()));
            }
        }
    }

    @Override // X.InterfaceC787820Uob
    public final void Gg(int i, long j, ConvertPageType type) {
        RewardedAdTimer rewardedAdTimer;
        Intrinsics.checkNotNullParameter(type, "type");
        Integer num = this.l;
        if (num != null && num.intValue() == i) {
            this.l = null;
            if (!this.n.LIZJ() && (rewardedAdTimer = this.j) != null && !rewardedAdTimer.LIZIZ()) {
                rewardedAdTimer.LJI(Math.min(rewardedAdTimer.LIZ + j, rewardedAdTimer.LIZIZ));
            }
        }
    }

    public C19AM(List awemeList, C21537719Am c21537719Am, C19OM rewardCallback) {
        DrawTrackModel drawTrackModel = c21537719Am.LIZJ;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(rewardCallback, "rewardCallback");
        this.a = c21537719Am;
        this.b = rewardCallback;
        this.c = drawTrackModel;
        this.d = UIUtils.dip2Px(LIZ(), (UIUtils.px2dip(LIZ(), UIUtils.getScreenWidth(LIZ())) * 0.96f) - 161.0f);
        this.e = UIUtils.dip2Px(LIZ(), 132.0f);
        this.i = (Aweme) CollectionsKt___CollectionsKt.getOrNull(awemeList, 0);
        this.f4495m = new LinkedHashMap();
        this.n = new C21485118vu(new ALambdaS875S0100000_44(this, 517), c21537719Am.LIZ, new ALambdaS875S0100000_44(this, 518));
        this.o = new QUIManager();
    }
}
