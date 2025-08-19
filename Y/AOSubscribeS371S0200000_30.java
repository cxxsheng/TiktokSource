package Y;

import O.O;
import X.C1432020nG9;
import X.C1432030nGA;
import X.C1434660nKP;
import X.C1465310o7q;
import X.C1474720oN1;
import X.C1481120oXL;
import X.C1621630sBy;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.bridge.method.GetDeviceStatsResultModel;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.effect.sticker.presenter.LiveStickerDataManager;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class AOSubscribeS371S0200000_30 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<GetDeviceStatsResultModel> observableEmitter) throws JSONException, IOException, IllegalArgumentException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$4(AOSubscribeS371S0200000_30 aOSubscribeS371S0200000_30, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitter.onNext(Boolean.valueOf(((LiveStickerDataManager) aOSubscribeS371S0200000_30.l0).LJJII().isEffectDownloaded((Effect) aOSubscribeS371S0200000_30.l1)));
    }

    public static final void subscribe$2(AOSubscribeS371S0200000_30 aOSubscribeS371S0200000_30, ObservableEmitter observableEmitter) throws IllegalArgumentException {
        C1481120oXL c1481120oXL = (C1481120oXL) aOSubscribeS371S0200000_30.l0;
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) aOSubscribeS371S0200000_30.l1;
        String strC = null;
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
            Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
            String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(c1481120oXL.g.getContext()).getAbsolutePath();
            strC = "";
            if (BitmapUtils.saveBitmapToSD(frameAtTime, absolutePath, "firstFrame.temp")) {
                new StringBuilder();
                strC = O.C(absolutePath, File.separator, "firstFrame.temp");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.enc", "lam36upl7", "java/lang/Exception", ProfileManager.VERSION);
        }
        observableEmitter.onNext(strC);
    }

    public static final void subscribe$3(AOSubscribeS371S0200000_30 aOSubscribeS371S0200000_30, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Iterator it = ((List) aOSubscribeS371S0200000_30.l0).iterator();
        while (it.hasNext()) {
            Sticker stickerLIZIZ = C1434660nKP.LIZIZ((Effect) it.next());
            stickerLIZIZ.setStickerPanel(((C1432030nGA) aOSubscribeS371S0200000_30.l1).c);
            ((ArrayList) ((C1432030nGA) aOSubscribeS371S0200000_30.l1).e).add(stickerLIZIZ);
            ((ArrayList) ((C1432030nGA) aOSubscribeS371S0200000_30.l1).f).add(Long.valueOf(stickerLIZIZ.getId()));
        }
        emitter.onComplete();
    }

    public static final void subscribe$5(AOSubscribeS371S0200000_30 aOSubscribeS371S0200000_30, ObservableEmitter emitter) {
        boolean zH4;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (((Sticker) aOSubscribeS371S0200000_30.l0).isAigcSticker()) {
            if (((C1432020nG9) aOSubscribeS371S0200000_30.l1).LLLLLIL().LJIIJ && ((C1432020nG9) aOSubscribeS371S0200000_30.l1).b.H4((Sticker) aOSubscribeS371S0200000_30.l0)) {
                zH4 = true;
            } else {
                zH4 = false;
            }
        } else {
            zH4 = ((C1432020nG9) aOSubscribeS371S0200000_30.l1).b.H4((Sticker) aOSubscribeS371S0200000_30.l0);
        }
        emitter.onNext(Boolean.valueOf(zH4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0152  */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0nSw] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$0(Y.AOSubscribeS371S0200000_30 r14, io.reactivex.ObservableEmitter r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS371S0200000_30.subscribe$0(Y.AOSubscribeS371S0200000_30, io.reactivex.ObservableEmitter):void");
    }

    public static final void subscribe$1(AOSubscribeS371S0200000_30 aOSubscribeS371S0200000_30, ObservableEmitter it) throws JSONException, IOException {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(it, "it");
        String strOptString = ((JSONObject) aOSubscribeS371S0200000_30.l0).optString("src");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        int iOptInt = ((JSONObject) aOSubscribeS371S0200000_30.l0).optInt("fontSize", 12);
        String strOptString2 = ((JSONObject) aOSubscribeS371S0200000_30.l0).optString("color");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strLIZIZ = ((BootInfoService) ((C1474720oN1) aOSubscribeS371S0200000_30.l1).b.getService(BootInfoService.class)).LIZIZ(strOptString);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        C1465310o7q.LJFF("SecretOpenNickNameMethod", "src: ", strOptString, ", decryptSrc: ", strLIZIZ);
        Paint paint = new Paint();
        paint.setTextSize(C1621630sBy.LIZJ(iOptInt));
        paint.setFlags(1);
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strOptString2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.ope9.SecretOpenNickNameMethod$call$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = ViewCompat.MEASURED_STATE_MASK;
        }
        paint.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        int i = (int) (fontMetrics.bottom - fontMetrics.top);
        int iMeasureText = (int) paint.measureText(strLIZIZ);
        if (iMeasureText > 0 && i > 0) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iMeasureText, i, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawText(strLIZIZ, 0.0f, i - paint.getFontMetrics().bottom, paint);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArrayOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", Float.valueOf(C1621630sBy.LJJIJ(iMeasureText)));
            jSONObject.put("height", Float.valueOf(C1621630sBy.LJJIJ(i)));
            jSONObject.put("data", Base64.encodeToString(byteArray, 2));
            it.onNext(jSONObject);
            it.onComplete();
            byteArrayOutputStream.close();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("width: ");
        sb.append(iMeasureText);
        sb.append(", height: ");
        sb.append(i);
        it.onError(new Throwable(StringBuilderCache.release(sb)));
    }

    public AOSubscribeS371S0200000_30(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
