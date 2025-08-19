package X;

import Y.ACListenerS11S0301000_30;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.base.OpenFeatureIconCallbackFrom;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.base.OpenFeatureIconCallbackType;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.widget.FlowLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1462630o3W extends AbstractC1462760o3j<C1462500o3J> {
    public final InterfaceC1462830o3q a;
    public final OpenFeatureIconCallbackFrom b;
    public final TextView c;
    public final TextView d;
    public final HSImageView e;
    public final View f;
    public final View g;
    public final TextView h;
    public final TextView i;
    public final FlowLayout j;
    public final TextView k;

    public static boolean j2(C1462500o3J c1462500o3J) {
        if (c1462500o3J != null && C1462810o3o.LIZ(c1462500o3J.getInteractId())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.CharSequence] */
    @Override // X.AbstractC1462760o3j
    public final void h2(C1462500o3J c1462500o3J) {
        C1462500o3J item = c1462500o3J;
        Intrinsics.checkNotNullParameter(item, "item");
        List<C263200ADb> list = item.u.p;
        if (list != null && (!list.isEmpty())) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (C263200ADb c263200ADb : list) {
                spannableStringBuilder.append((CharSequence) c263200ADb.a);
                if (c263200ADb.b.length() > 0) {
                    spannableStringBuilder.append((CharSequence) c263200ADb.b);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(C1621630sBy.LJFF(c263200ADb.c, C1621630sBy.LJ(R.color.__res_0x7f061d55))), spannableStringBuilder.length() - c263200ADb.b.length(), spannableStringBuilder.length(), 33);
                }
            }
            TextView textView = this.d;
            if (textView != null) {
                int length = spannableStringBuilder.length();
                SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
                if (length == 0) {
                    spannableStringBuilder2 = item.f3369t;
                }
                textView.setText(spannableStringBuilder2);
            }
        } else {
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setText(item.f3369t);
            }
        }
        TextView titleView = this.c;
        Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
        HSImageView iconView = this.e;
        Intrinsics.checkNotNullExpressionValue(iconView, "iconView");
        View view = this.g;
        FlowLayout flowLayout = this.j;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        i2(titleView, iconView, view, flowLayout, itemView, this.a, item, getAdapterPosition());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1462630o3W(View itemView, InterfaceC1462830o3q interfaceC1462830o3q, OpenFeatureIconCallbackFrom callbackFrom) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(callbackFrom, "callbackFrom");
        this.a = interfaceC1462830o3q;
        this.b = callbackFrom;
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3pa_res_0x7f0ac0c5);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3pb_res_0x7f0ac0c6);
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kz__res_0x7f0a4a8c);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.red_dot);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c8o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ice);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = (FlowLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3pw_res_0x7f0ac0dd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }

    public void i2(TextView nameView, HSImageView iconView, View actionView, FlowLayout labelLayout, final View itemView, final InterfaceC1462830o3q interfaceC1462830o3q, final C1462500o3J item, final int i) {
        String str;
        String str2;
        List<C2456309d8> listTake;
        List<C2477809gb> listTake2;
        boolean z;
        Typeface typefaceCreate;
        String str3;
        Intrinsics.checkNotNullParameter(nameView, "nameView");
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        Intrinsics.checkNotNullParameter(actionView, "actionView");
        Intrinsics.checkNotNullParameter(labelLayout, "labelLayout");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(item, "item");
        nameView.setText(item.LJIIIIZZ(false));
        GenericDraweeHierarchy hierarchy = iconView.getHierarchy();
        iconView.setActualImageResource(item.f6380m);
        hierarchy.setPlaceholderImage(item.f6380m);
        hierarchy.setFailureImage(item.f6380m);
        iconView.setHierarchy(hierarchy);
        if ((!item.i.isEmpty()) && item.i.get(0).length() > 0) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setUri(Uri.parse(item.i.get(0)));
            iconView.setController(pipelineDraweeControllerBuilder.build());
        }
        if (item.y) {
            UtilityKotlinExtentionsKt.LJIJJLI(this.f, false);
            UtilityKotlinExtentionsKt.LJIJJLI(this.i, true);
            this.i.setAlpha(0.5f);
            TextView textView = this.i;
            if (j2(item)) {
                str3 = "退出";
            } else {
                str3 = "已启动";
            }
            textView.setText(str3);
        } else if (item.z) {
            UtilityKotlinExtentionsKt.LJIJJLI(this.f, false);
            UtilityKotlinExtentionsKt.LJIJJLI(this.i, true);
            this.i.setAlpha(0.5f);
            this.i.setText("已绑定");
        } else {
            if (item.LJIIJ()) {
                UtilityKotlinExtentionsKt.LJIJJLI(this.f, true);
                String strLJII = item.LJII();
                if (strLJII != null && strLJII.length() > 0) {
                    ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getBroadcastDotManager().LJFF(strLJII);
                }
            } else {
                UtilityKotlinExtentionsKt.LJIJJLI(this.f, false);
            }
            this.i.setAlpha(1.0f);
            TextView textView2 = this.i;
            C0A2T c0a2t = item.w;
            if (c0a2t != null) {
                str = c0a2t.a;
            } else {
                str = null;
            }
            textView2.setText(str);
            C0A2T c0a2t2 = item.w;
            if (c0a2t2 != null && (str2 = c0a2t2.a) != null && str2.length() != 0) {
                UtilityKotlinExtentionsKt.LJIJJLI(this.i, true);
            } else {
                UtilityKotlinExtentionsKt.LJIJJLI(this.i, false);
            }
        }
        this.i.setTag("button");
        if (!TextUtils.isEmpty(item.u.l) && item.D) {
            this.h.setText(item.u.l);
            UtilityKotlinExtentionsKt.LJIJJLI(this.h, true);
        } else {
            this.h.setText("");
            UtilityKotlinExtentionsKt.LJIJJLI(this.h, false);
        }
        labelLayout.setItemSpacing(C1621630sBy.LIZJ(2.0f));
        labelLayout.setSingleLine(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(labelLayout);
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(item.u.n)) {
            UtilityKotlinExtentionsKt.LJIJJLI(this.k, true);
            this.k.setText(item.u.n);
        }
        List<C2456309d8> list = item.u.o;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!TextUtils.isEmpty(((C2456309d8) obj).a)) {
                    arrayList.add(obj);
                }
            }
            listTake = CollectionsKt___CollectionsKt.take(arrayList, 3);
        } else {
            listTake = null;
        }
        List<C2477809gb> list2 = item.u.h;
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (!TextUtils.isEmpty(((C2477809gb) obj2).a)) {
                    arrayList2.add(obj2);
                }
            }
            listTake2 = CollectionsKt___CollectionsKt.take(arrayList2, 2);
        } else {
            listTake2 = null;
        }
        if (listTake != null && !listTake.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        int i2 = 17;
        if (!z) {
            UtilityKotlinExtentionsKt.LJIJJLI(labelLayout, true);
            for (C2456309d8 c2456309d8 : listTake) {
                TextView textView3 = new TextView(itemView.getContext());
                textView3.setMaxLines(1);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                textView3.setSingleLine(true);
                textView3.setText(c2456309d8.a);
                textView3.setTextSize(1, 11.0f);
                textView3.setGravity(i2);
                textView3.setPadding(C1621630sBy.LIZJ(3.0f), 0, C1621630sBy.LIZJ(3.0f), 0);
                if (c2456309d8.b == 1) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        typefaceCreate = Typeface.create(textView3.getTypeface(), 700, false);
                    } else {
                        typefaceCreate = Typeface.create(textView3.getTypeface(), 1);
                    }
                    textView3.setTypeface(typefaceCreate);
                    textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d85));
                    textView3.setBackgroundResource(R.drawable.__res_0x7f086798);
                } else {
                    textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d54));
                    textView3.setBackgroundResource(R.drawable.__res_0x7f086799);
                }
                labelLayout.addView(textView3, new ViewGroup.LayoutParams(-2, -1));
                i2 = 17;
            }
        } else if (listTake2 != null && !listTake2.isEmpty()) {
            UtilityKotlinExtentionsKt.LJIJJLI(labelLayout, true);
            for (C2477809gb c2477809gb : listTake2) {
                TextView textView4 = new TextView(itemView.getContext());
                textView4.setText(c2477809gb.a);
                textView4.setTextSize(1, 11.0f);
                textView4.setGravity(17);
                textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d54));
                textView4.setPadding(C1621630sBy.LIZJ(3.0f), 0, C1621630sBy.LIZJ(3.0f), 0);
                textView4.setBackgroundResource(R.drawable.__res_0x7f086799);
                labelLayout.addView(textView4, new ViewGroup.LayoutParams(-2, -1));
            }
        } else {
            UtilityKotlinExtentionsKt.LJIJJLI(labelLayout, false);
        }
        if (interfaceC1462830o3q != null) {
            interfaceC1462830o3q.LIZJ(itemView, item, i);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(actionView, new View.OnClickListener() { // from class: X.0o3Y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1462650o3Y.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1462650o3Y viewOnClickListenerC1462650o3Y, View view) {
                String simpleName;
                InterfaceC1462830o3q interfaceC1462830o3q2 = interfaceC1462830o3q;
                if (interfaceC1462830o3q2 != null) {
                    interfaceC1462830o3q2.LIZ(itemView, item, i, new C1462100o2f(this.b, OpenFeatureIconCallbackType.ITEM_CONTENT));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1462650o3Y.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.vie.del.v3.OpenFeatureTabListItemViewHolderV3$bindIconViewHolder$5", "com_bytedance_android_live_broadcastgame_openplatform_feature_panel_viewholder_delegate_v3_OpenFeatureTabListItemViewHolderV3$bindIconViewHolder$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (!j2(item) && item.y) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, null);
            this.i.setClickable(false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new ACListenerS11S0301000_30(i, item, this, interfaceC1462830o3q, 3));
        }
    }
}
