package X;

import android.view.View;
import androidx.collection.RenamedArrayMap;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;

/* renamed from: X.0E4I, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E4I implements View.OnLongClickListener {
    public final RenamedArrayMap a;
    public final View.OnLongClickListener b;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return LIZ(this, view);
        }
        OperateMonitor.onLongClick(view, C0E4I.class.getName());
        return LIZ(this, view);
    }

    public C0E4I(View view, View.OnLongClickListener onLongClickListener) {
        this.b = onLongClickListener;
        if (view != null) {
            RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
            this.a = renamedArrayMap;
            renamedArrayMap.put("id", String.valueOf(view.getId()));
            renamedArrayMap.put("vName", view.getClass().getName());
        }
    }

    public static boolean LIZ(C0E4I c0e4i, View view) {
        boolean zOnLongClick;
        String simpleName;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(c0e4i.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp9.pro15.tou.ShadowLongClick", "com_bytedance_jarvis_experiencemap_proxy_touch_ShadowLongClick_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (c0e4i.b != null) {
            if (C1261570ipE.LIZIZ() && view != null && C1261510ip8.LIZ) {
                C1261570ipE.LJ(C1282220jMX.LJJIIJ, System.currentTimeMillis(), c0e4i.b.getClass().getName(), c0e4i.a);
            }
            zOnLongClick = c0e4i.b.onLongClick(view);
        } else {
            zOnLongClick = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnLongClick);
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
