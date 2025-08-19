package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.BaseHeaderLoader;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.06Uz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1659406Uz extends BaseHeaderLoader {
    public final ViewGroup a;
    public final TextView b;
    public final View c;
    public boolean d;
    public boolean e;
    public final ManyAnimator.Controller f;

    private final int getResourceLayout() {
        return R.layout.__res_0x7f0d3f1c;
    }

    public final ViewGroup getNoMoreLayout() {
        return this.a;
    }

    public final boolean getShouldStartAnim() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.pullrefresh.BaseHeaderLoader
    public float getHeaderHeight() {
        return UtilityKotlinExtentionsKt.LJIIIZ(52.0f);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.pullrefresh.BaseHeaderLoader
    public final void LIZIZ() {
        ViewGroup viewGroup;
        if (!this.e || this.f.LIZIZ() || (viewGroup = this.a) == null) {
            return;
        }
        this.e = false;
        UtilityKotlinExtentionsKt.LJIJI(viewGroup);
        TextView textView = this.b;
        if (textView != null) {
            textView.setAlpha(0.0f);
        }
        HashMap map = new HashMap();
        map.put("comment_send_num", "0");
        MiddlewareLiveLogger.inst().sendLog("livesdk_history_comment_load", map, new C274780Aj3(), IRoom.class);
    }

    public final void setShouldStartAnim(boolean z) {
        this.d = z;
    }

    public final void setShow(boolean z) {
        this.e = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.pullrefresh.BaseHeaderLoader, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ui.LiveMessageHeadLoaderView", "com_bytedance_android_livesdk_interactivity_publicscreen_ui_LiveMessageHeadLoaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.pullrefresh.BaseHeaderLoader
    public final void LIZ(int i) {
        ViewGroup viewGroup;
        if (!this.d || (viewGroup = this.a) == null) {
            return;
        }
        if (!this.e) {
            this.e = true;
            UtilityKotlinExtentionsKt.LJIL(viewGroup);
        }
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        layoutParams.height = Math.abs(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
        TextView textView = this.b;
        if (textView != null) {
            float f = 26;
            textView.setAlpha(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost((Math.abs(i) - UtilityKotlinExtentionsKt.LJIIIZ(f)) / UtilityKotlinExtentionsKt.LJIIIZ(f), 1.0f), 0.0f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1659406Uz(Context context, ViewGroup viewGroup) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = viewGroup;
        this.d = true;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getResourceLayout(), this, true);
        TextView textView = viewGroup != null ? (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.r_1) : null;
        this.b = textView;
        if (textView != null) {
            textView.setText(R.string.__res_0x7f11a2ee);
            textView.setTextColor(-1);
        }
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup);
        }
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 800);
        ManyAnimator.Companion.getClass();
        this.f = C1963307fo.LIZIZ(aLambdaS887S0100000_3, C1610470rty.LIZ());
    }
}
