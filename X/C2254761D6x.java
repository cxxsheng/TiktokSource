package X;

import Y.AObjectS183S0100000_48;
import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.AvatarBtnItemType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import t.TimonTransmit;

/* renamed from: X.1D6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254761D6x extends LinearLayout {
    public final Lazy a;

    private final C2254771D6y getConfig() {
        return C1D71.LIZ();
    }

    public final LinearLayout getContainer() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2254761D6x(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 598));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2a26, this, true);
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS912S0100000_28(this, 346)), new AObjectS183S0100000_48(this, 75));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ProfileAvatarDetailBottomView", "com_ss_android_ugc_aweme_profile_ui_ProfileAvatarDetailBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(User user, C08NJ c08nj) {
        List<String> listLIZ;
        int i;
        float f;
        C2031707qq c2031707qqLIZIZ;
        String tag;
        final View viewLIZIZ;
        C1D73 c1d73;
        List<String> listLIZ2;
        int i2;
        float f2;
        if (user == null) {
            return;
        }
        C2031707qq c2031707qqLIZJ = getConfig().LIZJ();
        C2031707qq c2031707qqLIZIZ2 = getConfig().LIZIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getContainer());
        int i3 = 0;
        if (user.getFollowStatus() == 0) {
            if (c2031707qqLIZJ != null && (listLIZ2 = c2031707qqLIZJ.LIZ()) != null) {
                int i4 = 0;
                for (Object obj : listLIZ2) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    View viewLIZIZ2 = LIZIZ((String) obj, user, c08nj);
                    if (viewLIZIZ2 != null) {
                        if (i4 == 0) {
                            i2 = -2;
                            f2 = 0.0f;
                        } else {
                            i2 = 0;
                            f2 = 1.0f;
                        }
                        getContainer().addView(viewLIZIZ2, new LinearLayout.LayoutParams(i2, -1, f2));
                    }
                    i4 = i5;
                }
            }
        } else if (c2031707qqLIZIZ2 != null && (listLIZ = c2031707qqLIZIZ2.LIZ()) != null) {
            int i6 = 0;
            for (Object obj2 : listLIZ) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View viewLIZIZ3 = LIZIZ((String) obj2, user, c08nj);
                if (viewLIZIZ3 != null) {
                    if (i6 == 0) {
                        i = -2;
                        f = 0.0f;
                    } else {
                        i = 0;
                        f = 1.0f;
                    }
                    getContainer().addView(viewLIZIZ3, new LinearLayout.LayoutParams(i, -1, f));
                }
                i6 = i7;
            }
        }
        final String strLIZIZ = null;
        if (getContainer().getChildCount() == 1) {
            Object objFirst = SequencesKt___SequencesKt.first(ViewGroupKt.getChildren(getContainer()));
            if ((objFirst instanceof C1D73) && (c1d73 = (C1D73) objFirst) != null) {
                tag = c1d73.getTag();
            } else {
                tag = null;
            }
            if (Intrinsics.areEqual(tag, AvatarBtnItemType.DOWNLOAD_BUTTON.getType()) && (viewLIZIZ = LIZIZ(AvatarBtnItemType.FOLLOW_BUTTON.getType(), user, c08nj)) != null) {
                getContainer().addView(viewLIZIZ, new LinearLayout.LayoutParams(0, -1, 1.0f));
                TimonTransmit.android_view_View_post(viewLIZIZ, new Runnable() { // from class: X.1D72
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1D73 c1d732;
                        KeyEvent.Callback callback = viewLIZIZ;
                        if ((callback instanceof C1D73) && (c1d732 = (C1D73) callback) != null) {
                            c1d732.LIZ();
                        }
                    }
                });
            }
        }
        getContainer().getChildCount();
        if (user.getFollowStatus() == 0) {
            c2031707qqLIZIZ = C1D71.LIZ().LIZJ();
        } else {
            c2031707qqLIZIZ = C1D71.LIZ().LIZIZ();
        }
        if (c2031707qqLIZIZ != null) {
            strLIZIZ = c2031707qqLIZIZ.LIZIZ();
        }
        for (View view : ViewGroupKt.getChildren(getContainer())) {
            int i8 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final View view2 = view;
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1D6z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    KeyEvent.Callback callback = view2;
                    if ((callback instanceof C1D73) && Intrinsics.areEqual(((C1D73) callback).getTag(), strLIZIZ)) {
                        ((C1D73) view2).LIZ();
                    }
                }
            });
            i3 = i8;
        }
    }

    public final View LIZIZ(String str, User user, C08NJ c08nj) {
        if (str == null) {
            return null;
        }
        if (Intrinsics.areEqual(str, AvatarBtnItemType.DIGG_BUTTON.getType())) {
            if (user == null || C10W6.LJIL(user) || user.isBlock() || user.isBlocked() || user.getIsNotShow() || !AccountProxyService.userService().isLogin()) {
                return null;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1D74 c1d74 = new C1D74(context);
            c1d74.LIZIZ(str);
            c1d74.LIZJ(user, c08nj);
            return c1d74;
        }
        if (Intrinsics.areEqual(str, AvatarBtnItemType.DOWNLOAD_BUTTON.getType())) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C1D74 c1d742 = new C1D74(context2);
            c1d742.LIZIZ(str);
            c1d742.LIZJ(user, c08nj);
            return c1d742;
        }
        if (Intrinsics.areEqual(str, AvatarBtnItemType.SHARE_BUTTON.getType())) {
            if (C10W6.LJIJJLI(user)) {
                return null;
            }
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            C1D74 c1d743 = new C1D74(context3);
            c1d743.LIZIZ(str);
            c1d743.LIZJ(user, c08nj);
            return c1d743;
        }
        if (!Intrinsics.areEqual(str, AvatarBtnItemType.FOLLOW_BUTTON.getType()) || user == null) {
            return null;
        }
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        C10X9 c10x9 = new C10X9(context4);
        c10x9.h = user;
        c10x9.LJIIIZ(user.getFollowStatus(), user.getFollowerStatus());
        c10x9.getUserFollowBlock().LJ(user);
        return c10x9;
    }
}
