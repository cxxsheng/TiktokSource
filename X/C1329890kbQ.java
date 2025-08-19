package X;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0kbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329890kbQ extends AbstractC1329820kbJ implements InterfaceC1341470ku6 {
    public final ViewGroup c;
    public final FragmentActivity d;
    public LinearLayout e;
    public TextView f;
    public CheckableImageView g;
    public boolean h;
    public DuxPopover i;
    public final C1329900kbR j;

    @Override // X.AbstractC1329820kbJ, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1329820kbJ
    public final void LJI() {
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    public final void LJII() {
        int i;
        CheckableImageView checkableImageView = this.g;
        if (checkableImageView != null) {
            if (this.h) {
                i = R.drawable.__res_0x7f083193;
            } else {
                i = R.drawable.__res_0x7f083192;
            }
            checkableImageView.setBackgroundResource(i);
        }
    }

    public final void LJIIIIZZ() {
        FragmentActivity fragmentActivity;
        int i;
        TextView textView = this.f;
        if (textView != null) {
            if (this.h) {
                fragmentActivity = this.d;
                i = R.string.__res_0x7f1179c6;
            } else {
                fragmentActivity = this.d;
                i = R.string.__res_0x7f1179c3;
            }
            textView.setText(fragmentActivity.getString(i));
        }
    }

    @Override // X.AbstractC1329820kbJ
    public final void LIZIZ() {
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            AbstractC1329820kbJ.LJ(linearLayout, new ALambdaS912S0100000_28(this, 609));
        }
        CheckableImageView checkableImageView = this.g;
        if (checkableImageView != null) {
            checkableImageView.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0kbS
                @Override // X.InterfaceC1334110kiE
                public final void onAnimationEnd() {
                }

                @Override // X.InterfaceC1334110kiE
                public final void onStateChange(int i) {
                    if (i == 1) {
                        this.LIZ.LJII();
                        this.LIZ.LJIIIIZZ();
                    }
                }
            });
        }
    }

    public final void LJIIIZ() {
        String cid;
        C1329900kbR c1329900kbR = this.j;
        Object[] objArr = new Object[3];
        objArr[0] = 3;
        Challenge challengeLIZJ = LIZJ();
        if (challengeLIZJ == null || (cid = challengeLIZJ.getCid()) == null) {
            cid = "";
        }
        objArr[1] = cid;
        objArr[2] = Integer.valueOf(!this.h ? 1 : 0);
        c1329900kbR.sendRequest(objArr);
        this.h = !this.h;
        CheckableImageView checkableImageView = this.g;
        if (checkableImageView != null) {
            checkableImageView.LJI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0057  */
    @Override // X.AbstractC1329820kbJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() throws java.lang.Throwable {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r4.LIZJ()
            r3 = 0
            if (r0 == 0) goto L57
            int r1 = r0.getCollectStatus()
            r0 = 1
            if (r1 != r0) goto L57
        Le:
            r4.h = r0
            r4.LJII()
            r4.LJIIIIZZ()
            androidx.fragment.app.FragmentActivity r0 = r4.d
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
            android.view.ViewGroup r1 = r4.c
            r0 = 2131571187(0x7f0d31f3, float:1.876805E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r0, r1, r3)
            com.bytedance.dux.popover.DuxPopover$Builder r1 = new com.bytedance.dux.popover.DuxPopover$Builder
            androidx.fragment.app.FragmentActivity r0 = r4.d
            r1.<init>(r0)
            r1.setUseDefaultView(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r1.setView(r2)
            X.0kbU r0 = new X.0kbU
            r0.<init>()
            r1.getClass()
            r1.LJIJJLI = r0
            com.bytedance.dux.popover.DuxPopover r0 = r1.build()
            r4.i = r0
            r0 = 2131384308(0x7f0a57f4, float:1.8389014E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            Y.ACListenerS42S0100000_4 r1 = new Y.ACListenerS42S0100000_4
            r0 = 577(0x241, float:8.09E-43)
            r1.<init>(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            return
        L57:
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1329890kbQ.LIZ():void");
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
        this.h = !this.h;
        LJIIIIZZ();
        LJII();
    }

    @Override // X.AbstractC1329820kbJ
    public final void LJFF(ViewGroup viewGroup) {
        LinearLayout linearLayout;
        LJJ(this);
        if (viewGroup != null && (linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.d5k)) != null) {
            this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.d64);
            this.g = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.d6c);
        } else {
            linearLayout = null;
        }
        this.e = linearLayout;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChallengeCollectEvent(C1329920kbT event) {
        String cid;
        Intrinsics.checkNotNullParameter(event, "event");
        Challenge challengeLIZJ = LIZJ();
        if (challengeLIZJ != null) {
            cid = challengeLIZJ.getCid();
        } else {
            cid = null;
        }
        if (!Intrinsics.areEqual(cid, event.LIZ)) {
            return;
        }
        Challenge challengeLIZJ2 = LIZJ();
        if (challengeLIZJ2 != null) {
            challengeLIZJ2.setCollectStatus(event.LIZIZ);
        }
        LIZ();
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        String cid;
        DuxPopover duxPopover;
        Challenge challengeLIZJ = LIZJ();
        if (challengeLIZJ != null) {
            challengeLIZJ.setCollectStatus(this.h ? 1 : 0);
        }
        if (!this.h) {
            DmtToast.makePositiveToast(this.d, "取消收藏成功").show();
        }
        if (this.h && (duxPopover = this.i) != null) {
            duxPopover.show(this.e, 48, false, 0.0f, 0, -UnitUtils.dp2px(8.0d));
        }
        Challenge challengeLIZJ2 = LIZJ();
        if (challengeLIZJ2 != null && (cid = challengeLIZJ2.getCid()) != null) {
            EventBusWrapper.post(new C1329920kbT(cid, this.h));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0kbR, com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter] */
    public C1329890kbQ(ViewGroup parent, FragmentActivity activity) {
        super(parent, activity);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.c = parent;
        this.d = activity;
        ?? r1 = new CollectActionPresenter() { // from class: X.0kbR
            @Override // com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                String cid;
                super.onSuccess();
                ChallengeDetailParam challengeDetailParamLIZLLL = this.a.LIZLLL();
                if (challengeDetailParamLIZLLL == null || (cid = challengeDetailParamLIZLLL.getCid()) == null) {
                    cid = "";
                }
                EventBusWrapper.post(new C1329920kbT(cid, this.a.h));
            }
        };
        this.j = r1;
        r1.setShowCollectToast(false);
    }
}
