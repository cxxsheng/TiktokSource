package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.locallife.biz.collect.guide.CollectGuideInfo;
import com.bytedance.locallife.biz.collect.guide.FrequencyInfo;
import com.bytedance.locallife.biz.collect.guide.SortRuleGuide;
import com.bytedance.locallife.biz.collect.guide.TimeScheduleUtil;
import com.bytedance.locallife.biz.collect.guide.TriggerData;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;

/* renamed from: X.16VR, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16VR implements InterfaceC1916930zsG<C16UE>, C16VW, InterfaceC20827216Vf {
    public final C16VV LIZ;
    public final C16UE LIZIZ;
    public final Context LIZJ;
    public final TransmitHandler LIZLLL;
    public final CollectGuideInfo LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final C16VQ LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final boolean LJIIJ;
    public String LJIIJJI;
    public final C16VX LJIIL;
    public volatile int LJIILIIL;

    @Override // X.C16VW
    public final void LJIIIIZZ() {
        this.LJIIIIZZ = false;
    }

    @Override // X.InterfaceC1916930zsG
    public final void onAppEnterBackground() {
        this.LJIIIZ = true;
    }

    @Override // X.InterfaceC1916930zsG
    public final C16UE LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.C16VW
    public final void LJFF() {
        if (LJIIIZ() && !this.LJIIJ) {
            this.LJIIIIZZ = true;
        }
    }

    public final boolean LJIIIZ() {
        if (this.LJ.getGuideType() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.C16VW
    public final void LIZ() {
        if (LJIIIZ() && !this.LJIIJ && this.LJIIIIZZ) {
            LJIIL("click");
        }
    }

    @Override // X.InterfaceC1916930zsG
    public final void LIZIZ() {
        if (!this.LJIIJ && LJIIIZ()) {
            ((TimeScheduleUtil) this.LJI.getValue()).LIZ();
            if (this.LJIIIIZZ && !this.LJIIIZ) {
                LJIIL("click");
            }
            this.LJIIIZ = false;
        }
    }

    @Override // X.InterfaceC1916930zsG
    public final void onDestroy() {
        C16VQ c16vq = this.LJII;
        c16vq.getClass();
        C207611165u.LIZJ(c16vq);
        AnonymousClass0968 anonymousClass0968 = c16vq.g;
        if (anonymousClass0968 != null) {
            anonymousClass0968.LIZ(c16vq);
        }
        c16vq.g = null;
        C16VV c16vv = this.LIZ;
        if (c16vv != null) {
            c16vv.LIZ(this);
        }
        DuxPopover duxPopover = this.LJIIL.LIZJ;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    @Override // X.InterfaceC1916930zsG
    public final void LIZLLL() {
        TimeScheduleUtil timeScheduleUtil = (TimeScheduleUtil) this.LJI.getValue();
        if (!timeScheduleUtil.LJFF) {
            timeScheduleUtil.LIZLLL -= System.currentTimeMillis() - timeScheduleUtil.LJ;
            QmiHandler.removeCallbacks2((Handler) timeScheduleUtil.LIZJ.getValue(), (Runnable) timeScheduleUtil.LJI.getValue());
            InterfaceC1918020zu1 interfaceC1918020zu1LIZ = HostServiceUtilsKt.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pause remainedTime: ");
            sb.append(timeScheduleUtil.LIZLLL);
            interfaceC1918020zu1LIZ.log("TimeScheduleUtil", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC20827216Vf
    public final void onShow() {
        Integer numValueOf;
        FrequencyInfo frequencyInfo;
        SortRuleGuide sortRuleGuide;
        C1501930p4u c1501930p4u = (C1501930p4u) this.LJFF.getValue();
        CollectGuideInfo collectGuideInfo = c1501930p4u.LIZ;
        if (collectGuideInfo != null) {
            numValueOf = Integer.valueOf(collectGuideInfo.getGuideType());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            C16MH c16mhLJJIJL = HostServiceUtilsKt.LJJIJL();
            if (c16mhLJJIJL != null) {
                c16mhLJJIJL.K6();
            }
        } else {
            CollectGuideInfo collectGuideInfo2 = c1501930p4u.LIZ;
            if (collectGuideInfo2 != null && (frequencyInfo = collectGuideInfo2.getFrequencyInfo()) != null && (sortRuleGuide = frequencyInfo.getSortRuleGuide()) != null && sortRuleGuide.getCrossPoi() == 0 && c1501930p4u.LIZ.getFrequencyInfo().getSortRuleGuide().getXDay() != -1) {
                int xDay = c1501930p4u.LIZ.getFrequencyInfo().getSortRuleGuide().getXDay();
                C16MH c16mhLJJIJL2 = HostServiceUtilsKt.LJJIJL();
                if (c16mhLJJIJL2 != null) {
                    c16mhLJJIJL2.L6(xDay);
                }
            }
        }
        C16VV c16vv = this.LIZ;
        if (c16vv != null) {
            c16vv.LIZJ(this.LJ, this.LJIIJJI);
        }
        this.LJIILIIL = 2;
        LJIIJ(true);
        LJIIJJI(1, this.LJIIJJI, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    @Override // X.InterfaceC1916930zsG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            r7 = this;
            boolean r0 = r7.LJIIJ
            if (r0 != 0) goto L3b
            X.16VV r0 = r7.LIZ
            if (r0 == 0) goto Lb
            r0.LIZIZ(r7)
        Lb:
            com.bytedance.locallife.biz.collect.guide.CollectGuideInfo r0 = r7.LJ
            int r1 = r0.getGuideType()
            r0 = 1
            java.lang.String r6 = "show_time"
            java.lang.String r5 = "sort"
            java.lang.String r4 = "new_guide"
            if (r1 == r0) goto L7e
            r0 = 2
            if (r1 == r0) goto L7c
            r0 = 3
            r3 = 0
            if (r1 != r0) goto L3b
            X.16VV r2 = r7.LIZ
            if (r2 == 0) goto L33
            com.bytedance.locallife.biz.collect.guide.CollectGuideInfo r1 = r7.LJ
            X.16UE r0 = r7.LIZIZ
            if (r0 == 0) goto L2d
            java.lang.String r3 = r0.LIZIZ
        L2d:
            java.lang.String r1 = r2.LJ(r1, r3)
            if (r1 != 0) goto L34
        L33:
            r1 = r6
        L34:
            int r0 = r1.hashCode()
            switch(r0) {
                case -1903327537: goto L3c;
                case -264073315: goto L72;
                case 3536286: goto L59;
                case 1249581635: goto L60;
                case 1597484833: goto L69;
                default: goto L3b;
            }
        L3b:
            return
        L3c:
            boolean r0 = r1.equals(r6)
            if (r0 == 0) goto L3b
            kotlin.Lazy r0 = r7.LJI
            java.lang.Object r4 = r0.getValue()
            com.bytedance.locallife.biz.collect.guide.TimeScheduleUtil r4 = (com.bytedance.locallife.biz.collect.guide.TimeScheduleUtil) r4
            r0 = 0
            r4.LJFF = r0
            int r0 = r4.LIZ
            long r2 = (long) r0
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
            r4.LIZLLL = r2
            r4.LIZ()
            return
        L59:
            boolean r0 = r1.equals(r5)
            if (r0 != 0) goto L78
            return
        L60:
            java.lang.String r0 = "multi_show"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L78
            return
        L69:
            java.lang.String r0 = "repeat_show"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L78
            return
        L72:
            boolean r0 = r1.equals(r4)
            if (r0 == 0) goto L3b
        L78:
            r7.LJIIL(r1)
            return
        L7c:
            r1 = r5
            goto L34
        L7e:
            r1 = r4
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16VR.onResume():void");
    }

    @Override // X.C16VW
    public final void LJ(boolean z) {
        DuxPopover duxPopover;
        if (z && this.LJIILIIL > 0 && (duxPopover = this.LJIIL.LIZJ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    @Override // X.C16VW
    public final void LJI(boolean z) {
        DuxPopover duxPopover;
        if (z && this.LJIILIIL > 0 && (duxPopover = this.LJIIL.LIZJ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    @Override // X.C16VW
    public final void LJII(final TriggerData triggerData) {
        DuxPopover duxPopover;
        if (this.LJIILIIL == 1) {
            this.LIZLLL.post(new Runnable() { // from class: X.16VS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    boolean z2;
                    float fWidth;
                    TriggerData triggerData2 = triggerData;
                    if (triggerData2 != null) {
                        C16UE c16ue = this.LIZIZ;
                        View view = null;
                        if (c16ue != null) {
                            view = c16ue.LJFF;
                        }
                        if ((view instanceof ViewGroup) && C028N.LIZ(triggerData2.getAnchorViewId())) {
                            LynxView lynxView = this.LIZIZ.LJI;
                            if (lynxView != null) {
                                String anchorViewId = triggerData.getAnchorViewId();
                                if (anchorViewId == null) {
                                    anchorViewId = "";
                                }
                                View viewFindViewByName = lynxView.findViewByName(anchorViewId);
                                if (viewFindViewByName != null) {
                                    int[] iArr = new int[2];
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewFindViewByName, iArr);
                                    int i = iArr[0];
                                    Rect rect = new Rect(i, iArr[1], viewFindViewByName.getWidth() + i, iArr[1] + viewFindViewByName.getHeight());
                                    final C16VX c16vx = this.LJIIL;
                                    int style = triggerData.getStyle();
                                    String guideText = this.LJ.getGuideText();
                                    if (guideText == null) {
                                        guideText = "看了又看？先添加收藏吧";
                                    }
                                    c16vx.getClass();
                                    if ((rect.left + rect.right) / 2 < C1878450ysC.LIZIZ(c16vx.LIZ) / 2) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (style != 1) {
                                        if (style == 2 && z) {
                                            style = 1;
                                        }
                                    } else if (!z) {
                                        style = 2;
                                    }
                                    DuxPopover duxPopover2 = c16vx.LIZJ;
                                    if (duxPopover2 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
                                    }
                                    Context context = c16vx.LIZ;
                                    if (context instanceof Activity) {
                                        if (style == 2) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        DuxPopover.Builder builder = new DuxPopover.Builder((Activity) context);
                                        builder.LJIILJJIL = guideText;
                                        builder.LJJI = false;
                                        builder.LJIIIIZZ = -((((int) C1878450ysC.LIZ(c16vx.LIZ, 28.0f)) - (rect.height() / 2)) + ((int) C1878450ysC.LIZ(c16vx.LIZ, 4.0f)));
                                        builder.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44");
                                        builder.LJJIII = C1878450ysC.LIZ(c16vx.LIZ, 8.0f);
                                        if (style == 1) {
                                            builder.LJII = ((int) C1878450ysC.LIZ(c16vx.LIZ, 16.0f)) - rect.left;
                                            float fLIZ = C1878450ysC.LIZ(c16vx.LIZ, 16.0f);
                                            float f = rect.left;
                                            if (fLIZ < f) {
                                                fWidth = (((f - fLIZ) + (rect.width() / 2)) - C1878450ysC.LIZ(c16vx.LIZ, 10.0f)) + C1878450ysC.LIZ(c16vx.LIZ, 4.0f);
                                            } else {
                                                fWidth = ((r7 + (rect.width() / 2)) - fLIZ) - C1878450ysC.LIZ(c16vx.LIZ, 10.0f);
                                            }
                                            builder.LIZLLL = fWidth;
                                        }
                                        builder.LJIJI = new DuxPopover.OnBubbleClickListener() { // from class: X.16VZ
                                            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                                            public final void clickBubble() {
                                                InterfaceC20827216Vf interfaceC20827216Vf = c16vx.LIZIZ;
                                                if (interfaceC20827216Vf != null) {
                                                    interfaceC20827216Vf.hide(true);
                                                }
                                            }
                                        };
                                        builder.LJIJJ = new DuxPopover.OnBubbleDismissListener() { // from class: X.16VY
                                            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                                            public final void bubbleDismiss() {
                                                InterfaceC20827216Vf interfaceC20827216Vf = c16vx.LIZIZ;
                                                if (interfaceC20827216Vf != null) {
                                                    interfaceC20827216Vf.hide(false);
                                                }
                                                c16vx.LIZJ = null;
                                            }
                                        };
                                        builder.LJIJJLI = new InterfaceC1036180cxh() { // from class: X.16Va
                                            @Override // X.InterfaceC1036180cxh
                                            public final void bubbleShow() {
                                                InterfaceC20827216Vf interfaceC20827216Vf = c16vx.LIZIZ;
                                                if (interfaceC20827216Vf != null) {
                                                    interfaceC20827216Vf.onShow();
                                                }
                                            }
                                        };
                                        DuxPopover duxPopover3 = new DuxPopover(builder);
                                        c16vx.LIZJ = duxPopover3;
                                        duxPopover3.show(viewFindViewByName, 48, z2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            C16VR c16vr = this;
                            c16vr.LJIIJJI(0, c16vr.LJIIJJI, "null_anchor_view");
                            return;
                        }
                        return;
                    }
                    C16VR c16vr2 = this;
                    c16vr2.LJIIJJI(0, c16vr2.LJIIJJI, "null_receive_data");
                }
            });
        } else {
            if (this.LJIILIIL != 2 || (duxPopover = this.LJIIL.LIZJ) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    public final void LJIIJ(boolean z) {
        String str;
        String str2;
        Map<String, Object> map;
        if (z) {
            str = "life_favourite_product_tip_show";
        } else {
            str = "life_favourite_product_tip_close";
        }
        HashMap map2 = new HashMap();
        C16UE c16ue = this.LIZIZ;
        if (c16ue != null && (map = c16ue.LJII) != null) {
            map2.put("enter_from", "project_detail_page");
            map2.put("detail_enter_page", String.valueOf(map.get("detail_enter_page")));
            map2.put("detail_enter_method", String.valueOf(map.get("detail_enter_method")));
            if (z) {
                map2.put("project_enter_id", this.LIZIZ.LIZ);
            }
        }
        C16UE c16ue2 = this.LIZIZ;
        if (c16ue2 == null || (str2 = c16ue2.LIZIZ) == null) {
            str2 = "";
        }
        map2.put("product_id", str2);
        C1015280cPz.LIZJ(str, map2);
    }

    @Override // X.InterfaceC20827216Vf
    public final void hide(boolean z) {
        Integer numValueOf;
        FrequencyInfo frequencyInfo;
        SortRuleGuide sortRuleGuide;
        this.LJIILIIL = 3;
        if (z) {
            C1501930p4u c1501930p4u = (C1501930p4u) this.LJFF.getValue();
            CollectGuideInfo collectGuideInfo = c1501930p4u.LIZ;
            if (collectGuideInfo != null) {
                numValueOf = Integer.valueOf(collectGuideInfo.getGuideType());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null && ((numValueOf.intValue() == 2 || numValueOf.intValue() == 3) && (frequencyInfo = c1501930p4u.LIZ.getFrequencyInfo()) != null && (sortRuleGuide = frequencyInfo.getSortRuleGuide()) != null && sortRuleGuide.getRecordClose() == 0)) {
                HostServiceUtilsKt.LJJIJL().LIZIZ();
            }
            LJIIJ(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16VR.LJIIL(java.lang.String):void");
    }

    public final void LJIIJJI(int i, String str, String str2) {
        String str3;
        String str4;
        Map<String, Object> map;
        HashMap map2 = new HashMap();
        map2.put("result", String.valueOf(i));
        if (str != null) {
            map2.put("scene_type", str);
        }
        if (str2 != null) {
            map2.put("err_msg", str2);
        }
        C16UE c16ue = this.LIZIZ;
        Object obj = null;
        if (c16ue != null) {
            str3 = c16ue.LIZIZ;
        } else {
            str3 = null;
        }
        map2.put("product_id", str3);
        C16UE c16ue2 = this.LIZIZ;
        if (c16ue2 != null) {
            str4 = c16ue2.LIZ;
        } else {
            str4 = null;
        }
        map2.put("trace_session_id", str4);
        C16UE c16ue3 = this.LIZIZ;
        if (c16ue3 != null && (map = c16ue3.LJII) != null) {
            obj = map.get("poi_id");
        }
        map2.put("poi_id", String.valueOf(obj));
        C1015280cPz.LIZJ("poi_detail_collect_guide_bubble", map2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C16VR(X.C16VT r15, X.C16UE r16, android.content.Context r17) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16VR.<init>(X.16VT, X.16UE, android.content.Context):void");
    }
}
