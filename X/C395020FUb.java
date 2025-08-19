package X;

import android.graphics.drawable.ColorDrawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0FUb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395020FUb {
    public static final C395020FUb LIZ = new C395020FUb();

    public static void LIZ(DuxTextView duxTextView) {
        Intrinsics.checkNotNullParameter(duxTextView, "<this>");
        duxTextView.setTextColor(ContextCompat.getColorStateList(duxTextView.getContext(), R.color.TextReverse));
    }

    public static void LIZIZ(DuxButton duxButton) {
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setIconTint(ContextCompat.getColorStateList(duxButton.getContext(), R.color.__res_0x7f0609ea));
        duxButton.setBackgroundTintList(ContextCompat.getColorStateList(duxButton.getContext(), R.color.__res_0x7f0609e2));
        duxButton.setTextColor(ContextCompat.getColorStateList(duxButton.getContext(), R.color.__res_0x7f0609ea));
    }

    public static void LIZLLL(CopyOnWriteArrayList copyOnWriteArrayList, Function1 predicate) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator it = copyOnWriteArrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) predicate.invoke(next)).booleanValue()) {
                copyOnWriteArrayList.remove(next);
            }
        }
    }

    public static void LJ(SmartImageView smartImageView, Integer num) {
        Intrinsics.checkNotNullParameter(smartImageView, "<this>");
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.LIZJ = C0FUK.LJFF;
        builderNewBuilder.LIZIZ = C0FUK.LJ;
        if (num != null && num.intValue() == 1) {
            builderNewBuilder.cornersRadius(C0FUK.LIZ);
        } else {
            builderNewBuilder.roundAsCircle(true);
        }
        smartImageView.setCircleOptions(builderNewBuilder.build());
    }

    public static void LJFF(SmartImageView smartImageView, boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(smartImageView, "<this>");
        if (z) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smartImageView.getContext(), R.color.__res_0x7f06002e);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26161823");
        }
        smartImageView.setPlaceholderImage(new ColorDrawable(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
    }

    public static void LIZJ(SmartImageView smartImageView, String str, String sceneTag) {
        Intrinsics.checkNotNullParameter(smartImageView, "<this>");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.callerId(sceneTag);
            lightenImageRequestBuilderLoad.display();
        }
    }
}
