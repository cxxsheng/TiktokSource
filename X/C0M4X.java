package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.AiPortraitHomepage;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M4X, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M4X extends RelativeLayout {
    public ImageView a;
    public DmtTextView b;
    public ImageView c;
    public DmtTextView d;
    public ImageView e;

    public final ImageView getIcon() {
        return this.a;
    }

    public final ImageView getLoadingIcon() {
        return this.c;
    }

    public final void LIZIZ(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
        lightenImageRequestBuilderLoad.with(getContext());
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.roundAsCircle(true);
        lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.intoImageView(this.a);
        lightenImageRequestBuilderLoad.display();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ava.w.AvatarListCellView", "com_ss_android_ugc_aweme_profile_ui_avatar_widget_AvatarListCellView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C0M4X(Context context) throws Throwable {
        int i;
        super(context);
        if (AiPortraitHomepage.isOpened()) {
            i = R.layout.__res_0x7f0d2a2a;
        } else {
            i = R.layout.__res_0x7f0d2a29;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), i, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uvn);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uvl);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uvo);
        if (AiPortraitHomepage.isOpened()) {
            this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uvm);
            this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uvk);
        }
        if (SettingsManager.getInstance().getBooleanValue("profile_header_avatar_detail_optimize", true)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(R.drawable.__res_0x7f084e86);
        }
    }

    public final void LIZ(boolean z, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(listener, this, 1313));
        ImageView imageView = this.e;
        if (imageView != null) {
            ViewExtentionKt.LIZIZ(imageView, z);
        }
    }

    public final void LIZJ(int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ImageView imageView = this.a;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
        DmtTextView dmtTextView = this.b;
        if (dmtTextView != null) {
            dmtTextView.setText(text);
        }
    }
}
