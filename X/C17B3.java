package X;

import android.view.View;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.view.IRenderView;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17B3, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17B3 {
    public final C17C3 LIZ;
    public final boolean LIZIZ;
    public IRoom LIZJ;
    public C17DR LIZLLL;
    public RevSeiFrame LJ;
    public IRenderView LJFF;

    public final void LIZ(C17DR c17dr) {
        boolean z;
        boolean z2;
        View selfView;
        boolean z3;
        boolean z4;
        RevSeiFrame revSeiFrame;
        C0ZN8 c0zn8LJFF;
        View selfView2;
        RevSeiFrame revSeiFrame2;
        IRoom iRoom;
        IRoomSpecificSceneTypeInfo sceneTypeInfo;
        RevSeiFrame revSeiFrame3;
        C0ZN8 c0zn8LJFF2;
        C17DR c17dr2 = this.LIZLLL;
        boolean z5 = true;
        if (c17dr2 != null && (c17dr2 instanceof C17DO)) {
            z = true;
        } else {
            z = false;
        }
        if (c17dr != null && (c17dr instanceof C17DO)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                boolean z6 = this.LIZIZ;
                if (z6 && C921590Zys.LIZ(this.LIZJ, z6) && (revSeiFrame3 = this.LJ) != null && (c0zn8LJFF2 = revSeiFrame3.LJFF()) != null && c0zn8LJFF2.LJFF() >= c0zn8LJFF2.LJ()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (this.LIZIZ && (iRoom = this.LIZJ) != null && (sceneTypeInfo = iRoom.getSceneTypeInfo()) != null && sceneTypeInfo.isLandscapeVerticalRoom() == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!this.LIZIZ || (revSeiFrame2 = this.LJ) == null || !((Boolean) revSeiFrame2.LJIILL.getValue()).booleanValue()) {
                    z5 = false;
                }
                if ((z3 || z4 || z5) && (revSeiFrame = this.LJ) != null && (c0zn8LJFF = revSeiFrame.LJFF()) != null) {
                    float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(1.0f / (c0zn8LJFF.LIZIZ() / c0zn8LJFF.LJFF()), 1.0f / (c0zn8LJFF.LIZ() / c0zn8LJFF.LJ()));
                    IRenderView iRenderView = this.LJFF;
                    if (iRenderView != null && (selfView2 = iRenderView.getSelfView()) != null) {
                        selfView2.setScaleX(fCoerceAtLeast);
                        selfView2.setScaleY(fCoerceAtLeast);
                    }
                }
                this.LIZ.LJ.setValue(Unit.INSTANCE);
            }
        } else if (!z2) {
            IRenderView iRenderView2 = this.LJFF;
            if (iRenderView2 != null && (selfView = iRenderView2.getSelfView()) != null) {
                selfView.setScaleX(1.0f);
                selfView.setScaleY(1.0f);
            }
            this.LIZ.LJ.setValue(Unit.INSTANCE);
        }
        this.LIZLLL = c17dr;
    }

    public C17B3(C17C3 scope, boolean z) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = scope;
        this.LIZIZ = z;
    }
}
