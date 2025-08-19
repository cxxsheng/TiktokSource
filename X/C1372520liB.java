package X;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerEditor;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerEditorStatus;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0liB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1372520liB extends FrameLayout {
    public final MomentTextStickerEditor a;

    public final View getView() {
        return this.a.LJIIIIZZ;
    }

    public final boolean LIZ() {
        MomentTextStickerEditor momentTextStickerEditor = this.a;
        if (C1372510liA.LIZ[momentTextStickerEditor.LJIIL.ordinal()] == 1) {
            momentTextStickerEditor.LJIIL = MomentTextStickerEditorStatus.WILL_SHOWN;
            return true;
        }
        return false;
    }

    public final void setListener(InterfaceC1372570liG listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        MomentTextStickerEditor momentTextStickerEditor = this.a;
        momentTextStickerEditor.getClass();
        momentTextStickerEditor.LJII = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1372520liB(FragmentActivity context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        MomentTextStickerEditor momentTextStickerEditor = new MomentTextStickerEditor();
        this.a = momentTextStickerEditor;
        momentTextStickerEditor.LIZIZ(context, this);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.ed.tex34.NowEditTextStickerView", "com_bytedance_alligator_tools_now_camera_editor_textsticker_NowEditTextStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
