package X;

import X.C1FD1;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS1032S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FCz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307301FCz implements C1FD3 {
    public final C1FD8 LIZ;
    public final Context LIZIZ;
    public final C2307291FCy LIZJ;
    public final Function0<Integer> LIZLLL;
    public final UploadPicData LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final Function0<String> LJIIIZ;
    public C1FD0 LJIIJ;
    public final PthreadHandlerThreadV2 LJIIJJI;
    public C1FD1 LJIIL;
    public C1FD4 LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public final List<MediaModel> LJIILLIIL;
    public final Function4<String, String, String, Integer, Unit> LJIIZILJ;
    public final Function3<String, Boolean, String, Unit> LJIJ;

    @Override // X.C1FD3
    public final void LIZ() {
        this.LJIILL = null;
    }

    @Override // X.C1FD3
    public final void clearCache() {
        ((ArrayList) this.LJIILLIIL).clear();
    }

    @Override // X.C1FD3
    public final void LIZIZ() {
        C1FD0 c1fd0 = this.LJIIJ;
        if (c1fd0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workHandler");
            c1fd0 = null;
        }
        c1fd0.sendEmptyMessage(1001);
    }

    @Override // X.C1FD3
    public final void destory() {
        this.LJIIJJI.quitSafely();
        C1FD1 c1fd1 = this.LJIIL;
        if (c1fd1 != null) {
            QmiHandler.removeCallbacksAndMessages2(c1fd1, null);
        }
    }

    public final void LJFF() {
        String strInvoke;
        C1FD4 c1fd4 = this.LJIILIIL;
        if (c1fd4 != null) {
            c1fd4.LIZLLL();
        }
        Function0<String> function0 = this.LJIIIZ;
        if (function0 != null) {
            strInvoke = function0.invoke();
        } else {
            strInvoke = null;
        }
        if (!LJ(strInvoke)) {
            this.LIZ.LIZJ();
        }
    }

    @Override // X.C1FD3
    public final void LIZLLL(List<? extends MediaModel> models) {
        Intrinsics.checkNotNullParameter(models, "models");
    }

    public final boolean LJ(String str) {
        if (str == null || !this.LJII) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/detectAlgorithmConfig.json");
        if (!FileUtils.LIZJ(StringBuilderCache.release(sb))) {
            return false;
        }
        return true;
    }

    @Override // X.C1FD3
    public final void Nh(String stopStickerId) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(stopStickerId, "stopStickerId");
        Function0<String> function0 = this.LJIIIZ;
        if (function0 != null) {
            strInvoke = function0.invoke();
        } else {
            strInvoke = null;
        }
        if (!LJ(strInvoke)) {
            this.LIZ.LIZJ();
        }
        C1FD4 c1fd4 = this.LJIILIIL;
        if (c1fd4 != null) {
            c1fd4.LIZ(stopStickerId);
        }
    }

    @Override // X.C1FD3
    public final void LIZJ(List<? extends MediaModel> imgList, UploadPicData uploadPicData) {
        Intrinsics.checkNotNullParameter(imgList, "imgList");
        Intrinsics.checkNotNullParameter(uploadPicData, "uploadPicData");
        if (!imgList.isEmpty() && !uploadPicData.getAllAlgorithmList().isEmpty()) {
            C1FD0 c1fd0 = null;
            this.LJIILL = null;
            C1FD1 c1fd1 = this.LJIIL;
            if (c1fd1 != null) {
                QmiHandler.removeCallbacksAndMessages2(c1fd1, null);
            }
            C1FD0 c1fd02 = this.LJIIJ;
            if (c1fd02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("workHandler");
                c1fd02 = null;
            }
            QmiHandler.removeCallbacksAndMessages2(c1fd02, null);
            this.LJIILL = ((MediaModel) CollectionsKt___CollectionsKt.last((List) imgList)).getFileLocalUriPath();
            this.LJIILJJIL = uploadPicData.getStickerId();
            Message messageObtain = Message.obtain();
            Bundle bundle = new Bundle();
            ArrayList<String> arrayList = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(imgList, 10));
            Iterator<T> it = imgList.iterator();
            while (it.hasNext()) {
                arrayList.add(((MediaModel) it.next()).getFileLocalUriPath());
            }
            bundle.putStringArrayList("img_list", arrayList);
            bundle.putParcelable("effect_sdk_extra", uploadPicData.getEffectSdkExtra());
            messageObtain.setData(bundle);
            messageObtain.what = 1004;
            C1FD0 c1fd03 = this.LJIIJ;
            if (c1fd03 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("workHandler");
            } else {
                c1fd0 = c1fd03;
            }
            c1fd0.sendMessage(messageObtain);
            return;
        }
        LJFF();
    }

    public C2307301FCz(C1FD8 imageDetector, Context context, C2307291FCy uploadShowPicPerformanceMob, Function0 count, boolean z, boolean z2, boolean z3, Function0 function0, int i) {
        z = (i & 64) != 0 ? false : z;
        z2 = (i & 128) != 0 ? false : z2;
        z3 = (i & 256) != 0 ? false : z3;
        function0 = (i & 512) != 0 ? null : function0;
        Intrinsics.checkNotNullParameter(imageDetector, "imageDetector");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uploadShowPicPerformanceMob, "uploadShowPicPerformanceMob");
        Intrinsics.checkNotNullParameter(count, "count");
        this.LIZ = imageDetector;
        this.LIZIZ = context;
        this.LIZJ = uploadShowPicPerformanceMob;
        this.LIZLLL = count;
        this.LJ = null;
        this.LJFF = false;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = function0;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("pixaloop_work");
        this.LJIIJJI = pthreadHandlerThreadV2;
        this.LJIILLIIL = new ArrayList();
        new Function4<String, String, String, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerManager$resultAction$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3, Boolean bool) {
                String stickerId = str;
                String imagePath = str2;
                String scanAlgorithm = str3;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(stickerId, "stickerId");
                Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                Intrinsics.checkNotNullParameter(scanAlgorithm, "scanAlgorithm");
                Message messageObtain = Message.obtain();
                UploadPicData uploadPicData = new UploadPicData(imagePath, scanAlgorithm, zBooleanValue);
                uploadPicData.setStickerId(stickerId);
                messageObtain.obj = uploadPicData;
                messageObtain.what = 1002;
                C1FD1 c1fd1 = this.this$0.LJIIL;
                if (c1fd1 != null) {
                    c1fd1.sendMessage(messageObtain);
                }
                return Unit.INSTANCE;
            }
        };
        this.LJIIZILJ = new Function4<String, String, String, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerManager$resultActionWithNum$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3, Integer num) {
                Object next;
                String stickerId = str;
                String imagePath = str2;
                String scanAlgorithm = str3;
                int iIntValue = num.intValue();
                Intrinsics.checkNotNullParameter(stickerId, "stickerId");
                Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                Intrinsics.checkNotNullParameter(scanAlgorithm, "scanAlgorithm");
                Message messageObtain = Message.obtain();
                UploadPicData uploadPicData = new UploadPicData(imagePath, scanAlgorithm, iIntValue);
                Iterator it = ((ArrayList) this.this$0.LJIILLIIL).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((MediaModel) next).getFileLocalUriPath(), imagePath)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                MediaModel mediaModel = (MediaModel) next;
                if (mediaModel != null) {
                    uploadPicData.setWidth(mediaModel.getWidth());
                    uploadPicData.setHeight(mediaModel.getHeight());
                }
                uploadPicData.setStickerId(stickerId);
                messageObtain.obj = uploadPicData;
                messageObtain.what = 1002;
                C1FD1 c1fd1 = this.this$0.LJIIL;
                if (c1fd1 != null) {
                    c1fd1.sendMessage(messageObtain);
                }
                return Unit.INSTANCE;
            }
        };
        this.LJIJ = new ALambdaS1032S0100000_50(this, 13);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.1FD0
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:48:0x00fb  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.os.Message r8) {
                /*
                    Method dump skipped, instructions count: 301
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1FD0.LJI(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler, "UploadPicStickerManager_initHandler");
        this.LJIIJ = (C1FD0) transmitHandler;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler2 = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1FD1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i2 = msg.what;
                if (i2 != 1001) {
                    if (i2 == 1002) {
                        Object obj = msg.obj;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData");
                        UploadPicData uploadPicData = (UploadPicData) obj;
                        C2307301FCz c2307301FCz = this.r;
                        String str = c2307301FCz.LJIILJJIL;
                        if (str != null && Intrinsics.areEqual(str, uploadPicData.getStickerId())) {
                            C1FD4 c1fd4 = c2307301FCz.LJIILIIL;
                            if (c1fd4 != null) {
                                c1fd4.LIZIZ(uploadPicData);
                            }
                            if (!TextUtils.isEmpty(uploadPicData.getImgPath()) && Intrinsics.areEqual(uploadPicData.getImgPath(), c2307301FCz.LJIILL)) {
                                c2307301FCz.LJFF();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Object obj2 = msg.obj;
                if (obj2 != null) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.util.ArrayList<com.ss.android.ugc.aweme.mediachoose.helper.MediaModel>");
                    arrayList = (ArrayList) obj2;
                }
                C1FD4 c1fd42 = this.r.LJIILIIL;
                if (c1fd42 == null) {
                    return;
                }
                c1fd42.LIZJ(arrayList);
            }
        };
        QmiHandler.setName2(transmitHandler2, "UploadPicStickerManager_initHandler");
        this.LJIIL = (C1FD1) transmitHandler2;
    }
}
