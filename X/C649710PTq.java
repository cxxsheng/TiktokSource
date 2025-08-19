package X;

import X.C0PTP;
import X.C649710PTq;
import X.C652110PbC;
import android.content.Context;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer.KtvComponentCountDownView;
import com.bytedance.component.lyric.LyricComponentImplManager;
import com.bytedance.component.lyric.ViewPainter;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.memoryx.StringBuilderCache;
import defpackage.KaraokeLyricTimer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649710PTq {
    public final ViewGroup LIZ;
    public final KtvComponentCountDownView LIZIZ;
    public final C0PTZ LIZJ;
    public final Function1<? super Long, Unit> LIZLLL;
    public C648400POp LJ;
    public final KaraokeLyricTimer LJFF;
    public final C0PYR LJI;
    public final Function1<? super Long, Unit> LJII;
    public final MutableLiveData<String[]> LJIIIIZZ;

    static {
        ((Number) KtvSettingHelper.LJJIL.getValue()).longValue();
    }

    public C649710PTq(ConstraintLayout lyricContainer, KtvComponentCountDownView countDownView, ViewPainter viewPainter, C0PTN c0ptn, Function1 function1) {
        Intrinsics.checkNotNullParameter(lyricContainer, "lyricContainer");
        Intrinsics.checkNotNullParameter(countDownView, "countDownView");
        Intrinsics.checkNotNullParameter(viewPainter, "viewPainter");
        this.LIZ = lyricContainer;
        this.LIZIZ = countDownView;
        this.LIZJ = c0ptn;
        this.LIZLLL = function1;
        C649740PTt c649740PTt = new C649740PTt();
        LyricsDisplayConfig lyricsDisplayConfig = new LyricsDisplayConfig();
        lyricsDisplayConfig.LIZ();
        c649740PTt.LIZ = lyricsDisplayConfig;
        c649740PTt.LIZIZ = viewPainter;
        Context context = viewPainter.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LyricComponentImplManager lyricComponentImplManagerLIZ = c649740PTt.LIZ(context);
        this.LJI = lyricComponentImplManagerLIZ;
        MutableLiveData<String[]> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(null);
        this.LJIIIIZZ = mutableLiveData;
        ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 413);
        this.LJII = aLambdaS899S0100000_15;
        this.LJFF = new KaraokeLyricTimer(aLambdaS899S0100000_15);
        lyricComponentImplManagerLIZ.LJFF = new C0PYW() { // from class: com.bytedance.android.livesdk.ktvimpl.base.component.lyric.KaraokeLyricPresenter$2
            @Override // X.C0PYW
            public final C652110PbC LIZ(final String url, final String savePath, final String fileName, final LyricsDisplayConfig config) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                Intrinsics.checkNotNullParameter(config, "config");
                final C649710PTq c649710PTq = this.LIZ;
                return new C652110PbC(url, savePath, fileName, config) { // from class: com.bytedance.android.livesdk.ktvimpl.base.component.lyric.KaraokeLyricPresenter$2$initRequest$1
                    @Override // X.C652110PbC
                    public final void LIZLLL(C652110PbC request) {
                        Intrinsics.checkNotNullParameter(request, "request");
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS540S0200000_15(request, c649710PTq, 43));
                    }

                    @Override // X.C652110PbC, X.InterfaceC650870PYc
                    public final void LJIIIZ(C652110PbC request) {
                        Intrinsics.checkNotNullParameter(request, "request");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onParseSuccess, request = ");
                        sb.append(request);
                        C0PTP.LIZ("KaraokeLyricPresenter", StringBuilderCache.release(sb));
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(c649710PTq, 270));
                    }

                    @Override // X.C652110PbC, X.InterfaceC650870PYc
                    public final void LJII(C652110PbC request, String errorMsg) {
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onParseFail, errorMsg = ");
                        sb.append(errorMsg);
                        sb.append(", request = ");
                        sb.append(request);
                        C0PTP.LIZ("KaraokeLyricPresenter", StringBuilderCache.release(sb));
                    }
                };
            }
        };
    }
}
