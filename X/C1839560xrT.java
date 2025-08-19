package X;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xrT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1839560xrT {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final C1833860xiH params) {
        final FragmentActivity fragmentActivity;
        int iIntValue;
        Intrinsics.checkNotNullParameter(params, "params");
        Activity activityLJ = C1740710vI2.LJ();
        if ((activityLJ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLJ) != null) {
            ContactParams.Builder builder = new ContactParams.Builder();
            C1839890xs0 c1839890xs0 = new C1839890xs0();
            final String str = params.LIZJ;
            c1839890xs0.LJ = new LinearLayout(fragmentActivity, str) { // from class: X.03vY
                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.v.NonPublicGroupDialogTitle", "com_ss_android_ugc_aweme_im_group_impl_business_dispatch_view_NonPublicGroupDialogTitle_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragmentActivity, null, 0);
                    Intrinsics.checkNotNullParameter(fragmentActivity, "context");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity), R.layout.__res_0x7f0d1bb9, this, true), R.id.des);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (str != null) {
                        textView.setText(str);
                    }
                }
            };
            builder.LIZ.LJ = c1839890xs0.LIZ();
            C1839600xrX c1839600xrX = new C1839600xrX();
            Integer num = params.LIZLLL;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = R.drawable.im_bg_non_public_group_panel;
            }
            c1839600xrX.LIZ = fragmentActivity.getDrawable(iIntValue);
            c1839600xrX.LIZLLL = Integer.valueOf(R.drawable.im_bg_non_public_group_panel_inner);
            c1839600xrX.LJFF = Integer.valueOf(UExKt.LIZIZ(12));
            c1839600xrX.LJI = Integer.valueOf(UExKt.LIZIZ(8));
            c1839600xrX.LJ = true;
            C1839610xrY backgroundParams = c1839600xrX.LIZ();
            Intrinsics.checkNotNullParameter(backgroundParams, "backgroundParams");
            builder.LIZ.LIZIZ = backgroundParams;
            C1839570xrU c1839570xrU = new C1839570xrU(null, null, false, false, false, false, false, 255);
            Integer numValueOf = params.LJ;
            if (numValueOf == null) {
                numValueOf = Integer.valueOf((int) (ScreenUtils.getScreenHeight(fragmentActivity) * 0.73d));
            }
            c1839570xrU.LIZIZ = numValueOf;
            builder.LIZ.LIZ = c1839570xrU;
            SearchParams.Builder builder2 = new SearchParams.Builder();
            builder2.LJIIIZ = false;
            builder.LIZ.LJI = builder2.build();
            ListParams.Builder builder3 = new ListParams.Builder();
            builder3.chooseMode(C1839580xrV.LIZIZ);
            builder3.showType(ShowType.SHORT);
            builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
            FrameLayout frameLayout = new FrameLayout(fragmentActivity) { // from class: X.03xp
                public final C1055903xq a;

                public final C1055903xq getConfig() {
                    return this.a;
                }

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.v.DefaultEmptyView", "com_ss_android_ugc_aweme_im_group_impl_business_dispatch_view_DefaultEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [X.03xq] */
                {
                    ?? r1 = new Object() { // from class: X.03xq
                    };
                    Intrinsics.checkNotNullParameter(fragmentActivity, "context");
                    super(fragmentActivity, null, 0);
                    this.a = r1;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity), R.layout.__res_0x7f0d1767, this, true);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.des);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                    ((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setVisibility(0);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                }
            };
            builder3.getClass();
            builder3.LJIJ = frameLayout;
            builder3.showGroupMemberCount(true);
            C1843550xxu c1843550xxu = new C1843550xxu(56, 16, null, 72, null, null, 116);
            builder3.getClass();
            builder3.LJIIL = c1843550xxu;
            builder3.LJJIII = true;
            builder3.LJJIIZI = true;
            builder3.LJJIJ = new C1840060xsH(true, 50);
            IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
            List<C1839780xrp> list = iMContactSelectDataConfig.LIZ;
            C1839780xrp c1839780xrp = new C1839780xrp();
            List<C1841200xu7> list2 = c1839780xrp.LIZ;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C1840940xth("filter_my_non_public_group", null));
            list2.add(new C1841200xu7("my_non_public_group", 0, 0, null, arrayList, CollectionsKt__CollectionsJVMKt.listOf(""), 0, 206));
            list.add(c1839780xrp);
            builder3.contactListConfig(iMContactSelectDataConfig);
            builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xm5
                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LIZJ(boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
                public void onPanelEvent(PanelEvent panelEvent) {
                    ICellInterceptorPanelEventListener.DefaultImpls.onPanelEvent(this, panelEvent);
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void onShow(BottomSheetDialog bottomSheetDialog) {
                    ICellInterceptorPanelEventListener.DefaultImpls.onShow(this, bottomSheetDialog);
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LIZ(DmtStatusView statusView) {
                    Intrinsics.checkNotNullParameter(statusView, "statusView");
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LJ(PanelEvent panelEvent) {
                    Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                    String singleId;
                    Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                    IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                    Activity activityLJ2 = C1740710vI2.LJ();
                    C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                    IMContact imContact = panelEventBeforeInterceptor.getImContact();
                    if (imContact != null) {
                        singleId = imContact.getSingleId();
                    } else {
                        singleId = null;
                    }
                    c0lkr.LIZLLL = singleId;
                    C1833860xiH c1833860xiH = params;
                    c0lkr.LJI = c1833860xiH.LIZ;
                    c0lkr.LJII = c1833860xiH.LIZIZ;
                    EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                    businessExtra.setEnterFromEnum(20);
                    c0lkr.LJIIIIZZ = businessExtra;
                    iChatRoomServiceLIZIZ.LJJLIIIJJI(activityLJ2, c0lkr.LIZ(), null);
                    return true;
                }
            });
            builder.LIZIZ(builder3.build());
            builder.LIZ.LJIIJJI = new HashMap<>();
            IMInternalProxy.get().getContactSelectPanelService().startContactSelectPanel(fragmentActivity, builder.build());
        }
    }
}
