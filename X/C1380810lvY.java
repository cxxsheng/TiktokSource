package X;

import Y.AActionS590S0100000_29;
import Y.AConsumerS116S0100000_29;
import com.GlobalProxyLancet;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0100010_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lvY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380810lvY {
    public static void LIZ(Function1 progressCallback, final Function0 onTimeExceed) {
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        Intrinsics.checkNotNullParameter(onTimeExceed, "onTimeExceed");
        Intrinsics.checkNotNullExpressionValue(Observable.interval(16L, TimeUnit.MILLISECONDS).take(20L).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS0S0100010_4(progressCallback, 5.0d, 2), 152), new AConsumerS116S0100000_29((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.ui.MockProgressKt$mockProgress$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                onTimeExceed.invoke();
                return Unit.INSTANCE;
            }
        }, 152), new AActionS590S0100000_29(onTimeExceed, 4)), "subscribe(...)");
    }
}
