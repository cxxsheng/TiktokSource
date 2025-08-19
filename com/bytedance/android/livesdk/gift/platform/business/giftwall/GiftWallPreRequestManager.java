package com.bytedance.android.livesdk.gift.platform.business.giftwall;

import X.C02GX;
import X.C07VH;
import X.C0Q60;
import X.C13HZ;
import X.C1486800ogV;
import X.C1635670sYc;
import X.C1637570sbg;
import X.C1641610siC;
import X.C1643180skj;
import X.C1650240sw7;
import X.C17HY;
import X.C20301314Oy;
import X.C20351214dP;
import X.C21068417Pz;
import X.C21223317um;
import X.C945080aal;
import X.InterfaceC1642330sjM;
import X.InterfaceC954680aqF;
import Y.AConsumerS128S0100000_41;
import Y.AFunctionS473S0100000_41;
import android.graphics.Bitmap;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.SendGiftRelationService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lynx.fresco.FrescoImagePrefetchHelper;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiFunction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS439S0000000_26;
import kotlin.jvm.internal.ALambdaS166S1100000_41;
import kotlin.jvm.internal.ALambdaS315S0300000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.ALambdaS92S1000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class GiftWallPreRequestManager implements InterfaceC954680aqF, C07VH {
    public static final C20351214dP l = new C20351214dP();

    /* renamed from: m, reason: collision with root package name */
    public static final ReadOnlyProperty<Object, Boolean> f6516m;
    public static final ReadOnlyProperty<Object, C20301314Oy> n;
    public final InterfaceC1642330sjM a;
    public final SendGiftRelationService b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final CompositeDisposable f;
    public final C20301314Oy g;
    public final HashMap<String, Pair<Long, JsonObject>> h;
    public final HashMap<String, Pair<Long, JsonObject>> i;
    public String j;
    public String k;

    @Override // X.InterfaceC954680aqF
    public final void LJFF() {
        this.k = null;
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.f.dispose();
    }

    static {
        C0Q60 c0q60 = new C0Q60("live_gift_wall_pre_request_enable", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        KProperty<?>[] kPropertyArr = C20351214dP.LIZ;
        f6516m = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_gift_wall_image_opt_config", new C20301314Oy(false, 0, false), TypesJVMKt.getJavaType(Reflection.typeOf(C20301314Oy.class)), false);
        n = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }

    @Override // X.InterfaceC954680aqF
    public final JsonObject LJII() {
        if (!l.LIZ()) {
            return new JsonObject();
        }
        String str = this.j;
        if (str == null) {
            Object value = this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            str = (String) value;
        }
        Pair<Long, JsonObject> pair = this.h.get(str);
        Pair<Long, JsonObject> pair2 = this.i.get(str);
        if (pair != null && pair2 != null) {
            if (this.g.LIZLLL()) {
                C02GX.LIZ(new ALambdaS315S0300000_41(this, (GiftWallPreRequestManager) pair2, pair, (Pair<Long, JsonObject>) 0), true);
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("user_id", str);
            jsonObject.addProperty("home_data", pair.getSecond().toString());
            jsonObject.addProperty("rare_data", pair2.getSecond().toString());
            jsonObject.addProperty("fetch_time", String.valueOf(pair.getFirst().longValue()));
            return jsonObject;
        }
        return new JsonObject();
    }

    @Override // X.InterfaceC954680aqF
    public final void LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        if (!this.g.LIZIZ()) {
            return;
        }
        C13HZ.LIZ.getClass();
        C13HZ.LIZIZ(new ALambdaS872S0100000_41(json, 15));
    }

    @Override // X.InterfaceC954680aqF
    public final void LIZJ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        if (!this.g.LIZIZ()) {
            return;
        }
        C13HZ.LIZ.getClass();
        C13HZ.LIZIZ(new ALambdaS872S0100000_41(json, 16));
    }

    public final void LJIIJ(String str) {
        if (this.g.LIZ()) {
            FrescoImagePrefetchHelper.prefetchImageToBitmapCache(str, Bitmap.Config.ARGB_8888, "gift_wall_icon_prefetch_bitmap");
        } else {
            Fresco.getImagePipeline().prefetchToDiskCache(ImageRequest.fromUri(str), "gift_wall_icon_prefetch_disk");
        }
    }

    public static String LJIIIZ(JsonElement jsonElement) {
        Object objCreateFailure;
        Object obj = null;
        try {
            JsonArray asJsonArray = jsonElement.getAsJsonObject().get("gift").getAsJsonObject().get("image").getAsJsonObject().get("url_list").getAsJsonArray();
            Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
            JsonElement jsonElement2 = (JsonElement) CollectionsKt___CollectionsKt.firstOrNull(asJsonArray);
            if (jsonElement2 != null) {
                objCreateFailure = jsonElement2.getAsString();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.giftwall.GiftWallPreRequestManager", "parseHomeGiftImageUrl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC954680aqF
    public final void LIZLLL(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (((Boolean) this.e.getValue()).booleanValue() || !l.LIZ() || Intrinsics.areEqual(userId, this.k)) {
            return;
        }
        this.k = userId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserProfileShow uid=");
        sb.append(userId);
        sb.append(", fetchExhibitionData");
        C21223317um.LIZ("ttlive_gift_wall", StringBuilderCache.release(sb));
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C21068417Pz.LIZ(c1643180skj, false);
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(((Number) this.c.getValue()).longValue()).toString());
        Integer num = 4;
        c1635670sYc.LIZ("exhibition_source", num.toString());
        c1635670sYc.LIZ("anchor_id", userId);
        INetworkService iNetworkService = (INetworkService) C1486800ogV.LIZ(INetworkService.class);
        INetworkService.Biz biz = INetworkService.Biz.Revenue;
        Observable map = iNetworkService.LJJIZ(biz, "/webcast/gift/exhibition/home/", TypesJVMKt.getJavaType(Reflection.typeOf(JsonObject.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS473S0100000_41((Function1) new ALambdaS925S0100000_41(this, 7), 1));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        C1643180skj c1643180skj2 = new C1643180skj();
        C21068417Pz.LIZ(c1643180skj2, false);
        C1635670sYc c1635670sYc2 = new C1635670sYc(c1643180skj2.LIZIZ);
        c1635670sYc2.LIZ("room_id", Long.valueOf(((Number) this.c.getValue()).longValue()).toString());
        c1635670sYc2.LIZ("target_uid", userId);
        Observable map2 = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(biz, "/webcast/gift/exhibition/rare/", TypesJVMKt.getJavaType(Reflection.typeOf(JsonObject.class)), Extra.class, c1643180skj2.LIZLLL, c1643180skj2.LIZ, c1643180skj2.LIZIZ, c1643180skj2.LIZJ).map(new AFunctionS473S0100000_41((Function1) new ALambdaS925S0100000_41(this, 8), 1));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        final AFLambdaS439S0000000_26 aFLambdaS439S0000000_26 = AFLambdaS439S0000000_26.get$arr$(0);
        Observable observableZip = Observable.zip(map, map2, new BiFunction(aFLambdaS439S0000000_26) { // from class: X.14w7
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS439S0000000_26, "function");
                this.LIZ = aFLambdaS439S0000000_26;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        });
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableZip.compose(new C945080aal()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS166S1100000_41(userId, this, 1), 9), new AConsumerS128S0100000_41((Function1) new ALambdaS92S1000000_41(userId, 1), 9)), this.f);
    }

    @Override // X.InterfaceC954680aqF
    public final String LIZIZ(String str, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (str != null && str.length() != 0 && l.LIZ()) {
            this.j = str;
            C1641610siC c1641610siC = new C1641610siC(schema);
            c1641610siC.LIZIZ("initialProps", "[gift_exhibition_data]");
            return c1641610siC.toString();
        }
        return schema;
    }

    public GiftWallPreRequestManager(InterfaceC1642330sjM roomDataService, SendGiftRelationService sendGiftRelationService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(sendGiftRelationService, "sendGiftRelationService");
        this.a = roomDataService;
        this.b = sendGiftRelationService;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 14));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 12));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 13));
        this.f = new CompositeDisposable();
        C20351214dP c20351214dP = l;
        c20351214dP.getClass();
        this.g = n.getValue(c20351214dP, C20351214dP.LIZ[1]);
        this.h = new HashMap<>();
        this.i = new HashMap<>();
    }

    public static void LJIIIIZZ(JsonObject jsonObject, String str) {
        JsonArray asJsonArray = jsonObject.getAsJsonArray("url_list");
        Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray, 10));
        Iterator<JsonElement> it = asJsonArray.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getAsString());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            String str2 = (String) next;
            Intrinsics.checkNotNull(str2);
            if (StringsKt__StringsJVMKt.endsWith$default(str2, str, false, 2, null)) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            String strLIZ = C1650240sw7.LIZ((String) it3.next(), str);
            if (strLIZ != null) {
                arrayList3.add(strLIZ);
            }
        }
        if (!arrayList3.isEmpty()) {
            JsonArray jsonArray = new JsonArray();
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                jsonArray.add((String) it4.next());
            }
            jsonObject.add("url_list", jsonArray);
        }
    }
}
