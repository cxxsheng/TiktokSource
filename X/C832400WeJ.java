package X;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.lvideo.videotask.flower.IFlowerCountDownManager$TaskAction;
import com.ss.android.ugc.aweme.lvideo.videotask.flower.IFlowerCountDownManager$TaskParams;
import com.ss.android.ugc.aweme.lvideo.videotask.flower.IFlowerCountDownManager$TaskState;
import com.ss.android.ugc.aweme.lvideo.videotask.flower.VideoTaskFlowerImpl$countDownCallback$1;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WeJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832400WeJ implements IAccountUserService.IAccountUserChangeListener {
    public final /* synthetic */ C832380WeH a;
    public final InterfaceC832430WeM b;
    public final C832360WeF c;
    public IFlowerCountDownManager$TaskParams d;
    public final C832420WeL e;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "FlowerTimeCountManager";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    public final void LIZIZ() {
        LIZ();
        this.d = null;
        this.e.LIZ(IFlowerCountDownManager$TaskAction.SWITCH_USER);
        this.b.LIZIZ();
    }

    public final void LIZ() {
        ViewGroup viewGroup;
        this.a.LIZ.log("hide window", null);
        LIZJ("hide");
        C832360WeF c832360WeF = this.c;
        c832360WeF.setX(0.0f);
        RunnableC832330WeC runnableC832330WeC = c832360WeF.d;
        if (runnableC832330WeC != null) {
            QmiHandler.removeCallbacks2(runnableC832330WeC.a, runnableC832330WeC);
        }
        ViewParent parent = this.c.getParent();
        if (parent != null && (parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.c);
        }
        this.e.LIZ(IFlowerCountDownManager$TaskAction.HIDE_WINDOW);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LIZIZ();
    }

    public final void LIZJ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C832390WeI c832390WeI = this.a.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause timing ");
        sb.append(reason);
        c832390WeI.log(StringBuilderCache.release(sb), null);
        if (this.c.getParent() == null) {
            return;
        }
        if (this.d != null) {
            C832360WeF c832360WeF = this.c;
            LambdaSubscriber lambdaSubscriber = c832360WeF.k;
            if (lambdaSubscriber != null) {
                lambdaSubscriber.dispose();
            }
            c832360WeF.k = null;
        }
        this.e.LIZ(IFlowerCountDownManager$TaskAction.PAUSE_TIMING);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0WeK] */
    public C832400WeJ(VideoTaskFlowerImpl$countDownCallback$1 callback, C832440WeN layoutParamsProvider) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(layoutParamsProvider, "layoutParamsProvider");
        this.a = C832370WeG.LIZ("flo_man");
        this.b = callback;
        this.c = new C832360WeF(AppContextManager.INSTANCE.getApplicationContext());
        this.e = new C832420WeL();
        final ?? r1 = new AbstractC503910Jik() { // from class: X.0WeK
            @Override // X.InterfaceC503900Jij
            public final void onClick() {
                boolean z;
                this.LIZ.a.LIZ.log("flower view clicked", null);
                C832400WeJ c832400WeJ = this.LIZ;
                InterfaceC832430WeM interfaceC832430WeM = c832400WeJ.b;
                IFlowerCountDownManager$TaskState iFlowerCountDownManager$TaskState = c832400WeJ.e.LIZIZ;
                IFlowerCountDownManager$TaskState iFlowerCountDownManager$TaskState2 = IFlowerCountDownManager$TaskState.FINISH;
                if (iFlowerCountDownManager$TaskState == iFlowerCountDownManager$TaskState2) {
                    z = true;
                } else {
                    z = false;
                }
                interfaceC832430WeM.LIZ(z);
                C832420WeL c832420WeL = this.LIZ.e;
                if (c832420WeL.LIZIZ == iFlowerCountDownManager$TaskState2) {
                    c832420WeL.LIZ(IFlowerCountDownManager$TaskAction.RECEIVE_REWARD);
                }
            }
        };
        new Object(r1) { // from class: X.0Jii
            public long LIZ;
            public String LIZIZ;
            public String LIZJ;
            public String LIZLLL;
            public String LJ;
            public final Integer LJFF;
            public String LJI;
            public String LJII;
            public int LJIIIIZZ;
            public String LJIIIZ;
            public final int LJIIJ;
            public final InterfaceC503900Jij LJIIJJI;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C503890Jii)) {
                    return false;
                }
                C503890Jii c503890Jii = (C503890Jii) obj;
                return this.LIZ == c503890Jii.LIZ && Intrinsics.areEqual(this.LIZIZ, c503890Jii.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c503890Jii.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c503890Jii.LIZLLL) && Intrinsics.areEqual(this.LJ, c503890Jii.LJ) && Intrinsics.areEqual(this.LJFF, c503890Jii.LJFF) && Intrinsics.areEqual(this.LJI, c503890Jii.LJI) && Intrinsics.areEqual(this.LJII, c503890Jii.LJII) && this.LJIIIIZZ == c503890Jii.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c503890Jii.LJIIIZ) && this.LJIIJ == c503890Jii.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c503890Jii.LJIIJJI);
            }

            public final int hashCode() {
                long j = this.LIZ;
                int iHashCode = ((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
                Integer num = this.LJFF;
                return ((((((((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ) * 31) + this.LJIIJJI.hashCode();
            }

            public final String toString() {
                return "FlowerTimeCountdownParams(countTime=" + this.LIZ + ", countTimeText=" + this.LIZIZ + ", countFinishText=" + this.LIZJ + ", timingImage=" + this.LIZLLL + ", completeImage=" + this.LJ + ", timingRes=" + this.LJFF + ", textColor=" + this.LJI + ", capsuleColor=" + this.LJII + ", capsuleBorderWidth=" + this.LJIIIIZZ + ", capsuleBorderColor=" + this.LJIIIZ + ", extraPaddingStart=" + this.LJIIJ + ", callback=" + this.LJIIJJI + ')';
            }

            {
                Intrinsics.checkNotNullParameter(r1, "callback");
                this.LIZ = 0L;
                this.LIZIZ = "还有%s秒";
                this.LIZJ = "";
                this.LIZLLL = "";
                this.LJ = "";
                this.LJFF = null;
                this.LJI = "";
                this.LJII = "";
                this.LJIIIIZZ = 0;
                this.LJIIIZ = "";
                this.LJIIJ = 0;
                this.LJIIJJI = r1;
            }
        };
        AccountProxyService.userService().addUserChangeListener(this);
    }
}
