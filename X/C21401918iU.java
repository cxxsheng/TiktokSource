package X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentCore;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18iU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21401918iU implements C146D {
    public InterfaceC21402018iV LIZ;
    public final /* synthetic */ AdFeedComponentCore LIZIZ;

    @Override // X.C146D
    public final String LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.C146D
    public final Object LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.C146D
    public final C21615119bm LIZLLL() {
        return this.LIZ.LIZJ();
    }

    @Override // X.C146D
    public final InterfaceC1564960qiZ LJ() {
        return this.LIZ.LJ();
    }

    @Override // X.C146D
    public final Surface LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // X.C146D
    public final int LJII() {
        return this.LIZIZ.LJFF;
    }

    @Override // X.C146D
    public final Aweme getAweme() {
        return this.LIZ.getAweme();
    }

    @Override // X.C146D
    public final String getEventType() {
        return this.LIZ.getEventType();
    }

    @Override // X.C146D
    public final Fragment getFragment() {
        return this.LIZ.getFragment();
    }

    @Override // X.C146D
    public final int getPageType() {
        return this.LIZ.getPageType();
    }

    @Override // X.C146D
    public final View getRootView() {
        return this.LIZ.getRootView();
    }

    @Override // X.C146D
    public final C191X LJIIIZ() {
        return C191S.LIZJ(this.LIZ.getAweme());
    }

    @Override // X.C146D
    public final Context getContext() {
        Context context = this.LIZ.getRootView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // X.C146D
    public final BaseAdFeedComponent LJI(InterfaceC944310aZW componentEnum) {
        Intrinsics.checkNotNullParameter(componentEnum, "componentEnum");
        AdFeedComponentCore adFeedComponentCore = this.LIZIZ;
        adFeedComponentCore.getClass();
        C21401918iU c21401918iU = adFeedComponentCore.LIZJ;
        if (c21401918iU == null || !componentEnum.shouldLoad(c21401918iU)) {
            return null;
        }
        return adFeedComponentCore.LIZLLL.get(componentEnum);
    }

    public C21401918iU(AdFeedComponentCore adFeedComponentCore, InterfaceC21402018iV dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LIZIZ = adFeedComponentCore;
        this.LIZ = dataProvider;
    }

    @Override // X.C146D
    public final Handler LJIIIIZZ(int i, Function1<? super Message, Unit> function1) {
        if (i != 1) {
            if (i != 2) {
                AdFeedComponentCore adFeedComponentCore = this.LIZIZ;
                return LIZJ(function1, adFeedComponentCore.LJIILLIIL, (ArrayList) adFeedComponentCore.LJIILIIL.getValue());
            }
            AdFeedComponentCore adFeedComponentCore2 = this.LIZIZ;
            return LIZJ(function1, adFeedComponentCore2.LJIIZILJ, (ArrayList) adFeedComponentCore2.LJIILJJIL.getValue());
        }
        AdFeedComponentCore adFeedComponentCore3 = this.LIZIZ;
        return LIZJ(function1, adFeedComponentCore3.LJIILL, (ArrayList) adFeedComponentCore3.LJIIL.getValue());
    }

    public final Handler LIZJ(final Function1 function1, TransmitHandler transmitHandler, ArrayList arrayList) {
        if (function1 != null) {
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            final AdFeedComponentCore adFeedComponentCore = this.LIZIZ;
            TransmitHandler transmitHandler2 = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, new Handler.Callback() { // from class: X.0aJV
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    C1673830tYA<Boolean> c1673830tYA;
                    try {
                        StackCarrier.replay(message);
                        Intrinsics.checkNotNullParameter(message, "message");
                        C1673740tY1 c1673740tY1 = adFeedComponentCore.LJII;
                        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.b) != null && Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE)) {
                            function1.invoke(message);
                        }
                        StackCarrier.restore();
                        return true;
                    } catch (Throwable th) {
                        StackCarrier.restore();
                        throw th;
                    }
                }
            });
            QmiHandler.setName2(transmitHandler2, "AdFeedComponentCore$ComponentDataProvider_getHandler_h");
            arrayList.add(transmitHandler2);
            return transmitHandler2;
        }
        return transmitHandler;
    }
}
