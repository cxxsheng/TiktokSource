package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.051M, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C051M implements View.OnLongClickListener {
    public static final C051M a = new C051M();

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return LIZ(this, view);
        }
        OperateMonitor.onLongClick(view, C051M.class.getName());
        return LIZ(this, view);
    }

    public static boolean LIZ(C051M c051m, View v) {
        boolean zLJJIJIL;
        String simpleName;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(c051m.toString());
                sb.append(',');
                if (v == null) {
                    simpleName = null;
                } else {
                    simpleName = v.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.tex6.vie.TextMessageRenderViewHolder$9", "com_bytedance_android_livesdk_interactivity_textmessage_viewholder_TextMessageRenderViewHolder$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
        }
        c051m.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        Object tag = v.getTag(R.id._1d__res_0x7f0ab26b);
        if (tag instanceof AbstractC1587520rIx) {
            zLJJIJIL = ((AbstractC1587520rIx) tag).LJJIJIL(v.getContext());
        } else {
            zLJJIJIL = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zLJJIJIL);
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
