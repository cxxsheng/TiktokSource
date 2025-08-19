package X;

import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.annotation.Alignment;
import com.dragon.reader.lib.interfaces.IEpubLine;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.parser.normal.line.DragonMarkingLine;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1Bh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215711Bh0 {
    public final ArrayList<InterfaceC2215881BhH> LIZ = new ArrayList<>();
    public final C2215701Bgz LIZIZ = new InterfaceC2215871BhG() { // from class: X.1Bgz
        @Override // X.InterfaceC2215871BhG
        public final void LIZ() {
            this.LIZ.getClass();
        }

        @Override // X.InterfaceC2215871BhG
        public final int getBottomSpaceHeight() {
            IReaderConfig readerConfig = this.LIZ.LIZJ.getReaderConfig();
            Intrinsics.checkExpressionValueIsNotNull(readerConfig, "client.readerConfig");
            return readerConfig.getBottomSpaceHeight();
        }

        @Override // X.InterfaceC2215871BhG
        public final void LIZIZ(List list) {
            float indentOffset;
            float fCoerceAtLeast;
            IDragonLine iDragonLine = (IDragonLine) CollectionsKt___CollectionsKt.last(list);
            if (this.LIZ.LIZJ.getOptimizeConfig().measureCharWidthInLayoutLine() && (iDragonLine instanceof DragonMarkingLine)) {
                if (iDragonLine instanceof InterfaceC2215721Bh1) {
                    DragonMarkingLine dragonMarkingLine = (DragonMarkingLine) iDragonLine;
                    dragonMarkingLine.measureOffsets(dragonMarkingLine.getRectF().left + dragonMarkingLine.getPaddingLeft() + dragonMarkingLine.getIndentOffset());
                    return;
                }
                if (!(iDragonLine instanceof IEpubLine)) {
                    return;
                }
                DragonMarkingLine dragonMarkingLine2 = (DragonMarkingLine) iDragonLine;
                float paddingLeft = dragonMarkingLine2.getRectF().left + dragonMarkingLine2.getPaddingLeft();
                float paddingRight = (dragonMarkingLine2.getRectF().right - dragonMarkingLine2.getPaddingRight()) - paddingLeft;
                if (Alignment.ALIGN_CENTER == dragonMarkingLine2.getAlignment()) {
                    fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0.0f, paddingRight - dragonMarkingLine2.getText().getTextWidth()) / 2;
                } else if (Alignment.ALIGN_RIGHT == dragonMarkingLine2.getAlignment()) {
                    fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0.0f, paddingRight - dragonMarkingLine2.getText().getTextWidth());
                } else {
                    indentOffset = paddingLeft + dragonMarkingLine2.getIndentOffset();
                    dragonMarkingLine2.measureOffsets(indentOffset);
                }
                indentOffset = paddingLeft + fCoerceAtLeast;
                dragonMarkingLine2.measureOffsets(indentOffset);
            }
        }
    };
    public final ReaderClient LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Bgz] */
    public C2215711Bh0(ReaderClient readerClient) {
        this.LIZJ = readerClient;
    }
}
