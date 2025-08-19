package X;

import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0acS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946130acS extends FrameLayout implements InterfaceC953320ao3<C946140acT> {
    public ViewGroup a;
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public TextView e;
    public HSImageView f;

    public final ViewGroup getContentView() {
        return this.a;
    }

    public final HSImageView getImageIcon() {
        return this.f;
    }

    public final ImageView getLeftImage() {
        return this.b;
    }

    public final ImageView getRightImage() {
        return this.c;
    }

    public final TextView getTextView() {
        return this.e;
    }

    public final ImageView getVerifyRightImage() {
        return this.d;
    }

    @Override // X.InterfaceC953320ao3
    public final /* bridge */ /* synthetic */ void LJI(C946140acT c946140acT) {
    }

    public final void setContentView(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.a = viewGroup;
    }

    public final void setImageIcon(HSImageView hSImageView) {
        Intrinsics.checkNotNullParameter(hSImageView, "<set-?>");
        this.f = hSImageView;
    }

    public final void setLeftImage(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.b = imageView;
    }

    public final void setRightImage(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.c = imageView;
    }

    public final void setTextView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.e = textView;
    }

    public final void setVerifyRightImage(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.d = imageView;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.ProfilePoiTagView", "com_bytedance_android_live_profile_ui_component_view_ProfilePoiTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZ(C946140acT c946140acT, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC953320ao3
    public final void LJFF(C946140acT c946140acT, ProfileSkin skin) {
        ProfileCustomSkin.TagUI tagUI;
        C946140acT data = c946140acT;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(skin, "skin");
        ProfileCustomSkin profileCustomSkin = skin.skin;
        if (profileCustomSkin != null && (tagUI = profileCustomSkin.tagSkin) != null) {
            String str = tagUI.wordColor;
            String str2 = tagUI.backgroundColor;
            if (3 != data.LIZ) {
                C953670aoc.LJ(this.b, str);
            }
            C953670aoc.LJFF(this.a, str2);
            C953670aoc.LJ(this.e, str);
            C953670aoc.LJ(this.c, str);
        }
    }

    @Override // X.InterfaceC953320ao3
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(C946140acT data, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        Integer num = data.LIZJ;
        if (num != null) {
            int iIntValue = num.intValue();
            UtilityKotlinExtentionsKt.LJIL(this.b);
            if (iIntValue != -1) {
                this.b.setImageResource(iIntValue);
            }
        }
        String str = data.LIZIZ;
        if (str != null && str.length() > 0) {
            this.e.setText(data.LIZIZ);
        }
        IImageModel iImageModel = data.LIZLLL;
        if (iImageModel != null) {
            HSImageView hSImageView = this.f;
            ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = C1621630sBy.LIZJ(9.0f);
                layoutParams.height = C1621630sBy.LIZJ(10.0f);
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
            this.f.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            UtilityKotlinExtentionsKt.LJIL(this.f);
            ImageLoader.LJI(this.f, iImageModel, getWidth(), getHeight());
        }
        UtilityKotlinExtentionsKt.LJIL(this.c);
        InterfaceC1591810rPs interfaceC1591810rPsLIZ = C0BZY.LIZ();
        if (interfaceC1591810rPsLIZ != null && Intrinsics.areEqual(interfaceC1591810rPsLIZ.isAnchor(), Boolean.TRUE)) {
            TextView textView = this.e;
            if (textView != null) {
                textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d07));
            }
            ViewGroup.LayoutParams layoutParams2 = this.c.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.setMargins(C1621630sBy.LIZJ(4.0f), 0, 0, 0);
            marginLayoutParams.width = C1621630sBy.LIZJ(10.0f);
            marginLayoutParams.height = C1621630sBy.LIZJ(10.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, marginLayoutParams);
            this.c.setImageResource(R.drawable.__res_0x7f0865fb);
        }
        HashMap map = new HashMap();
        map.put("tag_type", "poi");
        map.put("tag_order", ProfileManager.VERSION);
        MiddlewareLiveLogger.inst().sendLog("livesdk_tag_show", map, C274780Aj3.class, IRoom.class);
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZJ(C946140acT c946140acT, NewProfileUser newProfileUser, InterfaceC945950acA interfaceC945950acA) {
        C945990acE.LIZ(newProfileUser, interfaceC945950acA);
    }
}
