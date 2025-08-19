package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bigcard.widget.RecommendUserLargeCardAvatarImageWithVerify;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.friends.ui.GroupedAvatars;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.relation.view.RelationTagLayout;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.10iK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19362510iK extends FrameLayout implements InterfaceC19364410id {
    public final int a;
    public final InterfaceC19365210il b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public C19360210hx l;

    /* renamed from: m, reason: collision with root package name */
    public LifecycleOwner f3947m;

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

    private final TextView getGuide() {
        return (TextView) this.i.getValue();
    }

    private final DuxTextView getName() {
        return (DuxTextView) this.d.getValue();
    }

    private final DuxTextView getRecommendReason() {
        return (DuxTextView) this.h.getValue();
    }

    private final GroupedAvatars getRecommendReasonAvatars() {
        return (GroupedAvatars) this.g.getValue();
    }

    private final LinearLayout getRecommendReasonParent() {
        return (LinearLayout) this.f.getValue();
    }

    public final RelationTagLayout getTagLayout() {
        return (RelationTagLayout) this.e.getValue();
    }

    public final InterfaceC19362810iN getTagLayoutManager() {
        return (InterfaceC19362810iN) this.k.getValue();
    }

    public final int getTagWith() {
        return ((Number) this.j.getValue()).intValue();
    }

    public final User getUser() {
        C19360210hx c19360210hx = this.l;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.mat1.singleuser.MateSingleUserNonPublishView", "com_ss_android_ugc_aweme_bigcard_mate_singleuser_MateSingleUserNonPublishView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(C19360210hx struct) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.l = struct;
        final User user = struct.LIZ;
        if (user == null) {
            return;
        }
        RecommendUserLargeCardAvatarImageWithVerify avatar = getAvatar();
        avatar.LJIIIIZZ();
        avatar.LJI(new UserVerify(user.getAvatarMedium(), user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct()), new DummyImageDisplayListener() { // from class: X.10iL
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
        if (TextUtils.isEmpty(strLJJIIJ)) {
            if (!TextUtils.isEmpty(user.getSignature())) {
                strLJJIIJ = user.getSignature();
            } else {
                strLJJIIJ = recommendReason.getContext().getString(R.string.__res_0x7f117594);
            }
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
        RelationTagLayout tagLayout = getTagLayout();
        if (tagLayout != null) {
            tagLayout.setVisibility(0);
        }
        RelationTagLayout tagLayout2 = getTagLayout();
        ViewGroup.LayoutParams layoutParams = tagLayout2.getLayoutParams();
        String strLJII = null;
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tagLayout2, marginLayoutParams);
        }
        final int screenWidth = ScreenUtils.INSTANCE.getScreenWidth(getContext()) - ((int) UIUtils.dip2Px(getContext(), 44.0f));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.10iM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getTagLayoutManager().LIZJ(screenWidth, user);
            }
        });
        TextView guide = getGuide();
        C1019850cXM c1019850cXMLIZ = C783910UiI.LIZ().LIZ();
        if (c1019850cXMLIZ == null) {
            c1019850cXMLIZ = new C1019850cXM();
        }
        String strLIZ = c1019850cXMLIZ.LIZ();
        if (strLIZ != null) {
            strLJII = C19294910Tw.LJII(user, strLIZ);
        }
        guide.setText(strLJII);
        if (C192247102w.LIZIZ(user)) {
            getGuide().setVisibility(0);
        } else {
            getGuide().setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19362510iK(Context context, C19338110eO scene) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = 0;
        this.b = scene;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2cbe, this, true);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 73));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 75));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 79));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 78));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 77));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 76));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 74));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS553S0200000_28(this, context, 11));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 80));
    }
}
