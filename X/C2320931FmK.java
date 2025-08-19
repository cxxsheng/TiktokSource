package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.gaiax.template.GXMeasureSize;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.alibaba.gaiax.utils.GXScreenUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLifeDSLEngine;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLiveDSLSourceProvider;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateEngine;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FmK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320931FmK extends FrameLayout {
    public final String a;
    public View b;
    public boolean c;

    public final boolean getHasBind() {
        return this.c;
    }

    public final String getTemplateVersion() {
        return this.a;
    }

    public final View getTemplateView() {
        return this.b;
    }

    public final void setHasBind(boolean z) {
        this.c = z;
    }

    public final void setTemplateView(View view) {
        this.b = view;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.v.dsl.LiveLocalLifeShelfDSLView", "com_ss_android_ugc_aweme_live_goodsshelves_view_dsl_LiveLocalLifeShelfDSLView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2320931FmK(Context context, String templateVersion) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(templateVersion, "templateVersion");
        this.a = templateVersion;
        boolean z = LiveLocalLifeDSLEngine.LIZ;
        GXTemplateItem gXTemplateItem = new GXTemplateItem(context, "live_life_templates", LiveLocalLiveDSLSourceProvider.LIZ("live_life_shelf_item"));
        gXTemplateItem.setTemplateVersion(templateVersion);
        GXMeasureSize gXMeasureSize = new GXMeasureSize(Float.valueOf(GXScreenUtils.INSTANCE.getScreenWidthPx(context)), null);
        IGXEngineTemplateEngine iGXEngineTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ;
        View viewCreateView = iGXEngineTemplateEngine != null ? iGXEngineTemplateEngine.createView(gXTemplateItem, gXMeasureSize) : null;
        this.b = viewCreateView;
        if (viewCreateView != null) {
            addView(viewCreateView, 0);
        }
    }
}
