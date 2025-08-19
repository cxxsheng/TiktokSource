package com.bytedance.android.live.broadcastgame.opengame.control.report;

import X.C1458540nwv;
import X.C1459440nyN;
import X.C965770b88;
import Y.AConsumerS117S0100000_30;
import Y.AOSubscribeS775S0100000_30;
import android.graphics.Bitmap;
import android.util.LruCache;
import com.bytedance.android.live.broadcastgame.opengame.network.GameReportApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes25.dex */
public final class ReportPicUploader {
    public static LruCache<String, byte[]> LIZ = new LruCache<>(5);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(205));
    public static final HashMap<String, C1459440nyN> LIZJ = new HashMap<>();
    public static volatile String LIZLLL = "";
    public static volatile String LJ = "";
    public static final String LJFF = "Upload";

    public static HashMap LIZJ() {
        return (HashMap) LIZIZ.getValue();
    }

    public static void LIZ(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        LIZJ().remove(LJ);
        LJ = "";
        Observable.create(new AOSubscribeS775S0100000_30(bitmap, 1)).subscribeOn(Schedulers.io()).subscribe();
    }

    public static String LIZIZ(Map map) {
        StringBuilder sb = new StringBuilder();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            sb.append((String) ((Map.Entry) it.next()).getKey());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LJ(final String reportId, final String roomId) {
        Intrinsics.checkNotNullParameter(reportId, "reportId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        HashMap map = new HashMap();
        map.putAll(LIZJ());
        final String str = LIZLLL;
        final String str2 = LJ;
        final AtomicInteger atomicInteger = new AtomicInteger(map.size());
        final HashMap map2 = new HashMap();
        for (final Map.Entry entry : map.entrySet()) {
            MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
            byte[] bArr = (byte[]) entry.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(".jpg");
            multipartTypedOutput.addPart("data", new TypedByteArray("image/jpeg", bArr, StringBuilderCache.release(sb)));
            Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
            ((GameReportApi) C1458540nwv.LIZ().LIZ(GameReportApi.class)).uploadImg(multipartTypedOutput).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new Function1<C965770b88, Unit>() { // from class: com.bytedance.android.live.broadcastgame.opengame.control.report.ReportPicUploader$uploadShots$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C965770b88 c965770b88) {
                    map2.put(entry.getKey(), c965770b88.LIZ);
                    atomicInteger.getAndDecrement();
                    if (atomicInteger.get() == 0) {
                        LruCache<String, byte[]> lruCache = ReportPicUploader.LIZ;
                        ReportPicUploader.LIZLLL(reportId, str, str2, roomId, map2);
                    }
                    return Unit.INSTANCE;
                }
            }, ReportExperiment.MASK_REPORT), new AConsumerS117S0100000_30((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.broadcastgame.opengame.control.report.ReportPicUploader$uploadShots$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    atomicInteger.getAndDecrement();
                    if (atomicInteger.get() == 0) {
                        LruCache<String, byte[]> lruCache = ReportPicUploader.LIZ;
                        ReportPicUploader.LIZLLL(reportId, str, str2, roomId, map2);
                    }
                    return Unit.INSTANCE;
                }
            }, ReportExperiment.MASK_REPORT));
        }
    }

    public static void LIZLLL(String str, String str2, String str3, String str4, HashMap map) {
        if (map.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        for (Map.Entry entry : map.entrySet()) {
            if (Intrinsics.areEqual(str2, entry.getKey())) {
                jSONArray2.put(entry.getValue());
                jSONArray.put(entry.getValue());
            } else if (Intrinsics.areEqual(str3, entry.getKey())) {
                jSONArray2.put(entry.getValue());
            } else {
                jSONArray.put(entry.getValue());
            }
        }
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        GameReportApi gameReportApi = (GameReportApi) C1458540nwv.LIZ().LIZ(GameReportApi.class);
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = jSONArray2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        gameReportApi.submitReportExtraInfoRequest(str, string, string2, str4).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(104), ReportExperiment.MASK_REPORT), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(50), ReportExperiment.MASK_REPORT));
    }
}
