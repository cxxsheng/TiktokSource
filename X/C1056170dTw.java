package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.keyboard.ref.PortraitEvaluationKeyboardFragmentPanel;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.EvaluationKeyboardHelper;
import com.ss.android.ugc.aweme.comment.model.EvaluationContent;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056170dTw extends FrameLayout {
    public ReadableMap a;
    public ReadableMap b;
    public CommentColorMode c;
    public FragmentActivity d;
    public BravoConfig<?> e;
    public ICommentInputManager f;
    public PortraitEvaluationKeyboardFragmentPanel g;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> h;

    public final Map<?, ?> getContent$aweme_comment_release() {
        EvaluationContent content;
        PortraitEvaluationKeyboardFragmentPanel portraitEvaluationKeyboardFragmentPanel = this.g;
        if (portraitEvaluationKeyboardFragmentPanel != null) {
            content = portraitEvaluationKeyboardFragmentPanel.getContent();
        } else {
            content = null;
        }
        return EvaluationKeyboardHelper.LIZJ(content);
    }

    public final void setConfig$aweme_comment_release(ReadableMap readableMap) {
        this.a = readableMap;
    }

    public final void setData$aweme_comment_release(ReadableMap readableMap) {
        this.b = readableMap;
    }

    public final void setEventChangeListener$aweme_comment_release(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.h = function2;
    }

    private final void setColorMode(CommentColorMode commentColorMode) {
        CommentColorViewModel commentColorViewModelLIZIZ;
        this.c = commentColorMode;
        FragmentActivity fragmentActivity = this.d;
        if (fragmentActivity != null && (commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(fragmentActivity)) != null) {
            commentColorViewModelLIZIZ.cl1(commentColorMode);
        }
    }

    public final void setTheme$aweme_comment_release(int i) {
        if (i != 1) {
            if (i == 2) {
                setColorMode(CommentColorMode.MODE_DARK);
                return;
            }
            return;
        }
        setColorMode(CommentColorMode.MODE_LIGHT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1056170dTw(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = C1041280d5v.LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0426, this, true);
        Activity activity = ViewUtils.getActivity(this);
        this.d = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        this.e = new BravoConfig<>("0", "0", "lynx", null, null, null, null, 120);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ly.eva2.CommendEvaluationCardForLynx", "com_ss_android_ugc_aweme_comment_lynx_evaluation_CommendEvaluationCardForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
