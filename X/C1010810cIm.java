package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0cIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010810cIm implements InterfaceC1010880cIt {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Context LIZLLL;
    public final InterfaceC1010840cIp LJ;

    @Override // X.InterfaceC1010880cIt
    public final C823780WDd LIZ() {
        int i;
        String string;
        int i2 = this.LIZIZ;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    i = 0;
                } else {
                    i = R.drawable.__res_0x7f082a08;
                }
            } else {
                i = R.drawable.__res_0x7f082a07;
            }
        } else {
            i = R.drawable.__res_0x7f082a06;
        }
        String str = this.LIZJ;
        InterfaceC823770WDc interfaceC823770WDc = new InterfaceC823770WDc() { // from class: X.0cIn
            @Override // X.InterfaceC823770WDc
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C1010810cIm c1010810cIm = this.LIZ;
                InterfaceC1010840cIp interfaceC1010840cIp = c1010810cIm.LJ;
                if (interfaceC1010840cIp != null) {
                    interfaceC1010840cIp.LLIILZL(c1010810cIm.LIZJ);
                }
            }
        };
        int i3 = this.LIZ;
        Context context = this.LIZLLL;
        C0WOS c0wos = null;
        c0wos = null;
        String string2 = null;
        c0wos = null;
        c0wos = null;
        if (i2 == 2) {
            if (i3 != 1) {
                if (i3 == 2) {
                    string = context.getString(R.string.__res_0x7f116197);
                }
            } else {
                string = context.getString(R.string.__res_0x7f1161c7);
            }
            if (string != null && string.length() != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        string2 = context.getString(R.string.__res_0x7f11619a);
                    }
                } else {
                    string2 = context.getString(R.string.__res_0x7f1161c8);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) string);
                if (string2 != null && string2.length() != 0) {
                    int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) string, string2, 0, false, 6, (Object) null);
                    int[] iArr = {iLastIndexOf$default, iLastIndexOf$default + string2.length()};
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")), iArr[0], iArr[1], 34);
                    c0wos = new C0WOS(spannableStringBuilder, str);
                } else {
                    c0wos = new C0WOS(spannableStringBuilder, str);
                }
            }
        }
        return new C823780WDd(i, str, i2, interfaceC823770WDc, c0wos);
    }

    public C1010810cIm(int i, String itemText, Context context, LongPressDialogConfig config, InterfaceC1010840cIp interfaceC1010840cIp) {
        Intrinsics.checkNotNullParameter(itemText, "itemText");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = i;
        this.LIZIZ = 2;
        this.LIZJ = itemText;
        this.LIZLLL = context;
        this.LJ = interfaceC1010840cIp;
    }
}
