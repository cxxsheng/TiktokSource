package X;

import java.util.HashSet;

/* renamed from: X.1Hua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2377011Hua {
    public static void LIZ(StringBuilder sb, C2376991HuY c2376991HuY, InterfaceC2377061Huf interfaceC2377061Huf) {
        sb.append("Grammar{id=0x");
        sb.append(Integer.toHexString(System.identityHashCode(interfaceC2377061Huf)));
        sb.append(",name=\"");
        sb.append(interfaceC2377061Huf.name());
        sb.append('\"');
        if (((HashSet) c2376991HuY.LIZ).contains(Integer.valueOf(System.identityHashCode(interfaceC2377061Huf)))) {
            sb.append(",[...]");
        } else {
            ((HashSet) c2376991HuY.LIZ).add(Integer.valueOf(System.identityHashCode(interfaceC2377061Huf)));
            sb.append(",tokens=[");
            boolean z = true;
            for (InterfaceC2377071Hug interfaceC2377071Hug : interfaceC2377061Huf.LIZ()) {
                if (z) {
                    z = false;
                } else {
                    sb.append(',');
                }
                LIZJ(sb, c2376991HuY, interfaceC2377071Hug);
            }
            sb.append(']');
        }
        sb.append('}');
    }

    public static void LIZJ(StringBuilder sb, C2376991HuY c2376991HuY, InterfaceC2377071Hug interfaceC2377071Hug) {
        sb.append("Token{id=0x");
        sb.append(Integer.toHexString(System.identityHashCode(interfaceC2377071Hug)));
        sb.append(",name=\"");
        sb.append(interfaceC2377071Hug.name());
        sb.append('\"');
        if (((HashSet) c2376991HuY.LIZ).contains(Integer.valueOf(System.identityHashCode(interfaceC2377071Hug)))) {
            sb.append(",[...]");
        } else {
            ((HashSet) c2376991HuY.LIZ).add(Integer.valueOf(System.identityHashCode(interfaceC2377071Hug)));
            sb.append(",patterns=[");
            boolean z = true;
            for (InterfaceC2377051Hue interfaceC2377051Hue : interfaceC2377071Hug.LIZ()) {
                if (z) {
                    z = false;
                } else {
                    sb.append(',');
                }
                LIZIZ(sb, c2376991HuY, interfaceC2377051Hue);
            }
            sb.append(']');
        }
        sb.append('}');
    }

    public static void LIZIZ(StringBuilder sb, C2376991HuY c2376991HuY, InterfaceC2377051Hue interfaceC2377051Hue) {
        sb.append("Pattern{id=0x");
        sb.append(Integer.toHexString(System.identityHashCode(interfaceC2377051Hue)));
        if (((HashSet) c2376991HuY.LIZ).contains(Integer.valueOf(System.identityHashCode(interfaceC2377051Hue)))) {
            sb.append(",[...]");
        } else {
            ((HashSet) c2376991HuY.LIZ).add(Integer.valueOf(System.identityHashCode(interfaceC2377051Hue)));
            sb.append(",regex=\"");
            sb.append(interfaceC2377051Hue.LIZIZ());
            sb.append('\"');
            if (interfaceC2377051Hue.LIZJ()) {
                sb.append(",lookbehind=true");
            }
            if (interfaceC2377051Hue.LIZ()) {
                sb.append(",greedy=true");
            }
            if (interfaceC2377051Hue.alias() != null) {
                sb.append(",alias=\"");
                sb.append(interfaceC2377051Hue.alias());
                sb.append('\"');
            }
            InterfaceC2377061Huf interfaceC2377061HufLIZLLL = interfaceC2377051Hue.LIZLLL();
            if (interfaceC2377061HufLIZLLL != null) {
                sb.append(",inside=");
                LIZ(sb, c2376991HuY, interfaceC2377061HufLIZLLL);
            }
        }
        sb.append('}');
    }
}
