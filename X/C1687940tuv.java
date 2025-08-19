package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.ugc.aweme.RecallReasonStruct;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0tuv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687940tuv extends LinearLayout {
    public SmartImageView a;
    public DuxTextView b;
    public DuxTextView c;
    public final ILargeFontModeService d;

    public static boolean LIZ() {
        if (!TiktokSkinHelper.isNightMode() && !C2384211IEu.LIZIZ.LJII()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1687940tuv(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LargeFontModeService.LIZ();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.rec50.PadMLRecallReasonView", "com_ss_android_ugc_aweme_ml_video_channel_recallreason_PadMLRecallReasonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZIZ(RecallReasonStruct recallReasonStruct, DuxTextView duxTextView) {
        try {
            String str = recallReasonStruct.textColor;
            if (str != null && str.length() != 0) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                String str2 = (String) listSplit$default.get(0);
                String str3 = (String) listSplit$default.get(1);
                if (LIZ()) {
                    str2 = str3;
                }
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.rec50.PadMLRecallReasonView", "setecol", "java/lang/Exception", ProfileManager.VERSION);
            duxTextView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        }
    }
}
