package X;

import X.C1884310z1e;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.setting.config.GamePromoteIconLocation;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1022S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0z1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884310z1e {
    public static String LIZ;
    public static GamePromoteIconLocation LIZIZ;
    public static C1884220z1V LIZJ;
    public static String LIZLLL = "0";
    public static String LJ = "0";
    public static String LJFF = "0";
    public static final List<String> LJI = new ArrayList();

    public static void LIZLLL(JSONObject jSONObject, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        try {
            if (!C1884350z1i.LIZ.getValue().LIZ()) {
                GameCPLogger.LIZJ("GameDetailImagePreload", "preLoadGameDetailImage return , enable = false");
            } else {
                LJFF(scene, jSONObject);
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.uti.gam19", "pre1logadetim", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static JSONObject LIZ(String str, JSONArray jSONArray) {
        boolean z;
        JSONObject jSONObject;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && jSONArray.length() > 0) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.uti.gam19", "fingaiftoo2d", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (!Intrinsics.areEqual(str, jSONObject.optString("game_id", ""))) {
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } else {
                    return jSONObject;
                }
            }
            return null;
        }
        return null;
    }

    public static GamePromoteIconLocation LIZIZ(String str, String schema) {
        C1884220z1V c1884220z1V;
        List<String> listLIZLLL;
        GamePromoteIconLocation gamePromoteIconLocation;
        Intrinsics.checkNotNullParameter(schema, "schema");
        String str2 = LIZ;
        if (str2 != null && Intrinsics.areEqual(str, str2) && (c1884220z1V = LIZJ) != null && (listLIZLLL = c1884220z1V.LIZLLL()) != null) {
            for (String str3 : listLIZLLL) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hookGameIntroLynxImageInterceptor check ");
                sb.append(str3);
                GameCPLogger.LIZJ("GameDetailImagePreload", StringBuilderCache.release(sb));
                if (str3 != null && StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) str3, false, 2, (Object) null) && (gamePromoteIconLocation = LIZIZ) != null) {
                    return gamePromoteIconLocation;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.bytedance.android.gamecp.common.setting.config.GamePromoteIconLocation] */
    /* JADX WARN: Type inference failed for: r10v15, types: [T, com.bytedance.android.gamecp.common.setting.config.GamePromoteIconLocation] */
    /* JADX WARN: Type inference failed for: r10v8, types: [T, com.bytedance.android.gamecp.common.setting.config.GamePromoteIconLocation] */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.bytedance.android.gamecp.business.gamedetail.util.GameDetailImagePreloadUtil$preLoadGameDetailIcon$1] */
    public static void LJFF(final String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        String imageBundlerJson;
        boolean z;
        JSONArray jSONArrayOptJSONArray;
        int length;
        final Ref.ObjectRef objectRef;
        String strLIZLLL;
        C965380b7V value = C1884350z1i.LIZ.getValue();
        if (jSONObject != null) {
            String str2 = "";
            final String strOptString = jSONObject.optString("game_id", "");
            C1884220z1V c1884220z1V = null;
            try {
                jSONObject2 = new JSONObject(jSONObject.optString("game_attr"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.uti.gam19", "ggaatt3job", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                jSONObject2 = null;
            }
            LIZ = strOptString;
            LIZLLL = "0";
            LJ = "0";
            LJFF = "0";
            if (jSONObject2 != null) {
                imageBundlerJson = jSONObject2.optString("game_icon_bundler");
            } else {
                imageBundlerJson = null;
            }
            if (imageBundlerJson != null && imageBundlerJson.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                boolean z2 = C1884240z1X.LIZ;
                Intrinsics.checkNotNullParameter(imageBundlerJson, "imageBundlerJson");
                GameImageBundler gameImageBundler = (GameImageBundler) C637502Ty.LJII(GameImageBundler.class, imageBundlerJson);
                if (gameImageBundler != null && (strLIZLLL = C1884240z1X.LIZLLL(gameImageBundler)) != null) {
                    str2 = strLIZLLL;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start preload game icon, ");
                sb.append(str2);
                GameCPLogger.LIZJ("GameDetailImagePreload", StringBuilderCache.release(sb));
                LIZLLL = ProfileManager.VERSION;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                Activity topActivity = HostProxy.getHostService().getHostAppService().getTopActivity();
                final ?? r6 = new InterfaceC1618890s7Y() { // from class: com.bytedance.android.gamecp.business.gamedetail.util.GameDetailImagePreloadUtil$preLoadGameDetailIcon$1
                    @Override // X.InterfaceC1618890s7Y
                    public final void onResult(final boolean z3, final String str3) {
                        final String str4 = strOptString;
                        final String str5 = str;
                        final long j = jCurrentTimeMillis;
                        UtilityKotlinExtentionsKt.LJI(0L, false, true, new Function0<Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.util.GameDetailImagePreloadUtil$preLoadGameDetailIcon$1$onResult$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                C1884310z1e.LJ(str4, str5, GamePromoteIconLocation.GAME_DETAIL_ICON, j, z3, str3, 1, 0);
                                return Unit.INSTANCE;
                            }
                        });
                    }
                };
                if (topActivity != null && !TextUtils.isEmpty(str2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("GamePromoteImageLoader start preload：");
                    sb2.append(str2);
                    GameCPLogger.LIZJ("ImageLoader", StringBuilderCache.release(sb2));
                    ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                    imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.ARGB_8888);
                    imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
                    imageDecodeOptionsBuilder.setDecodeAllFrames(false);
                    ImageDecodeOptions imageDecodeOptionsBuild = imageDecodeOptionsBuilder.build();
                    final HashMap map = new HashMap();
                    map.put("url", str2);
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str2));
                    imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.IMMEDIATE);
                    imageRequestBuilderNewBuilderWithSource.setRequestListener(new BaseRequestListener() { // from class: X.0z1f
                        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestSuccess(ImageRequest imageRequest, String str3, boolean z3) {
                            super.onRequestSuccess(imageRequest, str3, z3);
                            r6.onResult(true, C637502Ty.LJ(map));
                        }

                        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestFailure(ImageRequest imageRequest, String str3, Throwable th2, boolean z3) {
                            super.onRequestFailure(imageRequest, str3, th2, z3);
                            map.put(PushMessageHelper.ERROR_MESSAGE, Log.getStackTraceString(th2));
                            r6.onResult(false, C637502Ty.LJ(map));
                        }
                    });
                    imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuild);
                    imageRequestBuilderNewBuilderWithSource.setFallBackToMainMemory(true);
                    ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                    if (Fresco.getImagePipeline().getCachedImage(Fresco.getImagePipeline().getCacheKey(imageRequestBuild, null)) != null) {
                        map.put("is_hit_memory_cache", ProfileManager.VERSION);
                        r6.onResult(true, C637502Ty.LJ(map));
                    } else {
                        Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestBuild, topActivity);
                    }
                }
            }
            if (value.LIZIZ() > 0 || value.LIZJ() > 0) {
                if (jSONObject2 != null) {
                    jSONArrayOptJSONArray = jSONObject2.optJSONArray("game_images_bundler");
                } else {
                    jSONArrayOptJSONArray = null;
                }
                Intrinsics.checkNotNull(value);
                LIZIZ = null;
                LIZJ = null;
                if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
                    final Ref.IntRef intRef = new Ref.IntRef();
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = GamePromoteIconLocation.GAME_DETAIL_INTRO_HORIZONTAL;
                    int i = 0;
                    int i2 = 0;
                    do {
                        GameImageBundler gameImageBundler2 = (GameImageBundler) C637502Ty.LJII(GameImageBundler.class, jSONArrayOptJSONArray.optString(i));
                        if (gameImageBundler2 != null) {
                            if (LIZIZ == null) {
                                ImageModel originImage = gameImageBundler2.getOriginImage();
                                if (originImage != null && originImage.getRotation() == 0) {
                                    intRef.element = value.LIZJ();
                                    objectRef2.element = GamePromoteIconLocation.GAME_DETAIL_INTRO_VERTICAL;
                                } else {
                                    intRef.element = value.LIZIZ();
                                    objectRef2.element = GamePromoteIconLocation.GAME_DETAIL_INTRO_HORIZONTAL;
                                }
                                LIZIZ = (GamePromoteIconLocation) objectRef2.element;
                                Map<String, C1884220z1V> mapLIZLLL = value.LIZLLL();
                                if (mapLIZLLL != null) {
                                    c1884220z1V = mapLIZLLL.get(((GamePromoteIconLocation) objectRef2.element).getLocation());
                                }
                                LIZJ = c1884220z1V;
                                LJ = ProfileManager.VERSION;
                                LJFF = String.valueOf(intRef.element);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("preload intro image ");
                                sb3.append(intRef.element);
                                sb3.append(" -- ");
                                sb3.append(LIZIZ);
                                GameCPLogger.LIZJ("GameDetailImagePreload", StringBuilderCache.release(sb3));
                            }
                            final long jCurrentTimeMillis2 = System.currentTimeMillis();
                            final GamePromoteIconLocation gamePromoteIconLocation = (GamePromoteIconLocation) objectRef2.element;
                            objectRef = objectRef2;
                            final int i3 = i;
                            new AbstractC1884190z1S(gamePromoteIconLocation) { // from class: X.0z1W
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(gamePromoteIconLocation);
                                    Intrinsics.checkNotNullParameter(gamePromoteIconLocation, "location");
                                }
                            }.LIZJ(gameImageBundler2, new ALambdaS1022S0100000_37(new Function2<Boolean, JSONObject, Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.util.GameDetailImagePreloadUtil$preLoadGameDetailIntroImage$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, JSONObject jSONObject3) {
                                    boolean zBooleanValue = bool.booleanValue();
                                    JSONObject json = jSONObject3;
                                    Intrinsics.checkNotNullParameter(json, "json");
                                    C1884310z1e.LJ(strOptString, str, objectRef.element, jCurrentTimeMillis2, zBooleanValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json), intRef.element, i3);
                                    return Unit.INSTANCE;
                                }
                            }, (Function2<? super Boolean, ? super JSONObject, Unit>) 0));
                            i2++;
                            if (i2 >= intRef.element) {
                                return;
                            }
                        } else {
                            objectRef = objectRef2;
                        }
                        i++;
                        objectRef2 = objectRef;
                        c1884220z1V = null;
                    } while (i < length);
                }
            }
        }
    }

    public static Triple LIZJ(View view, String str, String schema) {
        C1884220z1V c1884220z1V;
        List<String> listLIZLLL;
        GamePromoteIconLocation gamePromoteIconLocation;
        InterfaceC19641011m9 interfaceC19641011m9;
        Triple<Boolean, String, Object> tripleHookImageInterceptor;
        Intrinsics.checkNotNullParameter(schema, "schema");
        String str2 = LIZ;
        if (str2 != null && Intrinsics.areEqual(str, str2) && (c1884220z1V = LIZJ) != null && (listLIZLLL = c1884220z1V.LIZLLL()) != null) {
            for (String str3 : listLIZLLL) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hookGameIntroLynxImageInterceptor check ");
                sb.append(str3);
                GameCPLogger.LIZJ("GameDetailImagePreload", StringBuilderCache.release(sb));
                if (str3 != null && StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) str3, false, 2, (Object) null) && (gamePromoteIconLocation = LIZIZ) != null && (interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class)) != null && (tripleHookImageInterceptor = interfaceC19641011m9.hookImageInterceptor(view, gamePromoteIconLocation.getLocation())) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("hookGameIntroLynxImageInterceptor result ");
                    sb2.append(tripleHookImageInterceptor);
                    GameCPLogger.LIZJ("GameDetailImagePreload", StringBuilderCache.release(sb2));
                    Boolean first = tripleHookImageInterceptor.getFirst();
                    String second = tripleHookImageInterceptor.getSecond();
                    if (second == null) {
                        second = "";
                    }
                    return new Triple(first, gamePromoteIconLocation, second);
                }
            }
        }
        return null;
    }

    public static void LJ(String str, String str2, GamePromoteIconLocation gamePromoteIconLocation, long j, boolean z, String str3, int i, int i2) {
        String str4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("image_game_id", str);
        linkedHashMap.put("image_scene", str2);
        linkedHashMap.put("image_location", gamePromoteIconLocation.getLocation());
        linkedHashMap.put("image_start_time", String.valueOf(j));
        linkedHashMap.put("image_end_time", String.valueOf(jCurrentTimeMillis));
        linkedHashMap.put("image_duration", String.valueOf(jCurrentTimeMillis - j));
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        linkedHashMap.put("image_result", str4);
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("image_message", str3);
        linkedHashMap.put("image_preload_total", String.valueOf(i));
        linkedHashMap.put("image_index", String.valueOf(i2));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportGameDetailImagePreloadResult ");
        sb.append(linkedHashMap);
        GameCPLogger.LIZJ("GameDetailImagePreload", StringBuilderCache.release(sb));
        if (!z) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJJIFFI(null, "dygame_tech_detail_preload_image_result", linkedHashMap);
        }
    }
}
