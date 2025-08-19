package X;

import androidx.core.content.ContextCompat;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836850xn6 {
    public final DuxTextView LIZ;
    public final Function0<Unit> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public String LJ;
    public final List<Integer> LJFF;

    public final void LIZIZ(boolean z, String str) {
        DuxTextView duxTextView = this.LIZ;
        duxTextView.setEnabled(z);
        duxTextView.setText(str);
        duxTextView.setBackgroundResource(this.LIZJ);
        duxTextView.setTextColor(ContextCompat.getColorStateList(duxTextView.getContext(), this.LIZLLL));
    }

    public C1836850xn6(DuxTextView confirmButton, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(confirmButton, "confirmButton");
        this.LIZ = confirmButton;
        this.LIZIZ = function0;
        this.LIZJ = R.drawable.im_group_enter_confirm_button_bg_v2;
        this.LIZLLL = R.color.__res_0x7f060fb0;
        this.LJFF = CollectionsKt__CollectionsJVMKt.listOf(9);
    }

    public static int LIZ(int i, Integer num) {
        if (num != null) {
            if (num.intValue() != 7515 && num.intValue() != 7516 && num.intValue() != 7517) {
                if (num.intValue() != 7549 && num.intValue() != 7519) {
                    if (num.intValue() == 7507) {
                        return 4;
                    }
                    int i2 = 7606;
                    if (num.intValue() != 7606) {
                        if (num.intValue() == 7520) {
                            return 8;
                        }
                        if (num.intValue() != 7521 && num.intValue() != 7522) {
                            if (num.intValue() == 7602) {
                                return 9;
                            }
                            if (num.intValue() == 7601) {
                                return 10;
                            }
                            if (num.intValue() != 7534 && num.intValue() != 7541 && num.intValue() != 7834 && num.intValue() != 7803) {
                                i2 = 7819;
                                if (num.intValue() != 7819) {
                                    i2 = 7820;
                                    if (num.intValue() != 7820) {
                                        i2 = 7822;
                                        if (num.intValue() != 7822) {
                                            i2 = 7823;
                                            if (num.intValue() != 7823) {
                                                i2 = 7824;
                                                if (num.intValue() != 7824) {
                                                    i2 = 7825;
                                                    if (num.intValue() != 7825) {
                                                        i2 = 7821;
                                                        if (num.intValue() != 7821) {
                                                            i2 = 7840;
                                                            if (num.intValue() != 7840) {
                                                                i2 = 7841;
                                                                if (num.intValue() != 7841) {
                                                                    i2 = 7700;
                                                                    if (num.intValue() != 7700) {
                                                                        if (num.intValue() != 7535) {
                                                                            return i;
                                                                        }
                                                                        return 12;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                return 11;
                            }
                        } else {
                            return 7;
                        }
                    }
                    return i2;
                }
                return 12;
            }
            return 2;
        }
        return i;
    }
}
