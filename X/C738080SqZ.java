package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SqZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738080SqZ {
    public final int LIZ;
    public final Pair<Integer, Integer> LIZIZ;
    public final UIEvent<C734680Sl5> LIZJ;
    public final UIEvent<String> LIZLLL;
    public final UIEvent<Integer> LJ;
    public final VideoTextStickerInputLayoutHelper LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C738080SqZ)) {
            return false;
        }
        C738080SqZ c738080SqZ = (C738080SqZ) obj;
        return this.LIZ == c738080SqZ.LIZ && Intrinsics.areEqual(this.LIZIZ, c738080SqZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c738080SqZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c738080SqZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c738080SqZ.LJ) && Intrinsics.areEqual(this.LJFF, c738080SqZ.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Pair<Integer, Integer> pair = this.LIZIZ;
        int iHashCode = (i + (pair == null ? 0 : pair.hashCode())) * 31;
        UIEvent<C734680Sl5> uIEvent = this.LIZJ;
        int iHashCode2 = (iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<String> uIEvent2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Integer> uIEvent3 = this.LJ;
        return ((iHashCode3 + (uIEvent3 != null ? uIEvent3.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ADVEditorTextStickerEditorState(lastKeyboardHeight=");
        sb.append(this.LIZ);
        sb.append(", surfaceViewSize=");
        sb.append(this.LIZIZ);
        sb.append(", updatePanelData=");
        sb.append(this.LIZJ);
        sb.append(", updatePanelPage=");
        sb.append(this.LIZLLL);
        sb.append(", onKeyboardShow=");
        sb.append(this.LJ);
        sb.append(", mobHelper=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C738080SqZ LIZ(C738080SqZ c738080SqZ, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, int i) {
        int i2;
        Pair<Integer, Integer> pair;
        UIEvent uIEvent4 = uIEvent3;
        UIEvent uIEvent5 = uIEvent2;
        UIEvent uIEvent6 = uIEvent;
        if ((i & 1) != 0) {
            i2 = c738080SqZ.LIZ;
        } else {
            i2 = 0;
        }
        VideoTextStickerInputLayoutHelper mobHelper = null;
        if ((i & 2) != 0) {
            pair = c738080SqZ.LIZIZ;
        } else {
            pair = null;
        }
        if ((i & 4) != 0) {
            uIEvent6 = c738080SqZ.LIZJ;
        }
        if ((i & 8) != 0) {
            uIEvent5 = c738080SqZ.LIZLLL;
        }
        if ((i & 16) != 0) {
            uIEvent4 = c738080SqZ.LJ;
        }
        if ((i & 32) != 0) {
            mobHelper = c738080SqZ.LJFF;
        }
        c738080SqZ.getClass();
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        return new C738080SqZ(i2, pair, uIEvent6, uIEvent5, uIEvent4, mobHelper);
    }

    public C738080SqZ(int i, Pair<Integer, Integer> pair, UIEvent<C734680Sl5> uIEvent, UIEvent<String> uIEvent2, UIEvent<Integer> uIEvent3, VideoTextStickerInputLayoutHelper mobHelper) {
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        this.LIZ = i;
        this.LIZIZ = pair;
        this.LIZJ = uIEvent;
        this.LIZLLL = uIEvent2;
        this.LJ = uIEvent3;
        this.LJFF = mobHelper;
    }
}
