package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyPanel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393340mFl implements InterfaceC1392850mEy {
    public final InterfaceC1393240mFb LIZ;
    public final C1393160mFT LIZIZ;
    public final C1393100mFN LIZJ;

    public C1393340mFl(InterfaceC1393240mFb source, C1393160mFT c1393160mFT, Function1<? super C1393100mFN, Unit> configBuilder) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(configBuilder, "configBuilder");
        this.LIZ = source;
        this.LIZIZ = c1393160mFT;
        C1393100mFN c1393100mFN = new C1393100mFN();
        this.LIZJ = c1393100mFN;
        configBuilder.invoke(c1393100mFN);
    }

    @Override // X.InterfaceC1392850mEy
    public final InterfaceC1392830mEw LIZ(Context context, ViewGroup container, InterfaceC1393770mGS listener, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1393570mG8 c1393570mG8 = new C1393570mG8(context, container, this.LIZ);
        c1393570mG8.LJFF = this.LIZIZ;
        C1393100mFN c1393100mFN = this.LIZJ;
        c1393100mFN.LIZIZ = z;
        c1393570mG8.LIZLLL = c1393100mFN;
        c1393570mG8.LJ = listener;
        InternalBeautyPanel internalBeautyPanel = new InternalBeautyPanel(c1393570mG8.LIZ, c1393570mG8.LIZIZ, c1393570mG8.LIZJ, c1393570mG8.LIZLLL);
        internalBeautyPanel.setContainer(c1393570mG8.LIZIZ);
        internalBeautyPanel.o = c1393570mG8.LJ;
        C1393120mFP c1393120mFP = internalBeautyPanel.e;
        C1393760mGR c1393760mGR = null;
        if (c1393120mFP == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listBusiness");
            c1393120mFP = null;
        }
        c1393120mFP.LIZJ = internalBeautyPanel.o;
        internalBeautyPanel.LIZIZ().LIZIZ = internalBeautyPanel.o;
        C1393230mFa c1393230mFa = internalBeautyPanel.i;
        if (c1393230mFa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBarBusiness");
            c1393230mFa = null;
        }
        c1393230mFa.LIZIZ = internalBeautyPanel.o;
        C1393760mGR c1393760mGR2 = internalBeautyPanel.f13065m;
        if (c1393760mGR2 != null) {
            c1393760mGR = c1393760mGR2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("enableViewBusiness");
        }
        c1393760mGR.LIZIZ = internalBeautyPanel.o;
        internalBeautyPanel.q.LIZ = c1393570mG8.LJFF;
        return internalBeautyPanel;
    }
}
