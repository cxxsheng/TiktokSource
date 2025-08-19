package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.identify.PandaIdentityInfo;
import com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy;
import com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameUser;
import com.ss.android.ugc.aweme.profile.panda.rankinfo.PandaBillBordNewLine;
import com.ss.android.ugc.aweme.profile.settings.CraftsmanSwitchExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.10Qi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19285710Qi extends C10TV {
    public ViewGroup d;
    public final RunnableC19285810Qj e = new Runnable() { // from class: X.10Qj
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            ConstraintLayout.LayoutParams layoutParams;
            C19285710Qi c19285710Qi = this.a;
            ViewGroup viewGroup = c19285710Qi.d;
            if (viewGroup == null) {
                return;
            }
            int measuredHeight = viewGroup.getMeasuredHeight();
            int i = C0XZV.LIZ;
            if (measuredHeight >= DuxUnitExtensionKt.dp2px(104)) {
                z = true;
            } else {
                z = false;
            }
            ViewGroup viewGroup2 = c19285710Qi.d;
            if (viewGroup2 != null && (viewGroup2.getLayoutParams() instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) viewGroup2.getLayoutParams()) != null) {
                if (z) {
                    layoutParams.bottomToBottom = -1;
                } else {
                    layoutParams.bottomToBottom = R.id.s0z;
                }
                c19285710Qi.d.requestLayout();
            }
        }
    };

    @Override // X.C10TV
    public final void LJJIIZI() {
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaHeaderRightArea";
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.d;
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        TimonTransmit.android_view_View_post(this.d, this.e);
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity fragmentActivity) {
        if (viewGroup != null && (viewGroup instanceof LinearLayout)) {
            this.d = viewGroup;
            if (LJJJLIIL()) {
                LJJLIIIIJ(PandaNickNameMy.class, fragmentActivity, viewGroup);
                if (((Boolean) CraftsmanSwitchExperiment.LIZ.getValue()).booleanValue()) {
                    LJJLIIIIJ(PandaBillBordNewLine.class, fragmentActivity, viewGroup);
                }
            } else {
                LJJLIIIIJ(PandaNickNameUser.class, fragmentActivity, viewGroup);
                LJJLIIIIJ(C10XT.class, fragmentActivity, viewGroup);
                if (((Boolean) CraftsmanSwitchExperiment.LIZ.getValue()).booleanValue()) {
                    LJJLIIIIJ(PandaBillBordNewLine.class, fragmentActivity, viewGroup);
                }
            }
            LJJLIIIIJ(PandaIdentityInfo.class, fragmentActivity, viewGroup);
            return viewGroup;
        }
        throw new IllegalArgumentException("rootView is Illegal");
    }
}
