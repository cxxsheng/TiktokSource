package X;

import android.view.View;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vG8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739530vG8 {
    public final View LIZ;
    public final BaseEmoji LIZIZ;
    public final C1739000vFH LIZJ;
    public final int LIZLLL;
    public int LJ;
    public int LJFF;
    public EmojiChooseParams LJI;
    public boolean LJII;
    public Function2<? super BaseEmoji, ? super Author, Unit> LJIIIIZZ;
    public Author LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public String LJIILIIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1739530vG8) {
            return CheckNpe.checkEqual(((C1739530vG8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EmojiPopParams:%s,%s,%s,%s", LIZ());
    }

    public C1739530vG8(View contextView, BaseEmoji emoji, C1739000vFH mobParams, int i) {
        Intrinsics.checkNotNullParameter(contextView, "contextView");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = contextView;
        this.LIZIZ = emoji;
        this.LIZJ = mobParams;
        this.LIZLLL = i;
        this.LJII = true;
    }
}
