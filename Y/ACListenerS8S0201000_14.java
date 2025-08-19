package Y;

import X.AbstractC614950NxS;
import X.AbstractC616150NzO;
import X.C0NR1;
import X.C0NR2;
import X.C0O6F;
import X.C0O6G;
import X.C0XNL;
import X.C606060Nj7;
import X.C611770NsK;
import X.C614940NxR;
import X.C614980NxV;
import X.C616060NzF;
import X.InterfaceC605660NiT;
import X.InterfaceC611650Ns8;
import X.InterfaceC616160NzP;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.product.widget.ECTagFlowLayout;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.bytedance.android.ec.window.base.product.widget.ECWindowTagFlowLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.widget.flowlayout.TagFlowLayout;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashSet;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ACListenerS8S0201000_14 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS8S0201000_14 aCListenerS8S0201000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS8S0201000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0201000_14.class.getName());
            LIZ$0(aCListenerS8S0201000_14, view);
        }
    }

    public static final void onClick$1(ACListenerS8S0201000_14 aCListenerS8S0201000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS8S0201000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0201000_14.class.getName());
            LIZ$1(aCListenerS8S0201000_14, view);
        }
    }

    public static final void onClick$2(ACListenerS8S0201000_14 aCListenerS8S0201000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS8S0201000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0201000_14.class.getName());
            LIZ$2(aCListenerS8S0201000_14, view);
        }
    }

    public static final void onClick$3(ACListenerS8S0201000_14 aCListenerS8S0201000_14, View view) {
        TagFlowLayout tagFlowLayout = (TagFlowLayout) aCListenerS8S0201000_14.l0;
        C616060NzF c616060NzF = (C616060NzF) aCListenerS8S0201000_14.l1;
        int i = aCListenerS8S0201000_14.i2;
        tagFlowLayout.getClass();
        if (c616060NzF.b) {
            if (!c616060NzF.a) {
                if (tagFlowLayout.l == 1 && ((HashSet) tagFlowLayout.f13717m).size() == 1) {
                    Integer num = (Integer) ((HashSet) tagFlowLayout.f13717m).iterator().next();
                    C616060NzF c616060NzF2 = (C616060NzF) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(tagFlowLayout, num.intValue());
                    num.intValue();
                    c616060NzF2.setChecked(false);
                    if (tagFlowLayout.k != null) {
                        c616060NzF2.getTagView();
                    }
                    tagFlowLayout.LIZJ(c616060NzF);
                    ((HashSet) tagFlowLayout.f13717m).remove(num);
                    ((HashSet) tagFlowLayout.f13717m).add(Integer.valueOf(i));
                } else {
                    if (tagFlowLayout.l > 0 && ((HashSet) tagFlowLayout.f13717m).size() >= tagFlowLayout.l) {
                        return;
                    }
                    tagFlowLayout.LIZJ(c616060NzF);
                    ((HashSet) tagFlowLayout.f13717m).add(Integer.valueOf(i));
                }
            } else {
                c616060NzF.setChecked(false);
                if (tagFlowLayout.k != null) {
                    c616060NzF.getTagView();
                }
                ((HashSet) tagFlowLayout.f13717m).remove(Integer.valueOf(i));
            }
            C0O6F c0o6f = tagFlowLayout.n;
            if (c0o6f != null) {
                c0o6f.LIZ(new HashSet(tagFlowLayout.f13717m));
            }
            C0O6G c0o6g = tagFlowLayout.o;
            if (c0o6g != null) {
                c0o6g.LIZ(i, tagFlowLayout);
            }
        }
    }

    public static final void onClick$4(ACListenerS8S0201000_14 aCListenerS8S0201000_14, View view) {
        com.bytedance.android.shopping.widget.flow.TagFlowLayout tagFlowLayout = (com.bytedance.android.shopping.widget.flow.TagFlowLayout) aCListenerS8S0201000_14.l0;
        C614980NxV c614980NxV = (C614980NxV) aCListenerS8S0201000_14.l1;
        int i = aCListenerS8S0201000_14.i2;
        tagFlowLayout.getClass();
        if (!c614980NxV.a) {
            if (tagFlowLayout.j == 1 && ((HashSet) tagFlowLayout.k).size() == 1) {
                Integer num = (Integer) ((HashSet) tagFlowLayout.k).iterator().next();
                C614980NxV c614980NxV2 = (C614980NxV) tagFlowLayout.getChildAt(num.intValue());
                num.intValue();
                c614980NxV2.setChecked(false);
                AbstractC616150NzO abstractC616150NzO = tagFlowLayout.i;
                c614980NxV2.getTagView();
                abstractC616150NzO.getClass();
                tagFlowLayout.LIZ(c614980NxV);
                ((HashSet) tagFlowLayout.k).remove(num);
                ((HashSet) tagFlowLayout.k).add(Integer.valueOf(i));
            } else if (tagFlowLayout.j <= 0 || ((HashSet) tagFlowLayout.k).size() < tagFlowLayout.j) {
                tagFlowLayout.LIZ(c614980NxV);
                ((HashSet) tagFlowLayout.k).add(Integer.valueOf(i));
            }
        } else {
            c614980NxV.setChecked(false);
            AbstractC616150NzO abstractC616150NzO2 = tagFlowLayout.i;
            c614980NxV.getTagView();
            abstractC616150NzO2.getClass();
            ((HashSet) tagFlowLayout.k).remove(Integer.valueOf(i));
        }
        InterfaceC616160NzP interfaceC616160NzP = tagFlowLayout.l;
        if (interfaceC616160NzP != null) {
            interfaceC616160NzP.LIZ(i);
        }
    }

    public static final void onClick$5(ACListenerS8S0201000_14 aCListenerS8S0201000_14, View view) {
        com.ss.android.ugc.aweme.commerce.sdk.widget.flow.TagFlowLayout tagFlowLayout = (com.ss.android.ugc.aweme.commerce.sdk.widget.flow.TagFlowLayout) aCListenerS8S0201000_14.l0;
        C614940NxR c614940NxR = (C614940NxR) aCListenerS8S0201000_14.l1;
        int i = aCListenerS8S0201000_14.i2;
        tagFlowLayout.getClass();
        if (!c614940NxR.a) {
            if (tagFlowLayout.j == 1 && ((HashSet) tagFlowLayout.k).size() == 1) {
                Integer num = (Integer) ((HashSet) tagFlowLayout.k).iterator().next();
                C614940NxR c614940NxR2 = (C614940NxR) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(tagFlowLayout, num.intValue());
                num.intValue();
                c614940NxR2.setChecked(false);
                AbstractC614950NxS abstractC614950NxS = tagFlowLayout.i;
                c614940NxR2.getTagView();
                abstractC614950NxS.getClass();
                tagFlowLayout.LIZ(c614940NxR);
                ((HashSet) tagFlowLayout.k).remove(num);
                ((HashSet) tagFlowLayout.k).add(Integer.valueOf(i));
                return;
            }
            if (tagFlowLayout.j > 0 && ((HashSet) tagFlowLayout.k).size() >= tagFlowLayout.j) {
                return;
            }
            tagFlowLayout.LIZ(c614940NxR);
            ((HashSet) tagFlowLayout.k).add(Integer.valueOf(i));
            return;
        }
        c614940NxR.setChecked(false);
        AbstractC614950NxS abstractC614950NxS2 = tagFlowLayout.i;
        c614940NxR.getTagView();
        abstractC614950NxS2.getClass();
        ((HashSet) tagFlowLayout.k).remove(Integer.valueOf(i));
    }

    public static void LIZ$0(ACListenerS8S0201000_14 aCListenerS8S0201000_14, View view) {
        String simpleName;
        ECTagFlowLayout eCTagFlowLayout = (ECTagFlowLayout) aCListenerS8S0201000_14.l0;
        C606060Nj7 c606060Nj7 = (C606060Nj7) aCListenerS8S0201000_14.l1;
        int i = aCListenerS8S0201000_14.i2;
        eCTagFlowLayout.getClass();
        if (!c606060Nj7.a) {
            if (eCTagFlowLayout.e == 1 && ((HashSet) eCTagFlowLayout.g).size() == 1) {
                int iIntValue = ((Number) ((HashSet) eCTagFlowLayout.g).iterator().next()).intValue();
                View childAt = eCTagFlowLayout.getChildAt(iIntValue);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.bytedance.android.ec.store.product.widget.TagView");
                C606060Nj7 c606060Nj72 = (C606060Nj7) childAt;
                c606060Nj72.setChecked(false);
                if (eCTagFlowLayout.f != null) {
                    c606060Nj72.getTagView();
                }
                c606060Nj7.setChecked(true);
                if (eCTagFlowLayout.f != null) {
                    c606060Nj7.getTagView();
                }
                ((HashSet) eCTagFlowLayout.g).remove(Integer.valueOf(iIntValue));
                ((HashSet) eCTagFlowLayout.g).add(Integer.valueOf(i));
            } else if (eCTagFlowLayout.e <= 0 || ((HashSet) eCTagFlowLayout.g).size() < eCTagFlowLayout.e) {
                c606060Nj7.setChecked(true);
                if (eCTagFlowLayout.f != null) {
                    c606060Nj7.getTagView();
                }
                ((HashSet) eCTagFlowLayout.g).add(Integer.valueOf(i));
            }
        } else {
            c606060Nj7.setChecked(false);
            if (eCTagFlowLayout.f != null) {
                c606060Nj7.getTagView();
            }
            ((HashSet) eCTagFlowLayout.g).remove(Integer.valueOf(i));
        }
        InterfaceC605660NiT interfaceC605660NiT = ((ECTagFlowLayout) aCListenerS8S0201000_14.l0).h;
        if (interfaceC605660NiT != null) {
            Intrinsics.checkNotNull(interfaceC605660NiT);
            interfaceC605660NiT.LJIL((C606060Nj7) aCListenerS8S0201000_14.l1, (ECTagFlowLayout) aCListenerS8S0201000_14.l0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0201000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.pro14.w.ECTagFlowLayout$changeAdapter$1", "com_bytedance_android_ec_store_product_widget_ECTagFlowLayout$changeAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS8S0201000_14 aCListenerS8S0201000_14, View view) {
        String simpleName;
        ECWindowTagFlowLayout eCWindowTagFlowLayout = (ECWindowTagFlowLayout) aCListenerS8S0201000_14.l0;
        C611770NsK c611770NsK = (C611770NsK) aCListenerS8S0201000_14.l1;
        int i = aCListenerS8S0201000_14.i2;
        eCWindowTagFlowLayout.getClass();
        if (!c611770NsK.a) {
            if (eCWindowTagFlowLayout.e == 1 && ((HashSet) eCWindowTagFlowLayout.g).size() == 1) {
                int iIntValue = ((Number) ((HashSet) eCWindowTagFlowLayout.g).iterator().next()).intValue();
                View childAt = eCWindowTagFlowLayout.getChildAt(iIntValue);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.product.widget.WindowTagView");
                C611770NsK c611770NsK2 = (C611770NsK) childAt;
                c611770NsK2.setChecked(false);
                if (eCWindowTagFlowLayout.f != null) {
                    c611770NsK2.getTagView();
                }
                c611770NsK.setChecked(true);
                if (eCWindowTagFlowLayout.f != null) {
                    c611770NsK.getTagView();
                }
                ((HashSet) eCWindowTagFlowLayout.g).remove(Integer.valueOf(iIntValue));
                ((HashSet) eCWindowTagFlowLayout.g).add(Integer.valueOf(i));
            } else if (eCWindowTagFlowLayout.e <= 0 || ((HashSet) eCWindowTagFlowLayout.g).size() < eCWindowTagFlowLayout.e) {
                c611770NsK.setChecked(true);
                if (eCWindowTagFlowLayout.f != null) {
                    c611770NsK.getTagView();
                }
                ((HashSet) eCWindowTagFlowLayout.g).add(Integer.valueOf(i));
            }
        } else {
            c611770NsK.setChecked(false);
            if (eCWindowTagFlowLayout.f != null) {
                c611770NsK.getTagView();
            }
            ((HashSet) eCWindowTagFlowLayout.g).remove(Integer.valueOf(i));
        }
        InterfaceC611650Ns8 interfaceC611650Ns8 = ((ECWindowTagFlowLayout) aCListenerS8S0201000_14.l0).h;
        if (interfaceC611650Ns8 != null) {
            Intrinsics.checkNotNull(interfaceC611650Ns8);
            interfaceC611650Ns8.LJIL((C611770NsK) aCListenerS8S0201000_14.l1, (ECWindowTagFlowLayout) aCListenerS8S0201000_14.l0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0201000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.pro14.w.ECWindowTagFlowLayout$changeAdapter$1", "com_bytedance_android_ec_window_base_product_widget_ECWindowTagFlowLayout$changeAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS8S0201000_14 aCListenerS8S0201000_14, View view) {
        C0NR2 c0nr2;
        String str;
        Map<String, String> extraInfo;
        String str2;
        Map<String, String> extraInfo2;
        C0NR1 c0nr1 = (C0NR1) aCListenerS8S0201000_14.l0;
        C0NR2 c0nr22 = (C0NR2) aCListenerS8S0201000_14.l1;
        int i = aCListenerS8S0201000_14.i2;
        String simpleName = null;
        if (CollectionsKt___CollectionsKt.getOrNull(c0nr1.d, i) != null && (c0nr2 = (C0NR2) CollectionsKt___CollectionsKt.getOrNull(c0nr1.LLJL().B, i)) != null) {
            if (Intrinsics.areEqual(c0nr2.LJ(), Boolean.FALSE)) {
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("chenlong_hz_筛选");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("选中:");
                sb.append(i);
                eCLoggerTag.d(StringBuilderCache.release(sb));
                c0nr1.LLJLIL(i);
                ECTagListDTO eCTagListDTOLIZLLL = c0nr22.LIZLLL();
                if (eCTagListDTOLIZLLL != null && (extraInfo2 = eCTagListDTOLIZLLL.getExtraInfo()) != null) {
                    str2 = extraInfo2.get("filter_event_params");
                } else {
                    str2 = null;
                }
                c0nr1.LLJL().fl1(c0nr22.LIZJ(), str2);
                c0nr1.LLJJL("click_discount_filter_button", str2, "click");
            } else if (Intrinsics.areEqual(c0nr2.LJ(), Boolean.TRUE)) {
                ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("chenlong_hz_筛选");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("取消选中:");
                sb2.append(i);
                eCLoggerTag2.d(StringBuilderCache.release(sb2));
                c0nr1.LLJLIL(-1);
                c0nr1.LLJL().fl1(null, null);
                ECTagListDTO eCTagListDTOLIZIZ = c0nr22.LIZIZ();
                if (eCTagListDTOLIZIZ != null && (extraInfo = eCTagListDTOLIZIZ.getExtraInfo()) != null) {
                    str = extraInfo.get("filter_event_params");
                } else {
                    str = null;
                }
                c0nr1.LLJJL("click_discount_filter_button", str, "click");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS8S0201000_14.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hyb4.pre.ECShopDiscountFilterPresenter$bindButton$listener$1", "com_bytedance_android_shopping_store_hybridproduct_presenter_ECShopDiscountFilterPresenter$bindButton$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS8S0201000_14(Object obj, Object obj2, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
