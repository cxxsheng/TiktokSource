package X;

import X.InterfaceC915550Zp8;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.live.base.model.feedback.Question;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zoo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC915350Zoo<T extends InterfaceC915550Zp8> extends FrameLayout implements InterfaceC915410Zou {
    public final Question a;

    public abstract InterfaceC915380Zor<T> getOptionFactory();

    @Override // X.InterfaceC915410Zou
    public abstract /* synthetic */ String getSelectResult();

    @Override // X.InterfaceC915410Zou
    public abstract /* synthetic */ String getSelectToast();

    @Override // X.InterfaceC915410Zou
    public abstract /* synthetic */ Long getSubQuestionId();

    public final Question getQuestion() {
        return this.a;
    }

    public final List<T> LIZ() {
        return getOptionFactory().LIZ(this.a.options);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.question.api.BaseQuestion", "com_bytedance_android_livesdk_feedback_view_question_api_BaseQuestion_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC915350Zoo(Context context, Question question) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(question, "question");
        this.a = question;
    }
}
