package X;

import Y.AConsumerS116S0100000_29;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.TouchableLayout;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mV2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402810mV2 extends MomentSyncPresenter {
    public TouchableLayout n;
    public View o;
    public float p;

    public C1402810mV2() {
        super(0);
        this.p = 1.0f;
    }

    public final void a0() {
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc != null && (interfaceC1400690mRc instanceof InterfaceC1400620mRV)) {
            TouchableLayout touchableLayout = this.n;
            if (touchableLayout != null) {
                ViewExtensionsKt.LJIIIIZZ(touchableLayout);
                return;
            }
            return;
        }
        TouchableLayout touchableLayout2 = this.n;
        if (touchableLayout2 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(touchableLayout2);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d8 A[PHI: r7
      0x00d8: PHI (r7v1 java.lang.Boolean) = (r7v0 java.lang.Boolean), (r7v3 java.lang.Boolean), (r7v3 java.lang.Boolean) binds: [B:69:0x00d5, B:36:0x0079, B:38:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z() {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1402810mV2.Z():void");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (TouchableLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.rh7);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        C982903m4<InterfaceC1400690mRc> c982903m4Ek0;
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        INowCameraComponentService nowComponentService;
        Observable<IPublishStateChangeEvent> observableObservePublishSuccess;
        Observable<IPublishStateChangeEvent> observableObserveOn;
        Disposable disposableSubscribe;
        MutableLiveData<C1401350mSg> mutableLiveData;
        C982903m4<C1402980mVJ> c982903m4Ki1;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1402880mV9 c1402880mV9 = this.a.LIZ;
        if (c1402880mV9 != null && (c982903m4Ki1 = c1402880mV9.ki1()) != null) {
            c982903m4Ki1.observe(fragment, new C508090JpU(new ALambdaS913S0100000_29(this, 171)), true);
        }
        C1401370mSi c1401370mSiLIZ = C1401330mSe.LIZ(getQContext().activity());
        if (c1401370mSiLIZ != null && (mutableLiveData = c1401370mSiLIZ.b) != null) {
            mutableLiveData.observe(fragment, new C508090JpU(new ALambdaS913S0100000_29(this, 169)));
        }
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) != null && (nowComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowComponentService()) != null) {
            nowComponentService.LIZ();
            MomentPublishManager momentPublishManager = MomentPublishManager.LIZ;
            if (momentPublishManager != null && (observableObservePublishSuccess = momentPublishManager.observePublishSuccess()) != null && (observableObserveOn = observableObservePublishSuccess.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 170), 38), new AConsumerS116S0100000_29((Function1) AFLambdaS365S0000000_12.get$arr$(195), 38))) != null) {
                this.b.add(disposableSubscribe);
            }
        }
        C1402880mV9 c1402880mV92 = this.a.LIZ;
        if (c1402880mV92 != null && (c982903m4Ek0 = c1402880mV92.Ek0()) != null) {
            c982903m4Ek0.observe(fragment, new C508090JpU(new ALambdaS913S0100000_29(this, 168)), true);
        }
    }
}
