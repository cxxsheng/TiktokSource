package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.livesdk.chatroom.model.RoleInfo;
import com.bytedance.android.livesdk.gamesticker.hok.HokGameEquipView;
import com.bytedance.android.livesdk.gamesticker.hok.HokGameMoneyView;
import com.bytedance.android.livesdk.gamesticker.hok.HokGameRoleView;
import com.bytedance.android.livesdk.gamesticker.hok.HokGameWinView;
import com.bytedance.android.livesdk.gamesticker.hok.anim.TaskState;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361471HPi extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public int g;
    public final C2361481HPj h;

    private final View getStickerBgView() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final HokGameEquipView getEquipView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (HokGameEquipView) value;
    }

    public final HokGameMoneyView getMoneyView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (HokGameMoneyView) value;
    }

    public final HokGameRoleView getRoleView() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (HokGameRoleView) value;
    }

    public final HokGameRoleView getSecondRoleView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (HokGameRoleView) value;
    }

    public final HokGameWinView getWinView() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (HokGameWinView) value;
    }

    public final void LIZIZ() {
        AbstractC2361501HPl abstractC2361501HPlPeek;
        if (this.h.LIZJ.isEmpty() || (abstractC2361501HPlPeek = this.h.LIZJ.peek()) == null) {
            return;
        }
        TaskState taskState = abstractC2361501HPlPeek.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleTaskQueue taskQueue peek task ");
        sb.append(abstractC2361501HPlPeek.LJ());
        sb.append(" state ");
        sb.append(abstractC2361501HPlPeek.LIZ);
        StringBuilderCache.release(sb);
        if (taskState == TaskState.CREATE) {
            abstractC2361501HPlPeek.LIZLLL();
            return;
        }
        if (taskState != TaskState.END) {
            return;
        }
        C2361481HPj c2361481HPj = this.h;
        c2361481HPj.getClass();
        abstractC2361501HPlPeek.LIZIZ = null;
        abstractC2361501HPlPeek.LIZJ = null;
        c2361481HPj.LIZJ.remove(abstractC2361501HPlPeek);
        LIZIZ();
    }

    public final void LIZ(RoleInfo roleInfo) {
        if (Intrinsics.areEqual(roleInfo.isLogin(), Boolean.TRUE)) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }

    public final void LIZJ(int i) {
        Drawable drawableLJIIJJI;
        if (PadConfigUtils.LIZJ()) {
            return;
        }
        if (this.g == i && getStickerBgView().getBackground() != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadBackground ");
        sb.append(i);
        StringBuilderCache.release(sb);
        View stickerBgView = getStickerBgView();
        if (i == 0) {
            drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08624a);
        } else {
            drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086249);
        }
        stickerBgView.setBackground(drawableLJIIJJI);
        this.g = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gam10.hok.HokGameStickerView", "com_bytedance_android_livesdk_gamesticker_hok_HokGameStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.1HPk] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1HPh] */
    public C2361471HPi(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 45));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 46));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 44));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 48));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 43));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 47));
        this.h = new C2361481HPj(new InterfaceC2361511HPm() { // from class: X.1HPk
            @Override // X.InterfaceC2361511HPm
            public final void LIZIZ(AbstractC2361501HPl task) {
                Intrinsics.checkNotNullParameter(task, "task");
                C2361471HPi c2361471HPi = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(task.LJ());
                sb.append(" start");
                StringBuilderCache.release(sb);
                c2361471HPi.getClass();
            }

            @Override // X.InterfaceC2361511HPm
            public final void LIZ(AbstractC2361501HPl task) {
                Intrinsics.checkNotNullParameter(task, "task");
                C2361471HPi c2361471HPi = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(task.LJ());
                sb.append(" end");
                StringBuilderCache.release(sb);
                c2361471HPi.getClass();
                this.LIZ.LIZIZ();
            }
        }, new InterfaceC2361541HPp() { // from class: X.1HPh
            @Override // X.InterfaceC2361541HPp
            public final HokGameRoleView LIZ() {
                return this.LIZ.getSecondRoleView();
            }

            @Override // X.InterfaceC2361541HPp
            public final HokGameWinView LIZIZ() {
                return this.LIZ.getWinView();
            }

            @Override // X.InterfaceC2361541HPp
            public final HokGameRoleView LIZJ() {
                return this.LIZ.getRoleView();
            }

            @Override // X.InterfaceC2361541HPp
            public final HokGameMoneyView LIZLLL() {
                return this.LIZ.getMoneyView();
            }

            @Override // X.InterfaceC2361541HPp
            public final HokGameEquipView LJ() {
                return this.LIZ.getEquipView();
            }

            @Override // X.InterfaceC2361541HPp
            public final float getHeight() {
                int iLIZJ;
                if (this.LIZ.getHeight() != 0) {
                    iLIZJ = this.LIZ.getHeight();
                } else if (this.LIZ.getMeasuredHeight() != 0) {
                    iLIZJ = this.LIZ.getMeasuredHeight();
                } else {
                    iLIZJ = C1621630sBy.LIZJ(28.0f);
                }
                return iLIZJ;
            }
        });
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3c11, this);
        getRoleView().setRoleInfo(null);
        getSecondRoleView().setRoleInfo(null);
        getWinView().setLiveInfo(null);
        getMoneyView().setMoneyCount(null);
        getEquipView().setEquipState(null);
    }
}
