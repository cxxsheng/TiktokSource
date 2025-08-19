package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PZD, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0PZD extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final C293180BUj a;
    public C0PZF b;
    public Disposable c;
    public final IRoom d;
    public final IBaseUser e;
    public boolean f;
    public TextView g;

    public abstract int getLayout();

    public final boolean getAnimShowing() {
        return this.f;
    }

    public final C293180BUj getConfig() {
        return this.a;
    }

    public final C0PZF getLabelAnimCallback() {
        return this.b;
    }

    public TextView getMicLabelContent() {
        return this.g;
    }

    public final IRoom getRoom() {
        return this.d;
    }

    public final Disposable getTimerDisposable() {
        return this.c;
    }

    public final IBaseUser getUser() {
        return this.e;
    }

    public final void setAnimShowing(boolean z) {
        this.f = z;
    }

    public final void setLabelAnimCallback(C0PZF c0pzf) {
        this.b = c0pzf;
    }

    public void setMicLabelContent(TextView textView) {
        this.g = textView;
    }

    public final void setTimerDisposable(Disposable disposable) {
        this.c = disposable;
    }

    public final void setOnLabelAnimStatusChange(C0PZF callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = callback;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.sta65.KtvMicHighScoreLabelAnim", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_stage_KtvMicHighScoreLabelAnim_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0PZD(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PZD(Context context, AttributeSet attributeSet, int i) {
        InterfaceC1162204Zt<IRoom> room;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        IRoom value = null;
        this.a = (C293180BUj) C668970Q5s.T.getValue(null, C668970Q5s.LIZ[278]);
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
            value = room.getValue();
        }
        this.d = value;
        IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        this.e = currentUser;
    }

    public void LIZ(int i, String str, String labelTag) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(labelTag, "labelTag");
        TextView micLabelContent = getMicLabelContent();
        if (micLabelContent != null) {
            micLabelContent.setText(labelTag);
        }
        this.f = true;
        C0PZF c0pzf = this.b;
        if (c0pzf != null) {
            c0pzf.onAnimStart();
        }
        String strLJFF = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        if (Intrinsics.areEqual(this.e.getIdString(), str)) {
            str3 = "oneself";
        } else {
            str3 = "others";
        }
        IRoom iRoom = this.d;
        if (iRoom != null) {
            strLJFF = C270760AcZ.LJFF(iRoom);
        }
        KtvLoggerHelper.LJJIJL("ktv_stage", str2, str3, strLJFF);
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
