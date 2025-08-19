package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLViewLoadOpt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.ugc.aweme.RecallReasonStruct;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0tux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687960tux extends LinearLayout {
    public SmartImageView a;
    public DuxTextView b;
    public DuxTextView c;
    public final ILargeFontModeService d;

    public static boolean LIZIZ() {
        if (!TiktokSkinHelper.isNightMode() && !C2384211IEu.LIZIZ.LJII()) {
            return false;
        }
        return true;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.rec50.mlr1", "com_ss_android_ugc_aweme_ml_video_channel_recallreason_MLRecallReasonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1687960tux(Context context) throws Throwable {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LargeFontModeService.LIZ();
        if (MLViewLoadOpt.LIZ().LIZIZ() && MLViewLoadOpt.LIZ().LIZ()) {
            AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) Nita.INSTANCE.getNitaView("MLRecallReasonViewNitaView");
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            addView(AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, R.layout.__res_0x7f0d25f8, (Activity) context2, false, 4, null));
            C21331418Td.LIZIZ("使用nita: ml_video_channel_layout_recall_reason_view");
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d25f8, this, true);
        }
        AnonymousClass0976.LJFF(2, this);
        setOrientation(0);
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.viy);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vi0);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.viz);
        SmartImageView smartImageView = this.a;
        if (smartImageView != null) {
            C1BG0.LIZIZ(smartImageView);
        }
    }

    public static void LIZJ(RecallReasonStruct recallReasonStruct, DuxTextView duxTextView) {
        try {
            String str = recallReasonStruct.textColor;
            if (str != null && str.length() != 0) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                String str2 = (String) listSplit$default.get(0);
                String str3 = (String) listSplit$default.get(1);
                if (LIZIZ()) {
                    str2 = str3;
                }
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.rec50.mlr1", "setecol", "java/lang/Exception", ProfileManager.VERSION);
            duxTextView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1687960tux.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }
}
