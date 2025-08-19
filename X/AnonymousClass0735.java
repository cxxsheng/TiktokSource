package X;

import X.AnonymousClass0735;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayABSettingKeys;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.model.VideoModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS31S0100100_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0735, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0735 implements InterfaceC930830aDm, InterfaceC1810006wB, C07VH {
    public static final Map<Long, PlayEntity> a = new LinkedHashMap();
    public static final LruCache<Long, Bitmap> b = new LruCache<>(5);

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC930830aDm
    public final boolean LIZIZ() {
        return ReplayABSettingKeys.LIVE_REPLAY_ENTER_OPTIMIZE.getValue().getEnablePreloadJsb();
    }

    @Override // X.InterfaceC1810006wB
    public final Bitmap LIZJ(Long l) {
        if (l != null) {
            l.longValue();
            return b.remove(l);
        }
        return null;
    }

    @Override // X.InterfaceC930830aDm
    public final void LIZLLL(Context context) {
        if (context != null) {
            VideoContext.getVideoContext(context).releaseAllPreparedVideoControllers();
        }
    }

    @Override // X.InterfaceC930830aDm, X.InterfaceC1810006wB
    public final void LIZ(final long j, IImageModel iImageModel) {
        Bitmap bitmap;
        if (ReplayABSettingKeys.LIVE_REPLAY_ENTER_OPTIMIZE.getValue().getEnablePrepareBackground()) {
            LruCache<Long, Bitmap> lruCache = b;
            if ((lruCache.get(Long.valueOf(j)) != null && ((bitmap = lruCache.get(Long.valueOf(j))) == null || !bitmap.isRecycled())) || iImageModel == null) {
                return;
            }
            LiveImageUtils.LJIIJ(iImageModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new Function1<Bitmap, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.replay.player.ReplayVideoPrepareService$prepareBackground$disposable$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap2) {
                    AnonymousClass0735.b.put(Long.valueOf(j), bitmap2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("background prepared, episodeId ");
                    sb.append(j);
                    ALogger.d("ReplayVideoPrepareService", StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            }, 181), new AConsumerS91S0100000_3((Function1) new ALambdaS31S0100100_2(j, iImageModel, 3), 181));
        }
    }

    @Override // X.InterfaceC930830aDm
    public final boolean LJFF(final Context context, final Bundle bundle, String str) throws NumberFormatException {
        String string;
        final long j;
        if (!ReplayABSettingKeys.LIVE_REPLAY_ENTER_OPTIMIZE.getValue().getEnablePrepare() || TextUtils.isEmpty(str) || bundle == null || context == null) {
            return false;
        }
        if (bundle.getLong("live.intent.extra.ITEM_ID", 0L) > 0) {
            j = bundle.getLong("live.intent.extra.ITEM_ID");
        } else {
            if (!TextUtils.isEmpty(bundle.getString("live.intent.extra.ITEM_ID", "")) && (string = bundle.getString("live.intent.extra.ITEM_ID", "0L")) != null) {
                j = Long.parseLong(string);
            }
            return false;
        }
        if (j > 0) {
            if (((LinkedHashMap) a).get(Long.valueOf(j)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("already prepared by video info string, item id ");
                sb.append(j);
                ALogger.d("ReplayVideoPrepareService", StringBuilderCache.release(sb));
                return true;
            }
            final VideoModel videoModelLJ = AnonymousClass0732.LJ(str);
            if (videoModelLJ == null) {
                return false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("before prepare thread = ");
            sb2.append(ThreadMethodProxy.currentThread().getName());
            sb2.append(", is main thread = ");
            sb2.append(Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
            ALogger.d("ReplayVideoPrepareService", StringBuilderCache.release(sb2));
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                LJII(videoModelLJ, context, bundle, j);
            } else {
                GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.073A
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass0735 anonymousClass0735 = this.a;
                        VideoModel videoModel = videoModelLJ;
                        Context context2 = context;
                        Bundle bundle2 = bundle;
                        long j2 = j;
                        anonymousClass0735.getClass();
                        AnonymousClass0735.LJII(videoModel, context2, bundle2, j2);
                    }
                });
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("start prepare by video info string, item id ");
            sb3.append(j);
            ALogger.d("ReplayVideoPrepareService", StringBuilderCache.release(sb3));
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(com.ss.ttvideoengine.model.VideoModel r19, android.content.Context r20, final android.os.Bundle r21, long r22) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass0735.LJII(com.ss.ttvideoengine.model.VideoModel, android.content.Context, android.os.Bundle, long):void");
    }
}
