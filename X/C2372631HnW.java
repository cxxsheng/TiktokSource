package X;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* renamed from: X.1HnW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372631HnW {
    public static String LIZ(InterfaceC2372641HnX interfaceC2372641HnX) {
        StringBuffer stringBuffer = new StringBuffer();
        if (interfaceC2372641HnX.v1()) {
            DecimalFormat decimalFormat = new DecimalFormat("0000", new DecimalFormatSymbols(Locale.ENGLISH));
            stringBuffer.append(decimalFormat.format(interfaceC2372641HnX.getYear()));
            if (interfaceC2372641HnX.a2() == 0) {
                return stringBuffer.toString();
            }
            decimalFormat.applyPattern("'-'00");
            stringBuffer.append(decimalFormat.format(interfaceC2372641HnX.a2()));
            if (interfaceC2372641HnX.LLLIIIL() == 0) {
                return stringBuffer.toString();
            }
            stringBuffer.append(decimalFormat.format(interfaceC2372641HnX.LLLIIIL()));
            if (interfaceC2372641HnX.hasTime()) {
                stringBuffer.append('T');
                decimalFormat.applyPattern("00");
                stringBuffer.append(decimalFormat.format(interfaceC2372641HnX.getHour()));
                stringBuffer.append(':');
                stringBuffer.append(decimalFormat.format(interfaceC2372641HnX.getMinute()));
                if (interfaceC2372641HnX.getSecond() != 0 || interfaceC2372641HnX.G() != 0) {
                    decimalFormat.applyPattern(":00.#########");
                    stringBuffer.append(decimalFormat.format(interfaceC2372641HnX.getSecond() + (interfaceC2372641HnX.G() / 1.0E9d)));
                }
                if (interfaceC2372641HnX.LJLIIIL()) {
                    int offset = interfaceC2372641HnX.getTimeZone().getOffset(interfaceC2372641HnX.Q1().getTimeInMillis());
                    if (offset == 0) {
                        stringBuffer.append('Z');
                    } else {
                        int i = offset / 3600000;
                        int iAbs = Math.abs((offset % 3600000) / 60000);
                        decimalFormat.applyPattern("+00;-00");
                        stringBuffer.append(decimalFormat.format(i));
                        decimalFormat.applyPattern(":00");
                        stringBuffer.append(decimalFormat.format(iAbs));
                    }
                }
            }
        }
        return stringBuffer.toString();
    }
}
