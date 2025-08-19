package X;

import Y.ACListenerS25S0300000_24;
import Y.ACListenerS37S0200000_24;
import Y.ACListenerS40S0100000_2;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ShareAwemeRiskWarnClickListener;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0e8K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081210e8K extends SharePanelModel {
    public final String r;
    public final Integer s;

    /* renamed from: t, reason: collision with root package name */
    public final Integer f2927t;
    public final Boolean u;

    public C1081210e8K() {
        this(0, null, false, NitaOptAB.OPEN_ALL);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
    public final SharePanelModel LJI(int i, ShareChannelModel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return this;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
    public final SharePanelModel LJII(int i, SharePanelModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this;
    }

    public C1081210e8K(int i, String title, boolean z, int i2) {
        QPresenter presenter;
        Boolean bool;
        i = (i2 & 1) != 0 ? R.layout.__res_0x7f0d33dd : i;
        if ((i2 & 2) != 0) {
            presenter = new QPresenter() { // from class: X.0e8J
                @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                public final void onBind(final QModel qModel) {
                    AbstractC1082920eB5 abstractC1082920eB5;
                    String strLJ;
                    TextView textView;
                    TextView textView2;
                    TextView textView3;
                    ImageView imageView;
                    C1082940eB7 c1082940eB7;
                    if (!(qModel instanceof SharePanelModel)) {
                        return;
                    }
                    SharePanelModel sharePanelModel = (SharePanelModel) qModel;
                    QModel qModel2 = (QModel) ((LinkedHashMap) sharePanelModel.j).get(this);
                    if (!(qModel2 instanceof C1081210e8K)) {
                        return;
                    }
                    AbstractC1069060doj abstractC1069060doj = sharePanelModel.l;
                    if (abstractC1069060doj instanceof AbstractC1082920eB5) {
                        abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj;
                    } else {
                        abstractC1082920eB5 = null;
                    }
                    TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x5b);
                    if (textView4 != null) {
                        C1081210e8K c1081210e8K = (C1081210e8K) qModel2;
                        if (c1081210e8K.r.length() > 0) {
                            textView4.setText(c1081210e8K.r);
                        }
                        textView4.setTextSize(1, 17.0f);
                    } else {
                        textView4 = null;
                    }
                    C1081210e8K c1081210e8K2 = (C1081210e8K) qModel2;
                    Integer num = c1081210e8K2.s;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        if (textView4 != null) {
                            textView4.setTextColor(iIntValue);
                        }
                    }
                    if (abstractC1082920eB5 != null) {
                        strLJ = abstractC1082920eB5.LJ();
                    } else {
                        strLJ = null;
                    }
                    if (Intrinsics.areEqual(strLJ, UGCMonitor.TYPE_VIDEO)) {
                        AbstractC1069060doj abstractC1069060doj2 = sharePanelModel.l;
                        if ((abstractC1069060doj2 instanceof C1082940eB7) && (c1082940eB7 = (C1082940eB7) abstractC1069060doj2) != null) {
                            Aweme awemeLJIIIIZZ = c1082940eB7.LJIIIIZZ();
                            if (MainServiceImpl.createIMainServicebyMonsterPlugin(false).isCurrentFeedPage(getQContext().activity()) && ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJJLIL(awemeLJIIIIZZ.getAid(), false)) {
                                ShareAwemeRiskWarnClickListener shareAwemeRiskWarnClickListener = new ShareAwemeRiskWarnClickListener();
                                shareAwemeRiskWarnClickListener.LIZIZ(new ALambdaS855S0100000_24(sharePanelModel, 715));
                                SpannableString spannableStringLJLLLL = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJLLLL(awemeLJIIIIZZ, shareAwemeRiskWarnClickListener);
                                if (spannableStringLJLLLL.length() > 0) {
                                    TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x5b);
                                    if (textView5 != null) {
                                        textView5.setMovementMethod(LinkMovementMethod.getInstance());
                                        textView5.setText(spannableStringLJLLLL);
                                        textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView5.getContext(), R.color.TextSecondary));
                                        textView5.setTypeface(Typeface.defaultFromStyle(0));
                                    }
                                    ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ngh);
                                    if (imageView2 != null) {
                                        imageView2.setVisibility(0);
                                    }
                                    ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJJJZ(awemeLJIIIIZZ.getAid(), false);
                                }
                            }
                        }
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.c1__res_0x7f0a17f9);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS37S0200000_24(this, qModel, 90));
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    if (Intrinsics.areEqual(c1081210e8K2.u, Boolean.FALSE) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        ViewExtensionsKt.LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, false);
                    }
                    Integer num2 = c1081210e8K2.f2927t;
                    if (num2 != null) {
                        int iIntValue2 = num2.intValue();
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ImageView) && (imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                            imageView.setImageResource(iIntValue2);
                        }
                    }
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._48j_res_0x7f0aca1e);
                    final DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x59);
                    C1066930dlI c1066930dlILJIIJJI = sharePanelModel.LJIIJJI();
                    final TextView textView6 = textView4;
                    C1081240e8N c1081240e8N = new C1081240e8N() { // from class: X.0e8M
                        /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
                        @Override // X.C1081240e8N
                        public final void LIZ(boolean z2) {
                            IExternalShareService shareService;
                            String strLIZIZ;
                            IExternalShareService shareService2;
                            if (z2) {
                                C1081200e8J c1081200e8J = this.LIZ;
                                View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                c1081200e8J.getClass();
                                IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
                                if (iIMServiceLJIILLIIL != null && (shareService2 = iIMServiceLJIILLIIL.getShareService()) != null && shareService2.LLIFFJFJJ() && view != null) {
                                    view.setVisibility(0);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(c1081200e8J, 3873));
                                }
                                C1081200e8J c1081200e8J2 = this.LIZ;
                                SharePanelModel sharePanelModel2 = (SharePanelModel) qModel;
                                DmtTextView dmtTextView2 = dmtTextView;
                                c1081200e8J2.getClass();
                                if (dmtTextView2 != null) {
                                    IIMService iIMServiceLJIILLIIL2 = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
                                    String strLIZ = null;
                                    if (iIMServiceLJIILLIIL2 != null) {
                                        shareService = iIMServiceLJIILLIIL2.getShareService();
                                    } else {
                                        shareService = null;
                                    }
                                    String string = sharePanelModel2.LJIIJ().LJFF.getExtras().getString("im_share_notice_text");
                                    if (shareService != null) {
                                        strLIZIZ = shareService.LIZIZ(sharePanelModel2.LJIIJ().LJFF);
                                    } else {
                                        strLIZIZ = null;
                                    }
                                    if ((string != null && string.length() != 0) || (strLIZIZ != null && strLIZIZ.length() != 0)) {
                                        if (shareService != null) {
                                            strLIZ = shareService.LIZ(dmtTextView2, string, strLIZIZ, c1081200e8J2.getQContext().context());
                                        }
                                        dmtTextView2.setText(strLIZ);
                                        dmtTextView2.setVisibility(0);
                                    }
                                }
                                C1081200e8J c1081200e8J3 = this.LIZ;
                                TextView textView7 = textView6;
                                c1081200e8J3.getClass();
                                if (textView7 != null) {
                                    textView7.setText(ImSharePanelTextConfigExp.LIZIZ("分享给朋友", ImSharePanelTextConfigExp.LIZ().LJI()));
                                    CallScope callScope = new CallScope();
                                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                    if (!callScope.getHasMatched()) {
                                        callScope.getCallResult().value = Unit.INSTANCE;
                                    }
                                    callScope.getCallResult();
                                }
                            }
                        }
                    };
                    c1066930dlILJIIJJI.getClass();
                    if (!((ArrayList) c1066930dlILJIIJJI.LIZ).contains(c1081240e8N)) {
                        ((ArrayList) c1066930dlILJIIJJI.LIZ).add(c1081240e8N);
                    }
                    IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
                    Intrinsics.checkNotNullExpressionValue(experimentService, "<get-experimentService>(...)");
                    if (c1081210e8K2.c) {
                        C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
                        if (c20647415k5.enableElderMode()) {
                            if (textView4 != null) {
                                C20647315k4.LIZJ(textView4, Float.valueOf(20.0f));
                            }
                            if (dmtTextView != null) {
                                C20647315k4.LIZJ(dmtTextView, Float.valueOf(15.0f));
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                float f = 2;
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            }
                            if (experimentService.LLIIZ() && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.et_search_kw)) != null) {
                                C20647315k4.LIZJ(textView3, Float.valueOf(20.0f));
                            }
                        } else {
                            float bigFontScale = c20647415k5.getBigFontScale();
                            if (bigFontScale == 1.15f) {
                                if (textView4 != null) {
                                    C20647315k4.LIZJ(textView4, Float.valueOf(20.0f));
                                }
                                if (dmtTextView != null) {
                                    C20647315k4.LIZJ(dmtTextView, Float.valueOf(14.0f));
                                }
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                                if (experimentService.LLIIZ() && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.et_search_kw)) != null) {
                                    C20647315k4.LIZJ(textView2, Float.valueOf(15.0f));
                                }
                            } else if (bigFontScale == 1.3f) {
                                if (textView4 != null) {
                                    C20647315k4.LIZJ(textView4, Float.valueOf(20.0f));
                                }
                                if (dmtTextView != null) {
                                    C20647315k4.LIZJ(dmtTextView, Float.valueOf(15.0f));
                                }
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                                if (experimentService.LLIIZ() && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.et_search_kw)) != null) {
                                    C20647315k4.LIZJ(textView, Float.valueOf(17.0f));
                                }
                            }
                        }
                    }
                    if (experimentService.LJJLIIIJJI() && !experimentService.LJLLI(sharePanelModel.LJIIJ().LJIILIIL)) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._39o_res_0x7f0ac3fb);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.et_search_kw);
                        if (experimentService.LLIIZ()) {
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                            ViewExtensionKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                            ViewExtensionKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                        } else if (experimentService.LJJJLZIJ()) {
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                            ViewExtensionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                            ViewExtensionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.dr__res_0x7f0a1cb2);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS25S0300000_24(this, abstractC1082920eB5, qModel, 33));
                            return;
                        }
                        return;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.dr__res_0x7f0a1cb2);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 == null) {
                        return;
                    }
                    ViewExtensionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
                }
            };
        } else {
            presenter = null;
        }
        title = (i2 & 4) != 0 ? "" : title;
        if ((i2 & 32) != 0) {
            bool = Boolean.TRUE;
        } else {
            bool = null;
        }
        z = (i2 & 64) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(title, "title");
        super(i, presenter, z);
        this.r = title;
        this.s = null;
        this.f2927t = null;
        this.u = bool;
    }
}
