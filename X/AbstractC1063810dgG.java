package X;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.MatchResult;

/* renamed from: X.0dgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1063810dgG<T extends CharacterStyle> {
    public final int LIZ;
    public final Class<T> LIZIZ;

    public abstract boolean LIZ(String str);

    public abstract Sequence<MatchResult> LIZIZ(CharSequence charSequence);

    public abstract TextExtraStruct LIZJ(CharacterStyle characterStyle, Editable editable);

    public abstract void LIZLLL(SpannableStringBuilder spannableStringBuilder, int i, int i2);

    public abstract boolean LJ(CharSequence charSequence);

    public abstract void LJFF(SpannableStringBuilder spannableStringBuilder);

    public AbstractC1063810dgG(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ = LivePhotoEditExperiments.DEFAULT;
        this.LIZIZ = clazz;
    }
}
