package X;

import android.graphics.Path;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666690Pyi extends C0Q7C {
    public final int LIZIZ;
    public final int LIZJ;
    public final C667060PzJ LIZLLL;

    @Override // X.C0Q7C
    public final Path LIZIZ(int i, int i2, int i3) {
        int size = this.LIZLLL.LIZLLL.size();
        if (i >= 0 && i < size) {
            C667060PzJ c667060PzJ = this.LIZLLL;
            C0CFS c0cfs = c667060PzJ.LIZJ;
            int i4 = c0cfs.LIZ;
            if (i4 <= 0) {
                i4 = 0;
            }
            int i5 = c0cfs.LIZIZ;
            if (i5 <= 0) {
                i5 = 0;
            }
            C664340Puv c664340Puv = c667060PzJ.LIZLLL.get(i);
            int i6 = c664340Puv.LIZJ + i4 + this.LIZIZ + i2;
            int i7 = c664340Puv.LIZLLL + i5 + this.LIZJ + i3;
            int i8 = c664340Puv.LJ + i6;
            int i9 = c664340Puv.LJFF + i7;
            boolean z = C666540PyT.LIZ;
            C666540PyT.LIZ("LayoutConfigV2", "[MultiLinkCommonClipStrategyV2] call getPathFromPosition: " + i + ", rect[" + i6 + ", " + i7 + ", " + i8 + ", " + i9 + "], seatItem[" + c664340Puv.LIZJ + ", " + c664340Puv.LIZLLL + ", " + c664340Puv.LJ + ", " + c664340Puv.LJFF + "], originOffset[" + i4 + ", " + i5 + ']', false);
            Path path = new Path();
            path.addRect((float) i6, (float) i7, (float) i8, (float) i9, Path.Direction.CW);
            return path;
        }
        return new Path();
    }

    @Override // X.C0Q7C
    public final Path LIZJ(float f, float f2, int i) {
        int size = this.LIZLLL.LIZLLL.size();
        if (i >= 0 && i < size) {
            C667060PzJ c667060PzJ = this.LIZLLL;
            C0CFS c0cfs = c667060PzJ.LIZJ;
            int i2 = c0cfs.LIZ;
            if (i2 <= 0) {
                i2 = 0;
            }
            int i3 = c0cfs.LIZIZ;
            if (i3 <= 0) {
                i3 = 0;
            }
            C664340Puv c664340Puv = c667060PzJ.LIZLLL.get(i);
            int i4 = c664340Puv.LIZJ + i2 + this.LIZIZ;
            int i5 = c664340Puv.LIZLLL + i3 + this.LIZJ;
            int i6 = c664340Puv.LJ + i4;
            int i7 = c664340Puv.LJFF + i5;
            boolean z = C666540PyT.LIZ;
            C666540PyT.LIZ("LayoutConfigV2", "[MultiLinkCommonClipStrategyV2] call getPathFromPosition: " + i + ", rect[" + i4 + ", " + i5 + ", " + i6 + ", " + i7 + "], seatItem[" + c664340Puv.LIZJ + ", " + c664340Puv.LIZLLL + ", " + c664340Puv.LJ + ", " + c664340Puv.LJFF + "], originOffset[" + i2 + ", " + i3 + "], rx=" + f + ", ry=" + f2, false);
            Path path = new Path();
            if (f == 0.0f && f2 == 0.0f) {
                path.addRect(i4, i5, i6, i7, Path.Direction.CW);
                return path;
            }
            path.addRoundRect(i4, i5, i6, i7, f, f2, Path.Direction.CW);
            return path;
        }
        return new Path();
    }

    public C666690Pyi(int i, int i2, int i3, LinkWindowLayoutConfig layoutConfig) {
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        this.LIZIZ = 0;
        this.LIZJ = i;
        C667060PzJ c667060PzJ = layoutConfig.LJIILL;
        if (c667060PzJ == null) {
            C1484260ocP.LIZJ("ttlive_link", new Exception("MultiLinkCommonClipStrategyV2 layoutConfigV2Result is null"), false);
            Pair pairLIZ = C311790C3y.LIZ();
            C670840QCx c670840QCx = C668690Q4q.LIZ;
            this.LIZLLL = C668690Q4q.LIZ(layoutConfig, new Triple(Integer.valueOf(i2), Integer.valueOf(i3), "init MultiLinkCommonClipStrategyV2#backup"), pairLIZ);
            return;
        }
        Intrinsics.checkNotNull(c667060PzJ);
        this.LIZLLL = c667060PzJ;
    }
}
