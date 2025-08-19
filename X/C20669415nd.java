package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15nd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20669415nd extends FrameLayout implements InterfaceC20701615sp {
    public final C20669615nf a;
    public final Bitmap b;
    public final Function2<Boolean, String, Unit> c;
    public C20701515so d;
    public View e;
    public ImageView f;
    public ImageView g;

    public final Function2<Boolean, String, Unit> getCallback() {
        return this.c;
    }

    public final ImageView getMQRCodeImageView() {
        return this.g;
    }

    public final View getMRootView() {
        return this.e;
    }

    public final ImageView getMScreenShotImageView() {
        return this.f;
    }

    public final C20669615nf getParam() {
        return this.a;
    }

    public final Bitmap getScreenshotImg() {
        return this.b;
    }

    public final void getQRCode() throws JSONException {
        HashMap map = new HashMap();
        String str = this.a.LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        map.put("sec_uid", str);
        String str3 = this.a.LIZLLL;
        if (str3 == null) {
            str3 = "";
        }
        map.put("goods_meta_params", str3);
        String str4 = this.a.LJI;
        if (str4 != null) {
            str2 = str4;
        }
        map.put("request_additions", str2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("share_action_type", "screenshot");
        jSONObject.put("is_ec_shopping", ProfileManager.VERSION);
        jSONObject.put("shop_id", this.a.LJII);
        map.put("ecom_share_track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C20669615nf c20669615nf = this.a;
        String strLIZ = C20653415l3.LIZ(c20669615nf.LIZ, c20669615nf.LJFF, c20669615nf.LJ, c20669615nf.LIZJ);
        C20701515so c20701515so = this.d;
        if (c20701515so != null) {
            ((C20678615p7) c20701515so.a).LIZIZ(20, 0, strLIZ, C022I.LIZIZ(map));
        }
    }

    public final void setMQRCodeImageView(ImageView imageView) {
        this.g = imageView;
    }

    public final void setMRootView(View view) {
        this.e = view;
    }

    public final void setMScreenShotImageView(ImageView imageView) {
        this.f = imageView;
    }

    @Override // X.InterfaceC20701615sp
    public final void getQRCodeFailed(Exception exc) {
        this.c.invoke(Boolean.FALSE, "");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.goo29", "com_ss_android_ugc_aweme_commerce_sdk_share_GoodQRCodeScreenshotShareHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC20701615sp
    public final void onGetQRCodeInfoSuccess(QRCodeInfo qRCodeInfo) {
        UrlModel urlModelLJJLJ;
        String next;
        BaseDataSubscriber<CloseableReference<CloseableImage>> baseDataSubscriber = new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.15ne
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                this.LIZ.getCallback().invoke(Boolean.FALSE, "");
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                CloseableReference<CloseableImage> result;
                CloseableBitmap closeableBitmap;
                Bitmap underlyingBitmap = null;
                if (dataSource != null && (result = dataSource.getResult()) != null && (result.get() instanceof CloseableBitmap)) {
                    CloseableImage closeableImage = result.get();
                    if ((closeableImage instanceof CloseableBitmap) && (closeableBitmap = (CloseableBitmap) closeableImage) != null) {
                        underlyingBitmap = closeableBitmap.getUnderlyingBitmap();
                    }
                }
                String str = "";
                if (underlyingBitmap == null) {
                    this.LIZ.getCallback().invoke(Boolean.FALSE, "");
                    return;
                }
                C20669415nd c20669415nd = this.LIZ;
                ImageView imageView = c20669415nd.g;
                if (imageView != null) {
                    imageView.setImageBitmap(underlyingBitmap);
                }
                View view = c20669415nd.e;
                if (view != null) {
                    try {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        canvas.drawColor(-1);
                        view.draw(canvas);
                        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
                        UGPermissionsCert.LIZ.getClass();
                        String strLJJIJ = iShareUtilServiceLJJJLIIL.LJJIJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "screen_shot", UGPermissionsCert.LJIL);
                        if (strLJJIJ != null) {
                            str = strLJJIJ;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.goo29", "con1vtbit", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                if (StringUtilKt.isNotNullOrEmpty(str)) {
                    c20669415nd.c.invoke(Boolean.TRUE, str);
                } else {
                    c20669415nd.c.invoke(Boolean.FALSE, str);
                }
            }
        };
        if (qRCodeInfo != null && (urlModelLJJLJ = qRCodeInfo.LJJLJ()) != null) {
            List<String> urlList = urlModelLJJLJ.getUrlList();
            if (urlList != null) {
                Iterator<String> it = urlList.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    Intrinsics.checkNotNull(next);
                    if (next.length() != 0) {
                        break;
                    }
                }
                next = null;
            } else {
                next = null;
            }
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(next));
            imageRequestBuilderNewBuilderWithSource.setProgressiveRenderingEnabled(true);
            Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), null).subscribe(baseDataSubscriber, CallerThreadExecutor.getInstance());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    public C20669415nd(Context context, C20669615nf param, Bitmap screenshotImg, Function2<? super Boolean, ? super String, Unit> callback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(screenshotImg, "screenshotImg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = param;
        this.b = screenshotImg;
        this.c = callback;
        FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d07a4, this);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wye);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lml);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_s);
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setImageBitmap(screenshotImg);
        }
        this.d = new C20701515so(new C20678615p7(), this);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
