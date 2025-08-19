package X;

import Y.AConsumerS138S0100000_51;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.ShareReportResult;
import com.bytedance.android.livesdk.utils.GenerateApiMap;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HO5, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HO5 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int LIZ(String str) {
        if (str != null && str.length() > 0) {
            switch (str.hashCode()) {
                case -2116720984:
                    if (str.equals("kakao_talk")) {
                        return 16;
                    }
                    break;
                case -1837180097:
                    if (str.equals("whatsapp_status")) {
                        return 31;
                    }
                    break;
                case -1436108013:
                    if (str.equals("messenger")) {
                        return 13;
                    }
                    break;
                case -1374807695:
                    if (str.equals("naver_blog")) {
                        return 24;
                    }
                    break;
                case -1374788756:
                    if (str.equals("naver_cafe")) {
                        return 23;
                    }
                    break;
                case -1322993519:
                    if (str.equals("chat_merge")) {
                        return 112;
                    }
                    break;
                case -1295234920:
                    if (str.equals("snapchat_story")) {
                        return 19;
                    }
                    break;
                case -1194195335:
                    if (str.equals("kakao_story")) {
                        return 17;
                    }
                    break;
                case -1134307907:
                    if (str.equals("toutiao")) {
                        return 6;
                    }
                    break;
                case -929929834:
                    if (str.equals("weixin_moments")) {
                        return 2;
                    }
                    break;
                case -916346253:
                    if (str.equals("twitter")) {
                        return 9;
                    }
                    break;
                case -816556504:
                    if (str.equals("instagram_story")) {
                        return 11;
                    }
                    break;
                case -791575966:
                    if (str.equals("weixin")) {
                        return 1;
                    }
                    break;
                case 3616:
                    if (str.equals("qq")) {
                        return 5;
                    }
                    break;
                case 3765:
                    if (str.equals("vk")) {
                        return 29;
                    }
                    break;
                case 114009:
                    if (str.equals("sms")) {
                        return 21;
                    }
                    break;
                case 3016245:
                    if (str.equals("band")) {
                        return 22;
                    }
                    break;
                case 3321844:
                    if (str.equals("line")) {
                        return 15;
                    }
                    break;
                case 3357525:
                    if (str.equals("more")) {
                        return 20;
                    }
                    break;
                case 3731178:
                    if (str.equals("zalo")) {
                        return 30;
                    }
                    break;
                case 28903346:
                    if (str.equals("instagram")) {
                        return 10;
                    }
                    break;
                case 96619420:
                    if (str.equals("email")) {
                        return 25;
                    }
                    break;
                case 108102557:
                    if (str.equals("qzone")) {
                        return 4;
                    }
                    break;
                case 112200956:
                    if (str.equals("viber")) {
                        return 26;
                    }
                    break;
                case 113011944:
                    if (str.equals("weibo")) {
                        return 3;
                    }
                    break;
                case 497130182:
                    if (str.equals("facebook")) {
                        return 8;
                    }
                    break;
                case 1355475581:
                    if (str.equals("weixin_moment")) {
                        return 2;
                    }
                    break;
                case 1934780818:
                    if (str.equals("whatsapp")) {
                        return 12;
                    }
                    break;
            }
        }
        return -1;
    }

    public static Disposable LIZIZ(long j, String str, String str2) {
        GenerateApiMap generateApiMap = new GenerateApiMap();
        generateApiMap.putIfNotNull("target_id", String.valueOf(LIZ(str)));
        generateApiMap.putIfNotNull("share_type", String.valueOf(1));
        generateApiMap.putIfNotNull("common_label_list", String.valueOf(str2));
        generateApiMap.putIfNotNull(Scene.SCENE_SERVICE, "preview_feed_v2");
        HashMap<String, String> map = generateApiMap.getMap();
        C1713006gX.LIZLLL().getClass();
        Observable<C941030aUE<ShareReportResult>> observableSendShare = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).sendShare(j, map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableSendShare.compose(new C945080aal()).subscribe(new AConsumerS138S0100000_51((Function1) AFLambdaS380S0000000_22.get$arr$(NitaOptAB.OPEN_ALL), 25), new AConsumerS138S0100000_51((Function1) AFLambdaS383S0000000_25.get$arr$(181), 25));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
