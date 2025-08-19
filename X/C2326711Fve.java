package X;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326711Fve {
    public final HashMap<Class<? extends InterfaceC2326071Fuc>, InterfaceC2326841Fvr<InterfaceC2326071Fuc>> LIZ = new HashMap<>();
    public final C2326751Fvi LIZIZ = new InterfaceC2326841Fvr<C2326881Fvv>() { // from class: X.1Fvi
        @Override // X.InterfaceC2326841Fvr
        public final SpannableStringBuilder LIZ(int i, Object obj) {
            SpannableStringBuilder spannableStringBuilder;
            AbstractC2326581FvR line = (AbstractC2326581FvR) obj;
            Intrinsics.checkNotNullParameter(line, "line");
            if (i <= 0) {
                spannableStringBuilder = new SpannableStringBuilder();
            } else if (i >= line.LIZIZ.length()) {
                spannableStringBuilder = new SpannableStringBuilder(line.LIZIZ);
            } else {
                String strSubstring = line.LIZIZ.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                spannableStringBuilder = new SpannableStringBuilder(strSubstring);
            }
            spannableStringBuilder.setSpan(new C2326811Fvo(C047S.LIZ(22)), 0, spannableStringBuilder.length(), 33);
            return spannableStringBuilder;
        }
    };
    public final HashMap<Class<? extends InterfaceC2326691Fvc>, InterfaceC2326831Fvq<InterfaceC2326691Fvc>> LIZJ = new HashMap<>();

    public final SpannableStringBuilder LIZLLL(InterfaceC2326071Fuc line) {
        Intrinsics.checkNotNullParameter(line, "line");
        InterfaceC2326841Fvr<InterfaceC2326071Fuc> interfaceC2326841Fvr = this.LIZ.get(line.getClass());
        if (interfaceC2326841Fvr == null) {
            interfaceC2326841Fvr = this.LIZIZ;
        }
        SpannableStringBuilder spannableStringBuilderLIZ = interfaceC2326841Fvr.LIZ(UserPublishActiveness.INVALID_VALUE, line);
        for (InterfaceC2326691Fvc interfaceC2326691Fvc : line.LIZIZ()) {
            InterfaceC2326831Fvq<InterfaceC2326691Fvc> interfaceC2326831Fvq = this.LIZJ.get(interfaceC2326691Fvc.getClass());
            if (interfaceC2326831Fvq != null) {
                interfaceC2326831Fvq.LIZ(interfaceC2326691Fvc, spannableStringBuilderLIZ);
                if (spannableStringBuilderLIZ != null) {
                }
            }
        }
        return spannableStringBuilderLIZ;
    }

    public final void LIZ(Class<? extends InterfaceC2326691Fvc> clazz, InterfaceC2326831Fvq<? extends InterfaceC2326691Fvc> render) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(render, "render");
        this.LIZJ.put(clazz, render);
    }

    public final void LIZIZ(Class<? extends InterfaceC2326071Fuc> clazz, InterfaceC2326841Fvr<? extends InterfaceC2326071Fuc> render) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(render, "render");
        this.LIZ.put(clazz, render);
    }

    public static SpannableStringBuilder LIZJ(C2326711Fve c2326711Fve, List lines) {
        Class<?> cls;
        int iLIZ;
        c2326711Fve.getClass();
        Intrinsics.checkNotNullParameter(lines, "lines");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator it = lines.iterator();
        int length = UserPublishActiveness.INVALID_VALUE;
        InterfaceC2326071Fuc interfaceC2326071Fuc = null;
        while (it.hasNext()) {
            InterfaceC2326071Fuc interfaceC2326071Fuc2 = (InterfaceC2326071Fuc) it.next();
            if (length > 0) {
                InterfaceC2326841Fvr<InterfaceC2326071Fuc> interfaceC2326841Fvr = c2326711Fve.LIZ.get(interfaceC2326071Fuc2.getClass());
                if (interfaceC2326841Fvr == null) {
                    interfaceC2326841Fvr = c2326711Fve.LIZIZ;
                }
                SpannableStringBuilder spannableStringBuilderLIZ = interfaceC2326841Fvr.LIZ(length, interfaceC2326071Fuc2);
                length -= interfaceC2326071Fuc2.LIZJ().length();
                for (InterfaceC2326691Fvc interfaceC2326691Fvc : interfaceC2326071Fuc2.LIZIZ()) {
                    InterfaceC2326831Fvq<InterfaceC2326691Fvc> interfaceC2326831Fvq = c2326711Fve.LIZJ.get(interfaceC2326691Fvc.getClass());
                    if (interfaceC2326831Fvq != null) {
                        interfaceC2326831Fvq.LIZ(interfaceC2326691Fvc, spannableStringBuilderLIZ);
                        if (spannableStringBuilderLIZ != null) {
                        }
                    }
                }
                if (spannableStringBuilder.length() > 0) {
                    if (interfaceC2326071Fuc != null) {
                        cls = interfaceC2326071Fuc.getClass();
                    } else {
                        cls = null;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(cls, interfaceC2326071Fuc2.getClass());
                    SpannableString spannableString = new SpannableString("\n \n");
                    if (zAreEqual) {
                        iLIZ = C047S.LIZ(8);
                    } else {
                        iLIZ = C047S.LIZ(12);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C2326811Fvo(iLIZ), 1, 2, 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                }
                spannableStringBuilder.append((CharSequence) spannableStringBuilderLIZ);
                interfaceC2326071Fuc = interfaceC2326071Fuc2;
            }
        }
        return spannableStringBuilder;
    }
}
