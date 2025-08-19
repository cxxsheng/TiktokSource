package X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayGameConfig;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayGameUiConfigSettings;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedGameEvent;
import com.ss.android.ugc.aweme.util.ColorUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0tcA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676310tcA {
    public static final C1676310tcA LIZ = new C1676310tcA();
    public static final ConcurrentHashMap<String, C1676390tcI> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C1676200tbz> LIZJ = new ConcurrentHashMap<>();

    public static FeedDirectPlayCardViewModel LJIIL() {
        Fragment fragmentSY0;
        FragmentActivity activity;
        InterfaceC1676770tcu mainFragmentAbility = EzHomePage.INSTANCE.getMainFragmentAbility();
        if (mainFragmentAbility == null || !mainFragmentAbility.tb1() || (fragmentSY0 = mainFragmentAbility.SY0()) == null || fragmentSY0.isDetached() || fragmentSY0.getActivity() == null || (activity = fragmentSY0.getActivity()) == null || activity.getApplication() == null) {
            return null;
        }
        try {
            return (FeedDirectPlayCardViewModel) ViewModelProviders.of(fragmentSY0, new ViewModelProvider.Factory() { // from class: X.0X0X
                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new FeedDirectPlayCardViewModel();
                }
            }).get(FeedDirectPlayCardViewModel.class);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.fee215", "gfedir1plvm", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return null;
        }
    }

    public static C1676390tcI LJIILJJIL(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return LIZIZ.get(str);
    }

    public static C1676200tbz LJIILL(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return LIZJ.get(str);
    }

    public static boolean LJIILLIIL(Boolean bool) {
        Boolean boolLIZIZ = FeedDirectPlayGameConfig.LIZ().LIZIZ();
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZIZ, bool2) && !Intrinsics.areEqual(bool, bool2)) {
            return false;
        }
        return true;
    }

    public static void LJI(String str) {
        ConcurrentHashMap<String, C1676390tcI> concurrentHashMap;
        C1676390tcI c1676390tcI;
        if (str != null && (c1676390tcI = (concurrentHashMap = LIZIZ).get(str)) != null) {
            c1676390tcI.LIZ();
            c1676390tcI.LIZIZ();
            concurrentHashMap.remove(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finishGame instance: ");
            sb.append(str);
            LJIIZILJ(null, StringBuilderCache.release(sb));
        }
    }

    public static Bitmap LJIIIIZZ(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        byte[] bytes = IOUtils.readBytes(filePath);
        if (bytes == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bytes, 0, bytes.length, options);
        IOUtils.delete(new File(filePath));
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
    }

    public static void LJIJJ(C1675280taV c1675280taV) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = ViewCompat.MEASURED_STATE_MASK;
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(FeedDirectPlayGameUiConfigSettings.LIZ().LJJIZ());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.fee215", "setDefaultGradientLayer", "java/lang/Exception", ProfileManager.VERSION);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = ViewCompat.MEASURED_STATE_MASK;
        }
        Drawable drawableLJIIJ = LJIIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, FeedDirectPlayGameUiConfigSettings.LIZ().LJJJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), LJIIIZ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, FeedDirectPlayGameUiConfigSettings.LIZ().LJJIL()), CollectionsKt___CollectionsKt.toFloatArray(FeedDirectPlayGameUiConfigSettings.LIZ().LJJJI()));
        if (c1675280taV != null) {
            c1675280taV.LIZIZ(drawableLJIIJ, true);
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(FeedDirectPlayGameUiConfigSettings.LIZ().LJIIJJI());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min3.me.f.dir.fee215", "setDefaultGradientLayer", "java/lang/Exception", ProfileManager.VERSION);
        }
        Drawable drawableLJIIJ2 = LJIIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, FeedDirectPlayGameUiConfigSettings.LIZ().LJIIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), LJIIIZ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, FeedDirectPlayGameUiConfigSettings.LIZ().LJIIJ()), CollectionsKt___CollectionsKt.toFloatArray(FeedDirectPlayGameUiConfigSettings.LIZ().LJIILIIL()));
        if (c1675280taV != null) {
            c1675280taV.LIZIZ(drawableLJIIJ2, false);
        }
    }

    public static int[] LJIIIZ(int i, List colorAlphaList) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(colorAlphaList, "colorAlphaList");
        int size = colorAlphaList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            Float f = (Float) CollectionsKt___CollectionsKt.getOrNull(colorAlphaList, i2);
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            iArr[i2] = ColorUtil.getColorWithAlpha(fFloatValue, i);
        }
        return iArr;
    }

    public static void LJ(String eventName, String str) {
        FeedDirectPlayCardInfo feedDirectPlayCardInfo;
        String jumpSchema;
        SchemaInfo schemaInfoBuild;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1676200tbz c1676200tbzLJIILL = LJIILL(str);
        if (c1676200tbzLJIILL == null || (feedDirectPlayCardInfo = c1676200tbzLJIILL.LIZJ) == null || !feedDirectPlayCardInfo.isInnerJump() || (jumpSchema = c1676200tbzLJIILL.LIZJ.getJumpSchema()) == null || (schemaInfoBuild = new SchemaInfo.Builder(jumpSchema).build()) == null) {
            return;
        }
        EventJsonBuilder eventJsonBuilderLJIIJJI = LJIIJJI(str, null);
        eventJsonBuilderLJIIJJI.addValuePair("mp_id", schemaInfoBuild.getAppId());
        eventJsonBuilderLJIIJJI.addValuePair(Scene.SCENE_SERVICE, schemaInfoBuild.getScene());
        eventJsonBuilderLJIIJJI.addValuePair("launch_from", schemaInfoBuild.getLaunchFrom());
        eventJsonBuilderLJIIJJI.addValuePair("location", schemaInfoBuild.getLocation());
        JSONObject bdpLog = schemaInfoBuild.getBdpLog();
        if (bdpLog != null && bdpLog.has("cid")) {
            eventJsonBuilderLJIIJJI.addValuePair("cid", bdpLog.optString("cid"));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventJsonBuilderLJIIJJI.build(), "com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardManager", "com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardManager", "commitFullGameEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIZILJ(Aweme aweme, String msg) {
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (aweme != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(msg);
            sb.append(", Info[aid:");
            sb.append(aweme.getAid());
            sb.append(", businessId:");
            FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
            String imprId = null;
            if (feedEventCardInfo != null) {
                str = feedEventCardInfo.businessId;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(", logId:");
            LogPbBean logPbBean = aweme.logPb;
            if (logPbBean != null) {
                imprId = logPbBean.getImprId();
            }
            sb.append(imprId);
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                msg = strRelease;
            }
        }
        CrashlyticsWrapper.log(4, "minigame_feed_game", msg);
    }

    public static SchemaInfo.Builder LJIILIIL(String str, FeedDirectPlayCardInfo feedDirectPlayCardInfo) {
        String str2;
        String cardId;
        String str3;
        Integer gameScene;
        boolean zBooleanValue;
        long jLongValue;
        Long materialId;
        Boolean boolIsTestUser;
        ArrayList<String> contentList;
        String str4;
        Integer feedGameChannel;
        Integer feedGameChannel2;
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
        int iIntValue = 1;
        if (feedDirectPlayCardInfo != null && (feedGameChannel2 = feedDirectPlayCardInfo.getFeedGameChannel()) != null && feedGameChannel2.intValue() == 1) {
            str2 = "feed_play";
        } else {
            str2 = "feed_play_new";
        }
        String FEED_PLAY = MicroConstants.Scene.FEED_PLAY;
        Intrinsics.checkNotNullExpressionValue(FEED_PLAY, "FEED_PLAY");
        builder.scene(FEED_PLAY);
        builder.bdpLogLaunchFrom("homepage_hot");
        builder.bdpLogLocation(str2);
        String str5 = "";
        if (feedDirectPlayCardInfo == null || (cardId = feedDirectPlayCardInfo.getCardId()) == null) {
            cardId = "";
        }
        builder.bdpLogField("card_unique_id", cardId);
        if (feedDirectPlayCardInfo != null && (feedGameChannel = feedDirectPlayCardInfo.getFeedGameChannel()) != null) {
            iIntValue = feedGameChannel.intValue();
        }
        builder.bdpLogField("feed_game_channel", iIntValue);
        if (feedDirectPlayCardInfo != null && Intrinsics.areEqual(feedDirectPlayCardInfo.isSubscribed(), Boolean.TRUE)) {
            str3 = "subscribe_card";
        } else {
            str3 = "discover_card";
        }
        builder.bdpLogField("main_card_type", str3);
        if (feedDirectPlayCardInfo != null) {
            gameScene = feedDirectPlayCardInfo.getGameScene();
        } else {
            gameScene = null;
        }
        builder.bdpLogField("start_scene", String.valueOf(gameScene));
        if (feedDirectPlayCardInfo != null && (contentList = feedDirectPlayCardInfo.getContentList()) != null && (str4 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) contentList)) != null) {
            str5 = str4;
        }
        builder.bdpLogField("content_id", str5);
        if (feedDirectPlayCardInfo != null && (boolIsTestUser = feedDirectPlayCardInfo.isTestUser()) != null) {
            zBooleanValue = boolIsTestUser.booleanValue();
        } else {
            zBooleanValue = false;
        }
        builder.customField("is_feed_game_test_user", zBooleanValue);
        if (feedDirectPlayCardInfo != null && (materialId = feedDirectPlayCardInfo.getMaterialId()) != null) {
            jLongValue = materialId.longValue();
        } else {
            jLongValue = 0;
        }
        builder.bdpLogField("card_material_id", jLongValue);
        if (feedDirectPlayCardInfo != null && Intrinsics.areEqual(feedDirectPlayCardInfo.isFeedInner(), Boolean.TRUE)) {
            builder.bdpLogField("test_scene", str2);
        }
        return builder;
    }

    public static void LJIJ(final String appId, C1676200tbz playContext) {
        String aid;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(playContext, "playContext");
        Aweme aweme = playContext.LIZIZ;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            LIZJ.put(aid, playContext);
        }
        ConcurrentHashMap<String, C1676390tcI> concurrentHashMap = LIZIZ;
        C1676390tcI c1676390tcI = concurrentHashMap.get(appId);
        if (c1676390tcI != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skip add game to map, contain game: ");
            sb.append(appId);
            LJIIZILJ(null, StringBuilderCache.release(sb));
            C1676390tcI c1676390tcI2 = concurrentHashMap.get(appId);
            if (c1676390tcI2 != null) {
                C1676200tbz c1676200tbz = c1676390tcI2.LJIIJ;
                c1676390tcI2.LJIIJ = playContext;
                FeedDirectPlayCardInfo feedDirectPlayCardInfo = playContext.LIZJ;
                c1676390tcI2.LJIIJJI = feedDirectPlayCardInfo;
                feedDirectPlayCardInfo.copyReloadData(c1676200tbz.LIZJ);
            }
            if (c1676390tcI.LJIILJJIL) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start preLaunchGame again, game: ");
                sb2.append(appId);
                LJIIZILJ(playContext.LIZIZ, StringBuilderCache.release(sb2));
                C1676390tcI.LJII(c1676390tcI, null, false, false, null, 15);
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("start preLaunchGame, game: ");
        sb3.append(appId);
        LJIIZILJ(playContext.LIZIZ, StringBuilderCache.release(sb3));
        C1676390tcI c1676390tcI3 = new C1676390tcI(playContext);
        concurrentHashMap.put(appId, c1676390tcI3);
        C1676390tcI.LJII(c1676390tcI3, new InterfaceC1676470tcQ() { // from class: X.0tcK
            @Override // X.InterfaceC1676470tcQ
            public final void onAppExit() {
            }

            @Override // X.InterfaceC1676470tcQ
            public final void onFirstFrame() {
            }

            @Override // X.InterfaceC1676470tcQ
            public final void LIZ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC1676470tcQ
            public final void onMetaReady(JSONObject jSONObject) {
                FeedDirectPlayCardInfo feedDirectPlayCardInfo2;
                C1676200tbz c1676200tbz2;
                FeedDirectPlayCardInfo feedDirectPlayCardInfo3;
                boolean z = false;
                if (jSONObject != null && jSONObject.optInt("orientation", 0) == 1) {
                    z = true;
                }
                ConcurrentHashMap<String, C1676390tcI> concurrentHashMap2 = C1676310tcA.LIZIZ;
                C1676390tcI c1676390tcI4 = concurrentHashMap2.get(appId);
                if (c1676390tcI4 != null && (c1676200tbz2 = c1676390tcI4.LJIIJ) != null && (feedDirectPlayCardInfo3 = c1676200tbz2.LIZJ) != null) {
                    feedDirectPlayCardInfo3.setLandScape(Boolean.valueOf(z));
                }
                C1676390tcI c1676390tcI5 = concurrentHashMap2.get(appId);
                if (c1676390tcI5 != null && (feedDirectPlayCardInfo2 = c1676390tcI5.LJIIJJI) != null) {
                    feedDirectPlayCardInfo2.setLandScape(Boolean.valueOf(z));
                }
            }
        }, false, false, null, 14);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004b A[PHI: r11
      0x004b: PHI (r11v1 com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo) = 
      (r11v0 com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo)
      (r11v3 com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo)
     binds: [B:3:0x0001, B:10:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.app.event.EventJsonBuilder LJIIJJI(java.lang.String r10, com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo r11) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1676310tcA.LJIIJJI(java.lang.String, com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo):com.ss.android.ugc.aweme.app.event.EventJsonBuilder");
    }

    public static void LIZIZ(String str, String tag, String label) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        C1676200tbz c1676200tbz = LIZJ.get(str);
        if (c1676200tbz != null) {
            aweme = c1676200tbz.LIZIZ;
        } else {
            aweme = null;
        }
        iAdLogServiceLJI.onAdEventWithRefer(tag, label, AwemeRawAdExtensions.LIZIZ(aweme), null).LJIIIZ();
    }

    public final int LJII(Bitmap bitmap, boolean z, boolean z2) {
        if (bitmap == null) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        int iLJIILJJIL = C2264311DdC.LIZIZ.LJIILJJIL(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), false);
        if (z) {
            if (z2) {
                return LJIJI(this, iLJIILJJIL, 30, 90, 6);
            }
            return LJIJI(this, iLJIILJJIL, 0, 0, 30);
        }
        return iLJIILJJIL;
    }

    public static Drawable LJIIJ(int i, int[] colors, float[] positions) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(positions, "positions");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1, i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        float f = i;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, colors, positions, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, 1, f, paint);
        return new BitmapDrawable((Resources) null, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
    }

    public static void LIZ(String str, String tag, String label, String str2) {
        Aweme aweme;
        C1676150tbu c1676150tbu;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        HashMap map = new HashMap();
        ConcurrentHashMap<String, C1676200tbz> concurrentHashMap = LIZJ;
        C1676200tbz c1676200tbz = concurrentHashMap.get(str);
        if (c1676200tbz != null && (c1676150tbu = c1676200tbz.LIZLLL) != null) {
            long j = c1676150tbu.LIZ;
            if (j > 0) {
                map.put("show_time", Long.valueOf(System.currentTimeMillis() - j));
            }
        }
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        C1676200tbz c1676200tbz2 = concurrentHashMap.get(str);
        if (c1676200tbz2 != null) {
            aweme = c1676200tbz2.LIZIZ;
        } else {
            aweme = null;
        }
        C19818112Zc c19818112ZcOnAdEventWithRefer = iAdLogServiceLJI.onAdEventWithRefer(tag, label, AwemeRawAdExtensions.LIZIZ(aweme), str2);
        c19818112ZcOnAdEventWithRefer.LIZ(map);
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJIJI(X.C1676310tcA r8, int r9, int r10, int r11, int r12) {
        /*
            r0 = r12 & 2
            r2 = 0
            if (r0 == 0) goto L88
            r5 = 5
        L6:
            r0 = r12 & 4
            if (r0 == 0) goto L86
            r1 = 95
        Lc:
            r0 = r12 & 8
            if (r0 == 0) goto L12
            r10 = 50
        L12:
            r0 = r12 & 16
            if (r0 == 0) goto L18
            r11 = 70
        L18:
            r8.getClass()
            int r6 = android.graphics.Color.red(r9)
            int r4 = android.graphics.Color.green(r9)
            int r3 = android.graphics.Color.blue(r9)
            r0 = 3
            float[] r9 = new float[r0]
            com.bytedance.ies.ugc.aha.util.ColorUtils.RGBtoHSB(r6, r4, r3, r9)
            r3 = r9[r2]
            r0 = 360(0x168, float:5.04E-43)
            float r0 = (float) r0
            float r0 = r0 * r3
            r7 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 + r7
            int r8 = (int) r0
            r0 = 1
            r6 = r9[r0]
            r0 = 100
            float r4 = (float) r0
            float r6 = r6 * r4
            float r6 = r6 + r7
            int r6 = (int) r6
            r0 = 2
            r0 = r9[r0]
            float r0 = r0 * r4
            float r0 = r0 + r7
            int r9 = (int) r0
            r4 = 45
            r7 = 15
            if (r7 > r8) goto L57
            if (r8 < r4) goto L56
            r0 = 195(0xc3, float:2.73E-43)
            if (r0 > r8) goto L76
            r0 = 210(0xd2, float:2.94E-43)
            if (r8 >= r0) goto L7c
        L56:
            r2 = -4
        L57:
            int r11 = r11 - r10
            float r8 = (float) r11
            r4 = 1120403456(0x42c80000, float:100.0)
            float r8 = r8 / r4
            float r0 = (float) r9
            float r8 = r8 * r0
            float r0 = (float) r10
            float r8 = r8 + r0
            float r0 = (float) r2
            float r8 = r8 + r0
            int r2 = (int) r8
            if (r6 <= r7) goto L6d
            int r1 = r1 - r5
            float r1 = (float) r1
            float r1 = r1 / r4
            float r0 = (float) r6
            float r1 = r1 * r0
            float r0 = (float) r5
            float r1 = r1 + r0
            int r6 = (int) r1
        L6d:
            float r1 = (float) r6
            float r1 = r1 / r4
            float r0 = (float) r2
            float r0 = r0 / r4
            int r0 = com.bytedance.ies.ugc.aha.util.ColorUtils.HSBtoRGB(r3, r1, r0)
            return r0
        L76:
            if (r4 > r8) goto L57
            if (r8 >= r0) goto L7c
            r2 = -8
            goto L57
        L7c:
            r0 = 225(0xe1, float:3.15E-43)
            if (r0 > r8) goto L57
            r0 = 255(0xff, float:3.57E-43)
            if (r8 >= r0) goto L57
            r2 = 4
            goto L57
        L86:
            r1 = 0
            goto Lc
        L88:
            r5 = 0
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1676310tcA.LJIJI(X.0tcA, int, int, int, int):int");
    }

    public static void LIZJ(String event, String str, Bundle bundle, DeleteCardType deleteCardType, String str2, FeedDirectPlayCardInfo feedDirectPlayCardInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        EventJsonBuilder eventJsonBuilderLJIIJJI = LJIIJJI(str, feedDirectPlayCardInfo);
        if (deleteCardType != null) {
            eventJsonBuilderLJIIJJI.addValuePair("start_time", deleteCardType.getType());
        }
        if (bundle != null) {
            String string = bundle.getString("mp_version");
            if (string != null && !StringsKt__StringsKt.isBlank(string)) {
                z = false;
            } else {
                z = true;
            }
            if ((!z) && string != null) {
                eventJsonBuilderLJIIJJI.addValuePair("mp_version", string);
            }
            Long lValueOf = Long.valueOf(bundle.getLong("duration"));
            if (lValueOf.longValue() > 0) {
                eventJsonBuilderLJIIJJI.addValuePair("duration", Long.valueOf(lValueOf.longValue()));
            }
        }
        if (str2 != null) {
            eventJsonBuilderLJIIJJI.addValuePair(MiPushCommandMessage.KEY_REASON, str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventJsonBuilderLJIIJJI.build(), "com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardManager", "com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardManager", "commitCommonEvent", "(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Lcom/ss/android/ugc/aweme/minigame_impl/merge/feed/directplay/DeleteCardType;Ljava/lang/String;Lcom/ss/android/ugc/aweme/minigame_impl/merge/feed/directplay/FeedDirectPlayCardInfo;)V", "0");
    }

    public static void LJFF(final DeleteCardType deleteType, final Aweme aweme, final InterfaceC1659530tB6 interfaceC1659530tB6, String str, FeedGameEvent feedGameEvent, C1676200tbz c1676200tbz, int i) {
        final FeedGameEvent feedGameEvent2 = feedGameEvent;
        final String str2 = str;
        final C1676200tbz c1676200tbz2 = null;
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            feedGameEvent2 = null;
        }
        if ((i & 32) == 0) {
            c1676200tbz2 = c1676200tbz;
        }
        Intrinsics.checkNotNullParameter(deleteType, "deleteType");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0tcB
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00ab  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00b1  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00c1  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00c7  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00ca  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r11 = this;
                    X.0tB6 r3 = r2
                    if (r3 == 0) goto L14
                    com.ss.android.ugc.aweme.feed.model.Aweme r2 = r1
                    com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager r1 = com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager.LIZ
                    com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel r0 = com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel.FEED_MINIGAME
                    java.lang.String r0 = r0.getBusinessId()
                    r1.getClass()
                    com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager.LIZLLL(r2, r3, r0)
                L14:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1
                    java.lang.String r0 = r0.getAid()
                    X.0tbz r5 = X.C1676310tcA.LJIILL(r0)
                    r10 = 0
                    if (r5 == 0) goto Lcc
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo r4 = r5.LIZJ
                    if (r4 == 0) goto Lcd
                    java.lang.String r3 = r4.getAppId()
                L29:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "delete card and finish game: "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = "  reason: "
                    r1.append(r0)
                    java.lang.String r0 = r6
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1
                    X.C1676310tcA.LJIIZILJ(r0, r1)
                    X.0tcI r6 = X.C1676310tcA.LJIILJJIL(r3)
                    if (r6 == 0) goto Lca
                    android.os.Bundle r7 = r6.LJIILIIL
                L50:
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedGameEvent r1 = r5
                    r2 = 1
                    if (r1 == 0) goto L6f
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedGameEvent r0 = com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedGameEvent.LOADING
                    if (r1 != r0) goto L6f
                    X.0tbq r0 = com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayGameConfig.LIZ()
                    java.lang.Boolean r1 = r0.LIZLLL()
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L6f
                    boolean r0 = com.ss.android.ugc.aweme.feed.alien_card.frequency_control.FeedAlienCardControlDeleteCardOpt.LIZ()
                    if (r0 != 0) goto L87
                L6f:
                    if (r6 == 0) goto L84
                    boolean r0 = r6.LJFF
                    if (r0 != r2) goto L84
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel r1 = X.C1676310tcA.LJIIL()
                    if (r1 == 0) goto L84
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedGameEvent r0 = r5
                    if (r0 != 0) goto L81
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedGameEvent r0 = com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedGameEvent.LOADED_FAILED
                L81:
                    r1.Yk1(r4, r0)
                L84:
                    X.C1676310tcA.LJI(r3)
                L87:
                    if (r5 == 0) goto Lab
                    boolean r0 = r5.LIZ()
                    if (r0 != r2) goto Lab
                L8f:
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType r1 = r3
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType r0 = com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType.LOAD_MORE
                    if (r1 == r0) goto Laa
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType r0 = com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType.REFRESH
                    if (r1 == r0) goto Laa
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType r0 = com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType.GAME_PROCESS_RELEASED
                    if (r1 == r0) goto Laa
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1
                    java.lang.String r1 = r0.getAid()
                    if (r1 == 0) goto Laa
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0tbz> r0 = X.C1676310tcA.LIZJ
                    r0.remove(r1)
                Laa:
                    return
                Lab:
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType r1 = r3
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType r0 = com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType.GAME_PROCESS_RELEASED
                    if (r1 != r0) goto Lc7
                    java.lang.String r5 = "mp_feedplay_delete_passive"
                Lb3:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1
                    java.lang.String r6 = r0.getAid()
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType r8 = r3
                    java.lang.String r9 = r6
                    X.0tbz r0 = r4
                    if (r0 == 0) goto Lc3
                    com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo r10 = r0.LIZJ
                Lc3:
                    X.C1676310tcA.LIZJ(r5, r6, r7, r8, r9, r10)
                    goto L8f
                Lc7:
                    java.lang.String r5 = "mp_feedplay_delete_initiative"
                    goto Lb3
                Lca:
                    r7 = r10
                    goto L50
                Lcc:
                    r4 = r10
                Lcd:
                    r3 = r10
                    goto L29
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1676320tcB.run():void");
            }
        });
    }
}
