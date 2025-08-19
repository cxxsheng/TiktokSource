package X;

import Y.ACListenerS63S0100000_26;
import Y.AContinuationS2S0100200_26;
import Y.AUListenerS197S0100000_12;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.SpinnerProgressDrawable;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.component.ui.api.SearchApi;
import com.ss.android.ugc.aweme.search.component.ui.api.SearchImageUploadApi;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiModuleShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.state.ImageUploadStatus;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hGK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201490hGK extends BaseAiInputPresenter {
    public FrameLayout i;
    public ImageView j;
    public View k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f3058m;
    public C0ZJD<C1201480hGJ> n;
    public C1201480hGJ o;
    public Bitmap p;

    public final void c0() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<ImageUploadStatus> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        this.o = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1201500hGL c1201500hGLW = W();
        if (c1201500hGLW != null && (mutableLiveData3 = c1201500hGLW.d) != null) {
            mutableLiveData3.setValue(Boolean.FALSE);
        }
        C1201500hGL c1201500hGLW2 = W();
        if (c1201500hGLW2 != null && (mutableLiveData2 = c1201500hGLW2.c) != null) {
            mutableLiveData2.setValue(ImageUploadStatus.UPLOADING);
        }
        if (!NetworkUtils.isNetworkAvailable(QPresenterKt.getActivity(this))) {
            C1201500hGL c1201500hGLW3 = W();
            if (c1201500hGLW3 != null && (mutableLiveData = c1201500hGLW3.d) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        ImageView imageView = this.f3058m;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        SpinnerProgressDrawable spinnerProgressDrawable = new SpinnerProgressDrawable();
        ImageView imageView2 = this.f3058m;
        if (imageView2 != null) {
            imageView2.setImageDrawable(spinnerProgressDrawable);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 90);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS197S0100000_12(spinnerProgressDrawable, 6));
        valueAnimatorOfInt.setDuration(1000L);
        valueAnimatorOfInt.start();
        this.n = new C0ZJD<>();
        Bitmap bitmap = this.p;
        if (bitmap != null && (!bitmap.isRecycled())) {
            ((SearchImageUploadApi) ((IRetrofit) SearchApi.LIZ.getValue()).create(SearchImageUploadApi.class)).uploadImage(new TypedByteArray("image/jpeg", C1218180hhF.LIZJ(95, bitmap), "image"), bitmap.getWidth(), bitmap.getHeight()).continueWithTask(this.n).continueWithTask(new AContinuationS2S0100200_26(this, jCurrentTimeMillis, System.currentTimeMillis(), 1), Task.UI_THREAD_EXECUTOR);
        }
    }

    public final void b0(String str) {
        String str2 = null;
        DuxToastV2.INSTANCE.LJFF(QPresenterKt.getActivity(this), new DuxToastContent.DuxToastTextContent(str), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        SearchAiModuleShowEvent searchAiModuleShowEvent = new SearchAiModuleShowEvent();
        C1202670hIE c1202670hIEX = X();
        String str3 = null;
        if (c1202670hIEX != null) {
            str2 = c1202670hIEX.b;
        }
        searchAiModuleShowEvent.LJJIJIIJI(str2);
        searchAiModuleShowEvent.LJJI("module_name", "toast");
        Intrinsics.checkNotNull(searchAiModuleShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiModuleEvent");
        C1202670hIE c1202670hIEX2 = X();
        if (c1202670hIEX2 != null) {
            str3 = c1202670hIEX2.e;
        }
        searchAiModuleShowEvent.LJJI("page_name", str3);
        Intrinsics.checkNotNull(searchAiModuleShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiModuleEvent");
        searchAiModuleShowEvent.LJJI("toast_content", str);
        searchAiModuleShowEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ImageView imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView2;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Bitmap> nextLiveData2;
        NextLiveData<Function1<Boolean, Unit>> nextLiveData3;
        NextLiveData<Unit> nextLiveData4;
        NextLiveData<Unit> nextLiveData5;
        MutableLiveData<Boolean> mutableLiveData;
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lxs);
        this.i = frameLayout;
        ImageView imageView3 = null;
        if (frameLayout != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._d_res_0x7f0a0655);
        } else {
            imageView = null;
        }
        this.j = imageView;
        FrameLayout frameLayout2 = this.i;
        if (frameLayout2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id._e_res_0x7f0a0656);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout frameLayout3 = this.i;
        if (frameLayout3 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id._f_res_0x7f0a0657);
        } else {
            imageView2 = null;
        }
        this.l = imageView2;
        FrameLayout frameLayout4 = this.i;
        if (frameLayout4 != null) {
            imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id._g_res_0x7f0a0658);
        }
        this.f3058m = imageView3;
        View view = this.k;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS63S0100000_26(this, 52));
        }
        C1201500hGL c1201500hGLW = W();
        if (c1201500hGLW != null && (mutableLiveData = c1201500hGLW.d) != null) {
            mutableLiveData.observe(QPresenterKt.getActivity(this), new C0K2N(new ALambdaS910S0100000_26(this, 471)));
        }
        C1201500hGL c1201500hGLW2 = W();
        if (c1201500hGLW2 != null && (nextLiveData5 = c1201500hGLW2.e) != null) {
            nextLiveData5.observe(QPresenterKt.getActivity(this), new C0K2N(new ALambdaS910S0100000_26(this, 472)));
        }
        C1201500hGL c1201500hGLW3 = W();
        if (c1201500hGLW3 != null && (nextLiveData4 = c1201500hGLW3.f) != null) {
            nextLiveData4.observe(getQContext().lifecycleOwner(), new C0K2N(new ALambdaS910S0100000_26(this, 473)));
        }
        C1201500hGL c1201500hGLW4 = W();
        if (c1201500hGLW4 != null && (nextLiveData3 = c1201500hGLW4.g) != null) {
            nextLiveData3.observe(getQContext().lifecycleOwner(), new C0K2N(new ALambdaS910S0100000_26(this, 474)));
        }
        C1201500hGL c1201500hGLW5 = W();
        if (c1201500hGLW5 != null && (nextLiveData2 = c1201500hGLW5.h) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C0K2N(new ALambdaS910S0100000_26(this, 475)));
        }
        C1201820hGr c1201820hGrA0 = a0();
        if (c1201820hGrA0 != null && (nextLiveData = c1201820hGrA0.a) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C0K2N(new ALambdaS910S0100000_26(this, 476)));
        }
    }
}
