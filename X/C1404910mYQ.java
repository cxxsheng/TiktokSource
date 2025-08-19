package X;

import android.app.Activity;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.component.MomentBottomSnackBarComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0mYQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404910mYQ {
    public final InterfaceC1404920mYR LIZ;
    public C1402430mUQ LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public DuxPopupNotice LJ;
    public final Set<String> LJFF;

    public final void LIZ() {
        FragmentActivity fragmentActivity;
        C939500aRl c939500aRl;
        DuxPopupNotice duxPopupNotice;
        this.LIZLLL = -1;
        boolean z = false;
        this.LIZJ = false;
        DuxPopupNotice duxPopupNotice2 = this.LJ;
        if (duxPopupNotice2 != null && duxPopupNotice2.isShowing()) {
            z = true;
        }
        if (z && (duxPopupNotice = this.LJ) != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        this.LJ = null;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if ((validTopActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) validTopActivity) != null && (c939500aRl = (C939500aRl) ViewModelProviders.of(fragmentActivity).get(C939500aRl.class)) != null) {
            c939500aRl.onDismiss("type_snack_bar");
        }
    }

    public C1404910mYQ(MomentBottomSnackBarComponent handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = handler;
        this.LIZLLL = -1;
        this.LJFF = new LinkedHashSet();
    }

    public final void LIZIZ(C1402430mUQ c1402430mUQ) {
        String aid;
        boolean z;
        Activity validTopActivity;
        FragmentActivity fragmentActivity;
        C939500aRl c939500aRl;
        FragmentActivity fragmentActivity2;
        C939500aRl c939500aRl2;
        Aweme aweme;
        Aweme aweme2;
        if (c1402430mUQ == null || (aweme2 = c1402430mUQ.LIZ) == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        if (aid.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        String aid2 = null;
        if (z) {
            C1402430mUQ c1402430mUQ2 = this.LIZIZ;
            if (c1402430mUQ2 != null && (aweme = c1402430mUQ2.LIZ) != null) {
                aid2 = aweme.getAid();
            }
            if (TextUtils.equals(aid, aid2)) {
                return;
            }
        }
        this.LIZIZ = c1402430mUQ;
        if (c1402430mUQ != null && c1402430mUQ.LJIILIIL() && (validTopActivity = ActivityStack.getValidTopActivity()) != null) {
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(validTopActivity, C19DQ.LIZIZ);
            ImageView imageView = new ImageView(validTopActivity);
            imageView.setImageResource(R.drawable.__res_0x7f081d83);
            builder.setLeftView(imageView);
            builder.setLeftTitle(validTopActivity.getString(R.string.__res_0x7f112d72));
            builder.setLeftTextAttrs(AFLambdaS356S0000000_4.get$arr$(202));
            builder.setRightTitle(validTopActivity.getString(R.string.__res_0x7f112d78));
            builder.setRightTextAttrs(new ALambdaS886S0100000_2(validTopActivity, 182));
            builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 59, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MomentUtilsInnerKt.LIZIZ(validTopActivity));
            builder.setRightAction(new ALambdaS913S0100000_29(this, 268));
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.0mYP
                @Override // X.InterfaceC2285111EPq
                public final void LIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZJ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    this.LIZ.LIZ();
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZLLL(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_moment_publish_fail_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendShowPublishFailSnackBarMob", "()V", "0");
                }
            });
            builder.setFocusable(false);
            builder.setOutsideTouchable(false);
            builder.setUseDefaultAnchorView(false);
            builder.setDuration(Long.MAX_VALUE);
            DuxPopupNotice duxPopupNoticeBuild = builder.build();
            if (duxPopupNoticeBuild != null) {
                if (!this.LIZJ || this.LIZLLL != 1) {
                    LIZ();
                    Activity validTopActivity2 = ActivityStack.getValidTopActivity();
                    if ((validTopActivity2 instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) validTopActivity2) != null && (c939500aRl2 = (C939500aRl) ViewModelProviders.of(fragmentActivity2).get(C939500aRl.class)) != null && (!((ArrayList) c939500aRl2.a).isEmpty())) {
                        return;
                    }
                    this.LIZLLL = 1;
                    this.LIZJ = true;
                    this.LJ = duxPopupNoticeBuild;
                    duxPopupNoticeBuild.show();
                    Activity validTopActivity3 = ActivityStack.getValidTopActivity();
                    if (!(validTopActivity3 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) validTopActivity3) == null || (c939500aRl = (C939500aRl) ViewModelProviders.of(fragmentActivity).get(C939500aRl.class)) == null) {
                        return;
                    }
                    c939500aRl.Yk1("type_snack_bar");
                    return;
                }
                return;
            }
        }
        LIZ();
    }
}
