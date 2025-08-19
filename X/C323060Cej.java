package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice.AnchorV4ReceivingNoticeBusinessMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice.AnchorV4ReceivingNoticeDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice.AnchorV4ReceivingNoticeMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice.AnchorV4Tab;
import com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice.Group;
import com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice.TabSelection;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Cej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323060Cej extends C0D60<C0CWH> implements InterfaceC327120ClH, InterfaceC319430CXi {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final Context d;
    public final AnchorV4VM e;
    public final C323080Cel f;

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
    }

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return 0;
    }

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
    }

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.util.AttributeSet, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) {
        final C323070Cek c323070Cek;
        Boolean boolValueOf;
        List<AnchorV4Tab> tabs;
        String statusId;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        C0CWH item = (C0CWH) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        ?? r7 = 0;
        if ((view instanceof C323070Cek) && (c323070Cek = (C323070Cek) view) != null) {
            AnchorV4ReceivingNoticeDisplay anchorV4ReceivingNoticeDisplay = item.b;
            final AnchorV4ReceivingNoticeMeta anchorV4ReceivingNoticeMeta = item.c;
            final C323080Cel logAction = this.f;
            CommonMeta commonMetaBl1 = this.e.bl1();
            if (commonMetaBl1 != null) {
                boolValueOf = Boolean.valueOf(commonMetaBl1.getEnablePDPOptimize());
            } else {
                boolValueOf = null;
            }
            final boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ(boolValueOf);
            Intrinsics.checkNotNullParameter(logAction, "logAction");
            if (anchorV4ReceivingNoticeDisplay != null && (tabs = anchorV4ReceivingNoticeDisplay.getTabs()) != null && !tabs.isEmpty()) {
                c323070Cek.getClass();
                c323070Cek.setVisibility(0);
                ((LongContentLabelComponentView) c323070Cek.LIZ(R.id.vi__res_0x7f0a8d40)).bind(anchorV4ReceivingNoticeDisplay.getTitle());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) c323070Cek.LIZ(R.id.tcq));
                final int i = 0;
                for (Object obj2 : anchorV4ReceivingNoticeDisplay.getTabs()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    final AnchorV4Tab anchorV4Tab = (AnchorV4Tab) obj2;
                    Context context = c323070Cek.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    final TextWithOneIconElementView textWithOneIconElementView = new TextWithOneIconElementView(context, r7, r7, 30);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textWithOneIconElementView, new View.OnClickListener() { // from class: X.0Cei
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ViewOnClickListenerC323050Cei.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC323050Cei viewOnClickListenerC323050Cei, View view2) {
                            String str;
                            AnchorV4ReceivingNoticeBusinessMeta businessMeta;
                            List<String> logisticTypes;
                            String simpleName = null;
                            if (!Intrinsics.areEqual(c323070Cek.b, view2)) {
                                C323070Cek c323070Cek2 = c323070Cek;
                                TextWithOneIconElementView textWithOneIconElementView2 = c323070Cek2.b;
                                if (textWithOneIconElementView2 != null && c323070Cek2.c != null) {
                                    Intrinsics.checkNotNull(textWithOneIconElementView2, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView");
                                    AnchorV4Tab anchorV4Tab2 = c323070Cek.c;
                                    Intrinsics.checkNotNull(anchorV4Tab2);
                                    c323070Cek2.LIZJ(textWithOneIconElementView2, anchorV4Tab2, Boolean.FALSE);
                                }
                                C323070Cek c323070Cek3 = c323070Cek;
                                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView");
                                c323070Cek3.LIZJ((TextWithOneIconElementView) view2, anchorV4Tab, Boolean.TRUE);
                                c323070Cek.LIZIZ(anchorV4Tab.getGroups(), this, zLJIIIIZZ);
                                C323070Cek c323070Cek4 = c323070Cek;
                                c323070Cek4.b = textWithOneIconElementView;
                                c323070Cek4.c = anchorV4Tab;
                                InterfaceC323090Cem interfaceC323090Cem = logAction;
                                AnchorV4ReceivingNoticeMeta anchorV4ReceivingNoticeMeta2 = anchorV4ReceivingNoticeMeta;
                                if (anchorV4ReceivingNoticeMeta2 == null || (businessMeta = anchorV4ReceivingNoticeMeta2.getBusinessMeta()) == null || (logisticTypes = businessMeta.getLogisticTypes()) == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(logisticTypes, i)) == null) {
                                    str = "";
                                }
                                interfaceC323090Cem.LIZ(str);
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC323050Cei.toString());
                                    sb.append(',');
                                    if (view2 != null) {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.rec98.AnchorV4ReceivingNoticeView$bind$1$1", "com_bytedance_android_shopping_anchorv4_voavhs_receivingnotice_AnchorV4ReceivingNoticeView$bind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    r7 = 0;
                    c323070Cek.LIZJ(textWithOneIconElementView, anchorV4Tab, null);
                    TextWithOneIconElement tabName = anchorV4Tab.getTabName();
                    if (tabName != null) {
                        statusId = tabName.getStatusId();
                    } else {
                        statusId = null;
                    }
                    if (Intrinsics.areEqual(statusId, TabSelection.SELECTED.getValue())) {
                        c323070Cek.LIZIZ(anchorV4Tab.getGroups(), this, zLJIIIIZZ);
                    }
                    ((ViewGroup) c323070Cek.LIZ(R.id.tcq)).addView(textWithOneIconElementView, new LinearLayout.LayoutParams(0, C357840Dtj.LIZIZ(28), 1.0f));
                    logAction.LIZIZ();
                    if (zLJIIIIZZ) {
                        View viewLIZ = c323070Cek.LIZ(R.id.tcq);
                        ViewGroup.LayoutParams layoutParams = viewLIZ.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams2.topMargin = C357840Dtj.LIZIZ(16);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, marginLayoutParams2);
                        }
                        View viewLIZ2 = c323070Cek.LIZ(R.id.vi4);
                        ViewGroup.LayoutParams layoutParams2 = viewLIZ2.getLayoutParams();
                        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                            marginLayoutParams.topMargin = C357840Dtj.LIZIZ(0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ2, marginLayoutParams);
                        }
                        ((LinearLayout) c323070Cek.LIZ(R.id.vi4)).setDividerDrawable(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(140)));
                        c323070Cek.d.LJFF(new Radius(12, 12, 12, 12));
                        c323070Cek.setPadding(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12), 0);
                    } else {
                        ((LinearLayout) c323070Cek.LIZ(R.id.vi4)).setDividerDrawable(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(142)));
                        c323070Cek.setPadding(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(16));
                    }
                    i = i2;
                }
            } else {
                c323070Cek.setVisibility(8);
            }
        }
        VisibleLogManager.LIZ(this.c, this, item);
        View view2 = this.itemView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        ExtensionsKt.LJ((ViewGroup) view2, this);
    }

    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) throws JSONException {
        List<AnchorV4Tab> tabs;
        AnchorV4ReceivingNoticeMeta anchorV4ReceivingNoticeMeta;
        AnchorV4ReceivingNoticeBusinessMeta businessMeta;
        Map<String, String> jumpUrls;
        String str;
        String strTakeIfNotEmpty;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        String id = action.getId();
        AnchorV4ReceivingNoticeDisplay anchorV4ReceivingNoticeDisplay = ((C0CWH) getItem()).b;
        if (anchorV4ReceivingNoticeDisplay != null && (tabs = anchorV4ReceivingNoticeDisplay.getTabs()) != null) {
            int i = 0;
            for (Object obj2 : tabs) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                List<Group> groups = ((AnchorV4Tab) obj2).getGroups();
                if (groups != null) {
                    Iterator<T> it = groups.iterator();
                    int i3 = 0;
                    while (it.hasNext()) {
                        it.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("receiving_notices_tab_");
                        sb.append(i);
                        sb.append("_group_");
                        sb.append(i3);
                        if (Intrinsics.areEqual(StringBuilderCache.release(sb), id) && (anchorV4ReceivingNoticeMeta = ((C0CWH) getItem()).c) != null && (businessMeta = anchorV4ReceivingNoticeMeta.getBusinessMeta()) != null && (jumpUrls = businessMeta.getJumpUrls()) != null && (str = jumpUrls.get(id)) != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str)) != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("selectedIndex", i);
                            Context context = this.d;
                            this.e.pl1();
                            C334650CxQ.LIZIZ(context, strTakeIfNotEmpty, jSONObject);
                        }
                        i3 = i4;
                    }
                }
                i = i2;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C323060Cej(ViewGroup viewGroup, VisibleLogManager logManager, FragmentActivity context, AnchorV4VM viewModel) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Context context2 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        super(new C323070Cek(context2), true);
        this.b = viewGroup;
        this.c = logManager;
        this.d = context;
        this.e = viewModel;
        this.f = new C323080Cel(this);
    }
}
