package Y;

import X.C1766370vxQ;
import X.C1830306zS;
import X.C1830406zT;
import X.C1831206zb;
import X.C18379071q;
import X.C20081113aw;
import X.C296310Bcg;
import X.InterfaceC1830906zY;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.format.voicechat.view.BlurBackgroundImageView;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.thumbprogress.ThumbProcessViewHolder;
import com.bytedance.android.livesdk.chatroom.view.BlurImageView;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public class AOSubscribeS358S0200000_3 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Drawable> observableEmitter) throws IOException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$3(AOSubscribeS358S0200000_3 aOSubscribeS358S0200000_3, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aOSubscribeS358S0200000_3.l0).invoke((C18379071q) aOSubscribeS358S0200000_3.l1);
    }

    public static final void subscribe$4(AOSubscribeS358S0200000_3 aOSubscribeS358S0200000_3, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractDraweeController abstractDraweeControllerLIZ = C296310Bcg.LIZ((IImageModel) aOSubscribeS358S0200000_3.l0);
        if (abstractDraweeControllerLIZ != null) {
            abstractDraweeControllerLIZ.addControllerListener(new BaseControllerListener<Object>() { // from class: X.06yI
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    it.onComplete();
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    if (animatable != null) {
                        animatable.start();
                    }
                    it.onComplete();
                }
            });
            ((HSImageView) aOSubscribeS358S0200000_3.l1).setController(abstractDraweeControllerLIZ);
        } else {
            it.onComplete();
        }
    }

    public static final void subscribe$0(AOSubscribeS358S0200000_3 aOSubscribeS358S0200000_3, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Bitmap) aOSubscribeS358S0200000_3.l0) != null) {
            BlurBackgroundImageView blurBackgroundImageView = (BlurBackgroundImageView) aOSubscribeS358S0200000_3.l1;
            if (blurBackgroundImageView.a > 0 && blurBackgroundImageView.getWidth() != 0 && ((BlurBackgroundImageView) aOSubscribeS358S0200000_3.l1).getHeight() != 0) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(((Bitmap) aOSubscribeS358S0200000_3.l0).getWidth(), ((Bitmap) aOSubscribeS358S0200000_3.l0).getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                C1766370vxQ.LIZ((Bitmap) aOSubscribeS358S0200000_3.l0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, ((BlurBackgroundImageView) aOSubscribeS358S0200000_3.l1).a);
                BlurBackgroundImageView blurBackgroundImageView2 = (BlurBackgroundImageView) aOSubscribeS358S0200000_3.l1;
                int width = blurBackgroundImageView2.getWidth();
                int height = ((BlurBackgroundImageView) aOSubscribeS358S0200000_3.l1).getHeight();
                blurBackgroundImageView2.getClass();
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                Matrix matrix = new Matrix();
                float f = width;
                float f2 = height;
                float fMax = Math.max(f / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), f2 / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
                matrix.setScale(fMax, fMax);
                matrix.postTranslate((f - (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() * fMax)) * 0.5f, (f2 - (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() * fMax)) * 0.5f);
                canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, matrix, new Paint(2));
                Resources resources = ((BlurBackgroundImageView) aOSubscribeS358S0200000_3.l1).getContext().getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                it.onNext(new BitmapDrawable(resources, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2));
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBlurDrawable fail: bitmap=");
        sb.append((Bitmap) aOSubscribeS358S0200000_3.l0);
        sb.append(", mBlurRadius=");
        sb.append(((BlurBackgroundImageView) aOSubscribeS358S0200000_3.l1).a);
        it.onError(new Throwable(StringBuilderCache.release(sb)));
    }

    public static final void subscribe$2(AOSubscribeS358S0200000_3 aOSubscribeS358S0200000_3, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Bitmap) aOSubscribeS358S0200000_3.l0) != null) {
            if (((BlurImageView) aOSubscribeS358S0200000_3.l1).a > 0) {
                Matrix matrix = new Matrix();
                matrix.postScale(r1.getWidth() / ((Bitmap) aOSubscribeS358S0200000_3.l0).getWidth(), ((BlurImageView) aOSubscribeS358S0200000_3.l1).getHeight() / ((Bitmap) aOSubscribeS358S0200000_3.l0).getHeight());
                Bitmap bitmap = (Bitmap) aOSubscribeS358S0200000_3.l0;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), ((Bitmap) aOSubscribeS358S0200000_3.l0).getHeight(), matrix, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(((BlurImageView) aOSubscribeS358S0200000_3.l1).getWidth(), ((BlurImageView) aOSubscribeS358S0200000_3.l1).getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                C1766370vxQ.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, ((BlurImageView) aOSubscribeS358S0200000_3.l1).a);
                it.onNext(new BitmapDrawable(((BlurImageView) aOSubscribeS358S0200000_3.l1).getContext().getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2));
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBlurDrawable fail: bitmap=");
        sb.append((Bitmap) aOSubscribeS358S0200000_3.l0);
        sb.append(", mBlurRadius=");
        sb.append(((BlurImageView) aOSubscribeS358S0200000_3.l1).a);
        it.onError(new Throwable(StringBuilderCache.release(sb)));
    }

    public static final void subscribe$1(AOSubscribeS358S0200000_3 aOSubscribeS358S0200000_3, ObservableEmitter emitter) throws IOException {
        int i;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ((ThumbProcessViewHolder) aOSubscribeS358S0200000_3.l0).LJIJI = System.currentTimeMillis();
        ThumbProcessViewHolder thumbProcessViewHolder = (ThumbProcessViewHolder) aOSubscribeS358S0200000_3.l0;
        int i2 = thumbProcessViewHolder.LJIJJLI;
        boolean z = true;
        ((ThumbProcessViewHolder) aOSubscribeS358S0200000_3.l0).LJJ = thumbProcessViewHolder.LJJ + 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadThumbs:start load for ");
        sb.append(((ThumbProcessViewHolder) aOSubscribeS358S0200000_3.l0).LIZLLL());
        sb.append("-[");
        sb.append(i2);
        sb.append("],now TaskCount:");
        sb.append(((ThumbProcessViewHolder) aOSubscribeS358S0200000_3.l0).LJJ);
        ALogger.d("ThumbProcessViewHolder", StringBuilderCache.release(sb));
        ThumbProcessViewHolder thumbProcessViewHolder2 = (ThumbProcessViewHolder) aOSubscribeS358S0200000_3.l0;
        C1830406zT c1830406zT = thumbProcessViewHolder2.LIZJ;
        Context context = thumbProcessViewHolder2.LIZ;
        String strLIZLLL = thumbProcessViewHolder2.LIZLLL();
        C20081113aw c20081113awLIZJ = ((ThumbProcessViewHolder) aOSubscribeS358S0200000_3.l0).LIZJ();
        c1830406zT.getClass();
        if (context != null && c20081113awLIZJ != null && strLIZLLL != null) {
            Rect rect = new Rect();
            int iLIZJ = c20081113awLIZJ.LIZJ(5);
            int iLIZJ2 = c20081113awLIZJ.LIZJ(6);
            int iLIZJ3 = c20081113awLIZJ.LIZJ(3);
            int iLIZJ4 = c20081113awLIZJ.LIZJ(4);
            int iLIZJ5 = c20081113awLIZJ.LIZJ(0);
            if (i2 + 1 > iLIZJ5) {
                i = iLIZJ5 - 1;
            } else {
                i = i2;
            }
            int i3 = iLIZJ2 * iLIZJ;
            int i4 = i / i3;
            int i5 = i % i3;
            int i6 = (i5 % iLIZJ) * iLIZJ3;
            rect.left = i6;
            int i7 = (i5 / iLIZJ) * iLIZJ4;
            rect.top = i7;
            rect.right = i6 + iLIZJ3;
            rect.bottom = i7 + iLIZJ4;
            try {
                String path = C1831206zb.LIZ(context).getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(path + "/live_longvideo_thumb/" + strLIZLLL + '/' + C1830406zT.LIZIZ(i4, c20081113awLIZJ), false);
                Intrinsics.checkNotNullExpressionValue(bitmapRegionDecoderNewInstance, "newInstance(...)");
                Bitmap bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect, null);
                bitmapRegionDecoderNewInstance.recycle();
                if (bitmapDecodeRegion != null) {
                    InterfaceC1830906zY interfaceC1830906zY = ((ThumbProcessViewHolder) aOSubscribeS358S0200000_3.l0).LIZJ.LIZ;
                    if (interfaceC1830906zY != null) {
                        interfaceC1830906zY.LIZIZ();
                    }
                    RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(((ThumbProcessViewHolder) aOSubscribeS358S0200000_3.l0).LIZ.getResources(), bitmapDecodeRegion);
                    Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableCreate, "create(...)");
                    roundedBitmapDrawableCreate.LIZLLL.setAntiAlias(true);
                    roundedBitmapDrawableCreate.invalidateSelf();
                    int i8 = ((ThumbProcessViewHolder) aOSubscribeS358S0200000_3.l0).LJ;
                    if (i8 == 3 || i8 == 4) {
                        roundedBitmapDrawableCreate.setCornerRadius(UtilityKotlinExtentionsKt.LIZIZ(8));
                    }
                    emitter.onNext(new C1830306zS(1000, i2, ((ThumbProcessViewHolder) aOSubscribeS358S0200000_3.l0).LJIJI, roundedBitmapDrawableCreate));
                    return;
                }
            } catch (FileNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.pl.see.thu2.thu3", "gthubit", "java/io/FileNotFoundException", ProfileManager.VERSION);
                ALogger.w("ThumbManager", "getThumbBitmap: cannot find file for " + strLIZLLL + '[' + i5 + "],skip");
            }
        }
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aOSubscribeS358S0200000_3.l1;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ThumbProcessViewHolder thumbProcessViewHolder3 = (ThumbProcessViewHolder) aOSubscribeS358S0200000_3.l0;
        long j = jCurrentTimeMillis - thumbProcessViewHolder3.LJIJ;
        thumbProcessViewHolder3.LIZJ.getClass();
        if (j <= 50) {
            z = false;
        }
        booleanRef.element = z;
        if (((Ref.BooleanRef) aOSubscribeS358S0200000_3.l1).element) {
            emitter.onNext(new C1830306zS(1001, i2, 0L, null));
        }
    }

    public AOSubscribeS358S0200000_3(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
