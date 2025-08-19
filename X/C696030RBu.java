package X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696030RBu implements C0RF4 {
    public final InterfaceC688550Qss LIZ;
    public final InterfaceC687550QrG LIZIZ;
    public final Function0<InterfaceC690940Qwj> LIZJ;
    public final Function0<C0R23> LIZLLL;
    public final Function0<InterfaceC697230RGk> LJ;
    public final int LJFF;
    public final C694510R5y<AbstractC696080RBz> LJI;
    public final Function1<Boolean, Unit> LJII;
    public final HandlerC285110Azi LJIIIIZZ;
    public FilterBean LJIIIZ;

    @Override // X.C0RF4
    public final void LIZ() {
        this.LJI.LJI(new AbstractC696080RBz() { // from class: X.0RC0
        });
    }

    @Override // X.C0RF4
    public final void LIZIZ() {
        this.LJI.LJI(new AbstractC696080RBz() { // from class: X.0RC1
        });
    }

    @Override // X.C0RF4
    public final void LIZLLL(final Effect gameSticker) {
        Intrinsics.checkNotNullParameter(gameSticker, "gameSticker");
        this.LJIIIIZZ.post(new Runnable() { // from class: X.0RBv
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                FilterBean filterBean;
                C692300Qyv c692300QyvLu;
                InterfaceC690940Qwj interfaceC690940QwjInvoke;
                FrameLayout frameLayoutSJ;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                this.a.LJI.LJI(new AbstractC696080RBz(gameSticker) { // from class: X.0RBx
                    public final Effect LIZ;

                    public final int hashCode() {
                        return Objects.hash(this.LIZ);
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("GameStateEvent$GameEnter:%s", this.LIZ);
                    }

                    {
                        Intrinsics.checkNotNullParameter(gameSticker, "gameSticker");
                        this.LIZ = gameSticker;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C696060RBx)) {
                            return false;
                        }
                        return CheckNpe.checkEqual(new Object[]{((C696060RBx) obj).LIZ}, new Object[]{this.LIZ});
                    }
                });
                this.a.LJII.invoke(Boolean.FALSE);
                InterfaceC688550Qss interfaceC688550Qss = this.a.LIZ;
                if (interfaceC688550Qss != null && (frameLayoutSJ = interfaceC688550Qss.sJ()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutSJ, this.a.LJFF)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                this.a.LIZIZ.clearZoom();
                C696030RBu c696030RBu = this.a;
                c696030RBu.getClass();
                boolean z = C0RR2.LIZ;
                if (!z && (interfaceC690940QwjInvoke = c696030RBu.LIZJ.invoke()) != null) {
                    interfaceC690940QwjInvoke.LJLZ(true);
                }
                this.a.LIZIZ.Hi();
                if (!z) {
                    List<String> tags = gameSticker.getTags();
                    if (tags == null) {
                        tags = new ArrayList<>();
                    }
                    InterfaceC690940Qwj interfaceC690940QwjInvoke2 = this.a.LIZJ.invoke();
                    if (interfaceC690940QwjInvoke2 != null) {
                        interfaceC690940QwjInvoke2.LJJZZI(!tags.contains("disable_reshape"));
                    }
                    boolean zContains = tags.contains("disable_smooth");
                    InterfaceC690940Qwj interfaceC690940QwjInvoke3 = this.a.LIZJ.invoke();
                    if (interfaceC690940QwjInvoke3 != null) {
                        interfaceC690940QwjInvoke3.LJJLJ(!zContains);
                    }
                }
                C696030RBu c696030RBu2 = this.a;
                C0R23 c0r23Invoke = c696030RBu2.LIZLLL.invoke();
                if (c0r23Invoke != null && (c692300QyvLu = c0r23Invoke.Lu()) != null) {
                    filterBean = (FilterBean) c692300QyvLu.getValue();
                } else {
                    filterBean = null;
                }
                c696030RBu2.LJIIIZ = filterBean;
                InterfaceC697230RGk interfaceC697230RGkInvoke = this.a.LJ.invoke();
                if (interfaceC697230RGkInvoke != null) {
                    interfaceC697230RGkInvoke.Jc("", false);
                }
            }
        });
    }

    @Override // X.C0RF4
    public final void LIZJ(final Effect gameSticker) {
        C0RBT c0rbtDe;
        Intrinsics.checkNotNullParameter(gameSticker, "gameSticker");
        this.LJI.LJI(new AbstractC696080RBz(gameSticker) { // from class: X.0RBy
            public final Effect LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("GameStateEvent$GameReset:%s", this.LIZ);
            }

            {
                Intrinsics.checkNotNullParameter(gameSticker, "gameSticker");
                this.LIZ = gameSticker;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C696070RBy)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C696070RBy) obj).LIZ}, new Object[]{this.LIZ});
            }
        });
        InterfaceC697230RGk interfaceC697230RGkInvoke = this.LJ.invoke();
        if (interfaceC697230RGkInvoke != null && (c0rbtDe = interfaceC697230RGkInvoke.De()) != null) {
            c0rbtDe.LIZJ(gameSticker, true);
        }
    }

    @Override // X.C0RF4
    public final void LJ(final Effect gameSticker) {
        InterfaceC690940Qwj interfaceC690940QwjInvoke;
        C0R23 c0r23Invoke;
        FrameLayout frameLayoutSJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(gameSticker, "gameSticker");
        this.LJI.LJI(new AbstractC696080RBz(gameSticker) { // from class: X.0RBw
            public final Effect LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("GameStateEvent$GameEnd:%s", this.LIZ);
            }

            {
                Intrinsics.checkNotNullParameter(gameSticker, "gameSticker");
                this.LIZ = gameSticker;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C696050RBw)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C696050RBw) obj).LIZ}, new Object[]{this.LIZ});
            }
        });
        InterfaceC697230RGk interfaceC697230RGkInvoke = this.LJ.invoke();
        if (interfaceC697230RGkInvoke != null && C700060RRh.LJ(interfaceC697230RGkInvoke)) {
            this.LIZIZ.gR(new C704130Rcu(false, false, false));
        } else {
            this.LIZIZ.gR(new C704130Rcu(true, false, false));
        }
        InterfaceC697230RGk interfaceC697230RGkInvoke2 = this.LJ.invoke();
        if (interfaceC697230RGkInvoke2 != null) {
            interfaceC697230RGkInvoke2.Jc("", true);
        }
        this.LJII.invoke(Boolean.TRUE);
        InterfaceC688550Qss interfaceC688550Qss = this.LIZ;
        if (interfaceC688550Qss != null && (frameLayoutSJ = interfaceC688550Qss.sJ()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutSJ, this.LJFF)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        if (C699860RQn.LJIIJJI(gameSticker) && this.LJIIIZ != null && (c0r23Invoke = this.LIZLLL.invoke()) != null) {
            FilterBean filterBean = this.LJIIIZ;
            Intrinsics.checkNotNull(filterBean);
            c0r23Invoke.hY0(filterBean, null, false, false, false);
        }
        if (!C0RR2.LIZ && (interfaceC690940QwjInvoke = this.LIZJ.invoke()) != null) {
            interfaceC690940QwjInvoke.LJLZ(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C696030RBu(FragmentActivity activity, ObjectContainer diContainer, InterfaceC688550Qss interfaceC688550Qss, InterfaceC687550QrG cameraApi, Function0<? extends InterfaceC690940Qwj> beautyApi, Function0<? extends C0R23> filterApiComponent, Function0<? extends InterfaceC697230RGk> stickerApiComponent, ShortVideoContext shortVideoContext, int i, C694510R5y<AbstractC696080RBz> gameStateChange, Function1<? super Boolean, Unit> changeRecordSceneViewVisibility) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        Intrinsics.checkNotNullParameter(filterApiComponent, "filterApiComponent");
        Intrinsics.checkNotNullParameter(stickerApiComponent, "stickerApiComponent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(gameStateChange, "gameStateChange");
        Intrinsics.checkNotNullParameter(changeRecordSceneViewVisibility, "changeRecordSceneViewVisibility");
        this.LIZ = interfaceC688550Qss;
        this.LIZIZ = cameraApi;
        this.LIZJ = beautyApi;
        this.LIZLLL = filterApiComponent;
        this.LJ = stickerApiComponent;
        this.LJFF = i;
        this.LJI = gameStateChange;
        this.LJII = changeRecordSceneViewVisibility;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(C0R66.LJIIIIZZ(diContainer, activity));
        QmiHandler.setName2(handlerC285110Azi, "RecordGameStateChangeListener_<init>_safeHandler");
        this.LJIIIIZZ = handlerC285110Azi;
    }
}
