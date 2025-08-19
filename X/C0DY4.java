package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentPhotoStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.events.ImagePosition;
import com.bytedance.android.shopping.widget.legacy.AvatarImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DY4, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DY4 extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public Function0<Unit> i;

    private final TextView getAppreciateTextView() {
        return (TextView) this.f.getValue();
    }

    private final ImageView getAppreciateView() {
        return (ImageView) this.e.getValue();
    }

    private final AvatarImageView getAvatar() {
        return (AvatarImageView) this.b.getValue();
    }

    private final ConstraintLayout getHotArea() {
        return (ConstraintLayout) this.h.getValue();
    }

    private final TextView getItemTextView() {
        return (TextView) this.c.getValue();
    }

    private final SimpleDraweeView getPoster() {
        return (SimpleDraweeView) this.a.getValue();
    }

    private final TextView getUserNameView() {
        return (TextView) this.d.getValue();
    }

    private final ImageView getVideoPlayIcon() {
        return (ImageView) this.g.getValue();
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.dualstream.DualStreamItemView", "com_bytedance_android_shopping_anchorv3_dualstream_DualStreamItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DY4(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 189));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 186));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 188));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, BuildConfig.VERSION_CODE));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 185));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 184));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 191));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 187));
        C2162908Sq.LIZ(context, R.layout.__res_0x7f0d0c9f, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getHotArea(), new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DY5
            {
                super(null, null, 3);
            }

            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Function0<Unit> function0 = this.g.i;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
    }

    public final void LIZIZ(long j, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            getAppreciateView().setImageResource(R.drawable.__res_0x7f081964);
            TextView appreciateTextView = getAppreciateTextView();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            appreciateTextView.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f06199b));
        } else {
            TextView appreciateTextView2 = getAppreciateTextView();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            appreciateTextView2.setTextColor(PluginResourcesKt.color(context2, R.color.TextReverse3));
            getAppreciateView().setImageResource(R.drawable.__res_0x7f0810c0);
        }
        if (j > 0) {
            getAppreciateTextView().setText(C345000DXr.LIZ(j));
        } else {
            getAppreciateTextView().setText(C333640Cvn.LIZJ(R.string.__res_0x7f11171b));
        }
    }

    public final void LIZ(PromotionProductCommentDTO vo, Function0<Unit> listener) {
        String thumbnail;
        long jLongValue;
        String thumbnail2;
        Intrinsics.checkNotNullParameter(vo, "vo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
        ECUrlModel userAvatar = vo.getUserAvatar();
        PromotionVideoInfo videoPoster = vo.getVideoPoster();
        PromotionProductCommentPhotoStruct photoPoster = vo.getPhotoPoster();
        String str = "";
        if (videoPoster != null) {
            thumbnail = videoPoster.getPosterUrl();
            getPoster().setAspectRatio(0.8262911f);
            getVideoPlayIcon().setVisibility(0);
        } else if (photoPoster == null) {
            thumbnail = "";
        } else {
            thumbnail = photoPoster.getThumbnail();
            if (thumbnail == null) {
                thumbnail = "";
            }
            getPoster().setAspectRatio(1.0f);
            getVideoPlayIcon().setVisibility(8);
        }
        SimpleDraweeView poster = getPoster();
        Intrinsics.checkNotNullExpressionValue(poster, "<get-poster>(...)");
        ImageExtensionsKt.LJJIIZ(poster, new C1886380z4z("ec_comment", "commentshow_normalCellImage"));
        SimpleDraweeView poster2 = getPoster();
        PromotionProductCommentPhotoStruct photoPoster2 = vo.getPhotoPoster();
        if (photoPoster2 != null && (thumbnail2 = photoPoster2.getThumbnail()) != null) {
            str = thumbnail2;
        }
        ECFrescoHelper.bindImage(poster2, thumbnail, -1, -1, (Bitmap.Config) null, new C331150Crm(CollectionsKt__CollectionsJVMKt.listOf(str), ImagePosition.BUYERS_SHOW.getValue(), (Function0) null, false, 28));
        AvatarImageView avatar = getAvatar();
        Intrinsics.checkNotNullExpressionValue(avatar, "<get-avatar>(...)");
        ImageExtensionsKt.LJJIIZ(avatar, new C1886380z4z("ec_comment", "comment_cellUserHead"));
        ECFrescoHelper.bindImage(getAvatar(), userAvatar);
        getItemTextView().setText(vo.getContent());
        getUserNameView().setText(vo.getUserName());
        Boolean liked = vo.getLiked();
        Long likes = vo.getLikes();
        if (likes != null) {
            jLongValue = likes.longValue();
        } else {
            jLongValue = 0;
        }
        LIZIZ(jLongValue, liked);
    }
}
