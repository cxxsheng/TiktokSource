package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WeF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832360WeF extends AbstractC832320WeB {
    public final /* synthetic */ C832380WeH i;
    public Map<Integer, View> j;
    public LambdaSubscriber k;
    public int l;

    @Override // X.AbstractC832320WeB
    public final void LIZ() {
    }

    public final String getFormatTimeText() {
        return "";
    }

    public final long getMCurrentCountdownTime() {
        return 0L;
    }

    public final int getLeftExtraPadding() {
        return this.l;
    }

    public long getCurrentTime() {
        return getMCurrentCountdownTime();
    }

    public InterfaceC1101630efG getLogger() {
        return this.i.LIZ;
    }

    public final void setLeftExtraPadding(int i) {
        this.l = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C832360WeF(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = C832370WeG.LIZ("view");
        this.j = new LinkedHashMap();
        View.inflate(context, R.layout.__res_0x7f0d2397, this);
    }

    @Override // X.AbstractC832320WeB, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.vid4.flo5.lvt2", "com_ss_android_ugc_aweme_lvideo_videotask_flower_LVTTimeCountdownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
