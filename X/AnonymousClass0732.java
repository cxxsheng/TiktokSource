package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0732, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0732 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0aYQ] */
    public static C943630aYQ LIZLLL() {
        final AFLambdaS355S0000000_3 onRemedyAction = AFLambdaS355S0000000_3.get$arr$(438);
        Intrinsics.checkNotNullParameter(onRemedyAction, "onRemedyAction");
        return new IVideoEngineFactory() { // from class: X.0aYQ
            public final /* synthetic */ String LIZIZ = null;

            @Override // com.ss.android.videoshop.api.IVideoEngineFactory
            public final TTVideoEngine newVideoEngine(Context context, int i, PlayEntity playEntity, IVideoContext iVideoContext) {
                List<Bitmap> list;
                TTVideoEngine tTVideoEngine = new TTVideoEngine(context, i);
                Function1<TTVideoEngine, Unit> function1 = onRemedyAction;
                String str = this.LIZIZ;
                tTVideoEngine.setIntOption(17, 1);
                tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
                tTVideoEngine.setIntOption(7, 1);
                tTVideoEngine.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR, 1);
                tTVideoEngine.setIntOption(198, 1);
                int i2 = 0;
                tTVideoEngine.setAsyncInit(true, 0);
                C0ZNX colorWeakModelEffectInfo = C1724606iP.LIZ().getColorWeakModelEffectInfo();
                if (colorWeakModelEffectInfo != null && colorWeakModelEffectInfo.LIZJ && (list = colorWeakModelEffectInfo.LIZIZ) != null && !list.isEmpty()) {
                    tTVideoEngine.setIntOption(94, 1);
                    Bundle bundle = new Bundle();
                    bundle.putInt("action", 21);
                    bundle.putInt("effect_type", 2);
                    bundle.putInt("use_effect", 1);
                    HashMap map = new HashMap();
                    List<Bitmap> list2 = colorWeakModelEffectInfo.LIZIZ;
                    if (list2 != null) {
                        int i3 = 0;
                        for (Object obj : list2) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            map.put(Integer.valueOf(i3), obj);
                            i3 = i4;
                        }
                    }
                    HashMap map2 = new HashMap();
                    List<Float> list3 = colorWeakModelEffectInfo.LIZ;
                    if (list3 != null) {
                        for (Object obj2 : list3) {
                            int i5 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            map2.put(Integer.valueOf(i2), Float.valueOf(((Number) obj2).floatValue()));
                            i2 = i5;
                        }
                    }
                    bundle.putSerializable("lut_bitmap_multi", map);
                    bundle.putSerializable("strength_multi", map2);
                    tTVideoEngine.setEffect(bundle);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("enable colorWeakModel -> bitmap size : ");
                    sb.append(map.size());
                    sb.append(" , strengthMap : ");
                    sb.append(map2);
                    ALogger.d("color_weak", StringBuilderCache.release(sb));
                }
                function1.invoke(tTVideoEngine);
                if (!TextUtils.isEmpty(str)) {
                    Intrinsics.checkNotNull(str);
                    tTVideoEngine.setDirectURL(str);
                }
                tTVideoEngine.setLoadControl(new C943640aYR());
                return tTVideoEngine;
            }
        };
    }

    public static VideoModel LJ(String str) {
        if (str != null) {
            VideoRef videoRef = new VideoRef();
            try {
                videoRef.extractFields(new JSONObject(str));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs_.uti.rep84", "gvimod", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            VideoModel videoModel = new VideoModel();
            videoModel.setVideoRef(videoRef);
            return videoModel;
        }
        return null;
    }

    public static Resolution LIZ(VideoModel videoModel) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZIZ;
        if (C907870Zck.LIZJ(pluginProperty.LIZ().getKey())) {
            C289910BHu.LJ(pluginProperty, AnonymousClass0731.LIZ.LIZ());
        }
        VideoResolutionItem videoResolutionItemLIZ = pluginProperty.LIZ();
        PluginProperty<VideoResolutionItem> pluginProperty2 = AnonymousClass0731.LIZ;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, videoResolutionItemLIZ);
        Resolution[] supportResolutions = videoModel.getSupportResolutions();
        if (!TextUtils.isEmpty(videoResolutionItemLIZ.getKey())) {
            if (supportResolutions != null) {
                for (Resolution resolution : supportResolutions) {
                    if (Intrinsics.areEqual(resolution.toString(VideoRef.TYPE_VIDEO), videoResolutionItemLIZ.getKey())) {
                        return resolution;
                    }
                }
                for (Resolution resolution2 : supportResolutions) {
                    String string = resolution2.toString(VideoRef.TYPE_VIDEO);
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String key = videoResolutionItemLIZ.getKey();
                    if (key == null) {
                        key = "null";
                    }
                    if (!StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) key, false, 2, (Object) null)) {
                        String key2 = videoResolutionItemLIZ.getKey();
                        if (key2 != null) {
                            String string2 = resolution2.toString(VideoRef.TYPE_VIDEO);
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            if (StringsKt__StringsKt.contains$default((CharSequence) key2, (CharSequence) string2, false, 2, (Object) null)) {
                                return resolution2;
                            }
                        }
                    } else {
                        return resolution2;
                    }
                }
            }
            return C907870Zck.LIZ(supportResolutions, C442650HHg.LIZ());
        }
        return C907870Zck.LIZ(supportResolutions, C442650HHg.LIZ());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.AnonymousClass0724 LIZIZ(long r21, X.C1728906j6 r23, long r24, long r26, long r28, int r30, int r31, boolean r32, java.lang.Long r33) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass0732.LIZIZ(long, X.06j6, long, long, long, int, int, boolean, java.lang.Long):X.0724");
    }
}
