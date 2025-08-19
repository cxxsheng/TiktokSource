package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.model.AdHintData;
import com.ss.android.ugc.aweme.commercialize.model.SearchOutflowAppInfoStyle;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.commercialize.uikit.view.AdMarqueeView;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YUD, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YUD extends C877570YOa {
    public View LJ;
    public View LJFF;
    public LinearLayout LJI;
    public FrameLayout LJII;
    public ViewGroup LJIIIIZZ;
    public View LJIIIZ;

    public final void LJIJJ() {
        AdHintData adHintData;
        LinearLayout linearLayout;
        AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
        if (awemeRawAdLJIILLIIL != null && (adHintData = awemeRawAdLJIILLIIL.getAdHintData()) != null) {
            if (this.LJI == null) {
                FrameLayout frameLayout = (FrameLayout) C0YNY.LIZ(R.id.y_i_res_0x7f0aa4db, R.layout.__res_0x7f0d20d0, this.LIZLLL);
                this.LJII = frameLayout;
                if (frameLayout != null) {
                    linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.pq5);
                } else {
                    linearLayout = null;
                }
                this.LJI = linearLayout;
            }
            LinearLayout linearLayout2 = this.LJI;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, null);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id._285_res_0x7f0abd95)).setText(adHintData.getHintText());
                String hintText = adHintData.getHintText();
                if (hintText != null && hintText.length() != 0) {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YUI
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View view = this.a.LJIIIZ;
                            if (view != null) {
                                view.setVisibility(8);
                            }
                            ViewGroup viewGroup = this.a.LJIIIIZZ;
                            if (viewGroup != null) {
                                viewGroup.setVisibility(8);
                            }
                        }
                    });
                }
            }
        }
    }

    public final void LJIJJLI() {
        PkgInfos pkgInfos;
        TextView textView;
        AdMarqueeView adMarqueeView;
        TextView textView2;
        AdMarqueeView adMarqueeView2;
        String string;
        String string2;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        SearchOutflowAppInfoStyle searchOutflowAppInfoStyle;
        String backgroundColor;
        SearchOutflowAppInfoStyle searchOutflowAppInfoStyle2;
        View view;
        SearchOutflowAppInfoStyle searchOutflowAppInfoStyle3;
        AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
        if (awemeRawAdLJIILLIIL == null || (searchOutflowAppInfoStyle3 = awemeRawAdLJIILLIIL.getSearchOutflowAppInfoStyle()) == null || searchOutflowAppInfoStyle3.getShowStyle() != 1) {
            AwemeRawAd awemeRawAdLJIILLIIL2 = LJIILLIIL();
            TextView textView3 = null;
            fontColor = null;
            String fontColor = null;
            if (awemeRawAdLJIILLIIL2 != null && awemeRawAdLJIILLIIL2.getPkgInfos() != null) {
                AwemeRawAd awemeRawAdLJIILLIIL3 = LJIILLIIL();
                if (awemeRawAdLJIILLIIL3 != null && (pkgInfos = awemeRawAdLJIILLIIL3.getPkgInfos()) != null) {
                    String str = "";
                    if (!SearchAdUtils.supportShowcaseStyle(this.LIZJ) && !SearchAdUtils.supportGridsStyle(this.LIZJ)) {
                        if (this.LJ == null) {
                            if (C21629519e6.LJJJIL(this.LIZJ)) {
                                view = (View) C0YNY.LIZ(R.id.zad, R.layout.__res_0x7f0d060c, this.LIZLLL);
                            } else {
                                view = (View) C0YNY.LIZ(R.id.zad, R.layout.__res_0x7f0d060b, this.LIZLLL);
                            }
                            this.LJ = view;
                            if (view != null) {
                                SearchViewCheckShowService.LJI().LIZLLL(view, new Runnable() { // from class: X.0YSJ
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.a.LJIILLIIL(), "othershow", null);
                                        c19818112ZcLJ.LIZLLL("download_compliance", "refer");
                                        c19818112ZcLJ.LJIIIZ();
                                    }
                                });
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                layoutParams.width = -1;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                            }
                        }
                        View view2 = this.LJ;
                        if (view2 != null) {
                            view2.setVisibility(0);
                            try {
                                AwemeRawAd awemeRawAdLJIILLIIL4 = LJIILLIIL();
                                if (awemeRawAdLJIILLIIL4 != null && (searchOutflowAppInfoStyle2 = awemeRawAdLJIILLIIL4.getSearchOutflowAppInfoStyle()) != null) {
                                    backgroundColor = searchOutflowAppInfoStyle2.getBackgroundColor();
                                } else {
                                    backgroundColor = null;
                                }
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.el.com3.sea120", "biappdev3", "java/lang/Exception", ProfileManager.VERSION);
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = ViewCompat.MEASURED_STATE_MASK;
                            }
                            view2.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            try {
                                AwemeRawAd awemeRawAdLJIILLIIL5 = LJIILLIIL();
                                if (awemeRawAdLJIILLIIL5 != null && (searchOutflowAppInfoStyle = awemeRawAdLJIILLIIL5.getSearchOutflowAppInfoStyle()) != null) {
                                    fontColor = searchOutflowAppInfoStyle.getFontColor();
                                }
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(fontColor);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.sea.el.com3.sea120", "biappdev3", "java/lang/Exception", ProfileManager.VERSION);
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = -1;
                            }
                            if (C21629519e6.LJJJIL(this.LIZJ)) {
                                TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._2wg_res_0x7f0abb95);
                                if (textView4 != null) {
                                    textView4.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    C0YUO.LIZJ(spannableStringBuilder, pkgInfos, "", "");
                                    textView4.setText(spannableStringBuilder);
                                }
                                TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._2wk_res_0x7f0abb99);
                                if (textView5 != null) {
                                    textView5.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(textView5.getContext().getString(R.string.__res_0x7f11b690));
                                    sb.append(' ');
                                    C0YUO.LJFF(spannableStringBuilder2, pkgInfos, StringBuilderCache.release(sb), "");
                                    textView5.setText(spannableStringBuilder2);
                                }
                                TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._2wj_res_0x7f0abb98);
                                if (textView6 != null) {
                                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                    Context context = textView6.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    C0YUO.LIZLLL(spannableStringBuilder3, context, LJIILLIIL(), pkgInfos, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, -1, true, false);
                                    textView6.setText(spannableStringBuilder3);
                                    textView6.setMovementMethod(LinkMovementMethod.getInstance());
                                    return;
                                }
                                return;
                            }
                            TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._2wn_res_0x7f0abb9c);
                            if (textView7 != null) {
                                textView7.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                            }
                            Context contextLJIIZILJ = LJIIZILJ();
                            if (contextLJIIZILJ != null) {
                                if (textView7 != null) {
                                    textView7.setText(C0YUO.LIZ(contextLJIIZILJ, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, LJIILLIIL(), pkgInfos, !C879230YUk.LJI(LJIILLIIL()), 32));
                                } else {
                                    return;
                                }
                            } else if (textView7 == null) {
                                return;
                            }
                            textView7.setMovementMethod(LinkMovementMethod.getInstance());
                            return;
                        }
                        return;
                    }
                    if (this.LJFF == null) {
                        this.LJFF = (View) C0YNY.LIZ(R.id.zbi, R.layout.__res_0x7f0d060d, this.LIZLLL);
                    }
                    View view3 = this.LJFF;
                    if (view3 != null) {
                        SearchViewCheckShowService.LJI().LIZLLL(view3, new Runnable() { // from class: X.0YSI
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.a.LJIILLIIL(), "othershow", null);
                                c19818112ZcLJ.LIZLLL("download_compliance", "refer");
                                c19818112ZcLJ.LJIIIZ();
                            }
                        });
                        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                        layoutParams2.width = -1;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
                    }
                    View view4 = this.LJFF;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    View view5 = this.LJFF;
                    if (view5 != null) {
                        textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._2wi_res_0x7f0abb97);
                    } else {
                        textView = null;
                    }
                    View view6 = this.LJFF;
                    if (view6 != null) {
                        adMarqueeView = (AdMarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._2wh_res_0x7f0abb96);
                    } else {
                        adMarqueeView = null;
                    }
                    View view7 = this.LJFF;
                    if (view7 != null) {
                        textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._2wm_res_0x7f0abb9b);
                    } else {
                        textView2 = null;
                    }
                    View view8 = this.LJFF;
                    if (view8 != null) {
                        adMarqueeView2 = (AdMarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._2wl_res_0x7f0abb9a);
                    } else {
                        adMarqueeView2 = null;
                    }
                    View view9 = this.LJFF;
                    if (view9 != null) {
                        textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._2wj_res_0x7f0abb98);
                    }
                    if (textView != null) {
                        Context contextLJIIZILJ2 = LJIIZILJ();
                        if (contextLJIIZILJ2 == null || (string2 = contextLJIIZILJ2.getString(R.string.__res_0x7f11246e)) == null) {
                            string2 = "";
                        }
                        textView.setText(string2);
                    }
                    if (textView2 != null) {
                        Context contextLJIIZILJ3 = LJIIZILJ();
                        if (contextLJIIZILJ3 != null && (string = contextLJIIZILJ3.getString(R.string.__res_0x7f11b68f)) != null) {
                            str = string;
                        }
                        textView2.setText(str);
                    }
                    Context contextLJIIZILJ4 = LJIIZILJ();
                    if (contextLJIIZILJ4 != null) {
                        if (adMarqueeView != null) {
                            adMarqueeView.setTextSize((int) C085A.LIZJ(11));
                            adMarqueeView.setText(pkgInfos.getDeveloperName());
                            adMarqueeView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLJIIZILJ4, R.color.__res_0x7f060198));
                            adMarqueeView.setSelected(true);
                            adMarqueeView.LIZ();
                        }
                        if (adMarqueeView2 != null) {
                            adMarqueeView2.setTextSize((int) C085A.LIZJ(11));
                            adMarqueeView2.setText(pkgInfos.getVersionName());
                            adMarqueeView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLJIIZILJ4, R.color.__res_0x7f060198));
                            adMarqueeView2.setSelected(true);
                            adMarqueeView2.LIZ();
                        }
                        if (textView3 != null) {
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                            C0YUO.LIZLLL(spannableStringBuilder4, contextLJIIZILJ4, LJIILLIIL(), pkgInfos, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLJIIZILJ4, R.color.__res_0x7f060198), -1, true, true);
                            textView3.setText(spannableStringBuilder4);
                        } else {
                            return;
                        }
                    } else if (textView3 == null) {
                        return;
                    }
                    textView3.setMovementMethod(LinkMovementMethod.getInstance());
                    return;
                }
                return;
            }
        }
        View view10 = this.LJ;
        if (view10 != null) {
            view10.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YUD(C0YOX searchAdElementParam) {
        super(searchAdElementParam);
        Intrinsics.checkNotNullParameter(searchAdElementParam, "searchAdElementParam");
    }

    @Override // X.C877570YOa
    public final void LJIILL(Aweme aweme) {
        PkgInfos pkgInfos;
        String developerName;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZJ = aweme;
        this.LJIIIIZZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZLLL, R.id.od7);
        this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZLLL, R.id.ruu);
        View view = this.LJ;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.LJFF;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        LinearLayout linearLayout = this.LJI;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
        if (awemeRawAdLJIILLIIL != null) {
            AdHintData adHintData = awemeRawAdLJIILLIIL.getAdHintData();
            if (adHintData != null) {
                if (adHintData.getOutflowPriority() == 2 && !TextUtils.isEmpty(adHintData.getHintText())) {
                    LJIJJ();
                    return;
                }
                if (adHintData.getOutflowPriority() == 1 && (awemeRawAdLJIILLIIL.getPkgInfos() == null || (pkgInfos = awemeRawAdLJIILLIIL.getPkgInfos()) == null || (developerName = pkgInfos.getDeveloperName()) == null || developerName.length() == 0)) {
                    LJIJJ();
                    return;
                }
                if (awemeRawAdLJIILLIIL.getAdStyleType() == 23) {
                    LJIJJ();
                }
                LJIJJLI();
                return;
            }
            LJIJJLI();
        }
    }
}
