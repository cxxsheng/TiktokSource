package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.DressSuitInfo;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0akh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951240akh extends C951200akd implements C0W7A {
    public final HSImageView f;
    public boolean g;

    @Override // X.C951200akd
    public int getWallBgUiIndex() {
        return 5;
    }

    @Override // X.C0W7A
    public void setDressIconAlpha(float f) {
        if (this.g) {
            return;
        }
        this.f.setAlpha(f);
    }

    @Override // X.C0W7A
    public void setDressIconScale(float f) {
        if (this.g) {
            return;
        }
        this.f.setScaleX(f);
        this.f.setScaleY(f);
    }

    private final void setIgnoreIconAnim(NewProfileUser newProfileUser) {
        DressSuitInfo dressSuitInfo = newProfileUser.getDressSuitInfo();
        if (dressSuitInfo != null && dressSuitInfo.getScene() == 1) {
            this.g = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C951240akh(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        HSImageView hSImageView = new HSImageView(context);
        this.f = hSImageView;
        setId(R.id._1az_res_0x7f0ab1e7);
        SceneContextHookUtil.setViewInvokePoint(this, "com.bytedance.android.live.profile.ui.component.view.honour.ProfileDressUpCardView.<init>()");
        FrameLayout container = getContainer();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
        container.addView(hSImageView, layoutParams);
    }

    @Override // X.C951200akd, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.hon1.ProfileDressUpCardView", "com_bytedance_android_live_profile_ui_component_view_honour_ProfileDressUpCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C951200akd, X.InterfaceC953320ao3
    public final /* bridge */ /* synthetic */ void LIZIZ(C951210ake c951210ake, NewProfileUser newProfileUser) {
        LIZIZ(c951210ake, newProfileUser);
    }

    @Override // X.C951200akd
    /* renamed from: LIZLLL */
    public final void LIZIZ(C951210ake data, NewProfileUser user) {
        IImageModel badge;
        List<String> urls;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        super.LIZIZ(data, user);
        setIgnoreIconAnim(user);
        DressSuitInfo dressSuitInfo = user.getDressSuitInfo();
        if (dressSuitInfo != null && (badge = dressSuitInfo.getBadge()) != null && (urls = badge.getUrls()) != null && (!urls.isEmpty())) {
            int iLIZJ = C1621630sBy.LIZJ(badge.getWidth());
            int iLIZJ2 = C1621630sBy.LIZJ(badge.getHeight());
            HSImageView hSImageView = this.f;
            ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
            layoutParams.width = iLIZJ;
            layoutParams.height = iLIZJ2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
            ImageLoader.LJFF(this.f, badge);
        }
    }
}
