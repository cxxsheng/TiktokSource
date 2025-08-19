package X;

import android.text.style.CharacterStyle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* renamed from: X.0dgJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1063840dgJ<T extends CharacterStyle> extends AbstractC1063810dgG<T> {
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    @Override // X.AbstractC1063810dgG
    public final Sequence<MatchResult> LIZIZ(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return Regex.findAll$default((Regex) this.LIZLLL.getValue(), text, 0, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1063840dgJ(Class clazz) {
        super(clazz);
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, (AbstractC1063840dgJ<CharacterStyle>) 303));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, (AbstractC1063840dgJ<CharacterStyle>) 302));
    }
}
