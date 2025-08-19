package X;

import Y.ACListenerS59S0100000_22;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.livesdk.widget.TransparentCircleIconView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.DmtGradientDrawableTextView;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.ui.MainTabLiveSkylightCircleView;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS481S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aFR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931860aFR extends FrameLayout {
    public final String a;
    public InterfaceC931920aFX b;
    public final FrameLayout c;
    public final TransparentCircleIconView d;
    public final MainTabLiveSkylightCircleView e;
    public final FrameLayout f;
    public final TransparentCircleIconView g;
    public final MainTabLiveSkylightCircleView h;
    public final FrameLayout i;
    public final DuxTextView j;
    public final DmtGradientDrawableTextView k;
    public final DmtGradientDrawableTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f2731m;
    public String n;
    public final int o;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.v.LiveSkylightAppointView", "com_ss_android_ugc_aweme_xtab_newtab_view_LiveSkylightAppointView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C931860aFR(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TransparentCircleIconView transparentCircleIconView = null;
        this.a = "LiveSkylightAppointView";
        this.o = C1621630sBy.LIZJ(10.0f);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (layoutInflaterFrom != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d23a6, this, true);
        }
        this.d = (TransparentCircleIconView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jmp);
        this.e = (MainTabLiveSkylightCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jmr);
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jmq);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bjl);
        TransparentCircleIconView transparentCircleIconView2 = (TransparentCircleIconView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bjk);
        if (transparentCircleIconView2 != null) {
            transparentCircleIconView2.setDrawAction(AFLambdaS481S0000000_20.get$arr$(10));
            transparentCircleIconView = transparentCircleIconView2;
        }
        this.g = transparentCircleIconView;
        this.h = (MainTabLiveSkylightCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bjm);
        this.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a22);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_3_res_0x7f0a7877);
        this.k = (DmtGradientDrawableTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1su_res_0x7f0ab4b7);
        this.l = (DmtGradientDrawableTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1s4_res_0x7f0ab4c1);
        this.f2731m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yqy);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS59S0100000_22(this, 47));
    }

    public static void LIZ(MainTabLiveSkylightCircleView mainTabLiveSkylightCircleView, C931890aFU c931890aFU) {
        if (c931890aFU.LIZJ()) {
            UIUtils.setViewVisibility(mainTabLiveSkylightCircleView, 0);
        } else {
            UIUtils.setViewVisibility(mainTabLiveSkylightCircleView, 8);
        }
    }

    public static void LIZIZ(C931890aFU c931890aFU, TransparentCircleIconView transparentCircleIconView) {
        ImageModel avatarMedium;
        List<String> list;
        String str;
        User owner;
        ImageModel avatarMedium2;
        List<String> list2;
        if (transparentCircleIconView == null) {
            return;
        }
        UIUtils.setViewVisibility(transparentCircleIconView, 0);
        if (c931890aFU.LIZJ()) {
            Room roomLIZ = c931890aFU.LIZ();
            if (roomLIZ != null && (owner = roomLIZ.getOwner()) != null && (avatarMedium2 = owner.getAvatarMedium()) != null && (list2 = avatarMedium2.mUrls) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
            } else {
                return;
            }
        } else {
            User userLIZIZ = c931890aFU.LIZIZ();
            if (userLIZIZ == null || (avatarMedium = userLIZIZ.getAvatarMedium()) == null || (list = avatarMedium.mUrls) == null) {
                return;
            } else {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            }
        }
        if (str != null) {
            ImageLoader.LJIIJ(transparentCircleIconView, str);
        }
    }
}
