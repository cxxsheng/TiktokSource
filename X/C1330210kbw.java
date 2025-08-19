package X;

import Y.ACListenerS65S0100000_28;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.model.ChallengeExtraAttrStruct;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0kbw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330210kbw extends AbstractC550300LbN implements InterfaceC1341470ku6 {
    public ChallengeExtraAttrStruct A;
    public Integer B;
    public C1330200kbv C;
    public boolean D;
    public boolean E;
    public LinearLayout q;
    public CheckableImageView r;
    public DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public SmartImageView f3204t;
    public DmtTextView u;
    public boolean v;
    public String w;
    public String x;
    public String y;
    public int z;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJ(int i, float f, int i2) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
        FragmentActivity fragmentActivityLJJII;
        FragmentManager supportFragmentManager;
        EventBusWrapper.unregister(this);
        FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = this.l;
        if (fragmentLifecycleCallbacks != null && (fragmentActivityLJJII = LJJII()) != null && (supportFragmentManager = fragmentActivityLJJII.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks(fragmentLifecycleCallbacks);
        }
    }

    public final void LJJIIJ() {
        int i;
        CheckableImageView checkableImageView = this.r;
        if (checkableImageView != null) {
            if (this.D) {
                i = R.drawable.__res_0x7f081769;
            } else {
                i = R.drawable.__res_0x7f081768;
            }
            checkableImageView.setImageResource(i);
        }
    }

    public final FragmentActivity LJJII() {
        BaseListFragmentPanel baseListFragmentPanelD8 = this.i.D8();
        if (baseListFragmentPanelD8 == null) {
            return null;
        }
        Context context = baseListFragmentPanelD8.getContext();
        if (context instanceof FragmentActivity) {
            Context context2 = baseListFragmentPanelD8.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return (FragmentActivity) context2;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context context3 = baseListFragmentPanelD8.getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.content.ContextWrapper");
        return LJIILIIL(((ContextWrapper) context3).getBaseContext());
    }

    public final void LJJIII() {
        C1330200kbv c1330200kbv = this.C;
        if (c1330200kbv != null) {
            c1330200kbv.sendRequest(3, this.y, Integer.valueOf(!this.D ? 1 : 0));
        }
        this.D = !this.D;
        CheckableImageView checkableImageView = this.r;
        if (checkableImageView != null) {
            checkableImageView.LJI();
        }
    }

    public final void LJJIIJZLJL() {
        if (!this.D) {
            DmtTextView dmtTextView = this.s;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.ConstTextInverse));
            }
            DmtTextView dmtTextView2 = this.s;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(R.string.__res_0x7f1123c8);
                return;
            }
            return;
        }
        DmtTextView dmtTextView3 = this.s;
        if (dmtTextView3 != null) {
            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.Secondary));
        }
        DmtTextView dmtTextView4 = this.s;
        if (dmtTextView4 == null) {
            return;
        }
        dmtTextView4.setText(R.string.__res_0x7f1123c9);
    }

    public final void LJJIFFI() {
        Intent intent;
        String stringExtra;
        String stringExtra2;
        int intExtra;
        Serializable serializableExtra;
        ChallengeExtraAttrStruct challengeExtraAttrStruct;
        Boolean boolValueOf;
        String stringExtra3;
        FragmentActivity fragmentActivityLJJII = LJJII();
        Integer numValueOf = null;
        if (fragmentActivityLJJII != null) {
            intent = fragmentActivityLJJII.getIntent();
        } else {
            intent = null;
        }
        boolean booleanExtra = true;
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("is_challenge_null", true);
        }
        this.v = booleanExtra;
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra("challenge_profile_url")) == null) {
            stringExtra = "";
        }
        this.w = stringExtra;
        if (intent == null || (stringExtra2 = intent.getStringExtra("challenge_name")) == null) {
            stringExtra2 = "";
        }
        this.x = stringExtra2;
        if (intent != null && (stringExtra3 = intent.getStringExtra("challenge_id")) != null) {
            str = stringExtra3;
        }
        this.y = str;
        if (intent != null) {
            intExtra = intent.getIntExtra("challenge_collect_status", 0);
        } else {
            intExtra = 0;
        }
        this.z = intExtra;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("challenge_extra_struct");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof ChallengeExtraAttrStruct) {
            challengeExtraAttrStruct = (ChallengeExtraAttrStruct) serializableExtra;
        } else {
            challengeExtraAttrStruct = null;
        }
        this.A = challengeExtraAttrStruct;
        if (intent != null) {
            boolValueOf = Boolean.valueOf(intent.hasExtra("from_ugc_hashtag_page"));
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf) && intent != null) {
            numValueOf = Integer.valueOf(intent.getIntExtra("from_ugc_hashtag_page", 0));
        }
        this.B = numValueOf;
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        this.z = this.D ? 1 : 0;
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
        CrashlyticsWrapper.logException(exc);
        this.D = !this.D;
        LJJIIJ();
        LJJIIJZLJL();
    }

    @Subscribe
    public final void onChallengeCollectEvent(C1329920kbT event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(this.y, event.LIZ)) {
            return;
        }
        int i = event.LIZIZ;
        this.z = i;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.D = z;
        LJJIIJ();
        LJJIIJZLJL();
    }

    @Override // X.AbstractC550510Lbi
    public final void LJFF(VideoItemParams videoItemParams) {
        boolean z;
        LJI(videoItemParams);
        if (this.E) {
            return;
        }
        LJJIFFI();
        if (this.v) {
            SmartImageView smartImageView = this.f3204t;
            if (smartImageView != null) {
                smartImageView.setVisibility(8);
            }
            DmtTextView dmtTextView = this.u;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
                return;
            }
            return;
        }
        if (this.z == 1) {
            z = true;
        } else {
            z = false;
        }
        this.D = z;
        LJJIIJ();
        LJJIIJZLJL();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(this.w);
        lightenImageRequestBuilderLoad.callerId("CollectChallengeBottomView");
        lightenImageRequestBuilderLoad.into(this.f3204t);
        lightenImageRequestBuilderLoad.display();
        DmtTextView dmtTextView2 = this.u;
        if (dmtTextView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(this.x);
            dmtTextView2.setText(StringBuilderCache.release(sb));
        }
        this.E = true;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.0kbv, X.1CmQ, com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter] */
    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        this.q = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oab);
        this.f3204t = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ylp);
        this.u = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_0_res_0x7f0a19d6);
        this.r = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mrv);
        this.s = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1yn_res_0x7f0ab5a2);
        LinearLayout linearLayout = this.q;
        Intrinsics.checkNotNull(linearLayout);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS65S0100000_28(this, 102));
        CheckableImageView checkableImageView = this.r;
        Intrinsics.checkNotNull(checkableImageView);
        checkableImageView.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0kc0
            @Override // X.InterfaceC1334110kiE
            public final void onAnimationEnd() {
            }

            @Override // X.InterfaceC1334110kiE
            public final void onStateChange(int i) {
                if (i == 1) {
                    this.LIZ.LJJIIJ();
                    this.LIZ.LJJIIJZLJL();
                }
            }
        });
        ?? r1 = new CollectActionPresenter() { // from class: X.0kbv
            @Override // com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                super.onSuccess();
                C1330210kbw c1330210kbw = this.a;
                EventBusWrapper.post(new C1329920kbT(c1330210kbw.y, c1330210kbw.D));
                Pair[] pairArr = new Pair[2];
                boolean z = this.a.D;
                TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
                pairArr[0] = TuplesKt.to("new_state", Integer.valueOf(z ? 1 : 0));
                String str = this.a.y;
                if (str == null) {
                    str = "";
                }
                pairArr[1] = TuplesKt.to("challenge_id", str);
                CommonUtilsKt.LJI("search_on_topic_favorite_change", UtilityKotlinExtentionsKt.LJIILL(pairArr));
            }
        };
        r1.setShowUnCollectToast(false);
        r1.LJJ(this);
        this.C = r1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1330210kbw(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.v = true;
        this.w = "";
        this.x = "";
        this.y = "";
        LJJIFFI();
    }
}
