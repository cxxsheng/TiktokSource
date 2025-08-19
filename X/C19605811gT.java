package X;

import Y.AConsumerS126S0100000_39;
import android.content.Context;
import com.bytedance.android.gamecp.business.download.ai.AiDownloadPreviewPredictor;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11gT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19605811gT {
    public static final Map<String, AiDownloadPreviewPredictor> LIZ = new LinkedHashMap();

    public static String LIZ(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        sb.append('-');
        sb.append(str3);
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(Context context, String roomId, String uniqueKey, String source) {
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        String strLIZ = LIZ(roomId, uniqueKey, source);
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        Object aiDownloadPreviewPredictor = linkedHashMap.get(strLIZ);
        if (aiDownloadPreviewPredictor == null) {
            aiDownloadPreviewPredictor = new AiDownloadPreviewPredictor(context, roomId, uniqueKey, source);
            linkedHashMap.put(strLIZ, aiDownloadPreviewPredictor);
        }
        AiDownloadPreviewPredictor aiDownloadPreviewPredictor2 = (AiDownloadPreviewPredictor) aiDownloadPreviewPredictor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadPredictor ");
        sb.append(LIZ(roomId, uniqueKey, source));
        sb.append(" and hashCode=");
        sb.append(aiDownloadPreviewPredictor2.hashCode());
        C1EWE.LIZIZ(4, "game-promote-ai", StringBuilderCache.release(sb));
        if (!C19598611fJ.LIZ.getValue().booleanValue()) {
            if (Intrinsics.areEqual(aiDownloadPreviewPredictor2.d, "PREVIEW")) {
                zLIZ = C19607711gm.LIZ.getValue().LIZ();
            } else {
                zLIZ = C19607811gn.LIZ.getValue().LIZ();
            }
            if (!zLIZ) {
                C1EWE.LIZIZ(6, "AiDownloadPreviewPredictor", "onLoad, 自动讲解功能未开启");
                return;
            }
            if (aiDownloadPreviewPredictor2.g) {
                C1EWE.LIZIZ(6, "AiDownloadPreviewPredictor", "onLoad, 自动讲解功能已开启,勿重复开启");
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onLoad, room = ");
            sb2.append(aiDownloadPreviewPredictor2.c);
            sb2.append('-');
            sb2.append(aiDownloadPreviewPredictor2.d);
            sb2.append(", 开启智能讲解");
            C1EWE.LIZIZ(4, "AiDownloadPreviewPredictor", StringBuilderCache.release(sb2));
            aiDownloadPreviewPredictor2.g = true;
            aiDownloadPreviewPredictor2.h = true;
            AnonymousClass1208.LIZ(Observable.timer(C19607711gm.LIZ.getValue().LJII(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(aiDownloadPreviewPredictor2, 40), 18)), aiDownloadPreviewPredictor2.e);
        }
    }
}
