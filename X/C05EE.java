package X;

import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.google.android.material.button.MaterialButton;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05EE, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05EE implements InterfaceC2260331DSi {
    public final Context LIZ;
    public LinearLayout LIZIZ;
    public final List<C05EF> LIZJ;

    @Override // X.InterfaceC2260331DSi
    public final void LIZ(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }

    public final void LIZJ(C05EF item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ((ArrayList) this.LIZJ).add(item);
    }

    public C05EE(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZJ = new ArrayList();
    }

    @Override // X.InterfaceC2260331DSi
    public final void LIZIZ(Context context, FrameLayout parentView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1f69, parentView, false);
        parentView.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        this.LIZIZ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bpb);
        for (C05EF c05ef : this.LIZJ) {
            int i = c05ef.LIZ;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        Integer num = c05ef.LIZIZ;
                        CharSequence charSequence = c05ef.LIZJ;
                        Integer num2 = c05ef.LIZLLL;
                        Typeface typeface = c05ef.LJ;
                        Integer num3 = c05ef.LJFF;
                        Function1<? super View, Unit> function1 = c05ef.LJI;
                        if (num != null || charSequence != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d1f6b, this.LIZIZ, false);
                            MaterialButton materialButton = (MaterialButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.action);
                            if (num != null) {
                                materialButton.setIconResource(num.intValue());
                            }
                            if (charSequence != null) {
                                materialButton.setText(charSequence);
                                if (num2 != null) {
                                    num2.intValue();
                                    materialButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(materialButton.getContext(), num2.intValue()));
                                }
                                if (typeface != null) {
                                    materialButton.setTypeface(typeface);
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(materialButton, new ACListenerS40S0100000_2(function1, (Function1<? super View, Unit>) 4369));
                            if (num3 != null) {
                                num3.intValue();
                                materialButton.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(materialButton.getContext(), num3.intValue()));
                            }
                            materialButton.setVisibility(0);
                            LinearLayout linearLayout = this.LIZIZ;
                            if (linearLayout != null) {
                                linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                            }
                        }
                    }
                } else {
                    Integer num4 = c05ef.LIZIZ;
                    CharSequence charSequence2 = c05ef.LIZJ;
                    Integer num5 = c05ef.LIZLLL;
                    Typeface typeface2 = c05ef.LJ;
                    Integer num6 = c05ef.LJFF;
                    Function1<? super View, Unit> function12 = c05ef.LJI;
                    if (num4 != null || charSequence2 != null) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d1f6a, this.LIZIZ, false);
                        MaterialButton materialButton2 = (MaterialButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.action);
                        if (num4 != null) {
                            materialButton2.setIconResource(num4.intValue());
                        }
                        if (charSequence2 != null) {
                            materialButton2.setText(charSequence2);
                            if (num5 != null) {
                                num5.intValue();
                                materialButton2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(materialButton2.getContext(), num5.intValue()));
                            }
                            if (typeface2 != null) {
                                materialButton2.setTypeface(typeface2);
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(materialButton2, new ACListenerS40S0100000_2(function12, (Function1<? super View, Unit>) 4368));
                        if (num6 != null) {
                            num6.intValue();
                            materialButton2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(materialButton2.getContext(), num6.intValue()));
                        }
                        materialButton2.setVisibility(0);
                        LinearLayout linearLayout2 = this.LIZIZ;
                        if (linearLayout2 != null) {
                            linearLayout2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                        }
                    }
                }
            } else {
                Integer num7 = c05ef.LIZIZ;
                CharSequence charSequence3 = c05ef.LIZJ;
                Integer num8 = c05ef.LIZLLL;
                Typeface typeface3 = c05ef.LJ;
                Function1<? super View, Unit> function13 = c05ef.LJI;
                CharSequence charSequenceLIZ = C05EI.LIZ(num7, charSequence3, this.LIZ);
                if (charSequenceLIZ != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d1f68, this.LIZIZ, false);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.action);
                    textView.setText(charSequenceLIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(function13, (Function1<? super View, Unit>) 4367));
                    if (num8 != null) {
                        num8.intValue();
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), num8.intValue()));
                    }
                    if (typeface3 != null) {
                        textView.setTypeface(typeface3);
                    }
                    textView.setVisibility(0);
                    LinearLayout linearLayout3 = this.LIZIZ;
                    if (linearLayout3 != null) {
                        linearLayout3.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                    }
                }
            }
        }
    }
}
