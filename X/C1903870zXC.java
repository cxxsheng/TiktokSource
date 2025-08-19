package X;

import Y.ARunnableS168S0200000_37;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView;
import com.lynx.tasm.utils.UIThreadUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0zXC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903870zXC implements InterfaceC1903800zX5 {
    public final String LIZ;
    public final /* synthetic */ LynxBytedLottieView LIZIZ;

    @Override // X.InterfaceC1903800zX5
    public final void LIZIZ(LottieComposition composition) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        String str = this.LIZ;
        if (str != null) {
            LynxBytedLottieView lynxBytedLottieView = this.LIZIZ;
            if (Intrinsics.areEqual(str, lynxBytedLottieView.lottieUrl)) {
                UIThreadUtils.runOnUiThread(new ARunnableS168S0200000_37(lynxBytedLottieView, composition, 13));
            }
        }
    }

    @Override // X.InterfaceC1903800zX5
    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str = this.LIZ;
        if (str != null) {
            LynxBytedLottieView lynxBytedLottieView = this.LIZIZ;
            if (Intrinsics.areEqual(str, lynxBytedLottieView.lottieUrl) && (!StringsKt__StringsKt.isBlank(msg))) {
                String str2 = lynxBytedLottieView.lottieUrl;
                if (str2 == null) {
                    str2 = "";
                }
                lynxBytedLottieView.handleErrorMsg(msg, str2, 1);
            }
        }
    }

    public C1903870zXC(LynxBytedLottieView lynxBytedLottieView, String str) {
        this.LIZIZ = lynxBytedLottieView;
        this.LIZ = str;
    }
}
