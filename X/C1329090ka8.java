package X;

import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ka8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329090ka8 extends Fragment implements SceneInterface {
    public final Activity c;
    public final Function1<? super Integer, Unit> d;
    public final ChallengeDetail e;
    public View f;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/challenge/ui/ChallengeDescFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChallengeDescFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.07rJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup viewGroup;
                View view2 = view;
                if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                    C1329090ka8 c1329090ka8 = this;
                    int childCount = viewGroup.getChildCount();
                    int height = 0;
                    for (int i = 0; i < childCount; i++) {
                        height += GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i).getHeight();
                    }
                    Function1<? super Integer, Unit> function1 = c1329090ka8.d;
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(height));
                    }
                }
            }
        });
    }

    public C1329090ka8(Activity activity, Function1<? super Integer, Unit> function1, ChallengeDetail challengeDetail) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(challengeDetail, "challengeDetail");
        this.c = activity;
        this.d = function1;
        this.e = challengeDetail;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        DynamicLayout dynamicLayout;
        String string;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.f == null) {
            this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d063d, viewGroup, false);
            Context context = getContext();
            if (context != null) {
                C1364205Fl c1364205Fl = new C1364205Fl(this.c, context);
                View view = this.f;
                ChallengeDetail challengeDetail = this.e;
                Intrinsics.checkNotNullParameter(challengeDetail, "challengeDetail");
                Challenge challengeSafe = challengeDetail.getChallengeSafe();
                if (view != null && !TextUtils.isEmpty(challengeSafe.getDesc())) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wct);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2ru_res_0x7f0abada);
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_z_res_0x7f0a594f);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wcs);
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2rt_res_0x7f0abad9);
                    TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._29i_res_0x7f0abda6);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4s4_res_0x7f0ac7aa);
                    if (!TextUtils.isEmpty(challengeSafe.getElasticLayerTitle())) {
                        if (textView != null) {
                            textView.setText(challengeSafe.getElasticLayerTitle());
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                        }
                    }
                    String desc = challengeSafe.getDesc();
                    if ((desc == null || desc.length() == 0) && 1 != 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    }
                    Boolean boolUseUpdateVersion = challengeSafe.useUpdateVersion();
                    Boolean bool = Boolean.TRUE;
                    boolean zAreEqual = Intrinsics.areEqual(boolUseUpdateVersion, bool);
                    int i = 3;
                    if (zAreEqual) {
                        Boolean boolIsLightText = challengeSafe.isLightText();
                        Intrinsics.checkNotNullExpressionValue(boolIsLightText, "isLightText(...)");
                        C1222470hoA.LIZIZ(boolIsLightText.booleanValue(), textView, textView2, textView3);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        Boolean boolIsLightText2 = challengeSafe.isLightText();
                        Intrinsics.checkNotNullExpressionValue(boolIsLightText2, "isLightText(...)");
                        if (boolIsLightText2.booleanValue()) {
                            str = "#15000000";
                        } else {
                            str = "#60FFFFFF";
                        }
                        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                        gradientDrawable.setCornerRadius(C08SH.LIZ(4));
                        view.setBackground(gradientDrawable);
                        if (challengeSafe.isLightText().booleanValue()) {
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.__res_0x7f080f6a);
                            }
                        } else if (imageView != null) {
                            imageView.setImageResource(R.drawable.__res_0x7f080f69);
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            Boolean boolIsLightText3 = challengeSafe.isLightText();
                            Intrinsics.checkNotNullExpressionValue(boolIsLightText3, "isLightText(...)");
                            if (boolIsLightText3.booleanValue()) {
                                str3 = "#08FFFFFF";
                            } else {
                                str3 = "#12161823";
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3));
                        }
                        Boolean boolIsLightText4 = challengeSafe.isLightText();
                        Intrinsics.checkNotNullExpressionValue(boolIsLightText4, "isLightText(...)");
                        if (boolIsLightText4.booleanValue()) {
                            str2 = "#50FFFFFF";
                        } else {
                            str2 = "#60161823";
                        }
                        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
                    }
                    if (textView2 != null) {
                        textView2.setText(C0XWC.LIZ(c1364205Fl.LIZ, challengeSafe.getDesc(), challengeSafe.getCid(), challengeSafe.getChallengeName()));
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView2, ViewOnTouchListenerC1212490hY4.LIZ());
                    }
                    int screenWidth = UIUtils.getScreenWidth(view.getContext()) - ((int) UIUtils.dip2Px(c1364205Fl.LIZ, 60.0f));
                    String str4 = "";
                    if (textView2 != null) {
                        String desc2 = challengeSafe.getDesc();
                        if (desc2 == null) {
                            desc2 = "";
                        }
                        dynamicLayout = new DynamicLayout(desc2, textView2.getPaint(), screenWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
                    } else {
                        dynamicLayout = null;
                    }
                    if (!Intrinsics.areEqual(challengeSafe.useUpdateVersion(), bool)) {
                        i = 4;
                    }
                    if (TextUtils.isEmpty(challengeSafe.getElasticLayerTitle()) || Intrinsics.areEqual(challengeSafe.useUpdateVersion(), bool)) {
                        String desc3 = challengeSafe.getDesc();
                        if (desc3 != null) {
                            str4 = desc3;
                        }
                        Intrinsics.checkNotNull(textView2);
                        if (new DynamicLayout(str4, textView2.getPaint(), screenWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() > i) {
                            if (challengeSafe.useUpdateVersion().booleanValue()) {
                                string = "展开";
                            } else {
                                string = c1364205Fl.LIZ.getString(R.string.__res_0x7f117a54);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            }
                            C0XWM c0xwm = new C0XWM(textView2.getPaint(), screenWidth, string, i);
                            SpannableString spannableStringLIZ = c0xwm.LIZ(new SpannableString(challengeSafe.getDesc()));
                            boolean z = c0xwm.LJ;
                            textView2.setText(C0XWC.LIZ(c1364205Fl.LIZ, spannableStringLIZ.toString(), challengeSafe.getCid(), challengeSafe.getChallengeName()));
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView2, ViewOnTouchListenerC1212490hY4.LIZ());
                            if (z) {
                                if (textView3 != null) {
                                    textView3.setVisibility(0);
                                }
                                if (Intrinsics.areEqual(challengeSafe.useUpdateVersion(), bool)) {
                                    textView3.setText("展开");
                                }
                            } else if (textView3 != null) {
                                textView3.setVisibility(8);
                            }
                        }
                    }
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                    }
                    if ((!TextUtils.isEmpty(challengeDetail.getSlideTitle()) && !CollectionUtils.isEmpty(challengeDetail.getSlideList())) || ((dynamicLayout != null && dynamicLayout.getLineCount() > i) || challengeSafe.useUpdateVersion().booleanValue())) {
                        ICommerceChallengeService iCommerceChallengeServiceLJJ = CommerceChallengeServiceImpl.LJJ();
                        Activity activity = c1364205Fl.LIZIZ;
                        if (activity != null) {
                            iCommerceChallengeServiceLJJ.LJIILL(activity, challengeSafe, challengeDetail.getSlideTitle(), challengeDetail.getSlideList());
                        }
                        if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(c1364205Fl, iCommerceChallengeServiceLJJ, 1277));
                    }
                }
            }
        }
        return this.f;
    }
}
