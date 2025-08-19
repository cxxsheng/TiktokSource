package X;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.track.fuctiontrack.video.VideoItemHolder$itemView$1$1;
import com.ss.ugc.android.editor.track.fuctiontrack.video.VideoItemView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0STN, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0STN extends AbstractC726070STi<VideoItemView> {
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;
    public final C0STO d;
    public final VideoItemView e;

    @Override // X.AbstractC726070STi
    public final View LJIIIZ() {
        return this.e;
    }

    static {
        int iLIZ;
        int iIntValue;
        int i2;
        int iIntValue2;
        if (ThemeStore.LJFF() != null) {
            Integer numLJFF = ThemeStore.LJFF();
            Intrinsics.checkNotNull(numLJFF);
            iLIZ = numLJFF.intValue();
        } else {
            iLIZ = C0SW1.LIZ(40.0f);
        }
        f = iLIZ;
        if (ThemeStore.LJI() != null) {
            Integer numLJI = ThemeStore.LJI();
            Intrinsics.checkNotNull(numLJI);
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = C726000STb.LIZIZ;
        }
        g = iIntValue;
        if (ThemeStore.LJFF() != null && (C726000STb.LIZJ - iLIZ) / 2 < 0) {
            i2 = 0;
        } else {
            i2 = (C726000STb.LIZJ - iLIZ) / 2;
        }
        h = i2;
        if (ThemeStore.LJFF() != null && (C726000STb.LIZJ - iLIZ) / 2 < 0) {
            Integer num = ThemeStore.LJIIJ().LJJIIJ;
            Intrinsics.checkNotNull(num);
            iIntValue2 = num.intValue();
        } else {
            iIntValue2 = C726000STb.LIZJ - i2;
        }
        i = iIntValue2;
    }

    @Override // X.AbstractC726070STi, X.C0STW
    public final void setClipping(boolean z) {
        super.setClipping(z);
        if (z) {
            this.d.LIZIZ();
        }
    }

    @Override // X.AbstractC726070STi, X.C0STW
    public final void setTimelineScale(float f2) {
        super.setTimelineScale(f2);
        this.d.LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0STN(AppCompatActivity context, C725740SSb frameCallback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(frameCallback, "frameCallback");
        this.d = frameCallback;
        VideoItemView videoItemView = new VideoItemView(context);
        videoItemView.setFrameFetcher$davinci_editor_trackpanel_release(new VideoItemHolder$itemView$1$1(frameCallback));
        this.e = videoItemView;
    }
}
