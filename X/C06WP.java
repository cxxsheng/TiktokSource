package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.viewmodel.DrawCleanScreenViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06WP, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06WP implements C06WK {
    public final DrawCleanScreenViewModel LIZ;

    @Override // X.C06WK
    public final boolean LIZ() {
        return true;
    }

    @Override // X.C06WK
    public final void LIZJ() {
    }

    @Override // X.C06WK
    public final long LIZLLL() {
        return 1L;
    }

    @Override // X.C06WK
    public final boolean isGlobal() {
        return false;
    }

    @Override // X.C06WK
    public final ClearScreenConst$AnimType LJFF() {
        return ClearScreenConst$AnimType.ALPHA;
    }

    @Override // X.C06WK
    public final ClearScreenConst$InteractType getInteractType() {
        return ClearScreenConst$InteractType.MERGE_DRAWER;
    }

    @Override // X.C06WK
    public final void LJ() {
        DrawCleanScreenViewModel drawCleanScreenViewModel = this.LIZ;
        if (drawCleanScreenViewModel != null && !drawCleanScreenViewModel.c && drawCleanScreenViewModel.b) {
            drawCleanScreenViewModel.b = false;
            ALogger.i("ricardo_", "viewModel?.isInterceptUse 的值被设为false");
        }
    }

    public C06WP(DrawCleanScreenViewModel drawCleanScreenViewModel) {
        this.LIZ = drawCleanScreenViewModel;
    }

    @Override // X.C06WK
    public final boolean LIZIZ(C1552205vh param) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("viewModel?.isInterceptUse ");
        DrawCleanScreenViewModel drawCleanScreenViewModel = this.LIZ;
        if (drawCleanScreenViewModel != null) {
            boolValueOf = Boolean.valueOf(drawCleanScreenViewModel.b);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALogger.i("ricardo_", StringBuilderCache.release(sb));
        DrawCleanScreenViewModel drawCleanScreenViewModel2 = this.LIZ;
        if (drawCleanScreenViewModel2 != null) {
            return drawCleanScreenViewModel2.b;
        }
        return false;
    }
}
