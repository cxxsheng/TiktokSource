package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0PZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651320PZv implements InterfaceC651340PZx {
    public Disposable LIZIZ;
    public C651330PZw LIZLLL;
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final InterfaceC651310PZu LIZJ = KSongTuningPanelHelperKt.LJ();

    @Override // X.InterfaceC651340PZx
    public final void onClear() {
        this.LIZ.clear();
        Disposable disposable = this.LIZIZ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.LIZLLL = null;
    }

    public final void LIZJ() {
        long jLJIILL;
        TextView curPlayTime;
        InterfaceC651310PZu interfaceC651310PZu = this.LIZJ;
        long jLIZIZ = 0;
        if (interfaceC651310PZu != null) {
            jLJIILL = interfaceC651310PZu.LJIILL();
        } else {
            jLJIILL = 0;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("mm:ss", Locale.US);
        InterfaceC651310PZu interfaceC651310PZu2 = this.LIZJ;
        if (interfaceC651310PZu2 != null) {
            jLIZIZ = interfaceC651310PZu2.LIZIZ();
        }
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119f1b, simpleDateFormat.format(Long.valueOf(jLJIILL)), simpleDateFormat.format(Long.valueOf(jLIZIZ)));
        SpannableString spannableString = new SpannableString(strLJJIIJ);
        Intrinsics.checkNotNull(strLJJIIJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(KtvOrderSongThemeManager.LIZ(KtvOrderSongThemeManager.LJJI)), 0, StringsKt__StringsKt.indexOf$default((CharSequence) strLJJIIJ, "/", 0, false, 6, (Object) null), 34);
        C651330PZw c651330PZw = this.LIZLLL;
        if (c651330PZw != null && (curPlayTime = c651330PZw.getCurPlayTime()) != null) {
            curPlayTime.setText(spannableString);
        }
    }

    public final void LIZLLL() {
        View pauseRestartImg;
        TextView pauseRestartTv;
        View pauseRestartImg2;
        TextView pauseRestartTv2;
        InterfaceC651310PZu interfaceC651310PZu = this.LIZJ;
        if (interfaceC651310PZu != null && interfaceC651310PZu.LJIIIIZZ()) {
            C651330PZw c651330PZw = this.LIZLLL;
            if (c651330PZw != null && (pauseRestartTv2 = c651330PZw.getPauseRestartTv()) != null) {
                pauseRestartTv2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f13));
            }
            C651330PZw c651330PZw2 = this.LIZLLL;
            if (c651330PZw2 != null && (pauseRestartImg2 = c651330PZw2.getPauseRestartImg()) != null) {
                pauseRestartImg2.setSelected(false);
                return;
            }
            return;
        }
        C651330PZw c651330PZw3 = this.LIZLLL;
        if (c651330PZw3 != null && (pauseRestartTv = c651330PZw3.getPauseRestartTv()) != null) {
            pauseRestartTv.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f12));
        }
        C651330PZw c651330PZw4 = this.LIZLLL;
        if (c651330PZw4 == null || (pauseRestartImg = c651330PZw4.getPauseRestartImg()) == null) {
            return;
        }
        pauseRestartImg.setSelected(true);
    }

    @Override // X.InterfaceC651340PZx
    public final void LIZ(C651330PZw tuningMusicControlContainer) {
        ConstraintLayout pauseRestartContainer;
        ConstraintLayout cutSongContainer;
        ConstraintLayout pauseRestartContainer2;
        ConstraintLayout cutSongContainer2;
        View pauseRestartImg;
        Intrinsics.checkNotNullParameter(tuningMusicControlContainer, "tuningMusicControlContainer");
        this.LIZLLL = tuningMusicControlContainer;
        TextView curPlayTime = tuningMusicControlContainer.getCurPlayTime();
        if (curPlayTime != null) {
            curPlayTime.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B2B2B2"));
        }
        C651330PZw c651330PZw = this.LIZLLL;
        if (c651330PZw != null && (pauseRestartImg = c651330PZw.getPauseRestartImg()) != null) {
            KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJJIFFI, pauseRestartImg);
        }
        if (!C307660Buz.LIZLLL()) {
            C311420C2n.c.getClass();
            if (C648770PQa.LJI() && C648770PQa.LJIIIIZZ() && !KtvUtilsKt.LJIIIZ()) {
                C651330PZw c651330PZw2 = this.LIZLLL;
                if (c651330PZw2 != null && (cutSongContainer2 = c651330PZw2.getCutSongContainer()) != null) {
                    cutSongContainer2.setVisibility(8);
                }
                C651330PZw c651330PZw3 = this.LIZLLL;
                if (c651330PZw3 != null && (pauseRestartContainer2 = c651330PZw3.getPauseRestartContainer()) != null) {
                    pauseRestartContainer2.setVisibility(8);
                    return;
                }
                return;
            }
        }
        C651330PZw c651330PZw4 = this.LIZLLL;
        if (c651330PZw4 != null && (cutSongContainer = c651330PZw4.getCutSongContainer()) != null) {
            cutSongContainer.setVisibility(0);
        }
        C651330PZw c651330PZw5 = this.LIZLLL;
        if (c651330PZw5 == null || (pauseRestartContainer = c651330PZw5.getPauseRestartContainer()) == null) {
            return;
        }
        pauseRestartContainer.setVisibility(0);
    }

    @Override // X.InterfaceC651340PZx
    public final void LIZIZ(C651330PZw tuningMusicControlContainer) {
        Disposable disposableLJII;
        Observable<AbstractC1443570nYm<KtvCoreController>> observableOnValueChanged;
        Disposable disposableSubscribe;
        Button goKtvDialog;
        ConstraintLayout pauseRestartContainer;
        ConstraintLayout cutSongContainer;
        InterfaceC651310PZu interfaceC651310PZu;
        Intrinsics.checkNotNullParameter(tuningMusicControlContainer, "tuningMusicControlContainer");
        InterfaceC651310PZu interfaceC651310PZu2 = this.LIZJ;
        if (interfaceC651310PZu2 != null) {
            interfaceC651310PZu2.LJIILIIL();
        }
        LIZLLL();
        C651330PZw c651330PZw = this.LIZLLL;
        if (c651330PZw != null && (interfaceC651310PZu = this.LIZJ) != null) {
            interfaceC651310PZu.LJIIIZ(c651330PZw, new AObjectS153S0100000_15(this, 131));
        }
        C651330PZw c651330PZw2 = this.LIZLLL;
        if (c651330PZw2 != null && (cutSongContainer = c651330PZw2.getCutSongContainer()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cutSongContainer, new ACListenerS41S0100000_3(this, CameraPositionSearchWaitTime.DEFAULT));
        }
        C651330PZw c651330PZw3 = this.LIZLLL;
        if (c651330PZw3 != null && (pauseRestartContainer = c651330PZw3.getPauseRestartContainer()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(pauseRestartContainer, new ViewOnClickListenerC1235404lh(new ALambdaS899S0100000_15(this, 492), AFLambdaS369S0000000_15.get$arr$(CameraPositionSearchWaitTime.DEFAULT)));
        }
        C651330PZw c651330PZw4 = this.LIZLLL;
        if (c651330PZw4 != null && (goKtvDialog = c651330PZw4.getGoKtvDialog()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(goKtvDialog, new ACListenerS41S0100000_3(this, 201));
        }
        LIZJ();
        KtvContext.L1.getClass();
        InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl1 = C0PWP.LJI().nl1();
        if (interfaceC1162704ZyNl1 != null && (observableOnValueChanged = interfaceC1162704ZyNl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 493), 210))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZ);
        }
        Disposable disposable = this.LIZIZ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        ALogger.d("ttlive_ktv_realTimeChorus_KSongTuningMusicControlOuterCallback", "observePlayProgressEvent");
        InterfaceC651310PZu interfaceC651310PZu3 = this.LIZJ;
        if (interfaceC651310PZu3 != null) {
            disposableLJII = interfaceC651310PZu3.LJII(new AConsumerS102S0100000_15(this, 209));
        } else {
            disposableLJII = null;
        }
        this.LIZIZ = disposableLJII;
    }
}
