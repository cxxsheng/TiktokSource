package X;

import X.InterfaceC726240STz;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0STi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC726070STi<ItemView extends View & InterfaceC726240STz> implements C0STW {
    public final Context a;
    public volatile boolean b;
    public final RectF c;

    @Override // X.C0STW
    public int LJI() {
        return R.drawable.__res_0x7f084be1;
    }

    public abstract ItemView LJIIIZ();

    @Override // X.C0STW
    public final List<Long> LJFF() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C0STW
    public final ItemView getView() {
        return (ItemView) LJIIIZ();
    }

    @Override // X.C0STW
    public final int LIZIZ() {
        return ((InterfaceC726240STz) LJIIIZ()).getBgColor();
    }

    @Override // X.C0STW
    public final void destroy() {
        ViewGroup viewGroup;
        View viewLJIIIZ = LJIIIZ();
        ViewParent parent = viewLJIIIZ.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLJIIIZ);
        }
    }

    @Override // X.C0STW
    public final void LIZ(int i) {
        ((InterfaceC726240STz) LJIIIZ()).LIZ(i);
    }

    @Override // X.C0STW
    public final void LJ(int i) {
        ((InterfaceC726240STz) LJIIIZ()).setBgColor(i);
    }

    @Override // X.C0STW
    public List<Long> LJII(HorizontallyState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C0STW
    public void setClipping(boolean z) {
        ((InterfaceC726240STz) LJIIIZ()).setClipping(z);
    }

    @Override // X.C0STW
    public final void setDragging(boolean z) {
        this.b = z;
        ((InterfaceC726240STz) LJIIIZ()).setDragging(z);
    }

    @Override // X.C0STW
    public final void setDrawDivider(boolean z) {
        ((InterfaceC726240STz) LJIIIZ()).setDrawDivider(z);
    }

    @Override // X.C0STW
    public void setSegment(NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        ((InterfaceC726240STz) LJIIIZ()).setSegment(slot);
    }

    @Override // X.C0STW
    public void setTimelineScale(float f) {
        ((InterfaceC726240STz) LJIIIZ()).setTimelineScale(f);
    }

    public AbstractC726070STi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.c = new RectF();
    }

    @Override // X.C0STW
    public final void setItemSelected(boolean z) {
        ((InterfaceC726240STz) LJIIIZ()).setItemSelected(z);
        if (!z) {
            ((InterfaceC726240STz) LJIIIZ()).setClipLeft(0.0f);
            ((InterfaceC726240STz) LJIIIZ()).setClipLength(0.0f);
        }
    }

    @Override // X.C0STW
    public TrackStyle LIZLLL(TrackStyle currentStyle) {
        Intrinsics.checkNotNullParameter(currentStyle, "currentStyle");
        int i = C725950SSw.LIZ[currentStyle.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return TrackStyle.CLIP;
                }
                throw new NoWhenBranchMatchedException();
            }
            return TrackStyle.LINE;
        }
        return TrackStyle.CLIP;
    }

    @Override // X.C0STW
    public final void LJIIIIZZ(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        ((InterfaceC726240STz) LJIIIZ()).setClipLeft(f5);
        ((InterfaceC726240STz) LJIIIZ()).setClipLength(f6);
        canvas.save();
        this.c.set(f, f2, f3, f4);
        canvas.clipRect(this.c);
        canvas.translate(f, f2);
        ((InterfaceC726240STz) LJIIIZ()).LIZJ(canvas);
        canvas.restore();
    }
}
