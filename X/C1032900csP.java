package X;

import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.experiment.NativeButtonStyleAB;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0csP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032900csP {
    public final C202506145l LIZ;
    public C146B LIZIZ;

    public final void LIZIZ() {
        AwemeRawAd awemeRawAdLIZIZ;
        C146B c146b = this.LIZIZ;
        if (c146b != null) {
            ViewGroup viewGroup = c146b.LIZLLL;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            Aweme aweme = c146b.LIZIZ;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C1033020csb.LIZ(awemeRawAdLIZIZ, "othershow_over", "fallback");
        }
    }

    public final void LIZJ() {
        C146B c146b = this.LIZIZ;
        if (c146b != null) {
            ViewGroup viewGroup = c146b.LIZLLL;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            ViewGroup viewGroup2 = c146b.LIZLLL;
            if (viewGroup2 != null) {
                PoolUtilKt.removeParent(viewGroup2);
            }
        }
    }

    public final void LIZ() {
        Integer num = this.LIZ.LIZLLL;
        if (num != null) {
            if (num.intValue() == 1) {
                C146B c146b = new C146B(this.LIZ) { // from class: X.0cqf
                    public DmtTextView LJ;
                    public DmtTextView LJFF;
                    public ViewGroup LJI;
                    public DmtTextView LJII;

                    @Override // X.C146B
                    public final int LIZ() {
                        return -2;
                    }

                    @Override // X.C146B
                    public final int LIZJ() {
                        return R.layout.__res_0x7f0d01c7;
                    }

                    @Override // X.C146B
                    public final int LIZIZ() {
                        int i = this.LIZ.LJFF;
                        if (i > 0) {
                            return DuxUnitExtensionKt.dp2px(i);
                        }
                        return -1;
                    }

                    @Override // X.C146B
                    public final void LIZLLL() {
                        DmtTextView dmtTextView;
                        DmtTextView dmtTextView2;
                        ViewGroup viewGroup;
                        DmtTextView dmtTextView3;
                        String buttonText;
                        int i;
                        AwemeRawAd awemeRawAdLIZIZ;
                        String desc;
                        super.LIZLLL();
                        ViewGroup viewGroup2 = this.LIZLLL;
                        User author = null;
                        if (viewGroup2 != null) {
                            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.ob2);
                        } else {
                            dmtTextView = null;
                        }
                        this.LJ = dmtTextView;
                        ViewGroup viewGroup3 = this.LIZLLL;
                        if (viewGroup3 != null) {
                            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.desc);
                        } else {
                            dmtTextView2 = null;
                        }
                        this.LJFF = dmtTextView2;
                        ViewGroup viewGroup4 = this.LIZLLL;
                        if (viewGroup4 != null) {
                            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.b9z);
                        } else {
                            viewGroup = null;
                        }
                        this.LJI = viewGroup;
                        ViewGroup viewGroup5 = this.LIZLLL;
                        if (viewGroup5 != null) {
                            dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.bqb);
                        } else {
                            dmtTextView3 = null;
                        }
                        this.LJII = dmtTextView3;
                        Aweme aweme = this.LIZIZ;
                        if (aweme != null) {
                            author = aweme.getAuthor();
                        }
                        String str = "";
                        if (author != null) {
                            String nickname = author.getNickname();
                            if (nickname == null) {
                                nickname = "";
                            }
                            LJI(nickname);
                            float fLIZ = FeedUiOptAB.LIZ(17.0f);
                            DmtTextView dmtTextView4 = this.LJ;
                            if (dmtTextView4 != null) {
                                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                                if (iLargeFontModeServiceLIZ != null) {
                                    fLIZ = iLargeFontModeServiceLIZ.getSpecialDipSize(fLIZ);
                                }
                                dmtTextView4.setTextSize(1, fLIZ);
                                TextPaint paint = dmtTextView4.getPaint();
                                Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                                paint.setFakeBoldText(true);
                            }
                        } else {
                            LJI("");
                        }
                        DmtTextView dmtTextView5 = this.LJ;
                        if (dmtTextView5 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new ACListenerS37S0200000_24(this, dmtTextView5, 103));
                        }
                        Aweme aweme2 = this.LIZIZ;
                        if (aweme2 != null && (desc = aweme2.getDesc()) != null) {
                            str = desc;
                        }
                        DmtTextView dmtTextView6 = this.LJFF;
                        if (dmtTextView6 != null) {
                            dmtTextView6.setText(str);
                        }
                        DmtTextView dmtTextView7 = this.LJFF;
                        if (dmtTextView7 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView7, new ACListenerS37S0200000_24(this, dmtTextView7, 102));
                        }
                        Aweme aweme3 = this.LIZIZ;
                        if (aweme3 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) == null || (buttonText = awemeRawAdLIZIZ.getButtonText()) == null) {
                            buttonText = "查看详情";
                        }
                        DmtTextView dmtTextView8 = this.LJII;
                        if (dmtTextView8 != null) {
                            dmtTextView8.setText(buttonText);
                            C1031830cqg.LIZJ(dmtTextView8, CommonAdUtilsKt.LIZLLL());
                        }
                        ViewGroup viewGroup6 = this.LJI;
                        if (viewGroup6 != null) {
                            ViewGroup.LayoutParams layoutParams = viewGroup6.getLayoutParams();
                            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
                            Context context = viewGroup6.getContext();
                            Lazy lazy = NativeButtonStyleAB.LIZ;
                            if (!NativeButtonStyleAB.LIZ(this.LIZIZ) && ((Number) NativeButtonStyleAB.LIZ.getValue()).intValue() != 2) {
                                i = 34;
                            } else {
                                i = 36;
                            }
                            double dDip2Px = UIUtils.dip2Px(context, i);
                            if (CommonAdUtilsKt.LIZLLL() > 1.0f) {
                                dDip2Px *= CommonAdUtilsKt.LIZLLL();
                            }
                            layoutParams.height = (int) dDip2Px;
                        }
                        ViewGroup viewGroup7 = this.LJI;
                        if (viewGroup7 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup7, new ACListenerS37S0200000_24(this, viewGroup7, 101));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(provider);
                        Intrinsics.checkNotNullParameter(provider, "provider");
                    }

                    @Override // X.C146B
                    public final void LJFF(int i) {
                        ViewGroup viewGroup;
                        ViewGroup.LayoutParams layoutParams;
                        if (i > 0 && (viewGroup = this.LIZLLL) != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
                            layoutParams.width = DuxUnitExtensionKt.dp2px(i);
                        }
                    }

                    public final void LJI(String str) {
                        String string;
                        Context context;
                        DmtTextView dmtTextView = this.LJ;
                        if (dmtTextView != null) {
                            ViewGroup viewGroup = this.LIZLLL;
                            if (viewGroup != null && (context = viewGroup.getContext()) != null) {
                                string = context.getString(R.string.__res_0x7f113036, str);
                            } else {
                                string = null;
                            }
                            dmtTextView.setText(string);
                        }
                    }
                };
                this.LIZIZ = c146b;
                c146b.LIZLLL();
            } else {
                if (num.intValue() != 2) {
                    return;
                }
                C146B c146b2 = new C146B(this.LIZ) { // from class: X.0csO
                    public RelativeLayout LJ;
                    public SmartImageView LJFF;
                    public DuxTextView LJI;
                    public LinearLayout LJII;

                    @Override // X.C146B
                    public final int LIZJ() {
                        return R.layout.__res_0x7f0d01c6;
                    }

                    @Override // X.C146B
                    public final int LIZ() {
                        return DuxUnitExtensionKt.dp2px(36);
                    }

                    @Override // X.C146B
                    public final int LIZIZ() {
                        return DuxUnitExtensionKt.dp2px(285);
                    }

                    @Override // X.C146B
                    public final void LIZLLL() {
                        RelativeLayout relativeLayout;
                        SmartImageView smartImageView;
                        DuxTextView duxTextView;
                        LinearLayout linearLayout;
                        UrlModel avatarThumb;
                        User author;
                        User author2;
                        String nickname;
                        DuxTextView duxTextView2;
                        super.LIZLLL();
                        ViewGroup viewGroup = this.LIZLLL;
                        Context context = null;
                        if (viewGroup != null) {
                            relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gde);
                        } else {
                            relativeLayout = null;
                        }
                        this.LJ = relativeLayout;
                        ViewGroup viewGroup2 = this.LIZLLL;
                        if (viewGroup2 != null) {
                            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.bed);
                        } else {
                            smartImageView = null;
                        }
                        this.LJFF = smartImageView;
                        ViewGroup viewGroup3 = this.LIZLLL;
                        if (viewGroup3 != null) {
                            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.rem);
                        } else {
                            duxTextView = null;
                        }
                        this.LJI = duxTextView;
                        ViewGroup viewGroup4 = this.LIZLLL;
                        if (viewGroup4 != null) {
                            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.cuo);
                        } else {
                            linearLayout = null;
                        }
                        this.LJII = linearLayout;
                        Aweme aweme = this.LIZ.LIZIZ;
                        if (aweme != null && (author2 = aweme.getAuthor()) != null && (nickname = author2.getNickname()) != null && (duxTextView2 = this.LJI) != null) {
                            duxTextView2.setText(nickname);
                        }
                        Aweme aweme2 = this.LIZ.LIZIZ;
                        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                            avatarThumb = author.getAvatarThumb();
                        } else {
                            avatarThumb = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZIZ(avatarThumb, true));
                        lightenImageRequestBuilderLoad.into(this.LJFF);
                        SmartImageView smartImageView2 = this.LJFF;
                        if (smartImageView2 != null) {
                            context = smartImageView2.getContext();
                        }
                        lightenImageRequestBuilderLoad.with(context);
                        CircleOptions.Builder builder = new CircleOptions.Builder();
                        builder.cornersRadius(DuxUnitExtensionKt.dp2px(4));
                        lightenImageRequestBuilderLoad.circle(builder.build());
                        lightenImageRequestBuilderLoad.callerId("AdLongVideoInsert");
                        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0csQ
                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onFailed(Uri uri, View view, Throwable th) {
                            }
                        });
                        SmartImageView smartImageView3 = this.LJFF;
                        if (smartImageView3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView3, new ACListenerS37S0200000_24(this, smartImageView3, 97));
                        }
                        DuxTextView duxTextView3 = this.LJI;
                        if (duxTextView3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS37S0200000_24(this, duxTextView3, 98));
                        }
                        LinearLayout linearLayout2 = this.LJII;
                        if (linearLayout2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS37S0200000_24(this, linearLayout2, 99));
                        }
                        RelativeLayout relativeLayout2 = this.LJ;
                        if (relativeLayout2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout2, new ACListenerS37S0200000_24(this, relativeLayout2, 100));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(provider);
                        Intrinsics.checkNotNullParameter(provider, "provider");
                    }
                };
                this.LIZIZ = c146b2;
                c146b2.LIZLLL();
            }
        }
    }

    public final void LIZLLL(int i) {
        C146B c146b = this.LIZIZ;
        if (c146b != null) {
            c146b.LJFF(i);
        }
    }

    public C1032900csP(C202506145l provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
    }
}
