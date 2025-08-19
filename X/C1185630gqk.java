package X;

import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.mob.EComSearchTabShowEvent;
import com.ss.android.ugc.aweme.search.vision.result.tab.PhotoSearchWaveIndicatorView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gqk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185630gqk extends LinearLayout {
    public final String a;
    public final DmtTabLayout b;
    public InterfaceC1185680gqp c;
    public final List<DmtTabLayout.Tab> d;
    public int e;
    public List<ResultSectionConfig> f;

    public final String getEnterFrom() {
        return this.a;
    }

    public final int getCurTabPosition() {
        DmtTabLayout dmtTabLayout = this.b;
        if (dmtTabLayout != null) {
            return dmtTabLayout.getSelectedTabPosition();
        }
        return -1;
    }

    public final void setOnTabClickListener(InterfaceC1185680gqp interfaceC1185680gqp) {
        this.c = interfaceC1185680gqp;
    }

    public final void LIZ(int i) {
        if (i >= 0 && i < ((ArrayList) this.d).size()) {
            LIZIZ((DmtTabLayout.Tab) ((ArrayList) this.d).get(i), false);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.tab.pho25", "com_ss_android_ugc_aweme_search_vision_result_tab_PhotoSearchTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(List<ResultSectionConfig> list) {
        PhotoSearchWaveIndicatorView photoSearchWaveIndicatorView;
        DmtTextView dmtTextView;
        this.f = list;
        List<DmtTabLayout.Tab> list2 = this.d;
        if (list2 != null) {
            ((ArrayList) list2).clear();
        }
        DmtTabLayout dmtTabLayout = this.b;
        if (dmtTabLayout != null) {
            dmtTabLayout.LJIILL();
        }
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ResultSectionConfig resultSectionConfig = (ResultSectionConfig) obj;
                try {
                    DmtTabLayout dmtTabLayout2 = this.b;
                    Unit unit = null;
                    String string = null;
                    if (dmtTabLayout2 != null) {
                        DmtTabLayout.Tab tabLJIILIIL = dmtTabLayout2.LJIILIIL(R.layout.__res_0x7f0d27d6);
                        ((ArrayList) this.d).add(tabLJIILIIL);
                        View customView = tabLJIILIIL.getCustomView();
                        String strValueOf = "";
                        if (customView != null && (dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.ta0)) != null) {
                            String tabName = resultSectionConfig.getTabName();
                            if (tabName == null) {
                                tabName = "";
                            }
                            dmtTextView.setText(tabName);
                        }
                        View customView2 = tabLJIILIIL.getCustomView();
                        if (customView2 != null && (photoSearchWaveIndicatorView = (PhotoSearchWaveIndicatorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView2, R.id.tax)) != null && i > 0) {
                            photoSearchWaveIndicatorView.b = 0;
                            photoSearchWaveIndicatorView.c = 0;
                        }
                        Map<String, String> extra = resultSectionConfig.getExtra();
                        if (extra != null && extra.containsKey("data_id")) {
                            strValueOf = String.valueOf(extra.get("data_id"));
                        } else {
                            String sectionId = resultSectionConfig.getSectionId();
                            if (sectionId != null) {
                                strValueOf = sectionId;
                            }
                        }
                        tabLJIILIIL.LIZ = strValueOf;
                        DmtTabLayout dmtTabLayout3 = this.b;
                        if (dmtTabLayout3 != null) {
                            dmtTabLayout3.LIZLLL(tabLJIILIIL, i, dmtTabLayout3.b.isEmpty());
                        }
                        EComSearchTabShowEvent eComSearchTabShowEvent = new EComSearchTabShowEvent();
                        eComSearchTabShowEvent.LJJI("tab_name", resultSectionConfig.getTabName());
                        eComSearchTabShowEvent.LJJI("tab_type", resultSectionConfig.getTabType());
                        eComSearchTabShowEvent.LJJI("tab_position", String.valueOf(i));
                        Map<String, String> extra2 = resultSectionConfig.getExtra();
                        if (extra2 != null) {
                            string = extra2.toString();
                        }
                        eComSearchTabShowEvent.LJJI(MiPushMessage.KEY_EXTRA, string);
                        eComSearchTabShowEvent.LJJLIIIJ(resultSectionConfig.getSearchId());
                        eComSearchTabShowEvent.post();
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.res.tab.pho25", "sed", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                i = i2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1185630gqk(android.content.Context r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r2 = 0
            r4 = 0
            r8.<init>(r9, r2, r4)
            r8.a = r10
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r8.d = r0
            r5 = -1
            r8.e = r5
            r8.setOrientation(r4)
            android.content.Context r0 = r8.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131568599(0x7f0d27d7, float:1.87628E38)
            r6 = 1
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r8, r6)
            r0 = 2131394369(0x7f0a7f41, float:1.840942E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r8, r0)
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r3 = (com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout) r3
            r8.b = r3
            if (r3 == 0) goto L38
            r3.setLayoutTransition(r2)
        L38:
            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r1 = com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService.LIZ()
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto Lb1
            float r7 = r1.getCurrentFontScale()
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lb1
            if (r3 == 0) goto L73
            android.view.ViewGroup$LayoutParams r2 = r3.getLayoutParams()
            if (r2 == 0) goto Lb1
            r0 = 24
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r6, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            float r0 = (float) r0
            float r0 = r0 * r7
            int r0 = (int) r0
            r2.height = r0
            if (r3 == 0) goto L73
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r2)
        L6d:
            r0 = 3
            r3.LJIIJ(r0)
            r3.f7588J = r6
        L73:
            r0 = 4
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r6, r1, r0)
            int r2 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r0 = 11
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r6, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r8.setPadding(r2, r4, r4, r0)
            r8.setBackgroundColor(r5)
            if (r3 == 0) goto Lb0
            X.0gqo r0 = new X.0gqo
            r0.<init>()
            r3.setOnTabClickListener(r0)
            X.0gql r0 = new X.0gql
            r0.<init>()
            r3.addOnTabSelectedListener(r0)
        Lb0:
            return
        Lb1:
            if (r3 == 0) goto L73
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1185630gqk.<init>(android.content.Context, java.lang.String):void");
    }

    public final void LIZIZ(final DmtTabLayout.Tab tab, final boolean z) {
        Integer numValueOf;
        int position;
        String str;
        String json;
        DmtTabLayout.Tab tabAt;
        View customView;
        PhotoSearchWaveIndicatorView photoSearchWaveIndicatorView;
        int position2;
        Integer numValueOf2 = null;
        if (tab != null) {
            numValueOf = Integer.valueOf(tab.getPosition());
        } else {
            numValueOf = null;
        }
        DmtTabLayout dmtTabLayout = this.b;
        if (dmtTabLayout != null) {
            numValueOf2 = Integer.valueOf(dmtTabLayout.getSelectedTabPosition());
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            final DmtTabLayout dmtTabLayout2 = this.b;
            if (dmtTabLayout2 != null && (tabAt = dmtTabLayout2.getTabAt(dmtTabLayout2.getSelectedTabPosition())) != null && (customView = tabAt.getCustomView()) != null && (photoSearchWaveIndicatorView = (PhotoSearchWaveIndicatorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.tax)) != null) {
                if (tab != null) {
                    position2 = tab.getPosition();
                } else {
                    position2 = 0;
                }
                if (position2 > dmtTabLayout2.getSelectedTabPosition()) {
                    C08M1 c08m1 = new C08M1() { // from class: X.0gqm
                        @Override // X.C08M1
                        public final void onEnd() {
                            InterfaceC1185680gqp interfaceC1185680gqp;
                            DmtTabLayout dmtTabLayout3 = dmtTabLayout2;
                            if (dmtTabLayout3 != null) {
                                dmtTabLayout3.LJIIZILJ(tab, true);
                            }
                            if (z && (interfaceC1185680gqp = this.c) != null) {
                                interfaceC1185680gqp.LIZ(tab);
                            }
                        }
                    };
                    photoSearchWaveIndicatorView.e = false;
                    if (photoSearchWaveIndicatorView.getMeasuredWidth() != 0) {
                        photoSearchWaveIndicatorView.LIZ(false, c08m1);
                    }
                } else {
                    C08M1 c08m12 = new C08M1() { // from class: X.0gqn
                        @Override // X.C08M1
                        public final void onEnd() {
                            InterfaceC1185680gqp interfaceC1185680gqp;
                            DmtTabLayout dmtTabLayout3 = dmtTabLayout2;
                            if (dmtTabLayout3 != null) {
                                dmtTabLayout3.LJIIZILJ(tab, true);
                            }
                            if (z && (interfaceC1185680gqp = this.c) != null) {
                                interfaceC1185680gqp.LIZ(tab);
                            }
                        }
                    };
                    photoSearchWaveIndicatorView.e = false;
                    if (photoSearchWaveIndicatorView.getMeasuredWidth() != 0) {
                        photoSearchWaveIndicatorView.LIZ(true, c08m12);
                    }
                }
                this.e = dmtTabLayout2.getSelectedTabPosition();
            }
            List<ResultSectionConfig> list = this.f;
            if (list != null) {
                int position3 = -1;
                if (tab != null) {
                    position = tab.getPosition();
                } else {
                    position = -1;
                }
                ResultSectionConfig resultSectionConfig = (ResultSectionConfig) CollectionsKt___CollectionsKt.getOrNull(list, position);
                if (resultSectionConfig != null) {
                    if (tab != null) {
                        position3 = tab.getPosition();
                    }
                    String tabName = resultSectionConfig.getTabName();
                    String tabType = resultSectionConfig.getTabType();
                    String searchId = resultSectionConfig.getSearchId();
                    if (z) {
                        str = "click";
                    } else {
                        str = "slide";
                    }
                    try {
                        Gson gson = new Gson();
                        LogPbBean logPbBean = new LogPbBean();
                        logPbBean.setImprId(searchId);
                        json = gson.toJson(logPbBean);
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    } catch (Throwable th) {
                        th = th;
                        json = "";
                    }
                    try {
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        th = th2;
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.res.tab.pho25", "mtabsw", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        C1171230gTW c1171230gTW = new C1171230gTW();
                        c1171230gTW.LIZJ("enter_from", this.a);
                        c1171230gTW.LIZJ("log_pb", json);
                        c1171230gTW.LIZJ("impr_id", searchId);
                        c1171230gTW.LIZJ("search_id", searchId);
                        c1171230gTW.LIZJ("switch_type", str);
                        c1171230gTW.LIZJ("tab_position", String.valueOf(position3));
                        c1171230gTW.LIZJ("tab_type", tabType);
                        c1171230gTW.LIZJ("tab_name", tabName);
                        c1171230gTW.LIZJ("show_impr_id", searchId);
                        c1171230gTW.LIZLLL();
                    }
                    C1171230gTW c1171230gTW2 = new C1171230gTW();
                    c1171230gTW2.LIZJ("enter_from", this.a);
                    c1171230gTW2.LIZJ("log_pb", json);
                    c1171230gTW2.LIZJ("impr_id", searchId);
                    c1171230gTW2.LIZJ("search_id", searchId);
                    c1171230gTW2.LIZJ("switch_type", str);
                    c1171230gTW2.LIZJ("tab_position", String.valueOf(position3));
                    c1171230gTW2.LIZJ("tab_type", tabType);
                    c1171230gTW2.LIZJ("tab_name", tabName);
                    c1171230gTW2.LIZJ("show_impr_id", searchId);
                    c1171230gTW2.LIZLLL();
                }
            }
        }
    }
}
