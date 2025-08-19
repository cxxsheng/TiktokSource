package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.LiveAnchorRankHonor;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.base.model.user.ProfileTagContent;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0acI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946030acI extends FrameLayout implements InterfaceC946160acV, InterfaceC953320ao3<C946140acT> {
    public final TextView a;
    public final ImageView b;

    @Override // X.InterfaceC953320ao3
    public final /* bridge */ /* synthetic */ void LJI(C946140acT c946140acT) {
    }

    public final void setIconWidth(int i) {
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        layoutParams.width = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.sta7.tag.v.LiveLifeHonorView", "com_bytedance_android_live_profile_standard_tag_view_LiveLifeHonorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C946030acI(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (ProfilePreInflateUtil.LIZ()) {
            ProfilePreInflateViewInfo profilePreInflateViewInfo = ProfilePreInflateViewInfo.TTLIVE_PROFILE_LIVE_HONOR_TAG;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            ProfilePreInflateUtil.LIZJ(profilePreInflateViewInfo, context, layoutInflaterFrom, this, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4057, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u1e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u0__res_0x7f0a89cd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    public final void LJII(NewProfileUser newProfileUser) {
        C946040acJ liveLifeHonorInfo;
        LiveAnchorRankHonor liveAnchorRankHonor = newProfileUser.liveAnchorRankHonor;
        if (liveAnchorRankHonor != null && (liveLifeHonorInfo = liveAnchorRankHonor.getLiveLifeHonorInfo()) != null) {
            String str = liveLifeHonorInfo.LIZLLL;
            if (str != null && str.length() != 0) {
                IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                iImageModel.setUrls(CollectionsKt__CollectionsJVMKt.listOf(str));
                LiveImageUtils.LJIILIIL(this.b, iImageModel, new ImageLoadListener() { // from class: X.0ZME
                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onFinalImageSet(String str2, ImageInfo imageInfo, Animatable animatable) {
                        ImageLoadListener.CC.$default$onFinalImageSet(this, str2, imageInfo, animatable);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
                        ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onStarted(IImageModel iImageModel2) {
                        ImageLoadListener.CC.$default$onStarted(iImageModel2, this);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final void onFailed(IImageModel iImageModel2, Exception exc) {
                        this.LIZ.setIconWidth(0);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final void onSuccess(IImageModel iImageModel2, int i, int i2, boolean z) {
                        this.LIZ.setIconWidth((i * UtilityKotlinExtentionsKt.LJIIJ(18)) / i2);
                    }
                });
            }
            String str2 = liveLifeHonorInfo.LIZIZ;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            String str4 = liveLifeHonorInfo.LIZJ;
            if (str4 != null) {
                str3 = str4;
            }
            StringBuilder sb = new StringBuilder(str2);
            if (str2.length() != 0 && str3.length() != 0) {
                sb.append("·");
            }
            sb.append(str3);
            this.a.setText(sb.toString());
        }
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZ(C946140acT c946140acT, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZIZ(C946140acT data, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        LJII(user);
    }

    @Override // X.InterfaceC953320ao3
    public final void LJFF(C946140acT data, ProfileSkin skin) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(skin, "skin");
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZJ(C946140acT c946140acT, NewProfileUser newProfileUser, InterfaceC945950acA interfaceC945950acA) {
        C945990acE.LIZ(newProfileUser, interfaceC945950acA);
    }

    @Override // X.InterfaceC946160acV
    public final void LIZLLL(NewProfileUser user, ProfileTagContent tagContent, InterfaceC954200apT tagItem, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        LJII(user);
    }

    @Override // X.InterfaceC946160acV
    public final void LJ(NewProfileUser user, ProfileTagContent tagContent, InterfaceC954200apT tagItem, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        LJII(user);
    }
}
