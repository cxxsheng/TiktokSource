package X;

import Y.ACListenerS50S0100000_13;
import Y.ACallableS7S1100000_13;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.FileReadSendStatusController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.UploadReadSendStatusUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.StrangerLabelCardViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.closeFriend.ApplyCloseFriendViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EPlatformCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.widget.EPlatformSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mfd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C578420Mfd {
    public static final Map<Class<?>, Pair<Integer, Integer>> LIZ;
    public static final Map<Integer, String> LIZIZ;
    public static final Map<Integer, AbstractC578430Mfe<?>> LIZJ;

    public static int LIZ() {
        int i = C795202wt.LIZ + 2;
        C795202wt.LIZ = i;
        return i;
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LIZIZ = linkedHashMap2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LIZJ = linkedHashMap3;
        int iLIZ = LIZ();
        int i = iLIZ + 1;
        linkedHashMap.put(C576850Md6.class, new Pair(Integer.valueOf(iLIZ), Integer.valueOf(i)));
        Integer numValueOf = Integer.valueOf(iLIZ);
        AbstractC1704780uM5<StrangerLabelCardViewHolder> abstractC1704780uM5 = new AbstractC1704780uM5<StrangerLabelCardViewHolder>() { // from class: X.0Mfc
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1c84;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9986);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new StrangerLabelCardViewHolder(itemView);
            }
        };
        abstractC1704780uM5.LIZ = true;
        linkedHashMap3.put(numValueOf, abstractC1704780uM5);
        Integer numValueOf2 = Integer.valueOf(i);
        AbstractC1704780uM5<StrangerLabelCardViewHolder> abstractC1704780uM52 = new AbstractC1704780uM5<StrangerLabelCardViewHolder>() { // from class: X.0Mfc
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1c84;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9986);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new StrangerLabelCardViewHolder(itemView);
            }
        };
        abstractC1704780uM52.LIZ = false;
        linkedHashMap3.put(numValueOf2, abstractC1704780uM52);
        linkedHashMap2.put(Integer.valueOf(iLIZ), "StrangerLabelCardData");
        linkedHashMap2.put(Integer.valueOf(i), "StrangerLabelCardData");
        int iLIZ2 = LIZ();
        int i2 = iLIZ2 + 1;
        linkedHashMap.put(C0MKW.class, new Pair(Integer.valueOf(iLIZ2), Integer.valueOf(i2)));
        Integer numValueOf3 = Integer.valueOf(iLIZ2);
        AbstractC1704780uM5<ApplyCloseFriendViewHolder> abstractC1704780uM53 = new AbstractC1704780uM5<ApplyCloseFriendViewHolder>() { // from class: X.0Mfg
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d193f;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(137);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ApplyCloseFriendViewHolder(itemView);
            }
        };
        abstractC1704780uM53.LIZ = true;
        linkedHashMap3.put(numValueOf3, abstractC1704780uM53);
        Integer numValueOf4 = Integer.valueOf(i2);
        AbstractC1704780uM5<ApplyCloseFriendViewHolder> abstractC1704780uM54 = new AbstractC1704780uM5<ApplyCloseFriendViewHolder>() { // from class: X.0Mfg
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d193f;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(137);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ApplyCloseFriendViewHolder(itemView);
            }
        };
        abstractC1704780uM54.LIZ = false;
        linkedHashMap3.put(numValueOf4, abstractC1704780uM54);
        linkedHashMap2.put(Integer.valueOf(iLIZ2), "ApplyCloseFriendData");
        linkedHashMap2.put(Integer.valueOf(i2), "ApplyCloseFriendData");
        int iLIZ3 = LIZ();
        int i3 = iLIZ3 + 1;
        linkedHashMap.put(C571050MLc.class, new Pair(Integer.valueOf(iLIZ3), Integer.valueOf(i3)));
        Integer numValueOf5 = Integer.valueOf(iLIZ3);
        AbstractC1704780uM5<C0MLX> abstractC1704780uM55 = new AbstractC1704780uM5<C0MLX>() { // from class: X.0Mff
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1950;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(70);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571050MLc>(itemView) { // from class: X.0MLX
                    public final TextView M4;
                    public final C1722340uoP N4;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        RecyclerView recyclerView = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
                        View view = this.y;
                        this.M4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view == null ? itemView : view, R.id.rm0);
                        this.N4 = new C1722340uoP(recyclerView, itemView, this.y);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        C1722340uoP c1722340uoP = this.N4;
                        if (c1722340uoP != null && this.u2) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                Intrinsics.checkNotNull(c1722340uoP);
                                contentViewContainer.LIZ(c1722340uoP);
                            }
                        } else {
                            ContentViewContainer contentViewContainer2 = this.x;
                            if (contentViewContainer2 != null) {
                                contentViewContainer2.LIZIZ(c0mysLIZ.LIZ);
                            }
                        }
                        TextView textView = this.M4;
                        if (textView != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LIZLLL));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MLd
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJFF() {
                                SingleSessionInfo singleSessionInfo;
                                SessionInfo sessionInfo = this.LJIIIIZZ;
                                IMUser fromUser = null;
                                if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null) {
                                    fromUser = singleSessionInfo.getFromUser();
                                }
                                if (IMUserExtKt.LJ(fromUser)) {
                                    return false;
                                }
                                return super.LJFF();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx splitDataEx, int i4, List payloads) {
                        EPlatformSpanInterceptNoTextView ePlatformSpanInterceptNoTextView;
                        String str;
                        final C571050MLc item = (C571050MLc) splitDataEx;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        if (item.LIZIZ != 0) {
                            super.r2(item, i4, payloads);
                            InterfaceC574540MYn interfaceC574540MYn = new InterfaceC574540MYn() { // from class: X.0MLZ
                                @Override // X.InterfaceC574540MYn
                                public final boolean LIZ(String str2) {
                                    Message message = item.LIZ;
                                    Set<Integer> set = C571090MLg.LIZ;
                                    if (message != null) {
                                        ImTask.callInBackground("IMEnterpriseMobHelper_mobClickCompanyMessage", new ACallableS7S1100000_13(message, str2, 2));
                                        return false;
                                    }
                                    return false;
                                }
                            };
                            C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                            EPlatformCardContent ePlatformCardContent = (EPlatformCardContent) item.LIZIZ;
                            try {
                                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LIZLLL);
                                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIJI);
                                TextView textView = this.M4;
                                Map<String, EPlatformCardContent.LinkItem> map = null;
                                if (textView != null) {
                                    SessionInfo sessionInfo = this.n4;
                                    if (ePlatformCardContent == null || (str = ePlatformCardContent.content) == null) {
                                        str = "";
                                    }
                                    if (ePlatformCardContent != null) {
                                        map = ePlatformCardContent.actions;
                                    }
                                    C574680MZb.LIZ(sessionInfo, textView, str, map, this.Z, item.LIZ.getMsgId(), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, interfaceC574540MYn, item.LIZ);
                                }
                                TextView textView2 = this.M4;
                                if ((textView2 instanceof EPlatformSpanInterceptNoTextView) && (ePlatformSpanInterceptNoTextView = (EPlatformSpanInterceptNoTextView) textView2) != null) {
                                    ePlatformSpanInterceptNoTextView.c = (Math.min(255, Math.max(0, (int) (255 * 0.75f))) << 24) + (iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 & ViewCompat.MEASURED_SIZE_MASK);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ent33.epl1", "bicom", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                TextView textView3 = this.M4;
                                Intrinsics.checkNotNull(textView3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.widget.EPlatformSpanInterceptNoTextView");
                                ((EPlatformSpanInterceptNoTextView) textView3).setContentArea(contentViewContainer.LIZ);
                            }
                            C571090MLg.LJII(item.LIZ);
                            ContentViewContainer contentViewContainer2 = this.x;
                            if (contentViewContainer2 != null) {
                                contentViewContainer2.LIZLLL(new View.OnClickListener() { // from class: X.04lx
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ViewEventTracker.onViewClick(view);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view);
                                        } else {
                                            OperateMonitor.onClick(view, ViewOnClickListenerC1237004lx.class.getName());
                                            LIZ(this, view);
                                        }
                                    }

                                    public static void LIZ(ViewOnClickListenerC1237004lx viewOnClickListenerC1237004lx, View view) {
                                        String simpleName;
                                        viewOnClickListenerC1237004lx.getClass();
                                        IMLog iMLog = IMLog.LIZ;
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",2,");
                                                sb.append(viewOnClickListenerC1237004lx.toString());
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
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ent33.EPlatFormViewHolder$setOnClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_enterprisePlatform_EPlatFormViewHolder$setOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                            }
                            this.V1.LJIIL(this.x);
                        }
                    }
                };
            }
        };
        abstractC1704780uM55.LIZ = true;
        linkedHashMap3.put(numValueOf5, abstractC1704780uM55);
        Integer numValueOf6 = Integer.valueOf(i3);
        AbstractC1704780uM5<C0MLX> abstractC1704780uM56 = new AbstractC1704780uM5<C0MLX>() { // from class: X.0Mff
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1950;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(70);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571050MLc>(itemView) { // from class: X.0MLX
                    public final TextView M4;
                    public final C1722340uoP N4;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        RecyclerView recyclerView = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
                        View view = this.y;
                        this.M4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view == null ? itemView : view, R.id.rm0);
                        this.N4 = new C1722340uoP(recyclerView, itemView, this.y);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        C1722340uoP c1722340uoP = this.N4;
                        if (c1722340uoP != null && this.u2) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                Intrinsics.checkNotNull(c1722340uoP);
                                contentViewContainer.LIZ(c1722340uoP);
                            }
                        } else {
                            ContentViewContainer contentViewContainer2 = this.x;
                            if (contentViewContainer2 != null) {
                                contentViewContainer2.LIZIZ(c0mysLIZ.LIZ);
                            }
                        }
                        TextView textView = this.M4;
                        if (textView != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LIZLLL));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MLd
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJFF() {
                                SingleSessionInfo singleSessionInfo;
                                SessionInfo sessionInfo = this.LJIIIIZZ;
                                IMUser fromUser = null;
                                if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null) {
                                    fromUser = singleSessionInfo.getFromUser();
                                }
                                if (IMUserExtKt.LJ(fromUser)) {
                                    return false;
                                }
                                return super.LJFF();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx splitDataEx, int i4, List payloads) {
                        EPlatformSpanInterceptNoTextView ePlatformSpanInterceptNoTextView;
                        String str;
                        final C571050MLc item = (C571050MLc) splitDataEx;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        if (item.LIZIZ != 0) {
                            super.r2(item, i4, payloads);
                            InterfaceC574540MYn interfaceC574540MYn = new InterfaceC574540MYn() { // from class: X.0MLZ
                                @Override // X.InterfaceC574540MYn
                                public final boolean LIZ(String str2) {
                                    Message message = item.LIZ;
                                    Set<Integer> set = C571090MLg.LIZ;
                                    if (message != null) {
                                        ImTask.callInBackground("IMEnterpriseMobHelper_mobClickCompanyMessage", new ACallableS7S1100000_13(message, str2, 2));
                                        return false;
                                    }
                                    return false;
                                }
                            };
                            C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                            EPlatformCardContent ePlatformCardContent = (EPlatformCardContent) item.LIZIZ;
                            try {
                                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LIZLLL);
                                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIJI);
                                TextView textView = this.M4;
                                Map<String, EPlatformCardContent.LinkItem> map = null;
                                if (textView != null) {
                                    SessionInfo sessionInfo = this.n4;
                                    if (ePlatformCardContent == null || (str = ePlatformCardContent.content) == null) {
                                        str = "";
                                    }
                                    if (ePlatformCardContent != null) {
                                        map = ePlatformCardContent.actions;
                                    }
                                    C574680MZb.LIZ(sessionInfo, textView, str, map, this.Z, item.LIZ.getMsgId(), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, interfaceC574540MYn, item.LIZ);
                                }
                                TextView textView2 = this.M4;
                                if ((textView2 instanceof EPlatformSpanInterceptNoTextView) && (ePlatformSpanInterceptNoTextView = (EPlatformSpanInterceptNoTextView) textView2) != null) {
                                    ePlatformSpanInterceptNoTextView.c = (Math.min(255, Math.max(0, (int) (255 * 0.75f))) << 24) + (iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 & ViewCompat.MEASURED_SIZE_MASK);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ent33.epl1", "bicom", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                TextView textView3 = this.M4;
                                Intrinsics.checkNotNull(textView3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.widget.EPlatformSpanInterceptNoTextView");
                                ((EPlatformSpanInterceptNoTextView) textView3).setContentArea(contentViewContainer.LIZ);
                            }
                            C571090MLg.LJII(item.LIZ);
                            ContentViewContainer contentViewContainer2 = this.x;
                            if (contentViewContainer2 != null) {
                                contentViewContainer2.LIZLLL(new View.OnClickListener() { // from class: X.04lx
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ViewEventTracker.onViewClick(view);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view);
                                        } else {
                                            OperateMonitor.onClick(view, ViewOnClickListenerC1237004lx.class.getName());
                                            LIZ(this, view);
                                        }
                                    }

                                    public static void LIZ(ViewOnClickListenerC1237004lx viewOnClickListenerC1237004lx, View view) {
                                        String simpleName;
                                        viewOnClickListenerC1237004lx.getClass();
                                        IMLog iMLog = IMLog.LIZ;
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",2,");
                                                sb.append(viewOnClickListenerC1237004lx.toString());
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
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ent33.EPlatFormViewHolder$setOnClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_enterprisePlatform_EPlatFormViewHolder$setOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                            }
                            this.V1.LJIIL(this.x);
                        }
                    }
                };
            }
        };
        abstractC1704780uM56.LIZ = false;
        linkedHashMap3.put(numValueOf6, abstractC1704780uM56);
        linkedHashMap2.put(Integer.valueOf(iLIZ3), "EPlatFormData");
        linkedHashMap2.put(Integer.valueOf(i3), "EPlatFormData");
        int iLIZ4 = LIZ();
        int i4 = iLIZ4 + 1;
        linkedHashMap.put(C576690Mcq.class, new Pair(Integer.valueOf(iLIZ4), Integer.valueOf(i4)));
        Integer numValueOf7 = Integer.valueOf(iLIZ4);
        AbstractC1704780uM5<C0MSL> abstractC1704780uM57 = new AbstractC1704780uM5<C0MSL>() { // from class: X.0Mfk
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d195a;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C576690Mcq>(itemView) { // from class: X.0MSL
                    public ImImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean H3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C571770MNw O3() {
                        return new C571770MNw(R.id.im2, false, false, 6);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        GradientDrawable gradientDrawable;
                        Drawable background;
                        super.s3();
                        this.M4 = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iyv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iyy);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.im__res_0x7f0a3b9d);
                        if (ABIMExperienceOptPart1.LJFF()) {
                            ImImageView imImageView = this.M4;
                            Drawable drawableMutate = null;
                            if (imImageView != null && (background = imImageView.getBackground()) != null) {
                                drawableMutate = background.mutate();
                            }
                            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                                gradientDrawable.setCornerRadii(new float[]{ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL()});
                                ImImageView imImageView2 = this.M4;
                                if (imImageView2 != null) {
                                    imImageView2.setBackground(gradientDrawable);
                                }
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC1702310uI6
                    public final InterfaceC2170908Vs C(Message message, C2171008Vt stateContext) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
                        return new FileReadSendStatusController(this);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.C0MT0
                    public final C0MYI LLJ(BasicViewHolder<?> vh, C2171008Vt stateContext) {
                        Intrinsics.checkNotNullParameter(vh, "vh");
                        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
                        return new UploadReadSendStatusUI(vh, stateContext);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        final boolean z;
                        Intrinsics.checkNotNullParameter(message, "message");
                        long jLIZIZ = C0L1D.LIZIZ(message);
                        if (jLIZIZ != 0 && System.currentTimeMillis() + C1745330vPU.LIZ().LIZ() > jLIZIZ) {
                            z = true;
                        } else {
                            z = false;
                        }
                        final boolean zLJFF = C0L1D.LJFF(message);
                        final Context context = this.itemView.getContext();
                        final boolean z2 = this.u2;
                        return new C575070MaE(baseContent, z, zLJFF, context, z2) { // from class: X.0MSM
                            public final /* synthetic */ boolean LJIIJ;
                            public final /* synthetic */ boolean LJIIJJI;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                if (!this.LJIIJ && !this.LJIIJJI) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                int msgStatus = this.LJIIIZ.getMsgStatus();
                                if (msgStatus != 2 && msgStatus != 5) {
                                    return false;
                                }
                                return true;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILJJIL() {
                                int msgStatus = this.LJIIIZ.getMsgStatus();
                                if (msgStatus != 0 && msgStatus != 1) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, this.LJIIIZ, baseContent, z2);
                                this.LJIIJ = z;
                                this.LJIIJJI = zLJFF;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i5, List payloads) {
                        FileContent fileContent;
                        View view;
                        View view2;
                        String name;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i5, payloads);
                        T t2 = item.LIZIZ;
                        if (t2 instanceof FileContent) {
                            fileContent = (FileContent) t2;
                        } else {
                            fileContent = null;
                        }
                        long jLIZIZ = C0L1D.LIZIZ(item.LIZ);
                        boolean zLJI = C0L1D.LJI(item.LIZ);
                        ImImageView imImageView = this.M4;
                        if (imImageView != null) {
                            imImageView.setImageResource(C0L1D.LIZJ(fileContent));
                        }
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            if (fileContent == null || (name = fileContent.getName()) == null) {
                                name = "";
                            }
                            dmtTextView.setText(name);
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setText(C0L1D.LJ(fileContent, jLIZIZ, zLJI));
                        }
                        if (zLJI) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null && (view2 = contentViewContainer.LIZ) != null) {
                                view2.setAlpha(0.6f);
                            }
                            C0MZ8 c0mz8 = this.V1;
                            ContentViewContainer contentViewContainer2 = this.x;
                            c0mz8.getClass();
                            C0MZ8.LJIILIIL(contentViewContainer2);
                        } else {
                            ContentViewContainer contentViewContainer3 = this.x;
                            if (contentViewContainer3 != null && (view = contentViewContainer3.LIZ) != null) {
                                view.setAlpha(1.0f);
                            }
                            this.V1.LJIIL(this.x);
                        }
                        ContentViewContainer contentViewContainer4 = this.x;
                        if (contentViewContainer4 != null) {
                            contentViewContainer4.LIZLLL(new ACListenerS50S0100000_13(this, 140));
                        }
                    }
                };
            }
        };
        abstractC1704780uM57.LIZ = true;
        linkedHashMap3.put(numValueOf7, abstractC1704780uM57);
        Integer numValueOf8 = Integer.valueOf(i4);
        AbstractC1704780uM5<C0MSL> abstractC1704780uM58 = new AbstractC1704780uM5<C0MSL>() { // from class: X.0Mfk
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d195a;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C576690Mcq>(itemView) { // from class: X.0MSL
                    public ImImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean H3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C571770MNw O3() {
                        return new C571770MNw(R.id.im2, false, false, 6);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        GradientDrawable gradientDrawable;
                        Drawable background;
                        super.s3();
                        this.M4 = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iyv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iyy);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.im__res_0x7f0a3b9d);
                        if (ABIMExperienceOptPart1.LJFF()) {
                            ImImageView imImageView = this.M4;
                            Drawable drawableMutate = null;
                            if (imImageView != null && (background = imImageView.getBackground()) != null) {
                                drawableMutate = background.mutate();
                            }
                            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                                gradientDrawable.setCornerRadii(new float[]{ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL()});
                                ImImageView imImageView2 = this.M4;
                                if (imImageView2 != null) {
                                    imImageView2.setBackground(gradientDrawable);
                                }
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC1702310uI6
                    public final InterfaceC2170908Vs C(Message message, C2171008Vt stateContext) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
                        return new FileReadSendStatusController(this);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.C0MT0
                    public final C0MYI LLJ(BasicViewHolder<?> vh, C2171008Vt stateContext) {
                        Intrinsics.checkNotNullParameter(vh, "vh");
                        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
                        return new UploadReadSendStatusUI(vh, stateContext);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        final boolean z;
                        Intrinsics.checkNotNullParameter(message, "message");
                        long jLIZIZ = C0L1D.LIZIZ(message);
                        if (jLIZIZ != 0 && System.currentTimeMillis() + C1745330vPU.LIZ().LIZ() > jLIZIZ) {
                            z = true;
                        } else {
                            z = false;
                        }
                        final boolean zLJFF = C0L1D.LJFF(message);
                        final Context context = this.itemView.getContext();
                        final boolean z2 = this.u2;
                        return new C575070MaE(baseContent, z, zLJFF, context, z2) { // from class: X.0MSM
                            public final /* synthetic */ boolean LJIIJ;
                            public final /* synthetic */ boolean LJIIJJI;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                if (!this.LJIIJ && !this.LJIIJJI) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                int msgStatus = this.LJIIIZ.getMsgStatus();
                                if (msgStatus != 2 && msgStatus != 5) {
                                    return false;
                                }
                                return true;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILJJIL() {
                                int msgStatus = this.LJIIIZ.getMsgStatus();
                                if (msgStatus != 0 && msgStatus != 1) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, this.LJIIIZ, baseContent, z2);
                                this.LJIIJ = z;
                                this.LJIIJJI = zLJFF;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i5, List payloads) {
                        FileContent fileContent;
                        View view;
                        View view2;
                        String name;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i5, payloads);
                        T t2 = item.LIZIZ;
                        if (t2 instanceof FileContent) {
                            fileContent = (FileContent) t2;
                        } else {
                            fileContent = null;
                        }
                        long jLIZIZ = C0L1D.LIZIZ(item.LIZ);
                        boolean zLJI = C0L1D.LJI(item.LIZ);
                        ImImageView imImageView = this.M4;
                        if (imImageView != null) {
                            imImageView.setImageResource(C0L1D.LIZJ(fileContent));
                        }
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            if (fileContent == null || (name = fileContent.getName()) == null) {
                                name = "";
                            }
                            dmtTextView.setText(name);
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setText(C0L1D.LJ(fileContent, jLIZIZ, zLJI));
                        }
                        if (zLJI) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null && (view2 = contentViewContainer.LIZ) != null) {
                                view2.setAlpha(0.6f);
                            }
                            C0MZ8 c0mz8 = this.V1;
                            ContentViewContainer contentViewContainer2 = this.x;
                            c0mz8.getClass();
                            C0MZ8.LJIILIIL(contentViewContainer2);
                        } else {
                            ContentViewContainer contentViewContainer3 = this.x;
                            if (contentViewContainer3 != null && (view = contentViewContainer3.LIZ) != null) {
                                view.setAlpha(1.0f);
                            }
                            this.V1.LJIIL(this.x);
                        }
                        ContentViewContainer contentViewContainer4 = this.x;
                        if (contentViewContainer4 != null) {
                            contentViewContainer4.LIZLLL(new ACListenerS50S0100000_13(this, 140));
                        }
                    }
                };
            }
        };
        abstractC1704780uM58.LIZ = false;
        linkedHashMap3.put(numValueOf8, abstractC1704780uM58);
        linkedHashMap2.put(Integer.valueOf(iLIZ4), "FileData");
        linkedHashMap2.put(Integer.valueOf(i4), "FileData");
        int iLIZ5 = LIZ();
        int i5 = iLIZ5 + 1;
        linkedHashMap.put(C576900MdB.class, new Pair(Integer.valueOf(iLIZ5), Integer.valueOf(i5)));
        Integer numValueOf9 = Integer.valueOf(iLIZ5);
        AbstractC1704780uM5<C2248011Cs0> abstractC1704780uM59 = new AbstractC1704780uM5<C2248011Cs0>() { // from class: X.0Mfq
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d194e;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(78);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C2248011Cs0(itemView);
            }
        };
        abstractC1704780uM59.LIZ = true;
        linkedHashMap3.put(numValueOf9, abstractC1704780uM59);
        Integer numValueOf10 = Integer.valueOf(i5);
        AbstractC1704780uM5<C2248011Cs0> abstractC1704780uM510 = new AbstractC1704780uM5<C2248011Cs0>() { // from class: X.0Mfq
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d194e;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(78);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C2248011Cs0(itemView);
            }
        };
        abstractC1704780uM510.LIZ = false;
        linkedHashMap3.put(numValueOf10, abstractC1704780uM510);
        linkedHashMap2.put(Integer.valueOf(iLIZ5), "DirectInviteData");
        linkedHashMap2.put(Integer.valueOf(i5), "DirectInviteData");
        int iLIZ6 = LIZ();
        int i6 = iLIZ6 + 1;
        linkedHashMap.put(C576890MdA.class, new Pair(Integer.valueOf(iLIZ6), Integer.valueOf(i6)));
        Integer numValueOf11 = Integer.valueOf(iLIZ6);
        AbstractC1704780uM5<C2248011Cs0> abstractC1704780uM511 = new AbstractC1704780uM5<C2248011Cs0>() { // from class: X.0Mfr
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d194e;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C2248011Cs0(itemView);
            }
        };
        abstractC1704780uM511.LIZ = true;
        linkedHashMap3.put(numValueOf11, abstractC1704780uM511);
        Integer numValueOf12 = Integer.valueOf(i6);
        AbstractC1704780uM5<C2248011Cs0> abstractC1704780uM512 = new AbstractC1704780uM5<C2248011Cs0>() { // from class: X.0Mfr
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d194e;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C2248011Cs0(itemView);
            }
        };
        abstractC1704780uM512.LIZ = false;
        linkedHashMap3.put(numValueOf12, abstractC1704780uM512);
        linkedHashMap2.put(Integer.valueOf(iLIZ6), "DirectInviteDataN");
        linkedHashMap2.put(Integer.valueOf(i6), "DirectInviteDataN");
        int iLIZ7 = LIZ();
        int i7 = iLIZ7 + 1;
        linkedHashMap.put(C0MYN.class, new Pair(Integer.valueOf(iLIZ7), Integer.valueOf(i7)));
        Integer numValueOf13 = Integer.valueOf(iLIZ7);
        AbstractC1704780uM5<C0MYK> abstractC1704780uM513 = new AbstractC1704780uM5<C0MYK>() { // from class: X.0Mg9
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d196c;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MYK(itemView);
            }
        };
        abstractC1704780uM513.LIZ = true;
        linkedHashMap3.put(numValueOf13, abstractC1704780uM513);
        Integer numValueOf14 = Integer.valueOf(i7);
        AbstractC1704780uM5<C0MYK> abstractC1704780uM514 = new AbstractC1704780uM5<C0MYK>() { // from class: X.0Mg9
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d196c;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MYK(itemView);
            }
        };
        abstractC1704780uM514.LIZ = false;
        linkedHashMap3.put(numValueOf14, abstractC1704780uM514);
        linkedHashMap2.put(Integer.valueOf(iLIZ7), "LightInteractiveReplyData");
        linkedHashMap2.put(Integer.valueOf(i7), "LightInteractiveReplyData");
        int iLIZ8 = LIZ();
        int i8 = iLIZ8 + 1;
        linkedHashMap.put(C576880Md9.class, new Pair(Integer.valueOf(iLIZ8), Integer.valueOf(i8)));
        Integer numValueOf15 = Integer.valueOf(iLIZ8);
        AbstractC1704780uM5<C571910MOk> abstractC1704780uM515 = new AbstractC1704780uM5<C571910MOk>() { // from class: X.0Mg5
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19db;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C571910MOk(itemView);
            }
        };
        abstractC1704780uM515.LIZ = true;
        linkedHashMap3.put(numValueOf15, abstractC1704780uM515);
        Integer numValueOf16 = Integer.valueOf(i8);
        AbstractC1704780uM5<C571910MOk> abstractC1704780uM516 = new AbstractC1704780uM5<C571910MOk>() { // from class: X.0Mg5
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19db;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C571910MOk(itemView);
            }
        };
        abstractC1704780uM516.LIZ = false;
        linkedHashMap3.put(numValueOf16, abstractC1704780uM516);
        linkedHashMap2.put(Integer.valueOf(iLIZ8), "SelfReplyData");
        linkedHashMap2.put(Integer.valueOf(i8), "SelfReplyData");
    }
}
