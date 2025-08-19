package X;

import Y.ACListenerS58S0100000_21;
import android.animation.AnimatorSet;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.model.AvatarSize;
import com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.model.LiveStatus;
import com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.view.SearchLiveCircleView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.functions.Consumer;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XoA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863990XoA extends AbstractC870630Xys<SearchCardParams, C863150Xmo> {
    public FrameLayout d;
    public AvatarImageView e;
    public FrameLayout f;
    public CircleImageView g;
    public SearchLiveCircleView h;
    public ImageView i;
    public View j;
    public View k;
    public C10776043f l;

    /* renamed from: m, reason: collision with root package name */
    public C879060YTt f2457m;
    public C864000XoB n;
    public float o;
    public final ACListenerS58S0100000_21 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C863990XoA(InterfaceC864550Xp4<SearchCardParams, C863150Xmo> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.o = AvatarSize.SIZE_40.getSize();
        this.p = new ACListenerS58S0100000_21(this, 30);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01f3  */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.043f, com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify] */
    @Override // X.AbstractC870630Xys
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(X.C863150Xmo r10) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C863990XoA.T(java.lang.Object):void");
    }

    /* JADX WARN: Type inference failed for: r0v42, types: [X.0XoB] */
    public final void V(final C863970Xo8 avatarStyle, final C864010XoC c864010XoC) {
        C879060YTt c879060YTt;
        C868440XvL c868440XvLLIZ;
        if (c864010XoC.LIZLLL != null) {
            if (this.f2457m == null && (this.e != null || this.h != null)) {
                boolean z = c864010XoC.LIZJ;
                FrameLayout frameLayout = this.f;
                Intrinsics.checkNotNull(frameLayout);
                CircleImageView circleImageView = this.g;
                SearchLiveCircleView searchLiveCircleView = this.h;
                Intrinsics.checkNotNull(searchLiveCircleView);
                this.f2457m = new C879060YTt(z, frameLayout, circleImageView, searchLiveCircleView);
            }
            if (this.n == null) {
                this.n = new Consumer() { // from class: X.0XoB
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        boolean z2;
                        if (TextUtils.equals(c864010XoC.LIZLLL.LIZ, String.valueOf(((C787460Uo1) obj).LIZ))) {
                            C864010XoC c864010XoC2 = c864010XoC;
                            if (!c864010XoC2.LIZJ) {
                                C863990XoA c863990XoA = this;
                                C863970Xo8 c863970Xo8 = avatarStyle;
                                C864010XoC c864010XoC3 = c864010XoC;
                                if (!c864010XoC2.LIZLLL.LJFF && C939240aRL.LIZ()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                c863990XoA.V(c863970Xo8, new C864010XoC(c864010XoC3.LIZ, c864010XoC3.LIZIZ, z2, c864010XoC3.LIZLLL));
                            }
                        }
                    }
                };
            }
            if (c864010XoC.LIZJ) {
                if (this.o >= AvatarSize.SIZE_40.getSize()) {
                    View view = this.j;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    View view2 = this.j;
                    if (view2 != null) {
                        view2.setBackgroundResource(R.drawable.__res_0x7f0855b5);
                    }
                    LiveStatus liveStatus = avatarStyle.LIZIZ;
                    if (liveStatus != null) {
                        int i = C864020XoD.LIZ[liveStatus.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                View view3 = this.j;
                                if (view3 != null) {
                                    view3.setBackgroundResource(R.drawable.__res_0x7f0855b5);
                                }
                            } else {
                                View view4 = this.j;
                                if (view4 != null) {
                                    view4.setBackgroundResource(R.drawable.__res_0x7f0855b4);
                                }
                            }
                        } else {
                            View view5 = this.j;
                            if (view5 != null) {
                                view5.setBackgroundResource(R.drawable.__res_0x7f0855b3);
                            }
                        }
                    }
                }
                AvatarImageView avatarImageView = this.e;
                UrlModel urlModel = c864010XoC.LIZ;
                int i2 = (int) this.o;
                FrescoHelper.LJI(avatarImageView, urlModel, i2, i2, "AvatarComponentPresenter");
                AvatarImageView avatarImageView2 = this.e;
                if (avatarImageView2 != null) {
                    avatarImageView2.setContentDescription(getView().getContext().getString(R.string.__res_0x7f1130e4));
                }
                if (C165000dR.LIZ && (c868440XvLLIZ = C860570Xie.LIZ(getQContext().getUiManager())) != null) {
                    c868440XvLLIZ.Yk1(new Runnable() { // from class: X.0Xml
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r2v0, types: [X.07jn, java.lang.Object] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            QLiveData<C1988007jn> qLiveData;
                            C863150Xmo c863150Xmo = (C863150Xmo) this.a.b;
                            if (c863150Xmo == null) {
                                return;
                            }
                            ?? r2 = new Object() { // from class: X.07jn
                                public final boolean LIZ = true;

                                public final Object[] LIZ() {
                                    return new Object[]{Boolean.valueOf(this.LIZ)};
                                }

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (obj instanceof C1988007jn) {
                                        return CheckNpe.checkEqual(((C1988007jn) obj).LIZ(), LIZ());
                                    }
                                    return false;
                                }

                                public final int hashCode() {
                                    return Objects.hash(LIZ());
                                }

                                public final String toString() {
                                    return CheckNpe.toStringFormat("AvatarDisplayEvent:%s", LIZ());
                                }
                            };
                            InterfaceC863030Xmc interfaceC863030Xmc = c863150Xmo.d;
                            if (interfaceC863030Xmc != 0) {
                                interfaceC863030Xmc.LIZ(r2);
                            }
                            C863140Xmn c863140Xmn = (C863140Xmn) this.a.getQContext().vmOfManager(C863140Xmn.class);
                            if (c863140Xmn != null && (qLiveData = c863140Xmn.b) != 0) {
                                qLiveData.postValue(r2);
                            }
                        }
                    });
                }
            }
            C864030XoE c864030XoE = c864010XoC.LIZLLL;
            if (c864030XoE != null && (c879060YTt = this.f2457m) != null) {
                C864000XoB c864000XoB = this.n;
                Intrinsics.checkNotNullParameter(avatarStyle, "avatarStyle");
                c879060YTt.LIZLLL = c864030XoE;
                c879060YTt.LJIIIZ = c864000XoB;
                c879060YTt.LIZJ = c864030XoE.LJ;
                View view6 = c879060YTt.LJ;
                if (view6 != null) {
                    view6.removeOnAttachStateChangeListener(c879060YTt.LJIIL);
                }
                View view7 = c879060YTt.LJ;
                if (view7 != null) {
                    view7.addOnAttachStateChangeListener(c879060YTt.LJIIL);
                }
                if (c879060YTt.LIZJ) {
                    try {
                        SearchLiveCircleView searchLiveCircleView2 = c879060YTt.LJFF;
                        Intrinsics.checkNotNull(searchLiveCircleView2);
                        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(avatarStyle.LJ);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(avatarStyle.LJFF);
                        Paint paint = searchLiveCircleView2.a;
                        if (paint != null) {
                            paint.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                        }
                        Paint paint2 = searchLiveCircleView2.b;
                        if (paint2 != null) {
                            paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                        }
                        Paint paint3 = searchLiveCircleView2.a;
                        if (paint3 != null) {
                            paint3.setShader(null);
                        }
                        Paint paint4 = searchLiveCircleView2.b;
                        if (paint4 != null) {
                            paint4.setShader(null);
                        }
                        searchLiveCircleView2.invalidate();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.com7.he.ava.v.sea95", "bi", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    SearchLiveCircleView searchLiveCircleView3 = c879060YTt.LJFF;
                    Intrinsics.checkNotNull(searchLiveCircleView3);
                    searchLiveCircleView3.postInvalidate();
                    c879060YTt.LIZIZ();
                    View view8 = c879060YTt.LJ;
                    if (view8 != null) {
                        view8.setContentDescription(c864030XoE.LIZLLL);
                        return;
                    }
                    return;
                }
                AnimatorSet animatorSet = c879060YTt.LJIIIIZZ;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    c879060YTt.LIZIZ = false;
                }
                c879060YTt.LIZ(8);
                View view9 = c879060YTt.LJ;
                Intrinsics.checkNotNull(view9);
                view9.setContentDescription(null);
            }
        }
    }
}
