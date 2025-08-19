package com.bytedance.android.livesdk.chatroom.commerce;

import X.C1746406lv;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomCart;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;

/* loaded from: classes34.dex */
public final class ECLiteLivePromotionManager {
    public static String LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static IRoomCart LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static WeakReference<DataCenter> LJII;
    public static Disposable LJIIIIZZ;
    public static boolean LJIIIZ;

    public static void LIZIZ(DataCenter dataCenter) {
        LJII = new WeakReference<>(dataCenter);
        if (!LJI && LJFF && LJ) {
            boolean z = false;
            HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("first_enter", "true"), TuplesKt.to("entrance_info", "live_list_card"));
            String str = LIZ;
            if (str != null) {
                mapHashMapOf.put("author_id", str);
            }
            String str2 = LIZIZ;
            if (str2 != null) {
                mapHashMapOf.put("sec_author_id", str2);
            }
            String str3 = LIZJ;
            if (str3 != null) {
                mapHashMapOf.put("room_id", str3);
            }
            IRoomCart iRoomCart = LIZLLL;
            if (iRoomCart != null) {
                if (iRoomCart.getShowCartExt() == 1) {
                    z = true;
                }
                LIZ(z, true);
                return;
            }
            LJIIIIZZ = ((ECLiteEntranceApi) LiveClient.get().getService(ECLiteEntranceApi.class)).fetchPromotions(mapHashMapOf).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(152), 110), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(153), 110));
        }
    }

    public static void LIZ(boolean z, boolean z2) {
        DataCenter dataCenter;
        C1746406lv c1746406lv = new C1746406lv(z2, z);
        WeakReference<DataCenter> weakReference = LJII;
        if (weakReference != null && (dataCenter = weakReference.get()) != null) {
            dataCenter.lambda$put$1("CMD_DOUYIN_LITE_COMMERCE_READY", c1746406lv);
        }
    }
}
