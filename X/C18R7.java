package X;

import Y.AConsumerS106S0100000_19;
import android.graphics.Bitmap;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.account.business.qrcode.submit.LoginQrCodeSubmitApi;
import com.ss.android.ugc.aweme.account.business.qrcode.submit.LoginQrCodeSubmitExperiment;
import com.ss.android.ugc.aweme.account.business.qrcode.submit.LoginQrCodeSubmitSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import io.reactivex.schedulers.Schedulers;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* renamed from: X.18R7, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18R7 {
    public static final long LIZ = ((C19906612nt) LoginQrCodeSubmitSettings.LIZIZ.getValue()).LIZ() * 1024;

    public static void LIZ(String str, Pair pair, Bitmap bitmap) throws UnsupportedEncodingException {
        if (!((Boolean) LoginQrCodeSubmitExperiment.LIZ.getValue()).booleanValue()) {
            AccountLog.LIZJ("QrCodeSubmitHelper", "experiment disable");
            return;
        }
        if (str != null && str.length() != 0 && bitmap != null && pair != null) {
            String strDecode = URLDecoder.decode(str, "UTF-8");
            if (strDecode != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("decodeUrl: ");
                sb.append(strDecode);
                AccountLog.LIZJ("QrCodeSubmitHelper", StringBuilderCache.release(sb));
                Iterator<String> it = ((C19906612nt) LoginQrCodeSubmitSettings.LIZIZ.getValue()).LIZIZ().iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) strDecode, (CharSequence) it.next(), false, 2, (Object) null)) {
                        AhaUtil.Companion.getClass();
                        byte[] bArrLIZJ = C2293861Ejl.LIZJ(LIZ, bitmap);
                        if (bArrLIZJ == null) {
                            AccountLog.LIZJ("QrCodeSubmitHelper", "compressAndConvertBitmap failed");
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("qrcode image byte size: ");
                        sb2.append(bArrLIZJ.length / 1024);
                        sb2.append(" KB");
                        AccountLog.LIZJ("QrCodeSubmitHelper", StringBuilderCache.release(sb2));
                        MultipartBody.Part partCreateFormData = MultipartBody.Part.createFormData("image_content", "image_content", RequestBody.create(MediaType.parse("image/jpeg"), bArrLIZJ));
                        LoginQrCodeSubmitApi.LIZ.getClass();
                        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(LoginQrCodeSubmitApi.class);
                        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("form-data"), str);
                        Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
                        RequestBody requestBodyCreate2 = RequestBody.create(MediaType.parse("form-data"), String.valueOf(((Number) pair.getFirst()).floatValue()));
                        Intrinsics.checkNotNullExpressionValue(requestBodyCreate2, "create(...)");
                        RequestBody requestBodyCreate3 = RequestBody.create(MediaType.parse("form-data"), String.valueOf(((Number) pair.getSecond()).floatValue()));
                        Intrinsics.checkNotNullExpressionValue(requestBodyCreate3, "create(...)");
                        RequestBody requestBodyCreate4 = RequestBody.create(MediaType.parse("form-data"), String.valueOf(bitmap.getHeight()));
                        Intrinsics.checkNotNullExpressionValue(requestBodyCreate4, "create(...)");
                        RequestBody requestBodyCreate5 = RequestBody.create(MediaType.parse("form-data"), String.valueOf(bitmap.getWidth()));
                        Intrinsics.checkNotNullExpressionValue(requestBodyCreate5, "create(...)");
                        RequestBody requestBodyCreate6 = RequestBody.create(MediaType.parse("form-data"), "JPEG");
                        Intrinsics.checkNotNullExpressionValue(requestBodyCreate6, "create(...)");
                        Intrinsics.checkNotNull(partCreateFormData);
                        ((LoginQrCodeSubmitApi) objCreate).postLoginQrCodeImage(requestBodyCreate, requestBodyCreate2, requestBodyCreate3, requestBodyCreate4, requestBodyCreate5, requestBodyCreate6, partCreateFormData).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS403S0000000_44.get$arr$(29), 87), new AConsumerS106S0100000_19((Function1) AFLambdaS403S0000000_44.get$arr$(30), 87));
                        return;
                    }
                }
            }
            AccountLog.LIZJ("QrCodeSubmitHelper", "next url suffix check failed");
            return;
        }
        AccountLog.LIZJ("QrCodeSubmitHelper", "qrCodeUrl, bitmap or location is null");
    }
}
