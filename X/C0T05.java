package X;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T05, reason: invalid class name */
/* loaded from: classes10.dex */
public abstract class C0T05 implements C0TWC {
    public final Context LIZ;
    public final StickerItemModel LIZIZ;
    public final InteractStickerStruct LIZJ;
    public final NormalTrackTimeStamp LIZLLL;

    public abstract C742870SyI LIZLLL();

    @Override // X.C0TWC
    public final void LIZIZ() {
        this.LIZIZ.isImageStickerLayer = true;
    }

    @Override // X.C0TWC
    public final String LIZJ(String draftDir) {
        Intrinsics.checkNotNullParameter(draftDir, "draftDir");
        String str = this.LIZIZ.path;
        if (str == null || str.length() == 0) {
            StickerItemModel stickerItemModel = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1893500zGT.LIZ(draftDir));
            sb.append("interact_sticker_");
            sb.append(System.currentTimeMillis());
            sb.append(".png");
            stickerItemModel.path = StringBuilderCache.release(sb);
        }
        String path = this.LIZIZ.path;
        Intrinsics.checkNotNullExpressionValue(path, "path");
        return path;
    }

    @Override // X.C0TWC
    public final View LIZ(int i, int i2) {
        C742870SyI c742870SyILIZLLL = LIZLLL();
        c742870SyILIZLLL.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        c742870SyILIZLLL.layout(0, 0, c742870SyILIZLLL.getMeasuredWidth(), c742870SyILIZLLL.getMeasuredHeight());
        PointF pointF = new PointF(this.LIZLLL.getX(), this.LIZLLL.getY());
        new Point().set((int) (i * pointF.x), (int) (i2 * pointF.y));
        PointF centerViewPoint = c742870SyILIZLLL.getCenterViewPoint();
        Intrinsics.checkNotNullExpressionValue(centerViewPoint, "getCenterViewPoint(...)");
        float f = r5.x - centerViewPoint.x;
        float f2 = r5.y - centerViewPoint.y;
        Boolean bool = Boolean.FALSE;
        c742870SyILIZLLL.LJJIIJ(f, f2, bool);
        c742870SyILIZLLL.LJJI(bool, -this.LIZLLL.getRotation());
        Float scale = this.LIZLLL.getScale();
        Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
        c742870SyILIZLLL.LJJIFFI(scale.floatValue());
        return c742870SyILIZLLL;
    }

    public C0T05(Context context, StickerItemModel item, InteractStickerStruct struct) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.LIZ = context;
        this.LIZIZ = item;
        this.LIZJ = struct;
        NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(struct);
        if (normalTrackTimeStampLJ != null) {
            this.LIZLLL = normalTrackTimeStampLJ;
            return;
        }
        throw new IllegalStateException("[InteractStickerRestore], InteractStickerStruct.trackList is null ...");
    }
}
