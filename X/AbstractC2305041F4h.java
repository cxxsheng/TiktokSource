package X;

import X.C1F45;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.internal.format.parser.ParseException;

/* renamed from: X.1F4h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2305041F4h<T, U extends C1F45<U>> implements InterfaceC1760100vnJ<T> {
    public abstract C1F4Q<U> LIZIZ();

    public abstract U LIZJ();

    public abstract T LIZLLL(U u);

    @Override // X.InterfaceC1760100vnJ
    public final T LIZ(CharSequence input) {
        String strRelease;
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            C1F42<U> commands = LIZIZ().LIZJ;
            Intrinsics.checkNotNullParameter(commands, "commands");
            try {
                return LIZLLL(C1F44.LIZ(commands, input, LIZJ()));
            } catch (IllegalArgumentException e) {
                String message = e.getMessage();
                if (message == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("The value parsed from '");
                    sb.append((Object) input);
                    sb.append("' is invalid");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(message);
                    sb2.append(" (when parsing '");
                    sb2.append((Object) input);
                    sb2.append("')");
                    strRelease = StringBuilderCache.release(sb2);
                }
                throw new DateTimeFormatException(strRelease, e);
            }
        } catch (ParseException e2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Failed to parse value from '");
            sb3.append((Object) input);
            sb3.append('\'');
            throw new DateTimeFormatException(StringBuilderCache.release(sb3), e2);
        }
    }
}
