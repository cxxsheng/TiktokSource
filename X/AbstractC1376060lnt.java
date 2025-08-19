package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1376060lnt extends FrameLayout {
    public final EnterF2fParams a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public Function2<? super String, ? super Integer, Unit> j;
    public final C1353705Bk k;

    public abstract void LIZIZ();

    public abstract int getLayout();

    public final C1353705Bk getInputCommandData() {
        return this.k;
    }

    public final Function2<String, Integer, Unit> getOnPasswordInputCompleteListener() {
        return this.j;
    }

    public final EnterF2fParams getParams() {
        return this.a;
    }

    public void LIZ() {
        ((ArrayList) this.k.LIZ).clear();
    }

    public final View getInputContainerView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final RecyclerView getRcvPwdInput() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final DuxTextView getSubTitleView() {
        return (DuxTextView) this.h.getValue();
    }

    public final NormalTitleBar getTitleBar() {
        return (NormalTitleBar) this.b.getValue();
    }

    public final DuxTextView getTitleView() {
        return (DuxTextView) this.g.getValue();
    }

    public final RemoteImageView getTopBgIv() {
        return (RemoteImageView) this.i.getValue();
    }

    public final View getTopContainer() {
        return (View) this.d.getValue();
    }

    public final DmtTextView getTvGroupPwdDesc() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final String getInputCommand() {
        return CollectionsKt___CollectionsKt.joinToString$default(this.k.LIZ, "", null, null, 0, null, null, 62, null);
    }

    public final void setOnPasswordInputCompleteListener(Function2<? super String, ? super Integer, Unit> function2) {
        this.j = function2;
    }

    public final void setTitleBackOnClick(final Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        NormalTitleBar titleBar = getTitleBar();
        if (titleBar != null) {
            titleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0lnu
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    onClick.invoke();
                }
            });
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fac1.gr.ui.F2fGroupBaseInputView", "com_ss_android_ugc_aweme_im_face2face_group_ui_F2fGroupBaseInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1376060lnt(Context context, EnterF2fParams params) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 386));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 390));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 389));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 383));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 384));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 387));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 385));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 388));
        this.k = new C1353705Bk();
    }
}
