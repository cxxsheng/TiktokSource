package Y;

import X.C0SZZ;
import X.C527200KfD;
import X.C727620SZh;
import X.C739550Ssw;
import X.C739560Ssx;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.LiveShareInfoStruct;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AOSubscribeS53S1200000_17 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C0SZZ> observableEmitter) throws Throwable {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS53S1200000_17 aOSubscribeS53S1200000_17, ObservableEmitter it) throws Throwable {
        LiveShareInfoStruct liveShareInfoStruct;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aOSubscribeS53S1200000_17.s0);
        sb.append(System.currentTimeMillis());
        sb.append(".png");
        String strRelease = StringBuilderCache.release(sb);
        TextView textView = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) aOSubscribeS53S1200000_17.l1), R.layout.__res_0x7f0d02f8, null, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o_v_res_0x7f0a660a);
        }
        InteractStickerStruct interactStickerStruct = ((C739550Ssw) aOSubscribeS53S1200000_17.l2).LIZJ;
        if (interactStickerStruct != null && (liveShareInfoStruct = interactStickerStruct.liveShareInfo) != null && liveShareInfoStruct.status == 1000) {
            if (textView != null) {
                textView.setText(((Context) aOSubscribeS53S1200000_17.l1).getString(R.string.__res_0x7f1107b2));
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(C727620SZh.LIZ((Context) aOSubscribeS53S1200000_17.l1));
        } else {
            if (textView != null) {
                textView.setText(((Context) aOSubscribeS53S1200000_17.l1).getString(R.string.__res_0x7f1107d8));
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(C727620SZh.LIZIZ((Context) aOSubscribeS53S1200000_17.l1));
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setDrawingCacheEnabled(true);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.layout(0, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getMeasuredHeight());
        Bitmap drawingCache = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getDrawingCache();
        C0SZZ c0szz = new C0SZZ(strRelease);
        if (drawingCache != null) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawingCache);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            c0szz.LIZIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
            c0szz.LIZJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.destroyDrawingCache();
            if (C527200KfD.LIZIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, strRelease)) {
                it.onNext(c0szz);
                it.onComplete();
                return;
            }
        }
        it.onError(new Exception("save failed"));
    }

    public static final void subscribe$1(AOSubscribeS53S1200000_17 aOSubscribeS53S1200000_17, ObservableEmitter it) throws Throwable {
        LiveShareInfoStruct liveShareInfoStruct;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aOSubscribeS53S1200000_17.s0);
        sb.append(System.currentTimeMillis());
        sb.append(".png");
        String strRelease = StringBuilderCache.release(sb);
        TextView textView = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) aOSubscribeS53S1200000_17.l1), R.layout.__res_0x7f0d02f8, null, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o_v_res_0x7f0a660a);
        }
        InteractStickerStruct interactStickerStruct = ((C739560Ssx) aOSubscribeS53S1200000_17.l2).LIZIZ;
        if (interactStickerStruct != null && (liveShareInfoStruct = interactStickerStruct.liveShareInfo) != null && liveShareInfoStruct.status == 1000) {
            if (textView != null) {
                textView.setText(((Context) aOSubscribeS53S1200000_17.l1).getString(R.string.__res_0x7f1107b2));
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(C727620SZh.LIZ((Context) aOSubscribeS53S1200000_17.l1));
        } else {
            if (textView != null) {
                textView.setText(((Context) aOSubscribeS53S1200000_17.l1).getString(R.string.__res_0x7f1107d8));
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(C727620SZh.LIZIZ((Context) aOSubscribeS53S1200000_17.l1));
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setDrawingCacheEnabled(true);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.layout(0, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getMeasuredHeight());
        Bitmap drawingCache = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getDrawingCache();
        C0SZZ c0szz = new C0SZZ(strRelease);
        if (drawingCache != null) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawingCache);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            c0szz.LIZIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
            c0szz.LIZJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.destroyDrawingCache();
            if (C527200KfD.LIZIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, strRelease)) {
                it.onNext(c0szz);
                it.onComplete();
                return;
            }
        }
        it.onError(new Exception("save failed"));
    }

    public AOSubscribeS53S1200000_17(String str, Object obj, Object obj2, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
