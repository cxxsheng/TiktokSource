package X;

import android.text.SpannableString;
import android.text.Spanned;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.VideoTipsViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.LongRange;

/* renamed from: X.0WwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC843550WwI {
    public final QContext LIZ;
    public final ViewModelLazy LIZIZ;
    public final ViewModelLazy LIZJ;
    public final ViewModelLazy LIZLLL;

    public void LIZLLL(boolean z) {
    }

    public void LJ() {
    }

    public void LJFF(long j, long j2) {
    }

    public void LJI(Long l) {
    }

    public LongRange LJII(long j) {
        return null;
    }

    public final VideoTipsViewModel LIZIZ() {
        return (VideoTipsViewModel) this.LIZIZ.getValue();
    }

    public final InterfaceC843780Wwf LIZJ() {
        return C842160Wu3.LIZ(this.LIZ.context());
    }

    public AbstractC843550WwI(QContext qContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.LIZ = qContext;
        int i = 0;
        this.LIZIZ = new ViewModelLazy(Reflection.getOrCreateKotlinClass(VideoTipsViewModel.class), new ALambdaS851S0100000_20(this, NitaOptAB.OPEN_ALL), AFLambdaS318S0000000_20.get$arr$(63), i);
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(62);
        this.LIZJ = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C845180Wyv.class), new ALambdaS851S0100000_20(this, 126), aFLambdaS318S0000000_20, i);
        this.LIZLLL = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C843710WwY.class), new ALambdaS851S0100000_20(this, 126), aFLambdaS318S0000000_20, i);
    }

    public static Spanned LIZ(String text, Object... spans) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(spans, "spans");
        SpannableString spannableString = new SpannableString(text);
        for (Object obj : spans) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, obj, 0, spannableString.length(), 33);
        }
        return spannableString;
    }
}
