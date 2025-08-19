package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.matelist.experiment.EnableSimpleMateListStyle;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10kN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19375210kN extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public RelationUserNameBlock c;
    public C375070EgQ d;

    private final User getCurrentUser() {
        C375070EgQ c375070EgQ = this.d;
        if (c375070EgQ != null) {
            return c375070EgQ.LIZ;
        }
        return null;
    }

    private final TextView getTvSubTitle() {
        return (TextView) this.b.getValue();
    }

    private final TextView getTvTitle() {
        return (TextView) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19375210kN(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 437));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 436));
        View.inflate(context, R.layout.__res_0x7f0d1333, this);
    }

    public final void LIZIZ(C19375010kL config) {
        Intrinsics.checkNotNullParameter(config, "config");
        TextView tvTitle = getTvTitle();
        if (tvTitle == null) {
            return;
        }
        C19439810un c19439810un = new C19439810un();
        c19439810un.LJ = config.LIZ;
        c19439810un.LIZ = false;
        this.c = new RelationUserNameBlock(tvTitle, null, new C19439710um(c19439810un));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.mat32.lis.ui.MateListNormalItemCenterArea", "com_ss_android_ugc_aweme_mate_matelist_list_ui_MateListNormalItemCenterArea_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C375070EgQ c375070EgQ, int i, C19375510kQ activeResult) {
        boolean z;
        String signature;
        Pair pair;
        Intrinsics.checkNotNullParameter(activeResult, "activeResult");
        if (c375070EgQ == null) {
            return;
        }
        this.d = c375070EgQ;
        User user = c375070EgQ.LIZ;
        RelationUserNameBlock relationUserNameBlock = this.c;
        if (relationUserNameBlock != null) {
            relationUserNameBlock.LIZ(user);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean z2 = true;
        String strLIZ = C19302110Wq.LIZ(context, getCurrentUser(), true);
        if (strLIZ.length() > 0) {
            pair = TuplesKt.to(strLIZ, Integer.valueOf(R.color.__res_0x7f060156));
        } else {
            if (activeResult.LIZIZ.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                pair = TuplesKt.to(activeResult.LIZIZ, Integer.valueOf(R.color.__res_0x7f060198));
            } else {
                User currentUser = getCurrentUser();
                if (currentUser == null || (signature = currentUser.getSignature()) == null) {
                    signature = "";
                }
                pair = TuplesKt.to(signature, Integer.valueOf(R.color.__res_0x7f060198));
            }
        }
        if (EnableSimpleMateListStyle.LIZ() || ((CharSequence) pair.getFirst()).length() <= 0) {
            z2 = false;
        }
        TextView tvSubTitle = getTvSubTitle();
        if (tvSubTitle != null) {
            ViewExtentionKt.LIZIZ(tvSubTitle, z2);
        }
        if (z2) {
            TextView tvSubTitle2 = getTvSubTitle();
            if (tvSubTitle2 != null) {
                tvSubTitle2.setText((CharSequence) pair.getFirst());
            }
            TextView tvSubTitle3 = getTvSubTitle();
            if (tvSubTitle3 != null) {
                tvSubTitle3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), ((Number) pair.getSecond()).intValue()));
            }
        }
    }
}
