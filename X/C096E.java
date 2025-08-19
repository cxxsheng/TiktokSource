package X;

import X.C028M;
import X.C0XNL;
import X.C1015650cQa;
import X.C1015710cQg;
import X.C1015810cQq;
import X.C1909230zfq;
import X.InterfaceC1507250pDU;
import X.InterfaceC1918030zu2;
import X.InterfaceC207658167p;
import Y.ACListenerS6S0300000_4;
import Y.ACListenerS9S1300000_42;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.utils.SpanUtils;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.model.poi.resp.CollectTextConfig;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.poi.experiment.PoiBigFontExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiConversationDitoModel;
import com.ss.android.ugc.aweme.poi.model.PoiConversationInfo;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.096E, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C096E extends BaseDitoView<C977550bR8> implements InterfaceC20787516Fy {
    public C096G A;
    public boolean B;
    public final AnonymousClass0968 C;
    public PoiBundle v;
    public PoiDetail w;
    public String x;
    public C1914320zo3 y;
    public int z;

    @Override // X.InterfaceC20787516Fy
    public final void BJ() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void L8() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void kd() {
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() throws Resources.NotFoundException {
        super.LJJIL();
        if (this.B) {
            this.B = false;
            LJJJJIZL();
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        this.C.LIZ(this);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        PoiDetail poiDetail;
        String str;
        C1914320zo3 c1914320zo3;
        C1018920cVr c1018920cVr;
        InterfaceC1913920znP interfaceC1913920znP;
        C1907340zcn c1907340zcnLIZIZ;
        super.onCreate();
        this.C.LIZIZ(this);
        Object obj = getDitoViewModel().A.get("poi_bundle");
        C1015720cQh c1015720cQh = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.v = poiBundle;
        Object obj2 = getDitoViewModel().A.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        } else {
            poiDetail = null;
        }
        this.w = poiDetail;
        Object obj3 = getDitoViewModel().A.get("poi_detail_str");
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        this.x = str;
        Object obj4 = getDitoViewModel().A.get("card_style");
        if (obj4 instanceof C1914320zo3) {
            c1914320zo3 = (C1914320zo3) obj4;
        } else {
            c1914320zo3 = null;
        }
        this.y = c1914320zo3;
        Object obj5 = getDitoViewModel().A.get("inflater_manager");
        if (obj5 instanceof C1018920cVr) {
            c1018920cVr = (C1018920cVr) obj5;
        } else {
            c1018920cVr = null;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C096G c096g = new C096G(context, c1018920cVr);
        c096g.setViewModel(getDitoViewModel());
        Object obj6 = getDitoViewModel().A.get("ability_provider");
        if ((obj6 instanceof InterfaceC1913920znP) && (interfaceC1913920znP = (InterfaceC1913920znP) obj6) != null && (c1907340zcnLIZIZ = interfaceC1913920znP.LIZIZ()) != null) {
            c1015720cQh = c1907340zcnLIZIZ.LIZJ;
        }
        c096g.setEtKit(c1015720cQh);
        this.A = c096g;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        int[] iArrLIZ = C096D.LIZ(this.y);
        layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        C096G c096g2 = this.A;
        if (c096g2 != null) {
            c096g2.setCardPadding(C096D.LIZIZ(this.y));
        }
        C096G c096g3 = this.A;
        if (c096g3 != null) {
            c096g3.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C096D.LIZJ(this.y), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        C096G c096g4 = this.A;
        if (c096g4 != null) {
            c096g4.setVisibility(8);
        }
        addView(this.A, layoutParams);
    }

    public final void LJJJJIZL() throws Resources.NotFoundException {
        PoiConversationDitoModel poiConversationDitoModelLIZJ;
        final C096G c096g;
        String guideComponentTitle;
        boolean z;
        SimpleDraweeView simpleDraweeView;
        SimpleDraweeView simpleDraweeView2;
        SimpleDraweeView simpleDraweeView3;
        SimpleDraweeView simpleDraweeView4;
        SimpleDraweeView simpleDraweeView5;
        String poiId;
        String cityCode;
        String str;
        String str2;
        String backendType;
        SimpleDraweeView simpleDraweeView6;
        CollectTextConfig collectTextConfig;
        C977550bR8 model = getModel();
        if (model != null && (poiConversationDitoModelLIZJ = model.LIZJ()) != null && (c096g = this.A) != null) {
            final PoiBundle poiBundle = this.v;
            final PoiDetail poiDetail = this.w;
            String str3 = this.x;
            List<PoiConversationInfo> conversationInfos = poiConversationDitoModelLIZJ.getConversationInfos();
            int i = this.z;
            if (conversationInfos != null) {
                c096g.setVisibility(4);
                if (poiDetail != null && (collectTextConfig = poiDetail.collectTextConfig) != null) {
                    guideComponentTitle = collectTextConfig.getGuideComponentTitle();
                } else {
                    guideComponentTitle = null;
                }
                if (guideComponentTitle != null && guideComponentTitle.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    DuxTextView duxTextView = c096g.e;
                    if (duxTextView != null) {
                        duxTextView.setText(guideComponentTitle);
                    }
                    DuxTextView duxTextView2 = c096g.e;
                    if (duxTextView2 != null) {
                        C09FK.LIZ(duxTextView2, 12.0f);
                    }
                } else {
                    String string = c096g.getResources().getString(R.string.__res_0x7f116908);
                    Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…cur_user_collect_count_3)");
                    if (i == 0) {
                        DuxTextView duxTextView3 = c096g.e;
                        if (duxTextView3 != null) {
                            duxTextView3.setText(string);
                        }
                        DuxTextView duxTextView4 = c096g.e;
                        if (duxTextView4 != null) {
                            C09FK.LIZ(duxTextView4, 12.0f);
                        }
                    } else {
                        String strLIZ = C1HGJ.LIZ(i);
                        String string2 = c096g.getResources().getString(R.string.__res_0x7f116906);
                        Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(R.st…cur_user_collect_count_1)");
                        String string3 = c096g.getResources().getString(R.string.__res_0x7f116907);
                        Intrinsics.checkNotNullExpressionValue(string3, "resources.getString(R.st…cur_user_collect_count_2)");
                        if (PoiBigFontExperiment.LIZ()) {
                            SpanUtils spanUtils = new SpanUtils(c096g.e);
                            spanUtils.LIZ(string2);
                            float f = 12;
                            spanUtils.LJIIIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f) * f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            spanUtils.LJIIJ = false;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(' ');
                            sb.append(strLIZ);
                            sb.append(' ');
                            spanUtils.LIZ(StringBuilderCache.release(sb));
                            spanUtils.LJIIIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            spanUtils.LJIIJ = false;
                            spanUtils.LIZ(string3);
                            spanUtils.LJIIIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            spanUtils.LJIIJ = false;
                            spanUtils.LIZJ();
                        } else {
                            SpanUtils spanUtils2 = new SpanUtils(c096g.e);
                            spanUtils2.LIZ(string2);
                            spanUtils2.LJIIIZ = (int) UIUtils.sp2px(c096g.getContext(), 12.0f);
                            spanUtils2.LJIIJ = false;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(' ');
                            sb2.append(strLIZ);
                            sb2.append(' ');
                            spanUtils2.LIZ(StringBuilderCache.release(sb2));
                            spanUtils2.LJIIIZ = (int) UIUtils.sp2px(c096g.getContext(), 15.0f);
                            spanUtils2.LJIIJ = false;
                            spanUtils2.LIZ(string3);
                            spanUtils2.LJIIIZ = (int) UIUtils.sp2px(c096g.getContext(), 12.0f);
                            spanUtils2.LJIIJ = false;
                            spanUtils2.LIZJ();
                        }
                    }
                }
                View view = c096g.d;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.bytedance.locallife.poi.poidetail.container.component.view.PoiExpCollectShareLayout$bindData$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, PoiExpCollectShareLayout$bindData$1.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(PoiExpCollectShareLayout$bindData$1 poiExpCollectShareLayout$bindData$1, View view2) {
                            String poiId2;
                            String backendType2;
                            String cityCode2;
                            String str4;
                            String str5;
                            String str6;
                            String schema;
                            String strLIZJ;
                            String strRelease;
                            ConcurrentHashMap<String, Object> concurrentHashMap;
                            CollectTextConfig collectTextConfig2;
                            poiExpCollectShareLayout$bindData$1.getClass();
                            String simpleName = null;
                            C1015810cQq c1015810cQqLIZIZ = new C1015710cQg(null).LIZ().LIZIZ(new ALambdaS888S0100000_4(c096g, 108));
                            C1909230zfq c1909230zfq = new C1909230zfq();
                            c1909230zfq.LJ("enter_from", "poi_page");
                            c1909230zfq.LJ("enter_method", "click_button");
                            PoiDetail poiDetail2 = poiDetail;
                            if (poiDetail2 != null) {
                                poiId2 = poiDetail2.getPoiId();
                            } else {
                                poiId2 = null;
                            }
                            c1909230zfq.LJ("poi_id", poiId2);
                            PoiDetail poiDetail3 = poiDetail;
                            if (poiDetail3 != null) {
                                backendType2 = poiDetail3.getBackendType();
                            } else {
                                backendType2 = null;
                            }
                            c1909230zfq.LJ("poi_backend_type", backendType2);
                            InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
                            PoiDetail poiDetail4 = poiDetail;
                            if (poiDetail4 != null) {
                                cityCode2 = poiDetail4.getCityCode();
                            } else {
                                cityCode2 = null;
                            }
                            if (interfaceC207658167pLJIILL.LIZ(cityCode2)) {
                                str4 = ProfileManager.VERSION;
                            } else {
                                str4 = "0";
                            }
                            c1909230zfq.LJ("poi_device_samecity", str4);
                            PoiBundle poiBundle2 = poiBundle;
                            if (poiBundle2 != null) {
                                str5 = poiBundle2.from;
                            } else {
                                str5 = null;
                            }
                            c1909230zfq.LJ("poi_enter_page", str5);
                            PoiBundle poiBundle3 = poiBundle;
                            if (poiBundle3 == null || (str6 = poiBundle3.enterId) == null) {
                                str6 = "";
                            }
                            c1909230zfq.LJ("poi_enter_id", str6);
                            c1909230zfq.LJ("button_type", "share_type");
                            Map<String, String> map = c1909230zfq.LIZ;
                            Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
                            c1015810cQqLIZIZ.LIZJ("click_favourite_hint", map);
                            PoiDetail poiDetail5 = poiDetail;
                            if (poiDetail5 != null && (collectTextConfig2 = poiDetail5.collectTextConfig) != null) {
                                schema = collectTextConfig2.getSchema();
                            } else {
                                schema = null;
                            }
                            if (view2 != null) {
                                strLIZJ = C1015650cQa.LIZJ(view2, "c305502.d384386", null);
                            } else {
                                strLIZJ = null;
                            }
                            if (schema != null && schema.length() != 0) {
                                List<String> list = C028M.LIZ;
                                strRelease = C028M.LIZIZ(C028M.LIZIZ(schema, "source_btm_token", strLIZJ), "enter_from", "poi_card");
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                c096g.getClass();
                                StringBuilder sb4 = StringBuilderCache.get();
                                HostServiceUtilsKt.LJIILLIIL().LJIJJ();
                                sb4.append("aweme://favorite");
                                sb4.append("?enter_from=poi_card&enter_method=click_favourite_hint&tab_name=location");
                                sb3.append(StringBuilderCache.release(sb4));
                                sb3.append("&source_btm_token=");
                                sb3.append(strLIZJ);
                                strRelease = StringBuilderCache.release(sb3);
                            }
                            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to("card_type", "share_friends"));
                            InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
                            Context context = c096g.getContext();
                            InterfaceC1918030zu2 interfaceC1918030zu2LJIILLIIL = HostServiceUtilsKt.LJIILLIIL();
                            DitoViewModel viewModel = c096g.getViewModel();
                            if (viewModel != null) {
                                concurrentHashMap = viewModel.A;
                            } else {
                                concurrentHashMap = null;
                            }
                            interfaceC1507250pDULJJJJI.openSchema(context, interfaceC1918030zu2LJIILLIIL.LJJJJJ(strRelease, strLIZJ, listListOf, concurrentHashMap));
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ2 = v2.LIZ();
                                    StringBuilder sb5 = new StringBuilder();
                                    sb5.append(System.currentTimeMillis());
                                    sb5.append(",2,");
                                    sb5.append(poiExpCollectShareLayout$bindData$1.toString());
                                    sb5.append(',');
                                    if (view2 != null) {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb5.append(simpleName);
                                    sb5.append(',');
                                    sb5.append(strLIZ2);
                                    C0XNL.LIZJ.LIZ(sb5.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.lo.p.poi.con.com3.v.PoiExpCollectShareLayout$bindData$1", "com_bytedance_locallife_poi_poidetail_container_component_view_PoiExpCollectShareLayout$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
                View view2 = c096g.f;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS6S0300000_4(c096g, poiBundle, poiDetail, 13));
                }
                if (conversationInfos.size() == 1) {
                    View view3 = c096g.h;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    View view4 = c096g.h;
                    if (view4 != null) {
                        simpleDraweeView6 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.iq9);
                    } else {
                        simpleDraweeView6 = null;
                    }
                    C677520Qb5.LIZIZ(simpleDraweeView6, conversationInfos.get(0).getAvatarUrl(), -1, -1);
                } else if (conversationInfos.size() == 2) {
                    View view5 = c096g.i;
                    if (view5 != null) {
                        view5.setVisibility(0);
                    }
                    View view6 = c096g.i;
                    if (view6 != null) {
                        simpleDraweeView4 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.iq_);
                    } else {
                        simpleDraweeView4 = null;
                    }
                    View view7 = c096g.i;
                    if (view7 != null) {
                        simpleDraweeView5 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.xjz);
                    } else {
                        simpleDraweeView5 = null;
                    }
                    C677520Qb5.LIZIZ(simpleDraweeView4, conversationInfos.get(0).getAvatarUrl(), -1, -1);
                    C677520Qb5.LIZIZ(simpleDraweeView5, conversationInfos.get(1).getAvatarUrl(), -1, -1);
                } else if (conversationInfos.size() >= 3) {
                    View view8 = c096g.j;
                    if (view8 != null) {
                        view8.setVisibility(0);
                    }
                    View view9 = c096g.j;
                    if (view9 != null) {
                        simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.iq__res_0x7f0a3c3a);
                    } else {
                        simpleDraweeView = null;
                    }
                    View view10 = c096g.j;
                    if (view10 != null) {
                        simpleDraweeView2 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.xjy);
                    } else {
                        simpleDraweeView2 = null;
                    }
                    View view11 = c096g.j;
                    if (view11 != null) {
                        simpleDraweeView3 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id._0gw_res_0x7f0aac7c);
                    } else {
                        simpleDraweeView3 = null;
                    }
                    C677520Qb5.LIZIZ(simpleDraweeView, conversationInfos.get(0).getAvatarUrl(), -1, -1);
                    C677520Qb5.LIZIZ(simpleDraweeView2, conversationInfos.get(1).getAvatarUrl(), -1, -1);
                    C677520Qb5.LIZIZ(simpleDraweeView3, conversationInfos.get(2).getAvatarUrl(), -1, -1);
                }
                ACListenerS9S1300000_42 aCListenerS9S1300000_42 = new ACListenerS9S1300000_42(c096g, poiBundle, poiDetail, str3, 0);
                View view12 = c096g.g;
                if (view12 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view12, aCListenerS9S1300000_42);
                }
                View view13 = c096g.k;
                if (view13 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view13, aCListenerS9S1300000_42);
                }
                TimonTransmit.android_view_View_post(c096g, new Runnable() { // from class: X.07iV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C096G c096g2 = c096g;
                        if (c096g2.n == 0) {
                            c096g2.n = c096g2.getHeight();
                        }
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, c096g.n);
                        valueAnimatorOfInt.setDuration(300L);
                        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(c096g, 32));
                        valueAnimatorOfInt.start();
                        c096g.setVisibility(0);
                    }
                });
                C1909230zfq c1909230zfq = new C1909230zfq();
                c1909230zfq.LJ("type", "card");
                if (poiDetail != null) {
                    poiId = poiDetail.getPoiId();
                } else {
                    poiId = null;
                }
                String str4 = "";
                if (poiId == null) {
                    poiId = "";
                }
                c1909230zfq.LJ("poi_id", poiId);
                if (poiDetail != null && (backendType = poiDetail.getBackendType()) != null) {
                    str4 = backendType;
                }
                c1909230zfq.LJ("poi_backend_type", str4);
                InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
                if (poiDetail != null) {
                    cityCode = poiDetail.getCityCode();
                } else {
                    cityCode = null;
                }
                if (interfaceC207658167pLJIILL.LIZ(cityCode)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                c1909230zfq.LJ("poi_device_samecity", str);
                if (poiBundle != null) {
                    str2 = poiBundle.from;
                } else {
                    str2 = null;
                }
                c1909230zfq.LJ("poi_enter_page", str2);
                Map<String, String> map = c1909230zfq.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
                C1015280cPz.LIZJ("share_alert_show", map);
            }
        }
    }

    @Override // X.InterfaceC20787516Fy
    public void onImShareDialogEvent(boolean z) {
        C096R.onImShareDialogEvent(this, z);
    }

    @Override // X.InterfaceC20787516Fy
    public final void bK(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC20787516Fy
    public final void wn(C1001440c3f event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.poi.con.com3.PoiShareFriendDitoView", "com_bytedance_locallife_poi_poidetail_container_component_PoiShareFriendDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC20787516Fy
    public void onJsEvent(String str, JSONObject jSONObject) {
        C096R.onJsEvent(this, str, jSONObject);
    }

    @Override // X.InterfaceC20787516Fy
    public void onPoiComboCollectEvent(String str, String str2) {
        C096R.onPoiComboCollectEvent(this, str, str2);
    }

    @Override // X.InterfaceC20787516Fy
    public void onAwemeVideoEvent(int i, String str, Object obj) {
        C096R.onAwemeVideoEvent(this, i, str, obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C096E(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.B = true;
        this.C = HostServiceUtilsKt.LJIJI();
    }

    @Override // X.InterfaceC20787516Fy
    public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) throws Resources.NotFoundException {
        C096G c096g;
        PoiBundle poiBundle = this.v;
        if (poiBundle != null && i != 0 && z && Intrinsics.areEqual(str, poiBundle.poiId) && (c096g = this.A) != null && c096g.getVisibility() == 8) {
            this.z = i2;
            LJJJJIZL();
        }
    }
}
