package X;

import Y.AObjectS166S0100000_29;
import Y.AObjectS181S0100000_44;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18hJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21394618hJ extends BaseAdFeedComponent {
    public C21395318hQ A;
    public InterfaceC21394818hL B;
    public View C;
    public final AObjectS166S0100000_29 D;
    public final AObjectS181S0100000_44 E;
    public final AObjectS166S0100000_29 F;

    public abstract C21396218hZ LJJLIIIJJIZ();

    public void LJJLIIIJLLLLLLLZ() {
    }

    public abstract void LJJLIIJ(C21394918hM c21394918hM);

    public abstract void LJJLIL();

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        LJJLJ();
        InterfaceC21394818hL interfaceC21394818hL = this.B;
        if (interfaceC21394818hL != null) {
            interfaceC21394818hL.release();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJLI() {
        QArchLiveData<Object> qArchLiveData;
        super.LJJJJLI();
        LJJLJLI(false);
        C21395318hQ c21395318hQ = this.A;
        if (c21395318hQ != null && (qArchLiveData = c21395318hQ.b) != null) {
            qArchLiveData.setValue(null);
        }
    }

    public void LJJLJ() {
        C21395318hQ c21395318hQ = this.A;
        if (c21395318hQ != null) {
            c21395318hQ.g.removeObserver(this.D);
            c21395318hQ.i.removeObserver(this.E);
            c21395318hQ.j.removeObserver(this.F);
        }
    }

    public final String LJJLIIIJL() {
        Context context;
        View rootView = this.a.getRootView();
        if (rootView != null && (context = rootView.getContext()) != null) {
            if (CommonAdDataBaseUtils.LJJJ(this.a.getAweme())) {
                String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath();
                Intrinsics.checkNotNull(absolutePath);
                return absolutePath;
            }
            String absolutePath2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath();
            Intrinsics.checkNotNull(absolutePath2);
            return absolutePath2;
        }
        return "";
    }

    public void LJJLIIIJLJLI() {
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        C21395318hQ c21395318hQ = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c21395318hQ = (C21395318hQ) viewModelProviderLIZ.get(C21395318hQ.class);
        }
        this.A = c21395318hQ;
        if (c21395318hQ != null) {
            c21395318hQ.g.observe(fragment, this.D);
            c21395318hQ.i.observe(fragment, this.E);
            c21395318hQ.j.observe(fragment, this.F);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            r3 = this;
            super.LJJIJLIJ()
            X.18hZ r2 = r3.LJJLIIIJJIZ()
            if (r2 == 0) goto L28
            int r1 = r2.LIZLLL
            r0 = 2
            if (r1 != r0) goto L2c
            com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService$Companion r0 = com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService.LIZ
            r0.getClass()
            kotlin.Lazy<com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService> r0 = com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService.Companion.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService r0 = (com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService) r0
            if (r0 == 0) goto L40
            X.18hL r0 = r0.createMoreTurnaroundsPresenter(r2)
        L21:
            r3.B = r0
            if (r0 == 0) goto L28
            r0.init()
        L28:
            r3.LJJLIIIJLJLI()
            return
        L2c:
            com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService$Companion r0 = com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService.LIZ
            r0.getClass()
            kotlin.Lazy<com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService> r0 = com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService.Companion.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService r0 = (com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService) r0
            if (r0 == 0) goto L40
            X.18hL r0 = r0.createTurnaroundsPresenter(r2)
            goto L21
        L40:
            r0 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC21394618hJ.LJJIJLIJ():void");
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJIZL(int i) {
        LJJLJLI(true);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJIZ(int i) {
        QArchLiveData<Object> qArchLiveData;
        C21395318hQ c21395318hQ = this.A;
        if (c21395318hQ != null && (qArchLiveData = c21395318hQ.b) != null) {
            qArchLiveData.setValue(null);
        }
    }

    public void LJJLJLI(boolean z) {
        QArchLiveData<Boolean> qArchLiveData;
        C21395318hQ c21395318hQ = this.A;
        if (c21395318hQ != null && (qArchLiveData = c21395318hQ.d) != null) {
            qArchLiveData.setValue(Boolean.valueOf(z));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC21394618hJ(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.D = new AObjectS166S0100000_29(this, 34);
        this.E = new AObjectS181S0100000_44(this, 47);
        this.F = new AObjectS166S0100000_29(this, 33);
    }
}
