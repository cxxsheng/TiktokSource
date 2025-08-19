package Y;

import android.content.Context;
import android.graphics.drawable.NinePatchDrawable;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.emoji.bean.BackgroundImage;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import java.util.concurrent.Callable;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public class ACallableS2S1301000_29 implements Callable {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS2S1301000_29 aCallableS2S1301000_29) {
        if (aCallableS2S1301000_29.i4 == 0) {
            int i = DanmuEmojiUtil.LIZ;
            return DanmuEmojiUtil.LJII((NinePatchDrawable) aCallableS2S1301000_29.l1, (BackgroundImage) aCallableS2S1301000_29.l2, aCallableS2S1301000_29.s0, (Context) aCallableS2S1301000_29.l3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 53, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        int i2 = DanmuEmojiUtil.LIZ;
        return DanmuEmojiUtil.LJIIIIZZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 66, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), (Context) aCallableS2S1301000_29.l3, (NinePatchDrawable) aCallableS2S1301000_29.l1, (BackgroundImage) aCallableS2S1301000_29.l2, aCallableS2S1301000_29.s0);
    }

    public static final Object call$1(ACallableS2S1301000_29 aCallableS2S1301000_29) {
        if (aCallableS2S1301000_29.i4 == 0) {
            int i = DanmuEmojiUtil.LIZ;
            return DanmuEmojiUtil.LJII((NinePatchDrawable) aCallableS2S1301000_29.l1, (BackgroundImage) aCallableS2S1301000_29.l2, aCallableS2S1301000_29.s0, (Context) aCallableS2S1301000_29.l3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        int i2 = DanmuEmojiUtil.LIZ;
        return DanmuEmojiUtil.LJIIIIZZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), (Context) aCallableS2S1301000_29.l3, (NinePatchDrawable) aCallableS2S1301000_29.l1, (BackgroundImage) aCallableS2S1301000_29.l2, aCallableS2S1301000_29.s0);
    }

    public ACallableS2S1301000_29(int i, int i2, Context context, NinePatchDrawable ninePatchDrawable, BackgroundImage backgroundImage, String str, int i3) {
        this.$t = i3;
        this.i4 = i;
        this.l1 = ninePatchDrawable;
        this.l2 = backgroundImage;
        this.s0 = str;
        this.l3 = context;
    }
}
