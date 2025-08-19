package X;

import Y.AObjectS144S0100000_4;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09FN, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09FN extends C09FV {
    public final SimpleDateFormat d = new SimpleDateFormat("yyyy年MM月dd日", Locale.getDefault());

    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        HolderRootVM holderRootVMU = U();
        if (holderRootVMU != null) {
            mutableLiveData = holderRootVMU.b;
        } else {
            mutableLiveData = null;
        }
        X(mutableLiveData, new AObjectS144S0100000_4(this, 217));
    }

    public final void b0(int i, SpannableStringBuilder spannableStringBuilder) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
        spannableStringBuilder.append("丨");
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
    }
}
