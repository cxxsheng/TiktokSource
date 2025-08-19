package Y;

import X.C0DKI;
import X.C0DOA;
import X.C0DOD;
import X.C0DOF;
import X.C0XNL;
import X.C326080Cjb;
import X.C330890CrM;
import X.C330960CrT;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.bytedance.android.shopping.searchsimilar.model.ProductFrame;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes53.dex */
public class ACListenerS1S0401000_7 implements View.OnClickListener {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final void onClick$0(ACListenerS1S0401000_7 aCListenerS1S0401000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S0401000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0401000_7.class.getName());
            LIZ$0(aCListenerS1S0401000_7, view);
        }
    }

    public static final void onClick$1(ACListenerS1S0401000_7 aCListenerS1S0401000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S0401000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0401000_7.class.getName());
            LIZ$1(aCListenerS1S0401000_7, view);
        }
    }

    public static void LIZ$0(ACListenerS1S0401000_7 aCListenerS1S0401000_7, View view) {
        IAction iActionLIZIZ;
        VideoModel video;
        boolean z;
        IAction clickAction = ((HeaderContentModel) aCListenerS1S0401000_7.l0).getClickAction();
        String simpleName = null;
        if (clickAction != null) {
            C330890CrM c330890CrM = (C330890CrM) aCListenerS1S0401000_7.l2;
            View view2 = (View) aCListenerS1S0401000_7.l3;
            HeaderContentModel headerContentModel = (HeaderContentModel) aCListenerS1S0401000_7.l0;
            int i = aCListenerS1S0401000_7.i4;
            C326080Cjb c326080CjbG5 = c330890CrM.a.G5();
            Pair[] pairArr = new Pair[3];
            HeaderMediaModel media = headerContentModel.getMedia();
            if (media != null) {
                video = media.getVideo();
            } else {
                video = null;
            }
            if (video != null) {
                z = true;
            } else {
                z = false;
            }
            pairArr[0] = TuplesKt.to("disable_gallery_anim", Boolean.valueOf(z));
            pairArr[1] = TuplesKt.to("multi_position", Integer.valueOf(i));
            pairArr[2] = TuplesKt.to("index", Integer.valueOf(c330890CrM.h));
            c326080CjbG5.LIZLLL(clickAction, view2, MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        C330960CrT c330960CrT = (C330960CrT) aCListenerS1S0401000_7.l1;
        if (c330960CrT != null && (iActionLIZIZ = c330960CrT.LIZIZ()) != null) {
            C330890CrM c330890CrM2 = (C330890CrM) aCListenerS1S0401000_7.l2;
            c330890CrM2.a.G5().LIZLLL(iActionLIZIZ, c330890CrM2, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0401000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.it.HeadMultiPreview$getItemMediaLayer$1$1", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_item_HeadMultiPreview$getItemMediaLayer$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS1S0401000_7 aCListenerS1S0401000_7, View view) {
        String id;
        String str;
        String id2;
        C0DOA c0doa = (C0DOA) aCListenerS1S0401000_7.l0;
        String simpleName = null;
        if (!c0doa.e) {
            Context context = c0doa.getContext();
            ProductFrame productFrame = (ProductFrame) aCListenerS1S0401000_7.l1;
            if (productFrame != null) {
                id = productFrame.getId();
            } else {
                id = null;
            }
            String strValueOf = String.valueOf(aCListenerS1S0401000_7.i4 + 1);
            SimilarProductVM similarProductVM = (SimilarProductVM) aCListenerS1S0401000_7.l2;
            C0DOD c0dod = new C0DOD("similar_product_click");
            c0dod.a = id;
            c0dod.b = strValueOf;
            if (similarProductVM != null) {
                str = similarProductVM.l;
            } else {
                str = null;
            }
            c0dod.c = str;
            C0DKI.LIZ(c0dod, context);
            ((C0DOF) aCListenerS1S0401000_7.l3).LIZ(aCListenerS1S0401000_7.i4);
            SimilarProductVM similarProductVM2 = (SimilarProductVM) aCListenerS1S0401000_7.l2;
            ProductFrame productFrame2 = (ProductFrame) aCListenerS1S0401000_7.l1;
            if (productFrame2 != null) {
                id2 = productFrame2.getId();
            } else {
                id2 = null;
            }
            similarProductVM2.h = id2;
            ((SimilarProductVM) aCListenerS1S0401000_7.l2).al1(null);
            SimilarProductVM similarProductVM3 = (SimilarProductVM) aCListenerS1S0401000_7.l2;
            similarProductVM3.n = aCListenerS1S0401000_7.i4 + 1;
            similarProductVM3.Yk1();
            ((SimilarProductVM) aCListenerS1S0401000_7.l2).Zk1();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0401000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sea261.v.SimilarProductFrameView$setClickListener$1", "com_bytedance_android_shopping_searchsimilar_view_SimilarProductFrameView$setClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS1S0401000_7(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.i4 = i;
    }
}
