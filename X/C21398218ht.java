package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.18ht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21398218ht {
    public static final void LIZLLL(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Typeface fontSync = duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
        if (fontSync == null) {
            fontSync = Typeface.DEFAULT;
        }
        textView.setTypeface(fontSync);
    }

    public static final void LIZJ(String filePath) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        final MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setDataSource(filePath);
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(3).build());
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: X.18hu
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) throws IllegalStateException {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
            }
        });
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.0xbM
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) throws IllegalStateException {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer);
                mediaPlayer.release();
            }
        });
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: X.0xbN
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) throws IllegalStateException {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer);
                mediaPlayer.release();
                return true;
            }
        });
        mediaPlayer.prepareAsync();
    }

    public static final String LIZ(String str, String defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (str == null || str.length() == 0) {
            return defaultValue;
        }
        return str;
    }

    public static final void LJ(Function0<Unit> tryBlock, Function1<? super Exception, Unit> function1) {
        Intrinsics.checkNotNullParameter(tryBlock, "tryBlock");
        try {
            tryBlock.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.ut.ExtensionsKt", "trcat1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            if (function1 != null) {
                function1.invoke(e);
            }
        }
    }

    public static final void LIZIZ(final LottieAnimationView lottieAnimationView, final String dirPath, final InterfaceC1903800zX5 interfaceC1903800zX5) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dirPath);
        sb.append("/data.json");
        String strRelease = StringBuilderCache.release(sb);
        LottieCompositionFactory.fromJsonFileAsync(strRelease, strRelease, new InterfaceC1148280fsV(dirPath) { // from class: X.0fsU
            public final String a;

            @Override // com.airbnb.lottie.ImageAssetDelegate
            public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(dirPath, "dirPath");
                this.a = dirPath;
            }

            @Override // X.InterfaceC1148280fsV
            public final void fetchBitmapAsync(LottieImageAsset lottieImageAsset, InterfaceC1903780zX3<Bitmap> interfaceC1903780zX3) {
                String fileName = lottieImageAsset.getFileName();
                if (fileName != null && fileName.length() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.a);
                    sb2.append('/');
                    sb2.append(lottieImageAsset.getDirName());
                    sb2.append('/');
                    sb2.append(lottieImageAsset.getFileName());
                    ((C1903790zX4) interfaceC1903780zX3).onSuccess(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(StringBuilderCache.release(sb2)));
                    return;
                }
                ((C1903790zX4) interfaceC1903780zX3).onFailed();
            }
        }, new InterfaceC1903800zX5() { // from class: X.0zX7
            @Override // X.InterfaceC1903800zX5
            public final void LIZ(final String str) {
                LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                final InterfaceC1903800zX5 interfaceC1903800zX52 = interfaceC1903800zX5;
                TimonTransmit.android_view_View_post(lottieAnimationView2, new Runnable() { // from class: X.0zX8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1903800zX5 interfaceC1903800zX53 = interfaceC1903800zX52;
                        if (interfaceC1903800zX53 != null) {
                            interfaceC1903800zX53.LIZ(str);
                        }
                    }
                });
            }

            @Override // X.InterfaceC1903800zX5
            public final void LIZIZ(final LottieComposition lottieComposition) {
                final LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                final InterfaceC1903800zX5 interfaceC1903800zX52 = interfaceC1903800zX5;
                TimonTransmit.android_view_View_post(lottieAnimationView2, new Runnable() { // from class: X.0zX6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LottieComposition lottieComposition2 = lottieComposition;
                        if (lottieComposition2 != null) {
                            lottieAnimationView2.setComposition(lottieComposition2);
                        }
                        InterfaceC1903800zX5 interfaceC1903800zX53 = interfaceC1903800zX52;
                        if (interfaceC1903800zX53 != null) {
                            interfaceC1903800zX53.LIZIZ(lottieComposition);
                        }
                    }
                });
            }
        });
    }
}
