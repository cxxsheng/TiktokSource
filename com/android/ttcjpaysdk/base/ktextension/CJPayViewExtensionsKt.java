package com.android.ttcjpaysdk.base.ktextension;

import X.C0XNL;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class CJPayViewExtensionsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(0));

    public static final void viewGone(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void viewInvisible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final void viewVisible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final <T extends View> void setDebouncingOnClickListener(final T t2, final Function1<? super T, Unit> doClick) {
        Intrinsics.checkNotNullParameter(doClick, "doClick");
        if (t2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(t2, new View.OnClickListener() { // from class: com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt.setDebouncingOnClickListener.1
                public final /* synthetic */ long a = 500;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.getClass();
                    ViewExtension.LIZ.getClass();
                    if (ViewExtension.LIZIZ) {
                        ViewExtension.LIZIZ = false;
                        ViewExtension.LIZLLL.postDelayed(ViewExtension.LIZJ, anonymousClass1.a);
                        ALogService aLogService = (ALogService) CJPayViewExtensionsKt.LIZ.getValue();
                        if (aLogService != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(view);
                            sb.append(",id:");
                            sb.append(view.getId());
                            sb.append(",clickFunc:");
                            sb.append(doClick);
                            aLogService.i("CJDebouncingOnClick", StringBuilderCache.release(sb));
                        }
                        doClick.invoke(t2);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(anonymousClass1.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb2));
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    public static final void toggleVisible(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            viewVisible(view);
        } else {
            viewGone(view);
        }
    }

    public static final void setTopMargin(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    public static final void setTextAndVisible(TextView textView, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str != null) {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            if (boolValueOf != null && boolValueOf.booleanValue()) {
                textView.setText(str);
                viewVisible(textView);
                return;
            }
        }
        viewGone(textView);
    }

    public static final void setCornersAndBgColor(View view, float f, String color) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(color, "color");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color));
        gradientDrawable.setCornerRadius(CJPayBasicExtensionKt.dpF(f));
        view.setBackground(gradientDrawable);
    }

    public static final void setMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMargins(i, i2, i3, i4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    public static final void setMarginsDefaultCur(View view, Integer num, Integer num2, Integer num3, Integer num4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = marginLayoutParams.leftMargin;
            }
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = marginLayoutParams.topMargin;
            }
            if (num3 != null) {
                iIntValue3 = num3.intValue();
            } else {
                iIntValue3 = marginLayoutParams.rightMargin;
            }
            if (num4 != null) {
                iIntValue4 = num4.intValue();
            } else {
                iIntValue4 = marginLayoutParams.bottomMargin;
            }
            marginLayoutParams.setMargins(iIntValue, iIntValue2, iIntValue3, iIntValue4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }
}
