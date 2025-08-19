package com.bytedance.android.live.ai.impl.recognition.vision.reporter;

import X.C01H2;
import X.C04YG;
import X.C1288280jWJ;
import X.C2069607wx;
import X.C910250Zga;
import X.C913430Zli;
import X.C913440Zlj;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC910260Zgb;
import X.InterfaceC913470Zlm;
import Y.AActionS412S0200000_22;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import android.graphics.Bitmap;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.crypto.NoSuchPaddingException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS125S0101000_22;
import kotlin.jvm.internal.ALambdaS21S1101000_22;
import kotlin.jvm.internal.ALambdaS72S0201000_22;
import kotlin.jvm.internal.ALambdaS9S2400000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: classes16.dex */
public final class ImageFeatureReporter {
    public final String LIZ = "CV-Reporter";
    public final String LIZIZ = "https://webcast.amemv.com/webcast/review/client_ai/upload_feature";
    public final String LIZJ = "https://webcast.amemv.com/webcast/review/upload/";
    public final CompositeDisposable LIZLLL = new CompositeDisposable();
    public InterfaceC913470Zlm LJ;

    public static int LIZ() {
        UUID uuidRandomUUID = UUID.randomUUID();
        return (int) (uuidRandomUUID.getMostSignificantBits() ^ uuidRandomUUID.getLeastSignificantBits());
    }

    public final Observable<C910250Zga> LJFF(C913430Zli c913430Zli) {
        return ((IImageFeatureApi) LiveClient.get().getService(IImageFeatureApi.class)).uploadImageFeature(this.LIZIZ, c913430Zli);
    }

    public final Observable LIZLLL(Bitmap bitmap, String str) {
        String str2;
        if (Intrinsics.areEqual(str, "porn_live_demo")) {
            str2 = "client_ai_screen";
        } else if (Intrinsics.areEqual(str, "live_qr_code")) {
            str2 = "client_qr_code";
        } else {
            str2 = "";
        }
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("text/plain"), str2);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        MultipartBody.Part partCreateFormData = MultipartBody.Part.createFormData("data", "image.jpg", RequestBody.create(MediaType.parse("image/jpeg"), byteArray));
        IImageFeatureApi iImageFeatureApi = (IImageFeatureApi) LiveClient.get().getService(IImageFeatureApi.class);
        String str3 = this.LIZJ;
        Intrinsics.checkNotNull(requestBodyCreate);
        Intrinsics.checkNotNull(partCreateFormData);
        Observable<C913440Zlj> observableObserveOn = iImageFeatureApi.uploadBitmap(str3, requestBodyCreate, partCreateFormData).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, io.reactivex.disposables.Disposable, java.lang.Object] */
    public final void LJ(final int i, Bitmap bitmap, Function2<? super Integer, ? super String, Unit> onSuccess, final Function2<? super Integer, ? super Throwable, Unit> onFailure) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Subscribe = LIZLLL(bitmap, "porn_live_demo").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS412S0200000_22(objectRef, this, 1)).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS72S0201000_22((Function2) onSuccess, (Function2<? super Integer, ? super String, Unit>) i, (int) onFailure, (Function2<? super Integer, ? super Throwable, Unit>) 1), 1), new AConsumerS109S0100000_22((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.ai.impl.recognition.vision.reporter.ImageFeatureReporter$uploadImageAndLogEvent$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function2<Integer, Throwable, Unit> function2 = onFailure;
                Integer numValueOf = Integer.valueOf(i);
                Intrinsics.checkNotNull(th2);
                function2.invoke(numValueOf, th2);
                return Unit.INSTANCE;
            }
        }, 1));
        Intrinsics.checkNotNullExpressionValue(Subscribe, "subscribe(...)");
        objectRef.element = Subscribe;
        this.LIZLLL.add(Subscribe);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, io.reactivex.disposables.Disposable, java.lang.Object] */
    public final void LIZJ(int i, List<C2069607wx> ocrResults, String packageId, InterfaceC910260Zgb callback) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        long roomId;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(ocrResults, "ocrResults");
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap();
        map.put("ocr_result", ocrResults);
        map.put("timestamp_ms", Long.valueOf(System.currentTimeMillis()));
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), map);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        String imageFeature = C1288280jWJ.LIZ(json);
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        long streamId = -1;
        if (value != null) {
            roomId = value.getRoomId();
            streamId = value.getStreamId();
        } else {
            roomId = -1;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        int iLIZ = LIZ();
        Intrinsics.checkNotNullParameter(imageFeature, "imageFeature");
        C913430Zli c913430Zli = new C913430Zli(1002, iLIZ, imageFeature, 1, streamId, roomId, currentUserIdStr, packageId, CollectionsKt__CollectionsJVMKt.listOf(1002), null, 101);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Subscribe = LJFF(c913430Zli).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS412S0200000_22(objectRef, this, 0)).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS125S0101000_22(callback, i, 1), 1), new AConsumerS109S0100000_22((Function1) new ALambdaS125S0101000_22(callback, i, 2), 1));
        Intrinsics.checkNotNullExpressionValue(Subscribe, "subscribe(...)");
        objectRef.element = Subscribe;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, io.reactivex.disposables.Disposable, java.lang.Object] */
    public final void LIZIZ(final String str, final int i, final Bitmap bitmap, Double d, Map<String, Double> map, String str2, List<C01H2> list) {
        if (!bitmap.isRecycled()) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? Subscribe = LIZLLL(bitmap, str).subscribeOn(Schedulers.io()).flatMap(new AFunctionS455S0100000_22(new ALambdaS9S2400000_22(this, (ImageFeatureReporter) str, (String) d, (Double) map, (Map<String, Double>) str2, (String) list, (List<C01H2>) 0), 0)).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() { // from class: X.0Zll
                @Override // io.reactivex.functions.Action
                public final void run() {
                    InterfaceC913470Zlm interfaceC913470Zlm = this.a.LJ;
                    if (interfaceC913470Zlm != null) {
                        interfaceC913470Zlm.LJIILLIIL(i, str, bitmap);
                    }
                    Disposable disposable = objectRef.element;
                    if (disposable == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("disposable");
                        return;
                    }
                    Disposable disposable2 = disposable;
                    if (disposable2 == null) {
                        return;
                    }
                    this.a.LIZLLL.remove(disposable2);
                }
            }).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS21S1101000_22(this, i, str, 0), 1), new AConsumerS109S0100000_22((Function1) new ALambdaS21S1101000_22(this, i, str, 1), 1));
            Intrinsics.checkNotNullExpressionValue(Subscribe, "subscribe(...)");
            objectRef.element = Subscribe;
            this.LIZLLL.add(Subscribe);
        }
    }
}
