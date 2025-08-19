package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.model.user.UploadResult;
import com.bytedance.android.live.browser.api.UploadApi;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.io.File;

/* renamed from: X.0ab2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945250ab2 extends BaseStatefulMethod<C945260ab3, C945270ab4> implements InterfaceC1480980oX7 {
    public C0Q7I a;
    public Fragment b;
    public Disposable c;
    public int d;

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onCustomEmojiPicked(String str, int i) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onCustomPanelPicked(String str, String str2, String str3) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onError(String str) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onVipEmojiTemplatePicked(Drawable drawable, String str) {
    }

    @Override // X.InterfaceC1480980oX7
    public final void onCanceled() {
        C0Q7I c0q7i = this.a;
        if (c0q7i != null) {
            ((C1480900oWz) c0q7i).LIZIZ();
            this.a = null;
        }
        finishWithFailure();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
        ((C1480900oWz) this.a).LIZIZ();
    }

    public C945250ab2(Fragment fragment) {
        this.b = fragment;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C945260ab3 c945260ab3, CallContext callContext) {
        C945260ab3 c945260ab32 = c945260ab3;
        int i = c945260ab32.LJ;
        if (i <= 0) {
            i = UserPublishActiveness.INVALID_VALUE;
        }
        this.d = i;
        C0Q7I c0q7iCreateImagePicker = ((ILiveSDKService) ServiceManager.getService(ILiveSDKService.class)).createImagePicker(null, this.b, "upload_photo_method", c945260ab32.LIZ, c945260ab32.LIZIZ, c945260ab32.LIZJ, c945260ab32.LIZLLL, this, null, null);
        this.a = c0q7iCreateImagePicker;
        if (c0q7iCreateImagePicker != null) {
            ((C1480900oWz) c0q7iCreateImagePicker).LJIJ(-1, false, false);
        }
    }

    @Override // X.InterfaceC1480980oX7
    public final void onPicked(final String str, String str2, IThemeShowArea iThemeShowArea, C0QAJ c0qaj, int i) throws Throwable {
        ((C1480900oWz) this.a).LJIJJ();
        File file = new File(str);
        if (!file.exists()) {
            C0Q7I c0q7i = this.a;
            if (c0q7i != null) {
                ((C1480900oWz) c0q7i).LIZIZ();
                this.a = null;
            }
            finishWithFailure();
            return;
        }
        long length = file.length();
        int i2 = this.d;
        if (length >= i2) {
            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a352, Integer.valueOf((i2 / 1024) / 1024)));
            return;
        }
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("data", new TypedFile("multipart/form-data", file));
        Single<C941030aUE<UploadResult>> singleUpload = ((UploadApi) LiveClient.get().getService(UploadApi.class)).upload(multipartTypedOutput);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        singleUpload.compose(new C945080aal()).subscribe(new SingleObserver<C941030aUE<UploadResult>>() { // from class: X.0ab5
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                this.b.c = disposable;
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                Context context = this.b.b.getContext();
                if (context != null) {
                    ExceptionUtils.handleException(context, th);
                }
                C945250ab2 c945250ab2 = this.b;
                C0Q7I c0q7i2 = c945250ab2.a;
                if (c0q7i2 != null) {
                    ((C1480900oWz) c0q7i2).LIZIZ();
                    c945250ab2.a = null;
                }
                c945250ab2.finishWithFailure();
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C941030aUE<UploadResult> c941030aUE) {
                UploadResult uploadResult = c941030aUE.data;
                String str3 = str;
                uploadResult.LIZIZ = str3;
                C945250ab2 c945250ab2 = this.b;
                C0Q7I c0q7i2 = c945250ab2.a;
                if (c0q7i2 != null) {
                    ((C1480900oWz) c0q7i2).LIZIZ();
                    c945250ab2.a = null;
                }
                String strLIZ = uploadResult.LIZ();
                C1457290nuu.LIZIZ.getClass();
                c945250ab2.finishWithResult(new C945270ab4(strLIZ, C1457290nuu.LIZ(str3)));
            }
        });
    }
}
