package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* renamed from: X.0yJ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856690yJ6 {
    public static final Job LIZLLL(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return IMGrowthAsyncExtKt.LIZ(new C1856700yJ7(0), block);
    }

    public static final void LIZIZ(TextView textView, Float f) {
        float textSize;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (f != null) {
            textSize = f.floatValue();
        } else {
            textSize = textView.getTextSize() * PlatformAbility.LIZIZ.getShare().getBigFontScale();
        }
        textView.setTextSize(1, textSize);
    }

    public static final Unit LIZ(String str, Continuation continuation) {
        String str2;
        IMModuleTag iMModuleTag = IMModuleTag.SHARE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewShareContactList(");
        C1856700yJ7 c1856700yJ7 = (C1856700yJ7) continuation.getContext().get(C1856700yJ7.b);
        if (c1856700yJ7 != null) {
            str2 = c1856700yJ7.a;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(")==");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static void LIZJ(View view, Integer num, Integer num2, Integer num3, int i) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            num3 = null;
        }
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (num != null) {
                num.intValue();
                layoutParams.width = num.intValue();
                layoutParams.height = num.intValue();
            }
            if (num2 != null) {
                layoutParams.width = num2.intValue();
            }
            if (num3 != null) {
                layoutParams.height = num3.intValue();
            }
        }
    }
}
