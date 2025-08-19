package X;

import android.graphics.Canvas;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tkj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1681620tkj {
    public abstract void LIZ(Aweme aweme);

    public abstract boolean LIZIZ();

    public abstract void LIZJ(Canvas canvas);

    public abstract int LIZLLL();

    public AbstractC1681620tkj(C1681650tkm seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        seekBar.getDrawers().add(this);
    }
}
