package X;

import android.content.Context;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioTextUIFixSetting;
import com.ss.android.ugc.aweme.im.abtest.VoiceTextConfigSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.exview.ExViewStub;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Oy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20556115Oy extends ExViewStub {
    public final InterfaceC575060MaD a;
    public final View b;
    public View c;
    public FrameLayout d;
    public ImageView e;
    public IMMsgTextView f;
    public Message g;
    public Float h;
    public float i;
    public Integer j;
    public Integer k;
    public Function1<? super Integer, Unit> l;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1cf8;
    }

    public final void LJ() {
        String strLIZJ;
        tryInflate();
        Message message = this.g;
        String strLIZJ2 = null;
        if (message != null) {
            strLIZJ = C1746570vRU.LIZJ(message);
        } else {
            strLIZJ = null;
        }
        if (!TextUtils.isEmpty(strLIZJ)) {
            setVisibility(0);
            View view = this.c;
            if (view != null) {
                view.setVisibility(0);
            }
            FrameLayout frameLayout = this.d;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.clearAnimation();
            }
            IMMsgTextView iMMsgTextView = this.f;
            if (iMMsgTextView != null) {
                iMMsgTextView.setVisibility(0);
            }
            C1435805cv.LIZIZ(this.f, strLIZJ);
            Float f = this.h;
            if (f != null) {
                float fFloatValue = f.floatValue();
                IMMsgTextView iMMsgTextView2 = this.f;
                if (iMMsgTextView2 != null) {
                    iMMsgTextView2.setMinWidth(fFloatValue);
                }
            }
            IMMsgTextView iMMsgTextView3 = this.f;
            if (iMMsgTextView3 != null) {
                iMMsgTextView3.setMaxWidth(this.i);
            }
            Integer num = this.j;
            if (num != null) {
                int iIntValue = num.intValue();
                IMMsgTextView iMMsgTextView4 = this.f;
                if (iMMsgTextView4 != null) {
                    iMMsgTextView4.setTextColor(iIntValue);
                }
            }
            IMMsgTextView iMMsgTextView5 = this.f;
            if (iMMsgTextView5 != null) {
                Message message2 = this.g;
                if (message2 != null) {
                    strLIZJ2 = C1746570vRU.LIZJ(message2);
                }
                iMMsgTextView5.setText(strLIZJ2);
            }
        }
    }

    public final Pair<Float, Float> LIZLLL() {
        String strLIZJ;
        Context context;
        Context context2;
        ViewGroup.LayoutParams layoutParams;
        Message message = this.g;
        Context context3 = null;
        if (message != null) {
            strLIZJ = C1746570vRU.LIZJ(message);
        } else {
            strLIZJ = null;
        }
        if (this.i <= 0.0f) {
            IMLog2.LJIIJ(IMModuleTag.AudioUI, "max width illegal no measure size", null);
            return null;
        }
        if (TextUtils.isEmpty(strLIZJ)) {
            return null;
        }
        tryInflate();
        float f = this.i;
        IMMsgTextView iMMsgTextView = this.f;
        if (iMMsgTextView != null) {
            context = iMMsgTextView.getContext();
        } else {
            context = null;
        }
        RectF rectFLIZJ = LIZJ(f - UIUtils.dip2Px(context, 32.0f), strLIZJ);
        int iCeil = (int) Math.ceil(rectFLIZJ.width());
        int iCeil2 = (int) Math.ceil(rectFLIZJ.height());
        float f2 = iCeil;
        IMMsgTextView iMMsgTextView2 = this.f;
        if (iMMsgTextView2 != null) {
            context2 = iMMsgTextView2.getContext();
        } else {
            context2 = null;
        }
        float fCeil = (float) Math.ceil(f2 + UIUtils.dip2Px(context2, 32.0f));
        IMMsgTextView iMMsgTextView3 = this.f;
        if (iMMsgTextView3 != null) {
            layoutParams = iMMsgTextView3.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) fCeil;
                layoutParams.height = iCeil2;
            }
        } else {
            layoutParams = null;
        }
        IMMsgTextView iMMsgTextView4 = this.f;
        if (iMMsgTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(iMMsgTextView4, layoutParams);
        }
        Float fValueOf = Float.valueOf(fCeil);
        float fHeight = rectFLIZJ.height();
        IMMsgTextView iMMsgTextView5 = this.f;
        if (iMMsgTextView5 != null) {
            context3 = iMMsgTextView5.getContext();
        }
        return new Pair<>(fValueOf, Float.valueOf(fHeight + UIUtils.dip2Px(context3, 21.0f)));
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void setVisibility(int i) {
        Function1<? super Integer, Unit> function1;
        int visibility = getVisibility();
        super.setVisibility(i);
        if (i != visibility && (function1 = this.l) != null) {
            function1.invoke(Integer.valueOf(i));
        }
    }

    public final void LJFF(boolean z) {
        setVisibility(8);
        View view = this.c;
        if (view != null) {
            view.setVisibility(8);
        }
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        IMMsgTextView iMMsgTextView = this.f;
        if (iMMsgTextView != null) {
            iMMsgTextView.setVisibility(8);
        }
        if (z) {
            C1745020vOz.LIZJ(C1740710vI2.LIZJ(), ((C964410b5w) VoiceTextConfigSetting.LIZIZ.getValue()).LIZIZ(), 12);
        }
    }

    public final void LJI(float f) {
        ViewGroup.LayoutParams layoutParams;
        tryInflate();
        setVisibility(0);
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        IMMsgTextView iMMsgTextView = this.f;
        if (iMMsgTextView != null) {
            iMMsgTextView.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.d;
        Integer numValueOf = null;
        if (frameLayout2 != null) {
            layoutParams = frameLayout2.getLayoutParams();
            if (layoutParams != null) {
                Float f2 = this.h;
                if (f2 != null) {
                    numValueOf = Integer.valueOf((int) f2.floatValue());
                }
                Intrinsics.checkNotNull(numValueOf);
                layoutParams.width = numValueOf.intValue();
                layoutParams.height = (int) f;
            }
        } else {
            layoutParams = null;
        }
        FrameLayout frameLayout3 = this.d;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            RotateAnimation rotateAnimationLIZ = C308080Bvf.LIZ(800);
            ImageView imageView2 = this.e;
            if (imageView2 != null) {
                imageView2.setImageDrawable(ContextCompat.getDrawable(imageView.getContext(), R.drawable.im_ic_refresh_small));
            }
            ImageView imageView3 = this.e;
            if (imageView3 != null) {
                imageView3.startAnimation(rotateAnimationLIZ);
            }
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.divider);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.mub);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.uje);
        IMMsgTextView iMMsgTextView = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._0eo_res_0x7f0aac20);
        this.f = iMMsgTextView;
        if (iMMsgTextView != null) {
            iMMsgTextView.setClickable(false);
        }
        IMMsgTextView iMMsgTextView2 = this.f;
        if (iMMsgTextView2 != null) {
            iMMsgTextView2.setLongClickable(true);
        }
        Integer num = this.j;
        if (num != null) {
            int iIntValue = num.intValue();
            IMMsgTextView iMMsgTextView3 = this.f;
            if (iMMsgTextView3 != null) {
                iMMsgTextView3.setTextColor(iIntValue);
            }
        }
        Integer num2 = this.k;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            View view = this.c;
            if (view != null) {
                view.setBackgroundColor(iIntValue2);
            }
        }
        IMMsgTextView iMMsgTextView4 = this.f;
        if (iMMsgTextView4 != null) {
            iMMsgTextView4.setTextSize(17.0f);
        }
        IMMsgTextView iMMsgTextView5 = this.f;
        if (iMMsgTextView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(iMMsgTextView5, new View.OnLongClickListener() { // from class: X.0MaB
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC575040MaB.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(ViewOnLongClickListenerC575040MaB viewOnLongClickListenerC575040MaB, View view2) {
                    IMMsgTextView iMMsgTextView6;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC575040MaB.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.voi.ExVoiceSelectableTextContentViewStub$init$3", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_voice_ExVoiceSelectableTextContentViewStub$init$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    final C20556115Oy c20556115Oy = viewOnLongClickListenerC575040MaB.a;
                    Message message = c20556115Oy.g;
                    if (message != null && (iMMsgTextView6 = c20556115Oy.f) != null) {
                        iMMsgTextView6.LJII(message.isSelf(), new InterfaceC2297211EpA() { // from class: X.0MaC
                            @Override // X.InterfaceC2297211EpA
                            public final void LIZJ(CharSequence str) {
                                Intrinsics.checkNotNullParameter(str, "str");
                                c20556115Oy.a.dismissPopView();
                            }

                            @Override // X.InterfaceC2297211EpA
                            public final void LIZ(CharSequence str) {
                                Intrinsics.checkNotNullParameter(str, "str");
                                C20556115Oy c20556115Oy2 = c20556115Oy;
                                InterfaceC575060MaD interfaceC575060MaD = c20556115Oy2.a;
                                IMMsgTextView iMMsgTextView7 = c20556115Oy2.f;
                                Intrinsics.checkNotNull(iMMsgTextView7);
                                interfaceC575060MaD.showPopView(iMMsgTextView7);
                            }

                            @Override // X.InterfaceC2297211EpA
                            public final void LIZIZ(int i, int i2, CharSequence charSequence) {
                                int i3 = i2 - i;
                                if (charSequence != null && charSequence.length() == i3) {
                                    return;
                                }
                                c20556115Oy.a.dismissPopView();
                            }
                        });
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }

    public final RectF LIZJ(float f, CharSequence charSequence) {
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView;
        int maxLines;
        StaticLayout staticLayoutBuild;
        float lineWidth;
        RectF rectF = new RectF();
        IMMsgTextView iMMsgTextView = this.f;
        if (iMMsgTextView != null && (richTextSpanInterceptNoTextView = iMMsgTextView.getRichTextSpanInterceptNoTextView()) != null) {
            int i = (int) f;
            if (charSequence == null) {
                charSequence = "";
            }
            int compoundPaddingLeft = (i - richTextSpanInterceptNoTextView.getCompoundPaddingLeft()) - richTextSpanInterceptNoTextView.getCompoundPaddingRight();
            int i2 = Build.VERSION.SDK_INT;
            String str = (String) charSequence;
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(str, 0, str.length(), richTextSpanInterceptNoTextView.getPaint(), compoundPaddingLeft).setAlignment(Layout.Alignment.ALIGN_NORMAL).setTextDirection(TextDirectionHeuristics.FIRSTSTRONG_LTR).setLineSpacing(richTextSpanInterceptNoTextView.getLineSpacingExtra(), richTextSpanInterceptNoTextView.getLineSpacingMultiplier()).setIncludePad(richTextSpanInterceptNoTextView.getIncludeFontPadding()).setBreakStrategy(richTextSpanInterceptNoTextView.getBreakStrategy()).setHyphenationFrequency(richTextSpanInterceptNoTextView.getHyphenationFrequency());
            if (richTextSpanInterceptNoTextView.getMaxLines() == -1) {
                maxLines = UserPublishActiveness.INVALID_VALUE;
            } else {
                maxLines = richTextSpanInterceptNoTextView.getMaxLines();
            }
            StaticLayout.Builder maxLines2 = hyphenationFrequency.setMaxLines(maxLines);
            Intrinsics.checkNotNullExpressionValue(maxLines2, "setMaxLines(...)");
            if (i2 >= 28) {
                maxLines2.setUseLineSpacingFromFallbacks(richTextSpanInterceptNoTextView.isFallbackLineSpacing());
            } else {
                if (i2 >= 26) {
                }
                if (richTextSpanInterceptNoTextView.getEllipsize() != null && richTextSpanInterceptNoTextView.getKeyListener() == null) {
                    maxLines2.setEllipsize(richTextSpanInterceptNoTextView.getEllipsize()).setEllipsizedWidth(compoundPaddingLeft);
                }
                staticLayoutBuild = maxLines2.build();
                Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
                lineWidth = staticLayoutBuild.getLineWidth(0);
                if (((Boolean) ABIMAudioTextUIFixSetting.LIZ.getValue()).booleanValue() && staticLayoutBuild.getLineCount() > 1) {
                    lineWidth = staticLayoutBuild.getWidth();
                }
                Pair pair = new Pair(Float.valueOf(lineWidth), Float.valueOf(staticLayoutBuild.getHeight()));
                rectF.right = ((Number) pair.getFirst()).floatValue();
                rectF.bottom = ((Number) pair.getSecond()).floatValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RectFPreMeasureUseStaticLayout: ");
                sb.append(rectF);
                IMLog.i(StringBuilderCache.release(sb));
            }
            maxLines2.setJustificationMode(richTextSpanInterceptNoTextView.getJustificationMode());
            if (richTextSpanInterceptNoTextView.getEllipsize() != null) {
                maxLines2.setEllipsize(richTextSpanInterceptNoTextView.getEllipsize()).setEllipsizedWidth(compoundPaddingLeft);
            }
            staticLayoutBuild = maxLines2.build();
            Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
            lineWidth = staticLayoutBuild.getLineWidth(0);
            if (((Boolean) ABIMAudioTextUIFixSetting.LIZ.getValue()).booleanValue()) {
                lineWidth = staticLayoutBuild.getWidth();
            }
            Pair pair2 = new Pair(Float.valueOf(lineWidth), Float.valueOf(staticLayoutBuild.getHeight()));
            rectF.right = ((Number) pair2.getFirst()).floatValue();
            rectF.bottom = ((Number) pair2.getSecond()).floatValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("RectFPreMeasureUseStaticLayout: ");
            sb2.append(rectF);
            IMLog.i(StringBuilderCache.release(sb2));
        }
        return rectF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20556115Oy(ViewStub viewStub, InterfaceC575060MaD popViewListener, View view) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        Intrinsics.checkNotNullParameter(popViewListener, "popViewListener");
        this.a = popViewListener;
        this.b = view;
        this.i = UIUtils.dip2Px(C1740710vI2.LIZJ(), 300.0f);
    }
}
