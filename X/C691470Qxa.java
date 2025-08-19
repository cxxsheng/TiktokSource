package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.record.TakePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.views.BaseRecordToolbarPrompt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691470Qxa extends BaseRecordToolbarPrompt {
    public static final C691470Qxa LIZJ = new C691470Qxa();
    public static final String LIZLLL = "take_photo_mode_keva";
    public static final String LJ = "take_photo_mode_prompt_shown";

    @Override // com.ss.android.ugc.aweme.views.BaseRecordToolbarPrompt
    public final String LJ() {
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.views.BaseRecordToolbarPrompt
    public final String LJFF() {
        return LIZLLL;
    }

    @Override // X.AbstractC425590Gfi
    public final void LIZJ(FragmentActivity activity, View icon, View view, String guideText) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(guideText, "guideText");
        InterfaceC1386040m3z interfaceC1386040m3z = this.LIZ;
        if (interfaceC1386040m3z != null) {
            interfaceC1386040m3z.LIZ();
        }
        TakePhotoMode takePhotoModeValueOf = TakePhotoMode.valueOf(guideText);
        int[] iArr = C691500Qxd.LIZ;
        int i3 = iArr[takePhotoModeValueOf.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                i = R.string.__res_0x7f11670a;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = R.string.__res_0x7f11670c;
        }
        int i4 = iArr[TakePhotoMode.valueOf(guideText).ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                i2 = R.string.__res_0x7f116709;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i2 = R.string.__res_0x7f11670b;
        }
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d29df, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u4k);
        textView.setText(activity.getString(i));
        Intrinsics.checkNotNull(textView);
        C1111104Gc.LIZJ(textView, 15.0f);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u4d);
        textView2.setText(activity.getString(i2));
        Intrinsics.checkNotNull(textView2);
        C1111104Gc.LIZJ(textView2, 13.0f);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
        C1386130m48 c1386130m48 = new C1386130m48();
        c1386130m48.LIZ.LIZLLL = false;
        c1386130m48.LIZLLL(viewInflate);
        C1386110m46 c1386110m46 = c1386130m48.LIZ;
        c1386110m46.LJ = false;
        c1386110m46.LIZIZ = PageSessionHandleDelay.DEFAULT;
        c1386130m48.LIZ(-1);
        int i5 = -((int) UIUtils.dip2Px(activity, 4.0f));
        C1386110m46 c1386110m462 = c1386130m48.LIZ;
        c1386110m462.LJI = i5;
        c1386110m462.LJJ = new InterfaceC1386190m4E() { // from class: X.0QxZ
            @Override // X.InterfaceC1386190m4E
            public final void bubbleDismiss() {
                C691470Qxa.LIZJ.LIZ = null;
            }
        };
        InterfaceC1386040m3z interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activity, 1674, c1386130m48);
        this.LIZ = interfaceC1386040m3zLIZ;
        if (interfaceC1386040m3zLIZ != null) {
            interfaceC1386040m3zLIZ.LJIILIIL(icon, 3, true);
        }
        LJI();
    }
}
