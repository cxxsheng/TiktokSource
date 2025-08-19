package Y;

import X.C0XNL;
import X.C14FQ;
import X.C2253531D2e;
import X.C2253641D2p;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommend.component.FamiliarRecommendTagHandler;
import com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes44.dex */
public class ACListenerS2S3200000_48 implements View.OnClickListener {
    public final int $t;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS2S3200000_48 aCListenerS2S3200000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS2S3200000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S3200000_48.class.getName());
            LIZ$0(aCListenerS2S3200000_48, view);
        }
    }

    public static final void onClick$1(ACListenerS2S3200000_48 aCListenerS2S3200000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS2S3200000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S3200000_48.class.getName());
            LIZ$1(aCListenerS2S3200000_48, view);
        }
    }

    public static void LIZ$0(ACListenerS2S3200000_48 aCListenerS2S3200000_48, View view) {
        String simpleName;
        aCListenerS2S3200000_48.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
            boolean zLJJLIIIJ = c2253641D2p.LJJLIIIJ((Aweme) aCListenerS2S3200000_48.l3, aCListenerS2S3200000_48.s0);
            C2253531D2e c2253531D2e = new C2253531D2e();
            c2253531D2e.LIZ = (Aweme) aCListenerS2S3200000_48.l3;
            c2253531D2e.LIZIZ = aCListenerS2S3200000_48.s0;
            c2253531D2e.LIZJ = "click";
            String strLJJIJ = c2253641D2p.LJJIJ((Aweme) aCListenerS2S3200000_48.l3);
            if (strLJJIJ == null) {
                strLJJIJ = "label";
            }
            c2253531D2e.LIZLLL = strLJJIJ;
            c2253531D2e.LJ = zLJJLIIIJ ? 1 : 0;
            c2253531D2e.LJFF = aCListenerS2S3200000_48.s1;
            c2253531D2e.LJII = aCListenerS2S3200000_48.s2;
            c2253641D2p.LJJLIIIJLJLI((Aweme) aCListenerS2S3200000_48.l3);
            c2253641D2p.LJIIJ(c2253531D2e);
            ((FamiliarRecommendTagHandler) aCListenerS2S3200000_48.l4).LJIIIIZZ((Aweme) aCListenerS2S3200000_48.l3, Boolean.TRUE, aCListenerS2S3200000_48.s0, c2253641D2p.LJIILIIL((Aweme) aCListenerS2S3200000_48.l3));
            c2253641D2p.LJJJJI((Aweme) aCListenerS2S3200000_48.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S3200000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.com3.FamiliarRecommendTagHandler$buildFamiliarRecommendGuideView$1$1", "com_ss_android_ugc_aweme_feed_recommend_component_FamiliarRecommendTagHandler$buildFamiliarRecommendGuideView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS2S3200000_48 aCListenerS2S3200000_48, View view) {
        String simpleName;
        aCListenerS2S3200000_48.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
            boolean zLJJLIIIJ = c2253641D2p.LJJLIIIJ((Aweme) aCListenerS2S3200000_48.l3, aCListenerS2S3200000_48.s0);
            C2253531D2e c2253531D2e = new C2253531D2e();
            c2253531D2e.LIZ = (Aweme) aCListenerS2S3200000_48.l3;
            c2253531D2e.LIZIZ = aCListenerS2S3200000_48.s0;
            c2253531D2e.LIZJ = "click";
            String strLJJIJ = c2253641D2p.LJJIJ((Aweme) aCListenerS2S3200000_48.l3);
            if (strLJJIJ == null) {
                strLJJIJ = "label";
            }
            c2253531D2e.LIZLLL = strLJJIJ;
            c2253531D2e.LJ = zLJJLIIIJ ? 1 : 0;
            String str = aCListenerS2S3200000_48.s1;
            if (str == null) {
                str = "";
            }
            c2253531D2e.LJFF = str;
            c2253531D2e.LJII = aCListenerS2S3200000_48.s2;
            c2253641D2p.LJJLIIIJLJLI((Aweme) aCListenerS2S3200000_48.l3);
            c2253641D2p.LJIIJ(c2253531D2e);
            boolean zLJIILIIL = c2253641D2p.LJIILIIL((Aweme) aCListenerS2S3200000_48.l3);
            TagLayout tagLayoutLIZJ = ((C14FQ) aCListenerS2S3200000_48.l4).LIZJ();
            if (tagLayoutLIZJ != null) {
                Boolean bool = Boolean.TRUE;
                IFamiliarRecommendTagHandler iFamiliarRecommendTagHandler = tagLayoutLIZJ.f8670m;
                if (iFamiliarRecommendTagHandler != null) {
                    iFamiliarRecommendTagHandler.LJIIIIZZ(tagLayoutLIZJ.d, bool, tagLayoutLIZJ.b, zLJIILIIL);
                }
            }
            c2253641D2p.LJJJJI((Aweme) aCListenerS2S3200000_48.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S3200000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.tag.com3.JxRecommendTagComponent$buildJxRecommendGuideTag$1", "com_ss_android_ugc_aweme_feed_tag_component_JxRecommendTagComponent$buildJxRecommendGuideTag$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS2S3200000_48(Object obj, String str, String str2, String str3, Object obj2, int i) {
        this.$t = i;
        this.l3 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.l4 = obj2;
    }
}
