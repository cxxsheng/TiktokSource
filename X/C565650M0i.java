package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0M0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565650M0i {
    public static final boolean LIZIZ() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 375, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return true;
        }
        return false;
    }

    public static final SpannableStringBuilder LIZ(Context context, Aweme aweme, float f, int i) {
        String desc;
        String strValueOf;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        TeenAlbumInfo teenAlbumInfo;
        TeenAlbumStatus status;
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme == null || (desc = aweme.getDesc()) == null) {
            desc = "暂无描述";
        }
        Object objValueOf = null;
        if (C1667410tNo.LJI(aweme)) {
            if (aweme != null && (teenAlbumInfo = aweme.teenAlbumInfo) != null && (status = teenAlbumInfo.getStatus()) != null) {
                objValueOf = status.getCurrentEpisode();
            }
            strValueOf = String.valueOf(objValueOf);
        } else {
            if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
                objValueOf = Long.valueOf(mixStatisStruct.currentEpisode);
            }
            strValueOf = String.valueOf(objValueOf);
        }
        String string = context.getResources().getString(R.string.__res_0x7f1150eb, strValueOf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.append((CharSequence) " | ");
        spannableStringBuilder.setSpan(new C2209308eO(f, C555070Lj4.LIZ(i)), string.length() + 1, string.length() + 2, 33);
        spannableStringBuilder.append((CharSequence) desc);
        return spannableStringBuilder;
    }
}
