package X;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fND, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128880fND extends AbstractC1128890fNE implements InterfaceViewOnClickListenerC1651106Ru {
    @Override // X.InterfaceViewOnClickListenerC1651106Ru
    public final void Vq() {
        boolean z;
        String string;
        int i;
        String str;
        String strLIZJ;
        boolean z2;
        int i2;
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_name", "allowance_flow_page");
        InterfaceC1128900fNF interfaceC1128900fNF = (InterfaceC1128900fNF) this.a.LJJ(InterfaceC1128910fNG.class);
        int i3 = 1;
        if (interfaceC1128900fNF != null && interfaceC1128900fNF.isVisible()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            List<C1132940fTl> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C1132940fTl[]{null, null});
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (listListOf != null) {
                for (C1132940fTl c1132940fTl : listListOf) {
                    if (c1132940fTl != null && (strLIZJ = c1132940fTl.LIZJ()) != null && strLIZJ.length() > 0) {
                        SpannableString spannableString = new SpannableString(strLIZJ);
                        try {
                            String strLIZLLL = c1132940fTl.LIZLLL();
                            if (strLIZLLL == null || strLIZLLL.length() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1132940fTl.LIZLLL())), 0, strLIZJ.length(), 33);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) c1132940fTl.LJ(), true), 0, strLIZJ.length(), 33);
                            if (c1132940fTl.LIZIZ()) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(i2), 0, strLIZJ.length(), 33);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.tex10", "gespa1str", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("append string failed: textAttr=");
                            sb.append(c1132940fTl);
                            sb.append(", t=");
                            sb.append(th);
                            ALog.e("GiftTextAttrUtils", StringBuilderCache.release(sb));
                        }
                        spannableStringBuilder.append((CharSequence) spannableString);
                    }
                }
            }
            string = spannableStringBuilder.toString();
        } else {
            string = "";
        }
        eventMapBuilderNewBuilder.appendParam("ext_text", string);
        InterfaceC1128900fNF interfaceC1128900fNF2 = (InterfaceC1128900fNF) this.a.LJJ(InterfaceC1128910fNG.class);
        if (interfaceC1128900fNF2 != null && interfaceC1128900fNF2.isVisible()) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_extend", i);
        if (zIsLogin) {
            str = "LI";
        } else {
            str = "NLI";
        }
        eventMapBuilderNewBuilder.appendParam("user_type", str);
        eventMapBuilderNewBuilder.appendParam("is_new", 2);
        eventMapBuilderNewBuilder.appendParam("if_effective", zIsLogin ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("tip_type", 0);
        InterfaceViewOnClickListenerC1127150fKQ interfaceViewOnClickListenerC1127150fKQ = (InterfaceViewOnClickListenerC1127150fKQ) this.a.query(InterfaceViewOnClickListenerC1127150fKQ.class);
        if (interfaceViewOnClickListenerC1127150fKQ == null || !interfaceViewOnClickListenerC1127150fKQ.isVisible()) {
            i3 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("if_bottom", i3);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_merge_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.new_pendant_frame.shopping_inner.component.ShoppingInnerExtendComponent", "com.ss.android.ugc.pendant_base.new_pendant_frame.shopping_inner.component.ShoppingInnerExtendComponent", "mobPendantClick", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1128880fND(C1126380fJB pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJLJ(this, view);
        } else {
            OperateMonitor.onClick(view, C1128880fND.class.getName());
            LJJLJ(this, view);
        }
    }

    public static void LJJLJ(C1128880fND c1128880fND, View view) {
        c1128880fND.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClick, extendModule=");
        String simpleName = null;
        sb.append((Object) null);
        ALog.i("ShoppingInnerExtendComponent", StringBuilderCache.release(sb));
        c1128880fND.Vq();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(c1128880fND.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.sho70.com3.ShoppingInnerExtendComponent", "com_ss_android_ugc_pendant_base_new_pendant_frame_shopping_inner_component_ShoppingInnerExtendComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
