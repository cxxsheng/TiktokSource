package X;

import Y.ACListenerS36S0300000_38;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bigcard.widget.RecommendUserLargeCardAvatarImageWithVerify;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.friends.ui.GroupedAvatars;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19358510hg extends FrameLayout implements InterfaceC19364410id {
    public final int a;
    public final InterfaceC19365210il b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final View h;
    public final SmartImageView i;
    public final SmartImageView j;
    public final SmartImageView k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f3945m;
    public final DuxImageView n;
    public List<? extends Aweme> o;
    public String p;
    public C19360210hx q;
    public LifecycleOwner r;

    public final InterfaceC19365210il getScene() {
        return this.b;
    }

    public final int getTheme() {
        return this.a;
    }

    public final RelationItemViewMobParams getMobParams() {
        return this.b.getMobParams();
    }

    private final RecommendUserLargeCardAvatarImageWithVerify getAvatar() {
        return (RecommendUserLargeCardAvatarImageWithVerify) this.c.getValue();
    }

    private final DuxTextView getName() {
        return (DuxTextView) this.d.getValue();
    }

    private final DuxTextView getRecommendReason() {
        return (DuxTextView) this.g.getValue();
    }

    private final GroupedAvatars getRecommendReasonAvatars() {
        return (GroupedAvatars) this.f.getValue();
    }

    private final LinearLayout getRecommendReasonParent() {
        return (LinearLayout) this.e.getValue();
    }

    public final User getUser() {
        C19360210hx c19360210hx = this.q;
        if (c19360210hx != null) {
            return c19360210hx.LIZ;
        }
        return null;
    }

    @Override // X.InterfaceC19364410id
    public final void LIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        DuxTextView name = getName();
        if (name != null) {
            name.setText(UserNameUtils.LIZIZ(user, ""));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.mat1.singleuser.MateSingleUserCollectionView", "com_ss_android_ugc_aweme_bigcard_mate_singleuser_MateSingleUserCollectionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(C19360210hx struct) {
        boolean z;
        List<? extends Aweme> listEmptyList;
        boolean z2;
        String string;
        List<Aweme> list;
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.q = struct;
        User user = struct.LIZ;
        if (user == null) {
            return;
        }
        RecommendUserLargeCardAvatarImageWithVerify avatar = getAvatar();
        avatar.LJIIIIZZ();
        avatar.LJI(new UserVerify(user.getAvatarMedium(), user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct()), new DummyImageDisplayListener() { // from class: X.10hO
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                String str;
                C19345510fa c19345510fa = C19345510fa.LIZIZ;
                RelationItemViewMobParams mobParams = this.LIZIZ.getMobParams();
                if (mobParams != null) {
                    str = mobParams.LIZ;
                } else {
                    str = null;
                }
                c19345510fa.LIZ(str, false);
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                String str;
                C19345510fa c19345510fa = C19345510fa.LIZIZ;
                RelationItemViewMobParams mobParams = this.LIZIZ.getMobParams();
                if (mobParams != null) {
                    str = mobParams.LIZ;
                } else {
                    str = null;
                }
                c19345510fa.LIZ(str, true);
            }
        }, false);
        LIZ(user);
        DuxTextView recommendReason = getRecommendReason();
        String strLJJIIJ = C19391710n2.LIZIZ.LJJIIJ(user);
        if (!TextUtils.isEmpty(strLJJIIJ)) {
            this.p = strLJJIIJ;
        } else if (!TextUtils.isEmpty(user.getSignature())) {
            strLJJIIJ = user.getSignature();
        } else {
            strLJJIIJ = recommendReason.getContext().getString(R.string.__res_0x7f117594);
        }
        recommendReason.setText(strLJJIIJ);
        List<RelationLabelUser> relativeUserInfos = user.getRelativeUserInfos();
        if (relativeUserInfos != null && !relativeUserInfos.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            getRecommendReasonAvatars().LIZJ(DuxUnitExtensionKt.dp2px(36), DuxUnitExtensionKt.dp2px(24));
            getRecommendReasonAvatars().setVisibility(0);
            getRecommendReasonAvatars().LIZ(relativeUserInfos);
        } else {
            getRecommendReasonAvatars().setVisibility(8);
        }
        C19360210hx c19360210hx = this.q;
        if (c19360210hx == null || (list = c19360210hx.LIZIZ) == null || (listEmptyList = CollectionsKt___CollectionsKt.take(list, 3)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.o = listEmptyList;
        User user2 = getUser();
        if (user2 != null && C192247102w.LIZIZ(user2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            DmtTextView dmtTextView = this.f3945m;
            C1019850cXM c1019850cXMLIZ = C783910UiI.LIZ().LIZ();
            if (c1019850cXMLIZ == null) {
                c1019850cXMLIZ = new C1019850cXM();
            }
            String strLIZ = c1019850cXMLIZ.LIZ();
            if (strLIZ == null || (string = C19294910Tw.LJII(getUser(), strLIZ)) == null) {
                string = getContext().getString(R.string.__res_0x7f11759f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            dmtTextView.setText(string);
            this.l.setVisibility(0);
            this.f3945m.setVisibility(0);
            this.n.setVisibility(0);
            View coverListContainer = this.h;
            Intrinsics.checkNotNullExpressionValue(coverListContainer, "coverListContainer");
            ViewExKt.LIZJ((int) UIUtils.dip2Px(getContext(), 40.0f), coverListContainer);
        } else {
            User user3 = getUser();
            if (user3 != null && C192247102w.LIZ(user3)) {
                this.l.setVisibility(8);
                this.f3945m.setVisibility(8);
                this.n.setVisibility(8);
                View coverListContainer2 = this.h;
                Intrinsics.checkNotNullExpressionValue(coverListContainer2, "coverListContainer");
                ViewExKt.LIZJ((int) UIUtils.dip2Px(getContext(), 12.0f), coverListContainer2);
            }
        }
        if (listEmptyList.isEmpty()) {
            this.h.setVisibility(8);
            return;
        }
        this.h.setVisibility(0);
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, 0);
        SmartImageView cover1 = this.i;
        Intrinsics.checkNotNullExpressionValue(cover1, "cover1");
        LIZJ(cover1, aweme);
        Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, 1);
        SmartImageView cover2 = this.j;
        Intrinsics.checkNotNullExpressionValue(cover2, "cover2");
        LIZJ(cover2, aweme2);
        Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, 2);
        SmartImageView cover3 = this.k;
        Intrinsics.checkNotNullExpressionValue(cover3, "cover3");
        LIZJ(cover3, aweme3);
        int size = listEmptyList.size();
        if (size <= 0) {
            return;
        }
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (size != 1) {
            if (size != 2) {
                GenericDraweeHierarchy hierarchy = this.i.getHierarchy();
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setCornersRadii(fRoundToInt, 0.0f, 0.0f, fRoundToInt);
                hierarchy.setRoundingParams(roundingParams);
                GenericDraweeHierarchy hierarchy2 = this.j.getHierarchy();
                RoundingParams roundingParams2 = new RoundingParams();
                roundingParams2.setCornersRadius(0.0f);
                hierarchy2.setRoundingParams(roundingParams2);
                GenericDraweeHierarchy hierarchy3 = this.k.getHierarchy();
                RoundingParams roundingParams3 = new RoundingParams();
                roundingParams3.setCornersRadii(0.0f, fRoundToInt, fRoundToInt, 0.0f);
                hierarchy3.setRoundingParams(roundingParams3);
                return;
            }
            GenericDraweeHierarchy hierarchy4 = this.i.getHierarchy();
            RoundingParams roundingParams4 = new RoundingParams();
            roundingParams4.setCornersRadii(fRoundToInt, 0.0f, 0.0f, fRoundToInt);
            hierarchy4.setRoundingParams(roundingParams4);
            GenericDraweeHierarchy hierarchy5 = this.j.getHierarchy();
            RoundingParams roundingParams5 = new RoundingParams();
            roundingParams5.setCornersRadii(0.0f, fRoundToInt, fRoundToInt, 0.0f);
            hierarchy5.setRoundingParams(roundingParams5);
            return;
        }
        GenericDraweeHierarchy hierarchy6 = this.i.getHierarchy();
        RoundingParams roundingParams6 = new RoundingParams();
        roundingParams6.setCornersRadius(fRoundToInt);
        hierarchy6.setRoundingParams(roundingParams6);
    }

    public final void LIZJ(SmartImageView smartImageView, Aweme aweme) {
        Video video;
        UrlModel cover;
        if (aweme != null && (video = aweme.getVideo()) != null && (cover = video.getCover()) != null) {
            User user = getUser();
            if (user != null && C192247102w.LIZ(user)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS36S0300000_38(this, smartImageView, aweme, 2));
            }
            smartImageView.setVisibility(0);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.placeholder(R.color.__res_0x7f060098);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        smartImageView.setVisibility(4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19358510hg(Context context, C19338110eO scene) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = 0;
        this.b = scene;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2cbb, this, true);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 68));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 69));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 72));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 71));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 70));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d6__res_0x7f0a1f56);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fce);
        this.i = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_v_res_0x7f0a26ac);
        this.j = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_w_res_0x7f0a26ad);
        this.k = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_x_res_0x7f0a26ae);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d7p);
        this.f3945m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d7q);
        this.n = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d7o);
    }
}
