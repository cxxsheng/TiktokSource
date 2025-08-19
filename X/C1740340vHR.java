package X;

import android.content.Context;
import android.widget.ImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.experiment.ABIMEmojiOrderSetting;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vHR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740340vHR implements InterfaceC1741420vJB {
    public final EmojiChooseParams LIZ;
    public final Context LIZIZ;
    public final Lazy LIZJ;

    @Override // X.InterfaceC1741420vJB
    public final int LJII() {
        return 5;
    }

    @Override // X.InterfaceC1741420vJB
    public final C1741720vJf LJI() {
        return (C1741720vJf) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1741420vJB
    public final int LJ(int i) {
        Integer num;
        if (i != 0 || (num = (Integer) ABIMEmojiOrderSetting.LIZIZ().get(1)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // X.InterfaceC1741420vJB
    public final void LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIndicatorClick,selected=");
        sb.append(z);
        IMLog.LIZIZ("GifSearchIndicator", StringBuilderCache.release(sb));
        EmojiBusinessMobHelper.LIZLLL(this.LIZ);
        C1742330vKe.LIZ(this.LIZIZ, this.LIZ);
    }

    @Override // X.InterfaceC1741420vJB
    public final void LJFF(boolean z, ImageView redDot) {
        Intrinsics.checkNotNullParameter(redDot, "redDot");
        ViewExtensionKt.LJFF(redDot);
    }

    public C1740340vHR(Context context, EmojiChooseParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = params;
        this.LIZIZ = context;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 7));
    }
}
