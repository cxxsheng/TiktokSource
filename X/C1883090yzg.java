package X;

import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.UnderlineSpan;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0yzg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883090yzg implements InputFilter {
    public final int a;
    public final Function1<Boolean, Unit> b;
    public int c;

    public static boolean LIZIZ(int i) {
        if (128 > i) {
            return false;
        }
        if (i >= 688) {
            if (768 > i) {
                return false;
            }
            if (i >= 1024) {
                if (1536 > i) {
                    return false;
                }
                if (i >= 1792) {
                    if (3072 > i) {
                        return false;
                    }
                    if (i >= 3200) {
                        if (7616 > i) {
                            return false;
                        }
                        if (i >= 7680 && i >= 7936) {
                            if (8192 > i) {
                                return false;
                            }
                            if (i >= 8352) {
                                if (8400 > i) {
                                    return false;
                                }
                                if (i >= 8528) {
                                    if (8592 > i) {
                                        return false;
                                    }
                                    if (i >= 9216) {
                                        if (9312 > i) {
                                            return false;
                                        }
                                        if (i >= 9728 && i >= 10224) {
                                            if (10496 > i) {
                                                return false;
                                            }
                                            if (i >= 10752) {
                                                if (11008 > i) {
                                                    return false;
                                                }
                                                if (i >= 11264) {
                                                    if (11360 > i) {
                                                        return false;
                                                    }
                                                    if (i >= 11392) {
                                                        if (11776 > i) {
                                                            return false;
                                                        }
                                                        if (i >= 11904) {
                                                            if (42128 > i) {
                                                                return false;
                                                            }
                                                            if (i >= 42192) {
                                                                if (57344 > i) {
                                                                    return false;
                                                                }
                                                                if (i >= 63744) {
                                                                    if (65024 > i) {
                                                                        return false;
                                                                    }
                                                                    if (i >= 65040) {
                                                                        if (65072 > i) {
                                                                            return false;
                                                                        }
                                                                        if (i >= 65104) {
                                                                            if (126976 > i) {
                                                                                return false;
                                                                            }
                                                                            if (i >= 127024) {
                                                                                if (127136 > i) {
                                                                                    return false;
                                                                                }
                                                                                if (i >= 127232 && i >= 128592) {
                                                                                    if (128640 > i) {
                                                                                        return false;
                                                                                    }
                                                                                    if (i >= 128768) {
                                                                                        if (129296 > i) {
                                                                                            return false;
                                                                                        }
                                                                                        if (i >= 129388 && (129408 > i || i >= 129505)) {
                                                                                            return false;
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
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1883090yzg(int i, Function1<? super Boolean, Unit> thresholdWatcher) {
        Intrinsics.checkNotNullParameter(thresholdWatcher, "thresholdWatcher");
        this.a = i;
        this.b = thresholdWatcher;
    }

    public static int LIZ(int i, int i2, CharSequence charSequence) {
        int i3 = 0;
        while (i < i2) {
            char cCharAt = charSequence.charAt(i);
            if (LIZIZ(Character.codePointAt(charSequence, i))) {
                i3 += 2;
                i++;
            } else if (cCharAt != '\n') {
                if ((19968 <= cCharAt && cCharAt < 40870) || ((!Character.isLetter(cCharAt) || (!Character.isUpperCase(cCharAt) && !Character.isLowerCase(cCharAt))) && !(!Character.isLetterOrDigit(cCharAt)) && !Character.isDigit(cCharAt))) {
                    i3 += 2;
                } else {
                    i3++;
                }
            }
            i++;
        }
        return i3;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence source, int i, int i2, Spanned dest, int i3, int i4) {
        boolean z;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        if (Intrinsics.areEqual(source, "\n")) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotesMomentBubbleFilter source -> ");
        sb.append((Object) source);
        sb.append(", start -> ");
        sb.append(i);
        sb.append(", end -> ");
        sb.append(i2);
        sb.append(", dest -> ");
        sb.append((Object) dest);
        sb.append(", destStart -> ");
        sb.append(i3);
        sb.append(", destEnd -> ");
        sb.append(i4);
        C1771850w6G.LIZ("NotesMoment", StringBuilderCache.release(sb));
        int iLIZ = LIZ(0, dest.length(), dest) - LIZ(i3, i4, dest);
        this.c = iLIZ;
        int i5 = this.a - iLIZ;
        if (i5 <= 0) {
            this.b.invoke(Boolean.TRUE);
            return "";
        }
        int iLIZ2 = LIZ(i, i2, source);
        if (source instanceof Spanned) {
            Iterator it = ArrayIteratorKt.iterator(((Spanned) source).getSpans(0, source.length(), Object.class));
            while (it.hasNext()) {
                if (it.next() instanceof UnderlineSpan) {
                    z = true;
                    break;
                }
            }
            z = false;
            source = new Regex("\n").replace(source, "");
        } else {
            z = false;
            source = new Regex("\n").replace(source, "");
        }
        if (i5 >= iLIZ2) {
            this.c += iLIZ2;
            this.b.invoke(Boolean.FALSE);
        } else {
            this.c = this.a;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                if (i6 >= source.length()) {
                    break;
                }
                char cCharAt = source.charAt(i6);
                if (LIZIZ(Character.codePointAt(source, i6))) {
                    i7 += 2;
                    i6++;
                } else if ((19968 <= cCharAt && cCharAt < 40870) || ((!Character.isLetter(cCharAt) || (!Character.isUpperCase(cCharAt) && !Character.isLowerCase(cCharAt))) && !(!Character.isLetterOrDigit(cCharAt)) && !Character.isDigit(cCharAt))) {
                    i7 += 2;
                } else {
                    i7++;
                }
                i6++;
                if (i7 > i5) {
                    i6--;
                    break;
                }
            }
            this.b.invoke(Boolean.TRUE);
            source = source.subSequence(i, i6);
            if (z) {
                SpannableString spannableString = new SpannableString(source);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new UnderlineSpan(), 0, source.length(), 33);
                return spannableString;
            }
        }
        return source;
    }
}
