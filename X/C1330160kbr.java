package X;

import Y.ACListenerS65S0100000_28;
import Y.ACListenerS6S3100000_4;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.pageparam.HeaderParam;
import com.ss.android.ugc.aweme.collect.experiment.CollectSnackBarExperiment;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0kbr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1330160kbr implements InterfaceC1341470ku6, Observer<Boolean> {
    public final View a;
    public final CheckableImageView b;
    public final DmtTextView c;
    public final ChallengeDetailParam d;
    public final int e;
    public final C1330180kbt f;
    public Challenge g;
    public HeaderParam h;
    public BubblePopupWindow i;
    public C1328340kYv j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3203m;
    public final boolean n;
    public String o;

    public void LIZIZ() {
        LIZLLL();
    }

    public final void LIZLLL() {
        C1330180kbt c1330180kbt = this.f;
        Object[] objArr = new Object[3];
        objArr[0] = 3;
        Challenge challenge = this.g;
        if (challenge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            challenge = null;
        }
        objArr[1] = challenge.getCid();
        objArr[2] = Integer.valueOf(!this.f3203m ? 1 : 0);
        c1330180kbt.sendRequest(objArr);
        this.f3203m = !this.f3203m;
        this.b.LJI();
    }

    public void LJ() {
        int i;
        int i2;
        if (C1330020kbd.LIZJ(this.d)) {
            CheckableImageView checkableImageView = this.b;
            if (this.f3203m) {
                i2 = R.drawable.__res_0x7f080f79;
            } else {
                i2 = R.drawable.__res_0x7f080f7d;
            }
            checkableImageView.setImageResource(i2);
            return;
        }
        CheckableImageView checkableImageView2 = this.b;
        if (this.f3203m) {
            i = R.drawable.__res_0x7f080f78;
        } else {
            i = R.drawable.__res_0x7f080f7c;
        }
        checkableImageView2.setImageResource(i);
    }

    public final void LIZJ() {
        C1328340kYv c1328340kYv;
        if (this.k && this.l) {
            final Activity activity = ViewUtils.getActivity(this.a.getContext());
            final BubblePopupWindow bubblePopupWindow = null;
            if (CollectSnackBarExperiment.LIZ()) {
                if (this.j == null) {
                    this.j = new C1328340kYv(AFLambdaS386S0000000_28.get$arr$(12), new ALambdaS912S0100000_28(activity, 17), null);
                }
                if (activity != null && (c1328340kYv = this.j) != null) {
                    c1328340kYv.LIZ(activity, NoticeBizProxy.INSTANCE.LJIIIZ());
                }
            } else if (activity != null) {
                final View view = this.a;
                Challenge challenge = this.g;
                if (challenge == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mData");
                    challenge = null;
                }
                final String cid = challenge.getCid();
                if (cid == null) {
                    cid = "";
                }
                final int i = this.e;
                if (view != null) {
                    bubblePopupWindow = new BubblePopupWindow(activity, true);
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0kdo
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ String e = "hashtag_detail";
                        public final /* synthetic */ String f = "challenge";

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object systemService = activity.getApplicationContext().getSystemService("layout_inflater");
                            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d0afc, (ViewGroup) null);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_z_res_0x7f0aab61);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                            ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(R.string.__res_0x7f1123b5);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_0_res_0x7f0aab62);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                            ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setText(R.string.__res_0x7f11245c);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lpe);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "null cannot be cast to non-null type android.widget.LinearLayout");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS6S3100000_4(bubblePopupWindow, this.e, this.f, cid, 1));
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                            layoutParams.leftMargin = (int) UIUtils.dip2Px(activity, 4.0f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_0_res_0x7f0aab62), layoutParams);
                            bubblePopupWindow.LJIILJJIL((int) UIUtils.dip2Px(activity, 202.0f), (int) UIUtils.dip2Px(activity, 50.0f));
                            bubblePopupWindow.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF"));
                            BubblePopupWindow bubblePopupWindow2 = bubblePopupWindow;
                            bubblePopupWindow2.LJIIZILJ = 200L;
                            bubblePopupWindow2.LJIJ = 300L;
                            bubblePopupWindow2.LJIIL(viewInflate);
                            BubblePopupWindow bubblePopupWindow3 = bubblePopupWindow;
                            bubblePopupWindow3.LJIILJJIL = PageSessionHandleDelay.DEFAULT;
                            int i2 = i;
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 != 3) {
                                        bubblePopupWindow3.LJIILL(0.0f, 80, view, true);
                                        return;
                                    } else {
                                        bubblePopupWindow3.LJIILL(0.0f, 48, view, true);
                                        return;
                                    }
                                }
                                bubblePopupWindow3.LJIILL(0.0f, 80, view, true);
                                return;
                            }
                            bubblePopupWindow3.LJIILL((r6 / 2) + 90.0f, 80, view, false);
                        }
                    });
                }
                this.i = bubblePopupWindow;
            }
            this.l = false;
            this.k = false;
        }
    }

    public final void LJFF() {
        DmtTextView dmtTextView = this.c;
        if (dmtTextView != null) {
            String strRelease = null;
            if (this.f3203m) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 24050);
                String str = this.o;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectKeyMsg");
                } else {
                    strRelease = str;
                }
                sb.append(strRelease);
                strRelease = StringBuilderCache.release(sb);
            } else {
                String str2 = this.o;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectKeyMsg");
                } else {
                    strRelease = str2;
                }
            }
            dmtTextView.setText(strRelease);
        }
        BubblePopupWindow bubblePopupWindow = this.i;
        if (bubblePopupWindow != null && !this.f3203m && bubblePopupWindow.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
        }
        if (this.f3203m) {
            this.l = true;
            LIZJ();
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        BubblePopupWindow bubblePopupWindow = this.i;
        if (bubblePopupWindow != null && bubblePopupWindow.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
        }
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
        CrashlyticsWrapper.logException(exc);
        this.f3203m = !this.f3203m;
        LJ();
        LJFF();
    }

    @Subscribe
    public final void onChallengeCollectEvent(C1329920kbT event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Challenge challenge = this.g;
        HeaderParam headerParam = null;
        if (challenge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            challenge = null;
        }
        if (!Intrinsics.areEqual(challenge.getCid(), event.LIZ)) {
            return;
        }
        Challenge challenge2 = this.g;
        if (challenge2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            challenge2 = null;
        }
        challenge2.setCollectStatus(event.LIZIZ);
        Challenge challenge3 = this.g;
        if (challenge3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            challenge3 = null;
        }
        HeaderParam headerParam2 = this.h;
        if (headerParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderParam");
        } else {
            headerParam = headerParam2;
        }
        LIZ(challenge3, headerParam);
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        Challenge challenge = this.g;
        String str = null;
        if (challenge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            challenge = null;
        }
        challenge.setCollectStatus(this.f3203m ? 1 : 0);
        if (!this.f3203m && this.n) {
            Context context = this.a.getContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("取消");
            String str2 = this.o;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectKeyMsg");
            } else {
                str = str2;
            }
            sb.append(str);
            sb.append("成功");
            DmtToast.makePositiveToast(context, StringBuilderCache.release(sb)).show();
        }
        if (this.f3203m) {
            this.k = true;
            LIZJ();
        }
    }

    public void LIZ(Challenge data, HeaderParam headerParam) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(headerParam, "headerParam");
        this.g = data;
        boolean z = true;
        String stringValue = "收藏";
        if (C1330020kbd.LJI(data)) {
            stringValue = ABManager.getInstance().getStringValue(true, "challenge_collect_change_msg", 31744, "收藏");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        }
        this.o = stringValue;
        this.h = headerParam;
        if (data.getCollectStatus() != 1) {
            z = false;
        }
        this.f3203m = z;
        LJ();
        LJFF();
    }

    public /* synthetic */ C1330160kbr(View view, CheckableImageView checkableImageView, DmtTextView dmtTextView, ChallengeDetailParam challengeDetailParam) {
        this(view, checkableImageView, dmtTextView, challengeDetailParam, 0);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0kbt, X.1CmQ, com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter] */
    public C1330160kbr(View container, CheckableImageView collectIv, DmtTextView dmtTextView, ChallengeDetailParam challengeDetailParam, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(collectIv, "collectIv");
        this.a = container;
        this.b = collectIv;
        this.c = dmtTextView;
        this.d = challengeDetailParam;
        this.e = i;
        ?? r2 = new CollectActionPresenter() { // from class: X.0kbt
            @Override // com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                super.onSuccess();
                Challenge challenge = this.a.g;
                Challenge challenge2 = null;
                if (challenge == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mData");
                    challenge = null;
                }
                String cid = challenge.getCid();
                String str = "";
                if (cid == null) {
                    cid = "";
                }
                EventBusWrapper.post(new C1329920kbT(cid, this.a.f3203m));
                Pair[] pairArr = new Pair[2];
                boolean z = this.a.f3203m;
                TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
                pairArr[0] = TuplesKt.to("new_state", Integer.valueOf(z ? 1 : 0));
                Challenge challenge3 = this.a.g;
                if (challenge3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mData");
                } else {
                    challenge2 = challenge3;
                }
                String cid2 = challenge2.getCid();
                if (cid2 != null) {
                    str = cid2;
                }
                pairArr[1] = TuplesKt.to("challenge_id", str);
                CommonUtilsKt.LJI("search_on_topic_favorite_change", UtilityKotlinExtentionsKt.LJIILL(pairArr));
            }
        };
        this.f = r2;
        this.n = true;
        r2.setShowCollectToast(false);
        if (C1330020kbd.LIZJ(challengeDetailParam)) {
            this.n = false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(container, new ACListenerS65S0100000_28(this, 9));
        collectIv.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0kbz
            @Override // X.InterfaceC1334110kiE
            public final void onAnimationEnd() {
            }

            @Override // X.InterfaceC1334110kiE
            public final void onStateChange(int i2) {
                if (i2 == 1) {
                    this.LIZ.LJ();
                    this.LIZ.LJFF();
                }
            }
        });
        r2.LJJ(this);
        Activity activity = ViewUtils.getActivity(container);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        NextLiveData<Boolean> nextLiveData = ((C1321610kO4) ViewModelProviders.of((FragmentActivity) activity).get(C1321610kO4.class)).a;
        Activity activity2 = ViewUtils.getActivity(container);
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        nextLiveData.observe((ComponentActivity) activity2, this);
    }
}
