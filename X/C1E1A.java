package X;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageTyper;
import com.bytedance.android.formatapi.typer.TyperScene;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E1A, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E1A extends FormatLiveBaseMessage {
    public SpannableString LIZ;
    public boolean LJ;
    public long LJFF;
    public boolean LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public boolean LJIIJJI;
    public boolean LJIILIIL;
    public C1E1M LJIILLIIL;
    public int LJIIZILJ;
    public FormatLiveMessageTyper LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJIIIZ = "";
    public int LJIIJ = FormatLiveBaseMessage.MessageType.CHAT.getType();
    public String LJIIL = "";
    public boolean LJIILJJIL = true;
    public Spannable LJIILL = new SpannableString("");

    @Override // com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage
    public final int LIZ() {
        return this.LJIIJ;
    }

    public final void LIZJ() {
        if (this.LJIIZILJ != 0) {
            return;
        }
        final FormatLiveMessageTyper formatLiveMessageTyper = new FormatLiveMessageTyper();
        this.LJIJ = formatLiveMessageTyper;
        formatLiveMessageTyper.LIZIZ = this;
        String str = this.LJIIL;
        if (str != null) {
            boolean z = this.LJIILIIL;
            SpannableString spannableString = this.LIZ;
            if (spannableString != null) {
                boolean z2 = true;
                if (str.length() != 0 && z && spannableString.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" createTyper ");
                    sb.append((Object) spannableString);
                    ALogger.i("FormatLiveMessageTyper", StringBuilderCache.release(sb));
                    InterfaceC2279041E2h interfaceC2279041E2h = (InterfaceC2279041E2h) formatLiveMessageTyper.LIZ.getValue();
                    if (interfaceC2279041E2h != null) {
                        interfaceC2279041E2h.LJ(new C2278741E1d(str, TyperScene.FORMAT_LIVE), new C2279051E2i(new C1E2I(80L, false)));
                    }
                    InterfaceC2279041E2h interfaceC2279041E2h2 = (InterfaceC2279041E2h) formatLiveMessageTyper.LIZ.getValue();
                    if (interfaceC2279041E2h2 != null) {
                        interfaceC2279041E2h2.LIZJ(str, new InterfaceC2279161E2t() { // from class: X.1E1E
                            @Override // X.InterfaceC2279161E2t
                            public final void LIZ() {
                                C1E1M c1e1m = formatLiveMessageTyper.LIZJ;
                                if (c1e1m != null) {
                                    c1e1m.LIZ();
                                }
                            }

                            @Override // X.InterfaceC2279161E2t
                            public final void LIZIZ() {
                                FormatLiveMessageTyper formatLiveMessageTyper2 = formatLiveMessageTyper;
                                C1E1A c1e1a = formatLiveMessageTyper2.LIZIZ;
                                if (c1e1a != null) {
                                    c1e1a.LJIIZILJ = 2;
                                }
                                C1E1M c1e1m = formatLiveMessageTyper2.LIZJ;
                                if (c1e1m != null) {
                                    c1e1m.LIZIZ();
                                }
                            }

                            @Override // X.InterfaceC2279161E2t
                            public final void LIZJ() {
                                FormatLiveMessageTyper formatLiveMessageTyper2 = formatLiveMessageTyper;
                                C1E1A c1e1a = formatLiveMessageTyper2.LIZIZ;
                                if (c1e1a != null) {
                                    c1e1a.LJIIZILJ = 2;
                                    SpannableString spannableString2 = c1e1a.LIZ;
                                    if (spannableString2 != null) {
                                        SpannableString spannableString3 = new SpannableString(new SpannableStringBuilder(spannableString2).append((CharSequence) "..."));
                                        C1E1A c1e1a2 = formatLiveMessageTyper2.LIZIZ;
                                        if (c1e1a2 != null) {
                                            c1e1a2.LIZ = spannableString3;
                                        }
                                    }
                                }
                                C1E1M c1e1m = formatLiveMessageTyper.LIZJ;
                                if (c1e1m != null) {
                                    c1e1m.LIZJ();
                                }
                            }

                            @Override // X.InterfaceC2279161E2t
                            public final void LIZLLL(C1746880vRz data) {
                                Intrinsics.checkNotNullParameter(data, "data");
                                Spannable spannableLIZ = formatLiveMessageTyper.LIZ(data.LIZ);
                                C1E1A c1e1a = formatLiveMessageTyper.LIZIZ;
                                if (c1e1a != null) {
                                    Intrinsics.checkNotNullParameter(spannableLIZ, "<set-?>");
                                    c1e1a.LJIILL = spannableLIZ;
                                }
                                C1E1M c1e1m = formatLiveMessageTyper.LIZJ;
                                if (c1e1m != null) {
                                    c1e1m.LIZLLL(spannableLIZ);
                                }
                            }
                        });
                    }
                    C1E1A c1e1a = formatLiveMessageTyper.LIZIZ;
                    if (c1e1a != null) {
                        c1e1a.LJIIZILJ = 1;
                        if (c1e1a.LJIJI) {
                            ((ArrayList) formatLiveMessageTyper.LIZLLL).add(new Pair(0, Integer.valueOf(spannableString.length() - 1)));
                        }
                    }
                    InterfaceC2279041E2h interfaceC2279041E2h3 = (InterfaceC2279041E2h) formatLiveMessageTyper.LIZ.getValue();
                    if (interfaceC2279041E2h3 != null) {
                        String string = spannableString.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        C1E1A c1e1a2 = formatLiveMessageTyper.LIZIZ;
                        if (c1e1a2 != null) {
                            z2 = c1e1a2.LJIILJJIL;
                        }
                        interfaceC2279041E2h3.LJI(str, string, z2);
                    }
                }
            }
        }
    }

    public final void LIZIZ(C1CYY data) {
        FormatLiveMessageTyper formatLiveMessageTyper;
        C1E1A c1e1a;
        String str;
        SpannableString spannableString;
        SpannableStringBuilder spannableStringBuilder;
        int length;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.LJIIZILJ != 2 && (formatLiveMessageTyper = this.LJIJ) != null && (c1e1a = formatLiveMessageTyper.LIZIZ) != null && (str = c1e1a.LJIIL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" appendData ");
            sb.append(data.LIZIZ);
            ALogger.i("FormatLiveMessageTyper", StringBuilderCache.release(sb));
            int length2 = 0;
            if (data.LIZ.length() != 0 && Intrinsics.areEqual(data.LIZ, str)) {
                C1E1A c1e1a2 = formatLiveMessageTyper.LIZIZ;
                if (c1e1a2 != null) {
                    spannableString = c1e1a2.LIZ;
                } else {
                    spannableString = null;
                }
                if (data.LIZIZ.length() > 0) {
                    if (data.LIZLLL) {
                        List<Pair<Integer, Integer>> list = formatLiveMessageTyper.LIZLLL;
                        if (spannableString != null) {
                            length = spannableString.length();
                        } else {
                            length = 0;
                        }
                        Integer numValueOf = Integer.valueOf(length);
                        if (spannableString != null) {
                            length2 = spannableString.length();
                        }
                        ((ArrayList) list).add(new Pair(numValueOf, Integer.valueOf((length2 + data.LIZIZ.length()) - 1)));
                    }
                    if (spannableString != null) {
                        spannableStringBuilder = new SpannableStringBuilder(spannableString);
                    } else {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    spannableStringBuilder.append((CharSequence) data.LIZIZ);
                    String string = spannableStringBuilder.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    spannableString = new SpannableString(formatLiveMessageTyper.LIZ(string));
                    C1E1A c1e1a3 = formatLiveMessageTyper.LIZIZ;
                    if (c1e1a3 != null) {
                        c1e1a3.LIZ = spannableString;
                    }
                }
                InterfaceC2279041E2h interfaceC2279041E2h = (InterfaceC2279041E2h) formatLiveMessageTyper.LIZ.getValue();
                if (interfaceC2279041E2h != null) {
                    interfaceC2279041E2h.LJI(str, String.valueOf(spannableString), data.LIZJ);
                }
            }
        }
    }
}
