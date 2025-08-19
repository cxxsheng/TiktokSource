package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ad9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271120Ad9 {
    public final MusicPanel LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C271120Ad9)) {
            return false;
        }
        C271120Ad9 c271120Ad9 = (C271120Ad9) obj;
        return Intrinsics.areEqual(this.LIZ, c271120Ad9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c271120Ad9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c271120Ad9.LIZJ);
    }

    public final int hashCode() {
        MusicPanel musicPanel = this.LIZ;
        return ((((musicPanel == null ? 0 : musicPanel.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyMultiChorusData(musicPanel=");
        sb.append(this.LIZ);
        sb.append(", clickPosition=");
        sb.append(this.LIZIZ);
        sb.append(", clickButton=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C271120Ad9() {
        this(null, "", "");
    }

    public C271120Ad9(MusicPanel musicPanel, String clickPosition, String clickButton) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Intrinsics.checkNotNullParameter(clickButton, "clickButton");
        this.LIZ = musicPanel;
        this.LIZIZ = clickPosition;
        this.LIZJ = clickButton;
    }
}
