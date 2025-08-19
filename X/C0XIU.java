package X;

import android.content.Context;
import android.graphics.Rect;
import android.text.Spanned;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.larus.business.markdown.api.extplugin.image.ICustomImgSpan;
import com.larus.business.markdown.api.extplugin.image.ICustomImgWidget;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XIU, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XIU extends View implements ICustomImgWidget {
    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgWidget
    public final void LIZ(Spanned text, ICustomImgSpan span) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(span, "span");
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgWidget
    public final View asView() {
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XIU(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.NoImageWidget", "com_ss_android_ugc_aweme_search_ai_commonbiz_markdown_NoImageWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgWidget
    public final Size bindData(TextView textView, Spanned text, ICustomImgSpan span, Rect rect, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(span, "span");
        Intrinsics.checkNotNullParameter(rect, "rect");
        return new Size(0, 0);
    }
}
