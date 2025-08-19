package X;

import Y.ACListenerS40S0100000_2;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.AbsOpenResultCallback;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.abtest.IMFeedGuideBigFontV2Exp;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.IMFeedBottomBtnMigrateExp;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.UnreadShareIMReplyModule;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.UnreadShareIMReplyPresenter;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.model.UIParams;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.ActionType;
import com.ss.android.ugc.aweme.im.service.service.SceneType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0yEZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853880yEZ extends C1079680e5r implements InterfaceC1854150yF0 {
    public static final C1853880yEZ LIZ = new C1853880yEZ();

    @Override // X.InterfaceC1854150yF0
    public final void LJIIJ() {
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
    }

    @Override // X.InterfaceC1854150yF0
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1854150yF0
    public final boolean canMoveToNext() {
        return C1752640vbH.LJFF;
    }

    @Override // X.InterfaceC1854150yF0
    public final boolean LIZJ() {
        return C08XK.LIZIZ();
    }

    @Override // X.InterfaceC1854150yF0
    public final float LIZLLL() {
        return C08XK.LIZ();
    }

    @Override // X.InterfaceC1854150yF0
    public final boolean LJII() {
        return IMFeedGuideBigFontV2Exp.LIZ();
    }

    @Override // X.InterfaceC1854150yF0
    public final UnreadShareIMReplyModule LJIILJJIL() {
        return new UnreadShareIMReplyModule();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0e5Q] */
    @Override // X.InterfaceC1854150yF0
    public final C1079410e5Q LJIILL() {
        return new IFeedBottomBtnBizModule() { // from class: X.0e5Q
            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final List<String> LIZ(QModel qModel) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility ability) {
                Intrinsics.checkNotNullParameter(ability, "ability");
                return new UnreadShareIMReplyPresenter("unread_video_im", ability);
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final View createView(Context context, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d172b, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        };
    }

    @Override // X.InterfaceC1854150yF0
    public final boolean LIZ() {
        return IMMsgPublishConfigSetting.LIZJ().LJ();
    }

    @Override // X.InterfaceC1854150yF0
    public final boolean LIZIZ() {
        return ArraysKt___ArraysKt.contains((String[]) IMFeedBottomBtnMigrateExp.LIZIZ.getValue(), "unread_video_im");
    }

    @Override // X.InterfaceC1854150yF0
    public final boolean LJ() {
        if (C1752640vbH.LIZ() && !C1752640vbH.LIZJ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1854150yF0
    public final boolean LJIILLIIL(Aweme aweme) {
        return C559640LqR.LIZIZ(aweme);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0e5t] */
    @Override // X.InterfaceC1854150yF0
    public final C1079700e5t LJIIJJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C041H(context) { // from class: X.0e5t
            public C1079710e5u a;
            public AvatarImageView b;
            public TextView c;
            public TextView d;
            public Aweme e;

            public final CharSequence LIZIZ(CharSequence charSequence) {
                if (C404880FnP.LIZIZ) {
                    return EmojiServiceProxy.get().LJIL(this.c, charSequence);
                }
                return charSequence;
            }

            @Override // X.C041H, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.ShareFeedIMTagView", "com_ss_android_ugc_aweme_im_sdk_feed_ShareFeedIMTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                float f;
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1c8e, this, true);
                if (IMFeedGuideBigFontV2Exp.LIZ()) {
                    int i = C2173408Wr.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                f = 15.0f;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            f = 14.0f;
                        }
                    } else {
                        f = 13.0f;
                    }
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x_5_res_0x7f0a9ec9);
                    if (textView != null) {
                        textView.setTextSize(1, f);
                    }
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7z);
                    if (textView2 != null) {
                        textView2.setTextSize(1, f);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = UtilityKotlinExtentionsKt.LJIIJ(20);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = UtilityKotlinExtentionsKt.LJIIJ(20);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().height = UtilityKotlinExtentionsKt.LJIIJ(28);
                        return;
                    }
                    return;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    C19452010wl.LIZIZ.LIZ().LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, null, 28);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    C19452010wl.LIZIZ.LIZ().LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 20, 20);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x_5_res_0x7f0a9ec9);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                    C19452010wl.LIZIZ.LIZ().LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 13);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7z);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 == null) {
                    return;
                }
                C19452010wl.LIZIZ.LIZ().LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, 13);
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00b4  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x018a  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
            /* JADX WARN: Type inference failed for: r0v1, types: [X.0e5u] */
            @Override // X.C041H
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r13, java.lang.String r14) {
                /*
                    Method dump skipped, instructions count: 449
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1079700e5t.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
            }
        };
    }

    @Override // X.InterfaceC1854150yF0
    public final void Z(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        PlatformAbility.LIZIZ.getAwemeMain().Z(tag);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0071, code lost:
    
        if (r2 >= (r8 - com.xiaomi.mipush.sdk.Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL)) goto L35;
     */
    @Override // X.InterfaceC1854150yF0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC1014050cO0 LJFF(X.C1854040yEp r14) throws java.lang.NumberFormatException {
        /*
            r13 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.ss.android.ugc.aweme.profile.model.User r7 = r14.LIZIZ
            if (r7 != 0) goto Lc
            X.0cNy r0 = new X.AbstractC1014050cO0() { // from class: X.0cNy
                static {
                    /*
                        X.0cNy r0 = new X.0cNy
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0cNy) X.0cNy.LJFF X.0cNy
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014030cNy.<clinit>():void");
                }

                @Override // X.InterfaceC1854170yF2
                public final boolean LJIIIIZZ() {
                    /*
                        r1 = this;
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014030cNy.LJIIIIZZ():boolean");
                }

                @Override // X.AbstractC1014050cO0
                public final int LJIILIIL() {
                    /*
                        r1 = this;
                        r0 = 2131103802(0x7f06103a, float:1.782008E38)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014030cNy.LJIILIIL():int");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014030cNy.<init>():void");
                }

                @Override // X.AbstractC1014050cO0
                public final java.lang.String LJIIL() {
                    /*
                        r2 = this;
                        android.content.Context r1 = X.C1740710vI2.LIZJ()
                        r0 = 2131853751(0x7f1181b7, float:1.9341158E38)
                        java.lang.String r0 = r1.getString(r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014030cNy.LJIIL():java.lang.String");
                }

                @Override // X.AbstractC1014050cO0
                public final X.C964630b6I LJIIJJI() {
                    /*
                        r5 = this;
                        java.lang.String r0 = com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings.LIZ()
                        boolean r1 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r0)
                        r0 = 2131235906(0x7f081442, float:1.808802E38)
                        java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
                        r3 = 0
                        if (r1 == 0) goto L1d
                        java.lang.String r2 = com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings.LIZ()
                        X.0b6I r1 = new X.0b6I
                        r0 = 1
                        r1.<init>(r3, r2, r4, r0)
                        return r1
                    L1d:
                        X.0b6I r1 = new X.0b6I
                        r0 = 6
                        r1.<init>(r4, r3, r3, r0)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014030cNy.LJIIJJI():X.0b6I");
                }

                @Override // X.AbstractC1014050cO0
                public final void LJIILJJIL() {
                    /*
                        r4 = this;
                        com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.service.AccountService.LIZLLL()
                        com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()
                        com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                        java.lang.String r3 = r0.getUid()
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "feed_shareIcon_call_animation_show_count_key_"
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "feed_shareIcon_call_animation_show_time_"
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.bytedance.keva.Keva r1 = r4.LIZ
                        r0 = 0
                        int r0 = r1.getInt(r2, r0)
                        com.bytedance.keva.Keva r1 = r4.LIZ
                        int r0 = r0 + 1
                        r1.storeInt(r2, r0)
                        com.bytedance.keva.Keva r2 = r4.LIZ
                        long r0 = java.lang.System.currentTimeMillis()
                        r2.storeLong(r3, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014030cNy.LJIILJJIL():void");
                }

                @Override // X.InterfaceC1854170yF2
                public final boolean LJ(int r8, int r9) {
                    /*
                        r7 = this;
                        r0 = 22
                        r6 = 1
                        r3 = 0
                        if (r8 != r0) goto L6a
                        r1 = 1
                    L7:
                        r0 = 2
                        if (r9 != r0) goto L68
                        r0 = 1
                    Lb:
                        if (r1 == 0) goto L6c
                        if (r0 == 0) goto L6c
                        com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.service.AccountService.LIZLLL()
                        com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()
                        com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                        java.lang.String r4 = r0.getUid()
                        com.bytedance.keva.Keva r2 = r7.LIZ
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "feed_shareIcon_call_animation_show_count_key_"
                        r1.append(r0)
                        r1.append(r4)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        int r5 = r2.getInt(r0, r3)
                        com.bytedance.keva.Keva r3 = r7.LIZ
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "feed_shareIcon_call_animation_show_time_"
                        r1.append(r0)
                        r1.append(r4)
                        java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r0 = 0
                        long r3 = r3.getLong(r2, r0)
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.FamiliarPageMessageIconAnimationSettings.LIZ
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Number r0 = (java.lang.Number) r0
                        int r0 = r0.intValue()
                        if (r5 >= r0) goto L6c
                        r0 = 604800000(0x240c8400, double:2.988109026E-315)
                        long r3 = r3 + r0
                        long r1 = java.lang.System.currentTimeMillis()
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 > 0) goto L6c
                        return r6
                    L68:
                        r0 = 0
                        goto Lb
                    L6a:
                        r1 = 0
                        goto L7
                    L6c:
                        r6 = 0
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014030cNy.LJ(int, int):boolean");
                }
            }
            return r0
        Lc:
            com.ss.android.ugc.aweme.im.service.service.SceneType r6 = r14.LIZ
            int r0 = r7.getFollowStatus()
            r5 = 2
            if (r0 == r5) goto L18
            X.0cNy r0 = X.C1014030cNy.LJFF
            return r0
        L18:
            r0 = 0
            com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService.createIIMInternalServicebyMonsterPlugin(r0)
            com.ss.android.ugc.aweme.im.service.IImUserActiveService r1 = r0.getUserActiveStatusService()
            r4 = 1
            if (r1 == 0) goto L50
            boolean r0 = r1.LJFF()
            if (r0 == 0) goto L50
            java.lang.String r0 = r7.getSecUid()
            if (r0 != 0) goto L32
            java.lang.String r0 = ""
        L32:
            java.lang.Long r12 = r1.LJIIIZ(r0)
            r10 = 0
            if (r12 != 0) goto L3e
            java.lang.Long r12 = java.lang.Long.valueOf(r10)
        L3e:
            long r2 = r7.lastActiveTime
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 * r0
            int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r0 != 0) goto L53
            long r8 = r12.longValue()
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 != 0) goto L53
        L50:
            X.0cNy r0 = X.C1014030cNy.LJFF
            return r0
        L53:
            long r8 = r12.longValue()
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 > 0) goto L5f
            long r2 = r12.longValue()
        L5f:
            int r0 = r7.onlineStatus
            if (r0 > 0) goto L73
            long r8 = java.lang.System.currentTimeMillis()
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 > 0) goto L50
            r0 = 300000(0x493e0, double:1.482197E-318)
            long r8 = r8 - r0
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 < 0) goto L50
        L73:
            java.lang.String r0 = r7.getUid()
            r3 = 0
            java.lang.String r2 = "FeedShareIconManager"
            boolean r1 = com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper.LIZ(r0, r3, r2)
            java.lang.String r0 = r7.getUid()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper.LIZJ(r0, r3, r2)
            if (r1 != 0) goto L8d
            if (r0 != 0) goto L8d
            X.0cNy r0 = X.C1014030cNy.LJFF
            return r0
        L8d:
            int[] r1 = X.C1853910yEc.LIZ
            int r0 = r6.ordinal()
            r1 = r1[r0]
            if (r1 == r4) goto Lab
            if (r1 == r5) goto La8
            r0 = 3
            if (r1 == r0) goto La5
            r0 = 4
            if (r1 == r0) goto La2
            X.0cNy r0 = X.C1014030cNy.LJFF
            return r0
        La2:
            X.0cNz r0 = new X.AbstractC1014050cO0() { // from class: X.0cNz
                static {
                    /*
                        X.0cNz r0 = new X.0cNz
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0cNz) X.0cNz.LJFF X.0cNz
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014040cNz.<clinit>():void");
                }

                @Override // X.InterfaceC1854170yF2
                public final boolean LJIIIIZZ() {
                    /*
                        r1 = this;
                        r0 = 1
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014040cNz.LJIIIIZZ():boolean");
                }

                @Override // X.AbstractC1014050cO0
                public final int LJIILIIL() {
                    /*
                        r1 = this;
                        r0 = 2131105240(0x7f0615d8, float:1.7822997E38)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014040cNz.LJIILIIL():int");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014040cNz.<init>():void");
                }

                @Override // X.AbstractC1014050cO0
                public final X.C964630b6I LJIIJJI() {
                    /*
                        r4 = this;
                        X.0b6I r3 = new X.0b6I
                        r0 = 2131245169(0x7f083871, float:1.8106807E38)
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                        r1 = 0
                        r0 = 6
                        r3.<init>(r2, r1, r1, r0)
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014040cNz.LJIIJJI():X.0b6I");
                }

                @Override // X.AbstractC1014050cO0
                public final java.lang.String LJIIL() {
                    /*
                        r2 = this;
                        android.content.Context r1 = X.C1740710vI2.LIZJ()
                        r0 = 2131853338(0x7f11801a, float:1.934032E38)
                        java.lang.String r1 = r1.getString(r0)
                        java.lang.String r0 = "getString(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014040cNz.LJIIL():java.lang.String");
                }

                @Override // X.AbstractC1014050cO0
                public final void LJIILJJIL() {
                    /*
                        r4 = this;
                        com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.service.AccountService.LIZLLL()
                        com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()
                        com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                        java.lang.String r3 = r0.getUid()
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "feed_shareIcon_call_animation_show_count_key_"
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "feed_shareIcon_call_animation_show_time_"
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.bytedance.keva.Keva r1 = r4.LIZ
                        r0 = 0
                        int r0 = r1.getInt(r2, r0)
                        com.bytedance.keva.Keva r1 = r4.LIZ
                        int r0 = r0 + 1
                        r1.storeInt(r2, r0)
                        com.bytedance.keva.Keva r2 = r4.LIZ
                        long r0 = java.lang.System.currentTimeMillis()
                        r2.storeLong(r3, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014040cNz.LJIILJJIL():void");
                }

                @Override // X.AbstractC1014050cO0, X.InterfaceC1854170yF2
                public final boolean LIZ(java.lang.Long r4) {
                    /*
                        r3 = this;
                        if (r4 == 0) goto L1a
                        r4.longValue()
                        boolean r0 = X.C1299250jo0.LIZ()
                        if (r0 == 0) goto L1a
                        java.lang.String r2 = r4.toString()
                        r1 = 0
                        java.lang.String r0 = "ArrowShareIconConfig"
                        boolean r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper.LIZJ(r2, r1, r0)
                        if (r0 == 0) goto L1a
                        r0 = 1
                        return r0
                    L1a:
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014040cNz.LIZ(java.lang.Long):boolean");
                }

                @Override // X.AbstractC1014050cO0, X.InterfaceC1854170yF2
                public final boolean LJI(java.lang.Long r4) {
                    /*
                        r3 = this;
                        if (r4 == 0) goto L1a
                        r4.longValue()
                        boolean r0 = X.C1299250jo0.LIZ()
                        if (r0 == 0) goto L1a
                        java.lang.String r2 = r4.toString()
                        r1 = 0
                        java.lang.String r0 = "ArrowShareIconConfig"
                        boolean r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper.LIZ(r2, r1, r0)
                        if (r0 == 0) goto L1a
                        r0 = 1
                        return r0
                    L1a:
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014040cNz.LJI(java.lang.Long):boolean");
                }

                @Override // X.InterfaceC1854170yF2
                public final boolean LJ(int r8, int r9) {
                    /*
                        r7 = this;
                        r0 = 2
                        r5 = 0
                        if (r9 == r0) goto L5
                        return r5
                    L5:
                        com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.service.AccountService.LIZLLL()
                        com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()
                        com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                        java.lang.String r4 = r0.getUid()
                        com.bytedance.keva.Keva r2 = r7.LIZ
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "feed_shareIcon_call_animation_show_count_key_"
                        r1.append(r0)
                        r1.append(r4)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        int r6 = r2.getInt(r0, r5)
                        com.bytedance.keva.Keva r3 = r7.LIZ
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "feed_shareIcon_call_animation_show_time_"
                        r1.append(r0)
                        r1.append(r4)
                        java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r0 = 0
                        long r3 = r3.getLong(r2, r0)
                        r0 = 3
                        if (r6 >= r0) goto L53
                        r0 = 604800000(0x240c8400, double:2.988109026E-315)
                        long r3 = r3 + r0
                        long r1 = java.lang.System.currentTimeMillis()
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 > 0) goto L53
                        r5 = 1
                    L53:
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1014040cNz.LJ(int, int):boolean");
                }
            }
            return r0
        La5:
            X.0cNz r0 = X.C1014040cNz.LJFF
            return r0
        La8:
            X.0cNz r0 = X.C1014040cNz.LJFF
            return r0
        Lab:
            X.0cNz r0 = X.C1014040cNz.LJFF
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1853880yEZ.LJFF(X.0yEp):X.0cO0");
    }

    @Override // X.InterfaceC1854150yF0
    public final boolean a0(int i, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return PlatformAbility.LIZIZ.getAwemeMain().a0(i, tag);
    }

    @Override // X.InterfaceC1854150yF0
    public final UIParams LJIIIIZZ(Context context, Aweme aweme) {
        String remarkName;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        UrlModel awemeCover = ShareServiceImpl.LIZIZ().getAwemeCover(context, aweme);
        User author = aweme.getAuthor();
        if (author == null || ((remarkName = author.getRemarkName()) == null && (remarkName = author.getNickname()) == null)) {
            remarkName = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(remarkName);
        sb.append(' ');
        return new UIParams(awemeCover, "私信回复", StringBuilderCache.release(sb), "的视频");
    }

    @Override // X.InterfaceC1854150yF0
    public final void LJIIZILJ(FragmentActivity fragmentActivity, User user) {
        IImUserActiveService userActiveStatusService;
        if (fragmentActivity != null && user != null && user.getFollowStatus() == 2 && (userActiveStatusService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getUserActiveStatusService()) != null && userActiveStatusService.LJFF()) {
            String secUid = user.getSecUid();
            String str = "";
            if (secUid == null) {
                secUid = "";
            }
            Long lLJIIIZ = userActiveStatusService.LJIIIZ(secUid);
            if ((lLJIIIZ != null && lLJIIIZ.longValue() > 0) || !StringExtKt.isNotNullOrEmpty(user.getSecUid())) {
                return;
            }
            UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.SESSION_PULL;
            C1724890usW[] c1724890usWArr = new C1724890usW[1];
            String secUid2 = user.getSecUid();
            if (secUid2 != null) {
                str = secUid2;
            }
            c1724890usWArr[0] = C1724860usT.LIZIZ(str);
            UserActiveStatusManager.LJII(userActiveFetchScene, SetsKt__SetsKt.mutableSetOf(c1724890usWArr), new C1760770voO(), false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0079  */
    @Override // X.InterfaceC1854150yF0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.content.Context r9, java.lang.Integer r10) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager r0 = com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager.LIZ
            r0.getClass()
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager.LJIIIZ(r9, r0)
            r5 = 1
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            java.lang.String r4 = "im_push"
            r3 = 2
            r6 = 0
            if (r10 == 0) goto L79
            int r0 = r10.intValue()
            if (r0 != r5) goto L4e
            kotlin.Pair[] r2 = new kotlin.Pair[r5]
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0yIQ r0 = r0.getSettings()
            r0.LJIIJ()
            r0 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "receive_push_range"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r6] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)
        L3c:
            com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager.LJIIZILJ(r0)
            if (r10 == 0) goto L4d
            int r0 = r10.intValue()
            if (r0 == r5) goto L7f
            int r0 = r10.intValue()
            if (r0 == r3) goto L7f
        L4d:
            return
        L4e:
            int r0 = r10.intValue()
            if (r0 != r3) goto L79
            kotlin.Pair[] r2 = new kotlin.Pair[r3]
            com.im.platform.PlatformAbility r1 = com.im.platform.PlatformAbility.LIZIZ
            X.0yIQ r0 = r1.getSettings()
            r0.LJI()
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r7)
            r2[r6] = r0
            X.0yIQ r0 = r1.getSettings()
            r0.LJIIJJI()
            java.lang.String r0 = "im_voip_push"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r7)
            r2[r5] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)
            goto L3c
        L79:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L3c
        L7f:
            int r0 = r10.intValue()
            if (r0 != r5) goto L87
            java.lang.String r4 = "social_friend_only_push"
        L87:
            X.0LpS r2 = X.C1866710yZG.LIZLLL()
            X.0y7D r2 = (X.C1849320y7D) r2
            java.lang.String r0 = "label"
            r2.LJJIFFI(r0, r4)
            java.lang.String r1 = "to_status"
            java.lang.String r0 = "on"
            r2.LJJIFFI(r1, r0)
            java.util.Map r1 = r2.builder()
            java.lang.String r0 = "notification_switch"
            X.C1866710yZG.LJFF(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1853880yEZ.LJI(android.content.Context, java.lang.Integer):void");
    }

    @Override // X.InterfaceC1854150yF0
    public final void LJIILIIL(View target, final C1853990yEk params) {
        ArrayList arrayList;
        String uid;
        String uid2;
        final String uid3;
        final String uid4;
        final C1849090y6q c1849090y6q;
        boolean z;
        float f;
        float f2;
        final String uid5;
        final String uid6;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(params, "params");
        new Object() { // from class: X.0yEs
        }.getClass();
        SceneType sceneType = params.LIZ;
        final boolean z2 = true;
        ImageView imageView = null;
        final boolean z3 = false;
        if (sceneType != SceneType.SCENE_TYPE_SEARCH && sceneType != SceneType.SCENE_TYPE_RAW_FRIEND) {
            arrayList = new ArrayList();
            arrayList.add(new InterfaceC1854060yEr() { // from class: X.0yEi
                @Override // X.InterfaceC1854060yEr
                public final C1853940yEf LIZ(C1853990yEk params2) {
                    String title;
                    String uid7;
                    Intrinsics.checkNotNullParameter(params2, "params");
                    C1854010yEm c1854010yEm = new C1854010yEm();
                    Bundle bundle = new Bundle();
                    Aweme aweme = params2.LIZIZ;
                    if (aweme != null) {
                        User user = params2.LIZJ;
                        if (user != null) {
                            uid7 = user.getUid();
                        } else {
                            uid7 = null;
                        }
                        String strLIZJ = C1754620veT.LIZJ(uid7);
                        bundle.putSerializable("aweme", aweme);
                        bundle.putString("conversation_key", strLIZJ);
                        bundle.putSerializable("log_map", new HashMap(params2.LIZLLL));
                        bundle.putString("event_type", params2.LJI);
                    }
                    c1854010yEm.LJFF = bundle;
                    ActionType actionType = ActionType.ACTION_TYPE_REPLY;
                    Intrinsics.checkNotNullParameter(actionType, "actionType");
                    c1854010yEm.LJ = actionType;
                    c1854010yEm.LIZLLL = "aweme://im/quick_reply_panel";
                    c1854010yEm.LIZJ = R.color.__res_0x7f0608e8;
                    c1854010yEm.LIZ = R.drawable.__res_0x7f08142c;
                    SceneType sceneType2 = params2.LIZ;
                    if (sceneType2 != SceneType.SCENE_TYPE_SEARCH && sceneType2 != SceneType.SCENE_TYPE_RAW_FRIEND) {
                        title = C817760Vvn.LJFF(R.string.__res_0x7f113d52);
                    } else {
                        title = C817760Vvn.LJFF(R.string.__res_0x7f113d53);
                    }
                    Intrinsics.checkNotNull(title);
                    Intrinsics.checkNotNullParameter(title, "title");
                    c1854010yEm.LIZIZ = title;
                    return new C1853940yEf(c1854010yEm);
                }
            });
            if (params.LIZ != SceneType.SCENE_TYPE_FEED_FAMILIAR || !ABIMDisableActionExp.LIZ() || !ImBanInfoManager.LIZIZ()) {
                User user = params.LIZJ;
                if (user != null) {
                    uid5 = user.getUid();
                } else {
                    uid5 = null;
                }
                arrayList.add(new InterfaceC1854060yEr(uid5, z3) { // from class: X.0yEg
                    public final String LIZ;
                    public final boolean LIZIZ;

                    /* JADX WARN: Removed duplicated region for block: B:45:0x00db  */
                    @Override // X.InterfaceC1854060yEr
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final X.C1853940yEf LIZ(X.C1853990yEk r10) throws org.json.JSONException, java.lang.NumberFormatException {
                        /*
                            r9 = this;
                            java.lang.String r0 = "params"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                            java.lang.String r0 = r9.LIZ
                            if (r0 == 0) goto Le9
                            long r1 = java.lang.Long.parseLong(r0)
                        Ld:
                            com.ss.android.ugc.aweme.im.service.IIMXRtcProxy r0 = com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl.LJJJLZIJ()
                            r3 = 0
                            boolean r0 = r0.LJJIJIL(r1, r3)
                            if (r0 == 0) goto Led
                            X.0yEm r2 = new X.0yEm
                            r2.<init>()
                            com.ss.android.ugc.aweme.im.service.service.ActionType r1 = com.ss.android.ugc.aweme.im.service.service.ActionType.ACTION_TYPE_CALL_AUDIO
                            java.lang.String r0 = "actionType"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            r2.LJ = r1
                            java.util.Map<java.lang.String, java.lang.String> r7 = r10.LIZLLL
                            com.ss.android.ugc.aweme.profile.model.User r5 = r10.LIZJ
                            android.os.Bundle r4 = new android.os.Bundle
                            r4.<init>()
                            java.lang.String r8 = "is_rec_search"
                            if (r7 == 0) goto Le6
                            java.lang.Object r0 = r7.get(r8)
                        L37:
                            r1 = -1
                            if (r0 == 0) goto Le3
                            java.lang.Object r0 = r7.get(r8)
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                            java.lang.String r0 = (java.lang.String) r0
                            int r0 = java.lang.Integer.parseInt(r0)
                        L47:
                            org.json.JSONObject r6 = new org.json.JSONObject
                            r6.<init>()
                            if (r0 == r1) goto L55
                            java.lang.String r0 = java.lang.String.valueOf(r0)
                            r6.put(r8, r0)
                        L55:
                            java.lang.String r1 = "click_from"
                            if (r7 == 0) goto Ldb
                            java.lang.Object r0 = r7.get(r1)
                            if (r0 == 0) goto Ld1
                            java.lang.Object r0 = r7.get(r1)
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                        L66:
                            java.lang.String r1 = "enter_from"
                            if (r7 == 0) goto Lcf
                            java.lang.Object r0 = r7.get(r1)
                            java.lang.String r0 = (java.lang.String) r0
                        L70:
                            r4.putString(r1, r0)
                            java.lang.String r1 = "is_online"
                            if (r7 == 0) goto Lcd
                            java.lang.Object r0 = r7.get(r1)
                            java.lang.String r0 = (java.lang.String) r0
                        L7d:
                            r4.putString(r1, r0)
                            java.lang.String r1 = "call_end_event_params"
                            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r6)
                            r4.putString(r1, r0)
                            if (r5 == 0) goto Lcb
                            java.lang.String r1 = r5.getUid()
                        L8f:
                            java.lang.String r0 = "other_uid_key"
                            r4.putString(r0, r1)
                            if (r5 == 0) goto L9a
                            java.lang.String r3 = r5.getSecUid()
                        L9a:
                            java.lang.String r0 = "other_sec_uid_key"
                            r4.putString(r0, r3)
                            r2.LJFF = r4
                            java.lang.String r0 = "aweme://im/audio_invoke"
                            r2.LIZLLL = r0
                            boolean r0 = r9.LIZIZ
                            if (r0 == 0) goto Lc7
                            r0 = 2131100034(0x7f060182, float:1.7812438E38)
                        Lac:
                            r2.LIZJ = r0
                            r0 = 2131245168(0x7f083870, float:1.8106805E38)
                            r2.LIZ = r0
                            r0 = 2131836239(0x7f113d4f, float:1.930564E38)
                            java.lang.String r1 = X.C817760Vvn.LJFF(r0)
                            java.lang.String r0 = "getString(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                            r2.LIZIZ = r1
                            X.0yEf r0 = new X.0yEf
                            r0.<init>(r2)
                            return r0
                        Lc7:
                            r0 = 2131100047(0x7f06018f, float:1.7812464E38)
                            goto Lac
                        Lcb:
                            r1 = r3
                            goto L8f
                        Lcd:
                            r0 = r3
                            goto L7d
                        Lcf:
                            r0 = r3
                            goto L70
                        Ld1:
                            if (r7 == 0) goto Ldb
                            java.lang.Object r1 = r7.get(r1)
                            java.lang.String r1 = (java.lang.String) r1
                            if (r1 != 0) goto Ldd
                        Ldb:
                            java.lang.String r1 = "feed"
                        Ldd:
                            java.lang.String r0 = "entrance_key"
                            r4.putString(r0, r1)
                            goto L66
                        Le3:
                            r0 = -1
                            goto L47
                        Le6:
                            r0 = r3
                            goto L37
                        Le9:
                            r1 = 0
                            goto Ld
                        Led:
                            return r3
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1853950yEg.LIZ(X.0yEk):X.0yEf");
                    }

                    {
                        this.LIZ = uid5;
                        this.LIZIZ = z3;
                    }
                });
                User user2 = params.LIZJ;
                if (user2 != null) {
                    uid6 = user2.getUid();
                } else {
                    uid6 = null;
                }
                arrayList.add(new InterfaceC1854060yEr(uid6, z3) { // from class: X.0yEh
                    public final String LIZ;
                    public final boolean LIZIZ;

                    /* JADX WARN: Removed duplicated region for block: B:42:0x00d3  */
                    @Override // X.InterfaceC1854060yEr
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final X.C1853940yEf LIZ(X.C1853990yEk r10) throws org.json.JSONException, java.lang.NumberFormatException {
                        /*
                            r9 = this;
                            java.lang.String r0 = "params"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                            java.lang.String r1 = r9.LIZ
                            r3 = 0
                            java.lang.String r0 = "VideoCallDataProvider"
                            boolean r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper.LIZJ(r1, r3, r0)
                            if (r0 == 0) goto Le2
                            X.0yEm r2 = new X.0yEm
                            r2.<init>()
                            java.util.Map<java.lang.String, java.lang.String> r7 = r10.LIZLLL
                            com.ss.android.ugc.aweme.profile.model.User r5 = r10.LIZJ
                            android.os.Bundle r4 = new android.os.Bundle
                            r4.<init>()
                            java.lang.String r8 = "is_rec_search"
                            if (r7 == 0) goto Ldf
                            java.lang.Object r0 = r7.get(r8)
                        L26:
                            r1 = -1
                            if (r0 == 0) goto Ldc
                            java.lang.Object r0 = r7.get(r8)
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                            java.lang.String r0 = (java.lang.String) r0
                            int r0 = java.lang.Integer.parseInt(r0)
                        L36:
                            org.json.JSONObject r6 = new org.json.JSONObject
                            r6.<init>()
                            if (r0 == r1) goto L44
                            java.lang.String r0 = java.lang.String.valueOf(r0)
                            r6.put(r8, r0)
                        L44:
                            java.lang.String r1 = "click_from"
                            if (r7 == 0) goto Ld3
                            java.lang.Object r0 = r7.get(r1)
                            if (r0 == 0) goto Lc9
                            java.lang.Object r0 = r7.get(r1)
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                        L55:
                            java.lang.String r1 = "enter_from"
                            if (r7 == 0) goto Lc7
                            java.lang.Object r0 = r7.get(r1)
                            java.lang.String r0 = (java.lang.String) r0
                        L5f:
                            r4.putString(r1, r0)
                            java.lang.String r1 = "is_online"
                            if (r7 == 0) goto Lc5
                            java.lang.Object r0 = r7.get(r1)
                            java.lang.String r0 = (java.lang.String) r0
                        L6c:
                            r4.putString(r1, r0)
                            java.lang.String r1 = "call_end_event_params"
                            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r6)
                            r4.putString(r1, r0)
                            if (r5 == 0) goto Lc3
                            java.lang.String r1 = r5.getUid()
                        L7e:
                            java.lang.String r0 = "other_uid_key"
                            r4.putString(r0, r1)
                            if (r5 == 0) goto L89
                            java.lang.String r3 = r5.getSecUid()
                        L89:
                            java.lang.String r0 = "other_sec_uid_key"
                            r4.putString(r0, r3)
                            r2.LJFF = r4
                            com.ss.android.ugc.aweme.im.service.service.ActionType r1 = com.ss.android.ugc.aweme.im.service.service.ActionType.ACTION_TYPE_CALL_VIDEO
                            java.lang.String r0 = "actionType"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            r2.LJ = r1
                            java.lang.String r0 = "aweme://im/video_invoke"
                            r2.LIZLLL = r0
                            boolean r0 = r9.LIZIZ
                            if (r0 == 0) goto Lbf
                            r0 = 2131100034(0x7f060182, float:1.7812438E38)
                        La4:
                            r2.LIZJ = r0
                            r0 = 2131235830(0x7f0813f6, float:1.8087865E38)
                            r2.LIZ = r0
                            r0 = 2131836240(0x7f113d50, float:1.9305641E38)
                            java.lang.String r1 = X.C817760Vvn.LJFF(r0)
                            java.lang.String r0 = "getString(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                            r2.LIZIZ = r1
                            X.0yEf r0 = new X.0yEf
                            r0.<init>(r2)
                            return r0
                        Lbf:
                            r0 = 2131101928(0x7f0608e8, float:1.781628E38)
                            goto La4
                        Lc3:
                            r1 = r3
                            goto L7e
                        Lc5:
                            r0 = r3
                            goto L6c
                        Lc7:
                            r0 = r3
                            goto L5f
                        Lc9:
                            if (r7 == 0) goto Ld3
                            java.lang.Object r1 = r7.get(r1)
                            java.lang.String r1 = (java.lang.String) r1
                            if (r1 != 0) goto Ld5
                        Ld3:
                            java.lang.String r1 = "feed"
                        Ld5:
                            java.lang.String r0 = "entrance_key"
                            r4.putString(r0, r1)
                            goto L55
                        Ldc:
                            r0 = -1
                            goto L36
                        Ldf:
                            r0 = r3
                            goto L26
                        Le2:
                            return r3
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1853960yEh.LIZ(X.0yEk):X.0yEf");
                    }

                    {
                        this.LIZ = uid6;
                        this.LIZIZ = z3;
                    }
                });
            }
        } else {
            arrayList = new ArrayList();
            arrayList.add(new InterfaceC1854060yEr() { // from class: X.0yEj
                @Override // X.InterfaceC1854060yEr
                public final C1853940yEf LIZ(C1853990yEk params2) throws NumberFormatException {
                    int i;
                    String str;
                    int i2;
                    String str2;
                    String str3;
                    Intrinsics.checkNotNullParameter(params2, "params");
                    C1854010yEm c1854010yEm = new C1854010yEm();
                    Bundle bundle = new Bundle();
                    Map<String, String> map = params2.LIZLLL;
                    String uid7 = null;
                    if (map != null && map.get("is_online") != null) {
                        String str4 = map.get("is_online");
                        Intrinsics.checkNotNull(str4);
                        i = Integer.parseInt(str4);
                    } else {
                        i = 0;
                    }
                    if (map != null) {
                        str = map.get("is_rec_search");
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        String str5 = map.get("is_rec_search");
                        Intrinsics.checkNotNull(str5);
                        i2 = Integer.parseInt(str5);
                    } else {
                        i2 = -1;
                    }
                    if (map != null) {
                        str2 = map.get("enter_from");
                    } else {
                        str2 = null;
                    }
                    String str6 = "feed";
                    if (str2 == null) {
                        str3 = "feed";
                    } else {
                        String str7 = map.get("enter_from");
                        Intrinsics.checkNotNull(str7);
                        str3 = str7;
                    }
                    if (map != null && map.get("enter_method") != null) {
                        str6 = map != null ? map.get("enter_method") : null;
                    }
                    bundle.putString("is_online", String.valueOf(i));
                    if (i2 != -1) {
                        bundle.putString("is_rec_search", String.valueOf(i2));
                    }
                    User user3 = params2.LIZJ;
                    if (user3 != null) {
                        uid7 = user3.getUid();
                    }
                    String strLIZJ = C1754620veT.LIZJ(uid7);
                    bundle.putString("type", "0");
                    bundle.putString("cid", strLIZJ);
                    bundle.putString("enter_from", str3);
                    bundle.putString("enter_method", str6);
                    c1854010yEm.LJFF = bundle;
                    ActionType actionType = ActionType.ACTION_TYPE_CHAT;
                    Intrinsics.checkNotNullParameter(actionType, "actionType");
                    c1854010yEm.LJ = actionType;
                    c1854010yEm.LIZLLL = "aweme://chat/message";
                    c1854010yEm.LIZJ = R.color.TextPrimary;
                    c1854010yEm.LIZ = R.drawable.__res_0x7f08142c;
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113d53);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                    c1854010yEm.LIZIZ = strLJFF;
                    return new C1853940yEf(c1854010yEm);
                }
            });
            User user3 = params.LIZJ;
            if (user3 != null) {
                uid = user3.getUid();
            } else {
                uid = null;
            }
            if (RtcChatCallHelper.LIZJ(uid, null, "FeedPopupDataProvider")) {
                User user4 = params.LIZJ;
                if (user4 != null) {
                    uid4 = user4.getUid();
                } else {
                    uid4 = null;
                }
                arrayList.add(new InterfaceC1854060yEr(uid4, z2) { // from class: X.0yEh
                    public final String LIZ;
                    public final boolean LIZIZ;

                    @Override // X.InterfaceC1854060yEr
                    public final C1853940yEf LIZ(C1853990yEk v) throws JSONException, NumberFormatException {
                        /*
                            this = this;
                            java.lang.String r0 = "params"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                            java.lang.String r1 = r9.LIZ
                            r3 = 0
                            java.lang.String r0 = "VideoCallDataProvider"
                            boolean r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper.LIZJ(r1, r3, r0)
                            if (r0 == 0) goto Le2
                            X.0yEm r2 = new X.0yEm
                            r2.<init>()
                            java.util.Map<java.lang.String, java.lang.String> r7 = r10.LIZLLL
                            com.ss.android.ugc.aweme.profile.model.User r5 = r10.LIZJ
                            android.os.Bundle r4 = new android.os.Bundle
                            r4.<init>()
                            java.lang.String r8 = "is_rec_search"
                            if (r7 == 0) goto Ldf
                            java.lang.Object r0 = r7.get(r8)
                        L26:
                            r1 = -1
                            if (r0 == 0) goto Ldc
                            java.lang.Object r0 = r7.get(r8)
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                            java.lang.String r0 = (java.lang.String) r0
                            int r0 = java.lang.Integer.parseInt(r0)
                        L36:
                            org.json.JSONObject r6 = new org.json.JSONObject
                            r6.<init>()
                            if (r0 == r1) goto L44
                            java.lang.String r0 = java.lang.String.valueOf(r0)
                            r6.put(r8, r0)
                        L44:
                            java.lang.String r1 = "click_from"
                            if (r7 == 0) goto Ld3
                            java.lang.Object r0 = r7.get(r1)
                            if (r0 == 0) goto Lc9
                            java.lang.Object r0 = r7.get(r1)
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                        L55:
                            java.lang.String r1 = "enter_from"
                            if (r7 == 0) goto Lc7
                            java.lang.Object r0 = r7.get(r1)
                            java.lang.String r0 = (java.lang.String) r0
                        L5f:
                            r4.putString(r1, r0)
                            java.lang.String r1 = "is_online"
                            if (r7 == 0) goto Lc5
                            java.lang.Object r0 = r7.get(r1)
                            java.lang.String r0 = (java.lang.String) r0
                        L6c:
                            r4.putString(r1, r0)
                            java.lang.String r1 = "call_end_event_params"
                            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r6)
                            r4.putString(r1, r0)
                            if (r5 == 0) goto Lc3
                            java.lang.String r1 = r5.getUid()
                        L7e:
                            java.lang.String r0 = "other_uid_key"
                            r4.putString(r0, r1)
                            if (r5 == 0) goto L89
                            java.lang.String r3 = r5.getSecUid()
                        L89:
                            java.lang.String r0 = "other_sec_uid_key"
                            r4.putString(r0, r3)
                            r2.LJFF = r4
                            com.ss.android.ugc.aweme.im.service.service.ActionType r1 = com.ss.android.ugc.aweme.im.service.service.ActionType.ACTION_TYPE_CALL_VIDEO
                            java.lang.String r0 = "actionType"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            r2.LJ = r1
                            java.lang.String r0 = "aweme://im/video_invoke"
                            r2.LIZLLL = r0
                            boolean r0 = r9.LIZIZ
                            if (r0 == 0) goto Lbf
                            r0 = 2131100034(0x7f060182, float:1.7812438E38)
                        La4:
                            r2.LIZJ = r0
                            r0 = 2131235830(0x7f0813f6, float:1.8087865E38)
                            r2.LIZ = r0
                            r0 = 2131836240(0x7f113d50, float:1.9305641E38)
                            java.lang.String r1 = X.C817760Vvn.LJFF(r0)
                            java.lang.String r0 = "getString(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                            r2.LIZIZ = r1
                            X.0yEf r0 = new X.0yEf
                            r0.<init>(r2)
                            return r0
                        Lbf:
                            r0 = 2131101928(0x7f0608e8, float:1.781628E38)
                            goto La4
                        Lc3:
                            r1 = r3
                            goto L7e
                        Lc5:
                            r0 = r3
                            goto L6c
                        Lc7:
                            r0 = r3
                            goto L5f
                        Lc9:
                            if (r7 == 0) goto Ld3
                            java.lang.Object r1 = r7.get(r1)
                            java.lang.String r1 = (java.lang.String) r1
                            if (r1 != 0) goto Ld5
                        Ld3:
                            java.lang.String r1 = "feed"
                        Ld5:
                            java.lang.String r0 = "entrance_key"
                            r4.putString(r0, r1)
                            goto L55
                        Ldc:
                            r0 = -1
                            goto L36
                        Ldf:
                            r0 = r3
                            goto L26
                        Le2:
                            return r3
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1853960yEh.LIZ(X.0yEk):X.0yEf");
                    }

                    {
                        this.LIZ = uid4;
                        this.LIZIZ = z2;
                    }
                });
            }
            User user5 = params.LIZJ;
            if (user5 != null) {
                uid2 = user5.getUid();
            } else {
                uid2 = null;
            }
            if (RtcChatCallHelper.LIZ(uid2, null, "FeedPopupDataProvider")) {
                User user6 = params.LIZJ;
                if (user6 != null) {
                    uid3 = user6.getUid();
                } else {
                    uid3 = null;
                }
                arrayList.add(new InterfaceC1854060yEr(uid3, z2) { // from class: X.0yEg
                    public final String LIZ;
                    public final boolean LIZIZ;

                    @Override // X.InterfaceC1854060yEr
                    public final C1853940yEf LIZ(C1853990yEk v) throws JSONException, NumberFormatException {
                        /*
                            this = this;
                            java.lang.String r0 = "params"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                            java.lang.String r0 = r9.LIZ
                            if (r0 == 0) goto Le9
                            long r1 = java.lang.Long.parseLong(r0)
                        Ld:
                            com.ss.android.ugc.aweme.im.service.IIMXRtcProxy r0 = com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl.LJJJLZIJ()
                            r3 = 0
                            boolean r0 = r0.LJJIJIL(r1, r3)
                            if (r0 == 0) goto Led
                            X.0yEm r2 = new X.0yEm
                            r2.<init>()
                            com.ss.android.ugc.aweme.im.service.service.ActionType r1 = com.ss.android.ugc.aweme.im.service.service.ActionType.ACTION_TYPE_CALL_AUDIO
                            java.lang.String r0 = "actionType"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            r2.LJ = r1
                            java.util.Map<java.lang.String, java.lang.String> r7 = r10.LIZLLL
                            com.ss.android.ugc.aweme.profile.model.User r5 = r10.LIZJ
                            android.os.Bundle r4 = new android.os.Bundle
                            r4.<init>()
                            java.lang.String r8 = "is_rec_search"
                            if (r7 == 0) goto Le6
                            java.lang.Object r0 = r7.get(r8)
                        L37:
                            r1 = -1
                            if (r0 == 0) goto Le3
                            java.lang.Object r0 = r7.get(r8)
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                            java.lang.String r0 = (java.lang.String) r0
                            int r0 = java.lang.Integer.parseInt(r0)
                        L47:
                            org.json.JSONObject r6 = new org.json.JSONObject
                            r6.<init>()
                            if (r0 == r1) goto L55
                            java.lang.String r0 = java.lang.String.valueOf(r0)
                            r6.put(r8, r0)
                        L55:
                            java.lang.String r1 = "click_from"
                            if (r7 == 0) goto Ldb
                            java.lang.Object r0 = r7.get(r1)
                            if (r0 == 0) goto Ld1
                            java.lang.Object r0 = r7.get(r1)
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                        L66:
                            java.lang.String r1 = "enter_from"
                            if (r7 == 0) goto Lcf
                            java.lang.Object r0 = r7.get(r1)
                            java.lang.String r0 = (java.lang.String) r0
                        L70:
                            r4.putString(r1, r0)
                            java.lang.String r1 = "is_online"
                            if (r7 == 0) goto Lcd
                            java.lang.Object r0 = r7.get(r1)
                            java.lang.String r0 = (java.lang.String) r0
                        L7d:
                            r4.putString(r1, r0)
                            java.lang.String r1 = "call_end_event_params"
                            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r6)
                            r4.putString(r1, r0)
                            if (r5 == 0) goto Lcb
                            java.lang.String r1 = r5.getUid()
                        L8f:
                            java.lang.String r0 = "other_uid_key"
                            r4.putString(r0, r1)
                            if (r5 == 0) goto L9a
                            java.lang.String r3 = r5.getSecUid()
                        L9a:
                            java.lang.String r0 = "other_sec_uid_key"
                            r4.putString(r0, r3)
                            r2.LJFF = r4
                            java.lang.String r0 = "aweme://im/audio_invoke"
                            r2.LIZLLL = r0
                            boolean r0 = r9.LIZIZ
                            if (r0 == 0) goto Lc7
                            r0 = 2131100034(0x7f060182, float:1.7812438E38)
                        Lac:
                            r2.LIZJ = r0
                            r0 = 2131245168(0x7f083870, float:1.8106805E38)
                            r2.LIZ = r0
                            r0 = 2131836239(0x7f113d4f, float:1.930564E38)
                            java.lang.String r1 = X.C817760Vvn.LJFF(r0)
                            java.lang.String r0 = "getString(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                            r2.LIZIZ = r1
                            X.0yEf r0 = new X.0yEf
                            r0.<init>(r2)
                            return r0
                        Lc7:
                            r0 = 2131100047(0x7f06018f, float:1.7812464E38)
                            goto Lac
                        Lcb:
                            r1 = r3
                            goto L8f
                        Lcd:
                            r0 = r3
                            goto L7d
                        Lcf:
                            r0 = r3
                            goto L70
                        Ld1:
                            if (r7 == 0) goto Ldb
                            java.lang.Object r1 = r7.get(r1)
                            java.lang.String r1 = (java.lang.String) r1
                            if (r1 != 0) goto Ldd
                        Ldb:
                            java.lang.String r1 = "feed"
                        Ldd:
                            java.lang.String r0 = "entrance_key"
                            r4.putString(r0, r1)
                            goto L66
                        Le3:
                            r0 = -1
                            goto L47
                        Le6:
                            r0 = r3
                            goto L37
                        Le9:
                            r1 = 0
                            goto Ld
                        Led:
                            return r3
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1853950yEg.LIZ(X.0yEk):X.0yEf");
                    }

                    {
                        this.LIZ = uid3;
                        this.LIZIZ = z2;
                    }
                });
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1853940yEf c1853940yEfLIZ = ((InterfaceC1854060yEr) it.next()).LIZ(params);
            if (c1853940yEfLIZ != null) {
                arrayList2.add(c1853940yEfLIZ);
            }
        }
        if (arrayList2.size() == 1) {
            C1853940yEf c1853940yEf = (C1853940yEf) arrayList2.get(0);
            final C1853930yEe c1853930yEeLIZ = C1853920yEd.LIZ(c1853940yEf);
            InterfaceC1854050yEq interfaceC1854050yEq = params.LJ;
            if (interfaceC1854050yEq != null) {
                interfaceC1854050yEq.LIZ(C1853920yEd.LIZ(c1853940yEf));
            }
            String str = c1853940yEf.LIZ;
            Intrinsics.checkNotNull(str);
            C16ET c16etLIZ = C1849460y7R.LIZ(str);
            c16etLIZ.LIZLLL(c1853940yEf.LIZJ);
            c16etLIZ.LJI = new AbsOpenResultCallback() { // from class: X.0yEn
                @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                public final void onActionResult(Object obj) {
                    InterfaceC1854050yEq interfaceC1854050yEq2 = params.LJ;
                    if (interfaceC1854050yEq2 != null) {
                        interfaceC1854050yEq2.LIZIZ(obj, c1853930yEeLIZ);
                    }
                }
            };
            c16etLIZ.LIZIZ();
            return;
        }
        int i = C1853900yEb.LIZ[params.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                Context context = target.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c1849090y6q = new C1849090y6q(context, arrayList2, 180, 0, true, false);
            } else {
                Context context2 = target.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                c1849090y6q = new C1849090y6q(context2, arrayList2, BalanceExecutionNormalLow.ID, 14, false, true);
            }
        } else {
            Context context3 = target.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            c1849090y6q = new C1849090y6q(context3, arrayList2, BalanceExecutionNormalLow.ID, 20, false, true);
        }
        c1849090y6q.LJIILLIIL = new InterfaceC13467058s() { // from class: X.0yEa
            @Override // X.InterfaceC13467058s
            public final void LIZ(View v, View icon, C1853940yEf itemData) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(itemData, "itemData");
                if (itemData.LIZIZ == null) {
                    return;
                }
                int[] iArr = {0, 0};
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(icon, iArr);
                Rect rect = new Rect(iArr[0], iArr[1], icon.getWidth() + iArr[0], icon.getHeight() + iArr[1]);
                ActionType actionType = itemData.LIZIZ;
                if (actionType == null) {
                    actionType = ActionType.ACTION_TYPE_UNKNOWN;
                }
                final C1853930yEe c1853930yEe = new C1853930yEe(actionType, itemData.LIZLLL, itemData.LJ, rect, itemData.LJFF);
                InterfaceC1854050yEq interfaceC1854050yEq2 = params.LJ;
                if (interfaceC1854050yEq2 != null) {
                    interfaceC1854050yEq2.LIZ(c1853930yEe);
                }
                String str2 = itemData.LIZ;
                Intrinsics.checkNotNull(str2);
                C16ET c16etLIZ2 = C1849460y7R.LIZ(str2);
                c16etLIZ2.LIZLLL(itemData.LIZJ);
                final C1853990yEk c1853990yEk = params;
                c16etLIZ2.LJI = new AbsOpenResultCallback() { // from class: X.0yEo
                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onActionResult(Object obj) {
                        InterfaceC1854050yEq interfaceC1854050yEq3 = c1853990yEk.LJ;
                        if (interfaceC1854050yEq3 != null) {
                            interfaceC1854050yEq3.LIZIZ(obj, c1853930yEe);
                        }
                    }
                };
                c16etLIZ2.LIZIZ();
            }
        };
        int i2 = params.LJFF;
        c1849090y6q.LJIIL = false;
        if (c1849090y6q.LJIILL) {
            return;
        }
        c1849090y6q.LJIILL = true;
        IBinder windowToken = target.getWindowToken();
        if (c1849090y6q.LJIILIIL == null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.format = -3;
            layoutParams.type = 1000;
            layoutParams.token = windowToken;
            View view = new View(c1849090y6q.LIZ);
            c1849090y6q.LJIILIIL = view;
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060265));
            view.setFitsSystemWindows(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(c1849090y6q, 4585));
            view.setOnKeyListener(new View.OnKeyListener() { // from class: X.0y6s
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i3, KeyEvent keyEvent) {
                    if (i3 == 4) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1849090y6q);
                        return true;
                    }
                    return false;
                }
            });
            WindowManager windowManager = c1849090y6q.LJ;
            View view2 = c1849090y6q.LJIILIIL;
            WindowViewHook.onWindowViewAdded(new Object[]{view2, layoutParams});
            windowManager.addView(view2, layoutParams);
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(target, iArr);
        int[] iArr2 = new int[2];
        iArr2[0] = (UIUtils.getScreenWidth(c1849090y6q.LIZ) - UnitUtils.dp2px(8.0d)) - c1849090y6q.LJI;
        if (UIUtils.getScreenHeight(c1849090y6q.LIZ) - (iArr[1] + (target.getHeight() + UnitUtils.dp2px(8.0d))) > c1849090y6q.LJII) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ImageView imageView2 = c1849090y6q.LJIIIZ;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUpArrow");
                imageView2 = null;
            }
            imageView2.setVisibility(0);
            ImageView imageView3 = c1849090y6q.LJIIJ;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDownArrow");
            } else {
                imageView = imageView3;
            }
            imageView.setVisibility(8);
            iArr2[1] = iArr[1] + target.getHeight();
        } else {
            ImageView imageView4 = c1849090y6q.LJIIIZ;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUpArrow");
                imageView4 = null;
            }
            imageView4.setVisibility(8);
            ImageView imageView5 = c1849090y6q.LJIIJ;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDownArrow");
                imageView5 = null;
            }
            imageView5.setVisibility(0);
            iArr2[1] = (iArr[1] - c1849090y6q.LJII) - (UnitUtils.dp2px(8.0d) * 3);
        }
        Pair pair = new Pair(iArr2, Boolean.valueOf(z));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c1849090y6q, target, 0, ((int[]) pair.getFirst())[0] - UnitUtils.dp2px(i2), ((int[]) pair.getFirst())[1]);
        c1849090y6q.LJIIJJI = ((Boolean) pair.getSecond()).booleanValue();
        boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
        View contentView = c1849090y6q.getContentView();
        if (c1849090y6q.LJIIL) {
            f = c1849090y6q.LJI / 2;
        } else {
            f = c1849090y6q.LJI;
        }
        contentView.setPivotX(f);
        View contentView2 = c1849090y6q.getContentView();
        if (zBooleanValue) {
            f2 = 0.0f;
        } else {
            f2 = c1849090y6q.LJII;
        }
        contentView2.setPivotY(f2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1849090y6q.getContentView(), "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c1849090y6q.getContentView(), "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(c1849090y6q.getContentView(), "alpha", 1.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.setInterpolator(PathInterpolatorCompat.create(0.3f, 1.4f, 0.7f, 1.0f));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }
}
