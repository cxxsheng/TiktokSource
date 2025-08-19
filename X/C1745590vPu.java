package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImColorCardBugfixExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.markdown.IMMarkDownMsgTextView;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemThinkContent;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745590vPu extends AbstractC1745650vQ0<PlogItemThinkContent> {
    public final ViewGroup LJFF;
    public final String LJI;
    public View LJII;
    public IMMarkDownMsgTextView LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public ImageView LJIIJ;
    public TextView LJIIJJI;
    public ViewGroup LJIIL;
    public LottieAnimationView LJIILIIL;
    public ViewGroup LJIILJJIL;
    public boolean LJIILL;

    @Override // X.AbstractC1745650vQ0
    public final void LIZJ() {
        this.LJIILL = true;
    }

    public final void LJFF() {
        if (this.LJIILL) {
            ImageView imageView = this.LJIIJ;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.im_think_arrow_up_icon);
            }
            ViewGroup viewGroup = this.LJIIIZ;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView2 = this.LJIIJ;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.im_think_arrow_down_icon);
        }
        ViewGroup viewGroup2 = this.LJIIIZ;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }

    @Override // X.AbstractC1745650vQ0
    public final View LIZIZ() {
        IMMarkDownMsgTextView iMMarkDownMsgTextView;
        ViewGroup viewGroup;
        ImageView imageView;
        TextView textView;
        ViewGroup viewGroup2;
        LottieAnimationView lottieAnimationView;
        ViewGroup viewGroup3;
        Drawable drawable;
        View view = this.LJII;
        if (view != null) {
            return view;
        }
        ViewGroup viewGroup4 = this.LJFF;
        this.LJII = viewGroup4;
        GradientDrawable gradientDrawable = null;
        if (viewGroup4 != null && (iMMarkDownMsgTextView = (IMMarkDownMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.tqj)) != null) {
            this.LIZLLL = iMMarkDownMsgTextView;
        } else {
            iMMarkDownMsgTextView = null;
        }
        this.LJIIIIZZ = iMMarkDownMsgTextView;
        View view2 = this.LJII;
        if (view2 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tqk);
        } else {
            viewGroup = null;
        }
        this.LJIIIZ = viewGroup;
        View view3 = this.LJII;
        if (view3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.tql);
        } else {
            imageView = null;
        }
        this.LJIIJ = imageView;
        View view4 = this.LJII;
        if (view4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.tqm);
        } else {
            textView = null;
        }
        this.LJIIJJI = textView;
        View view5 = this.LJII;
        if (view5 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.tqn);
        } else {
            viewGroup2 = null;
        }
        this.LJIIL = viewGroup2;
        View view6 = this.LJII;
        if (view6 != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._0gt_res_0x7f0aac76);
        } else {
            lottieAnimationView = null;
        }
        this.LJIILIIL = lottieAnimationView;
        View view7 = this.LJII;
        if (view7 != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._0gv_res_0x7f0aac78);
        } else {
            viewGroup3 = null;
        }
        this.LJIILJJIL = viewGroup3;
        if (viewGroup3 != null && (drawable = ContextCompat.getDrawable(viewGroup3.getContext(), MessageCellStyleHelper.LIZ(false).LIZ)) != null) {
            if (ImColorCardBugfixExp.LIZ()) {
                BubbleSkinHelper bubbleSkinHelper = BubbleSkinHelper.LIZ;
                if (drawable instanceof GradientDrawable) {
                    gradientDrawable = (GradientDrawable) drawable;
                }
                bubbleSkinHelper.getClass();
                BubbleSkinHelper.LJIILIIL(gradientDrawable);
                drawable = gradientDrawable;
            }
            viewGroup3.setBackground(drawable);
            BubbleSkinHelper bubbleSkinHelper2 = BubbleSkinHelper.LIZ;
            Context context = viewGroup3.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            bubbleSkinHelper2.getClass();
            BubbleSkinHelper.LIZIZ(context, drawable, "renderBubble");
        }
        View view8 = this.LJII;
        Intrinsics.checkNotNull(view8);
        return view8;
    }

    @Override // X.AbstractC1745650vQ0
    public final void LJ(final C1745670vQ2 plogCellData) {
        Intrinsics.checkNotNullParameter(plogCellData, "plogCellData");
        this.LJ = new InterfaceC1745750vQA() { // from class: X.0vQ5
            @Override // X.InterfaceC1745750vQA
            public final /* synthetic */ void LIZ(MotionEvent motionEvent) {
            }

            @Override // X.InterfaceC1745750vQA
            public final void LIZIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // X.InterfaceC1745750vQA
            public /* bridge */ /* synthetic */ void onDeliverEvent(MotionEvent motionEvent) {
                C1745760vQB.LIZ(this, motionEvent);
            }

            @Override // X.InterfaceC1745750vQA
            public final void onDoubleClick(MotionEvent motionEvent) {
                CellInteract cellInteractLIZ;
                if (motionEvent != null && (cellInteractLIZ = plogCellData.LJI.LIZ()) != null) {
                    cellInteractLIZ.LJJIIZI(motionEvent);
                }
            }
        };
        ViewGroup viewGroup = this.LJIILJJIL;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewGroup, null);
        }
        if (plogCellData.LIZJ) {
            IMMarkDownMsgTextView iMMarkDownMsgTextView = this.LJIIIIZZ;
            if (iMMarkDownMsgTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(iMMarkDownMsgTextView, new View.OnLongClickListener() { // from class: X.0BDi
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, ViewOnLongClickListenerC288750BDi.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC288750BDi viewOnLongClickListenerC288750BDi, View view) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC288750BDi.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.plog.plogcell.ThinkPlogBlock$setTouchListener$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_plog_plogcell_ThinkPlogBlock$setTouchListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        IMMarkDownMsgTextView iMMarkDownMsgTextView2 = viewOnLongClickListenerC288750BDi.a.LJIIIIZZ;
                        if (iMMarkDownMsgTextView2 != null) {
                            C1745670vQ2 c1745670vQ2 = plogCellData;
                            C2297151Ep4.LIZ(iMMarkDownMsgTextView2, c1745670vQ2.LIZ, c1745670vQ2.LJI, true);
                        }
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
            IMMarkDownMsgTextView iMMarkDownMsgTextView2 = this.LJIIIIZZ;
            if (iMMarkDownMsgTextView2 != null) {
                iMMarkDownMsgTextView2.setEnabled(true);
                return;
            }
            return;
        }
        IMMarkDownMsgTextView iMMarkDownMsgTextView3 = this.LJIIIIZZ;
        if (iMMarkDownMsgTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(iMMarkDownMsgTextView3, null);
        }
        IMMarkDownMsgTextView iMMarkDownMsgTextView4 = this.LJIIIIZZ;
        if (iMMarkDownMsgTextView4 == null) {
            return;
        }
        iMMarkDownMsgTextView4.setEnabled(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1745590vPu(Context context, ViewGroup parentView) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LJFF = parentView;
        this.LJI = "key_thinking_hide";
        this.LJIILL = true;
    }
}
