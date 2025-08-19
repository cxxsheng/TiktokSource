package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.xmoji.XEmojiPageVM;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.experiment.EmojiXEmojiSetting;
import com.ss.android.ugc.aweme.emoji.experiment.IMEnableEmojiPanelUp;
import com.ss.android.ugc.aweme.emoji.model.XEmoji;
import com.ss.android.ugc.aweme.emoji.model.XEmojiRawData;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.emoji.utils.TouchAnimationUtils;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.ALambdaS308S0300000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0vGU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739750vGU extends AbstractC1739770vGW {
    public final ViewGroup LIZ;
    public final EmojiChooseParams LIZIZ;
    public final XEmojiPageVM LIZJ;

    public final C1739850vGe LIZ() {
        float f;
        EmojiColumnsHelper emojiColumnsHelper = EmojiColumnsHelper.LIZ;
        int iLJFF = EmojiColumnsHelper.LJFF(0, 0, C1740710vI2.LIZJ());
        int measuredWidth = this.LIZ.getMeasuredWidth();
        boolean z = this.LIZIZ.isLandscape;
        int iLIZLLL = EmojiColumnsHelper.LIZLLL(iLJFF, measuredWidth);
        this.LIZJ.LIZLLL = iLIZLLL;
        if (z) {
            f = 32.0f;
        } else {
            f = 16.0f;
        }
        C1739850vGe c1739850vGe = new C1739850vGe(iLIZLLL, iLJFF, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 68, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), measuredWidth);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("emojiTypeKey:");
        sb.append(this.LIZJ.LIZJ());
        sb.append(",params= ");
        sb.append(c1739850vGe);
        IMLog.i(StringBuilderCache.release(sb));
        return c1739850vGe;
    }

    public static void LIZJ(C1739750vGU c1739750vGU) {
        c1739750vGU.getClass();
        PlatformAbility.LIZIZ.getEmoji().LIZLLL(C1740710vI2.LIZJ(), "click_tab_button", false, null);
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [X.0vGQ, X.0vGY, com.ss.android.ugc.aweme.common.adapter.BaseAdapter] */
    public final View LIZIZ(ViewGroup container, boolean z) {
        boolean z2;
        C1746130vQm c1746130vQmUserFrescoImCache;
        View view;
        XEmojiRawData value;
        List<XEmoji> defaultXEmojis;
        List<XEmoji> defaultXEmojis2;
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.LIZIZ.getCallerType() == 0 && (value = C1741630vJW.LIZIZ.getValue()) != null && (defaultXEmojis = value.getDefaultXEmojis()) != null && (!defaultXEmojis.isEmpty())) {
            LinearLayout linearLayout = new LinearLayout(container.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -2));
            linearLayout.setOrientation(1);
            linearLayout.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(linearLayout.getContext()), R.layout.__res_0x7f0d0f9e, linearLayout, false));
            RecyclerView recyclerView = new RecyclerView(linearLayout.getContext());
            linearLayout.addView(recyclerView);
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ?? r10 = new C1739790vGY(context, this.LIZIZ, this.LIZJ) { // from class: X.0vGQ
                public final View.OnClickListener F;

                @Override // X.C1739790vGY
                public final int LLLLZLL() {
                    return R.layout.__res_0x7f0d0f7b;
                }

                @Override // X.C1739790vGY
                public final boolean LLLZIIL(BigEmoticonHolder holder, BaseEmoji baseEmoji) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
                    return false;
                }

                @Override // X.C1739790vGY
                public final C2259681DPv LLLZ(boolean z3) {
                    return new C2259681DPv(0, (int) UIUtils.dip2Px(this.x, 3.0f), (int) UIUtils.dip2Px(this.x, 10.0f), -1, 0, 0, 0, 0, false, 448);
                }

                @Override // X.C1739790vGY
                public final int LLLLZLLLI(int i, int i2) {
                    if (getItemViewType(i) == 5) {
                        return i2;
                    }
                    return 1;
                }

                @Override // X.C1739790vGY
                public final void LLLZI(BigEmoticonHolder holder, BaseEmoji baseEmoji) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
                    this.F.onClick(holder.itemView);
                }

                @Override // X.C1739790vGY
                public final void LLLZL(int i, RecyclerView.ViewHolder viewHolder) {
                    Collection collection = this.mItems;
                    if (collection != null && !collection.isEmpty() && viewHolder != null) {
                        if (viewHolder instanceof C849430XDu) {
                            TextView textView = ((C849430XDu) viewHolder).a;
                            if (textView != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this.F);
                                return;
                            }
                            return;
                        }
                        super.LLLZL(i, viewHolder);
                    }
                }

                @Override // X.C1739790vGY, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
                    if (i == 5) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d0f9f, viewGroup, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        return new C849430XDu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y);
                    }
                    return LLLZLL(i, viewGroup);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, params, pageVM);
                    ViewOnClickListenerC2167208Uh goGenerateAction = new View.OnClickListener() { // from class: X.08Uh
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ViewOnClickListenerC2167208Uh.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC2167208Uh viewOnClickListenerC2167208Uh, View view2) {
                            viewOnClickListenerC2167208Uh.getClass();
                            String simpleName = null;
                            PlatformAbility.LIZIZ.getEmoji().LIZLLL(C1740710vI2.LIZJ(), "click_tab_button", false, null);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC2167208Uh.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.xem.XEmojiEmptyView$generateEmptyView$1$1", "com_ss_android_ugc_aweme_emoji_xemoji_XEmojiEmptyView$generateEmptyView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                    Intrinsics.checkNotNullParameter(context, "ctx");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(pageVM, "pageVM");
                    Intrinsics.checkNotNullParameter(goGenerateAction, "goGenerateAction");
                    this.F = goGenerateAction;
                }
            };
            r10.LLILZ(recyclerView, false, true, LIZ());
            PlatformAbility.LIZIZ.getPad().executeOperationInPadMode(new ALambdaS308S0300000_34(this, (C1739710vGQ) r10, recyclerView, 1));
            ArrayList arrayList = new ArrayList();
            BaseEmoji baseEmoji = new BaseEmoji();
            baseEmoji.LJIIJ = 5;
            arrayList.add(baseEmoji);
            XEmojiRawData value2 = C1741630vJW.LIZIZ.getValue();
            if (value2 != null && (defaultXEmojis2 = value2.getDefaultXEmojis()) != null) {
                int size = defaultXEmojis2.size();
                for (int i = 0; i < size; i++) {
                    BaseEmoji baseEmoji2 = new BaseEmoji();
                    XEmoji xEmoji = defaultXEmojis2.get(i);
                    baseEmoji2.LIZJ = C1739600vGF.LIZIZ(xEmoji);
                    baseEmoji2.LIZLLL = xEmoji;
                    arrayList.add(baseEmoji2);
                }
            }
            r10.setData(arrayList);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._02i_res_0x7f0aaff6);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.v4m);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            view = linearLayout;
            if (IMEnableEmojiPanelUp.LIZ()) {
                view = linearLayout;
                if (this.LIZIZ.isIMScene()) {
                    view = linearLayout;
                    if (!this.LIZIZ.isLandscape) {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        }
                        EmoticonPanelVM emoticonPanelVM = this.LIZJ.LIZ;
                        view = linearLayout;
                        if (emoticonPanelVM != null) {
                            AbsEmoticonPage<?> absEmoticonPageLIZ = emoticonPanelVM.LIZ();
                            view = linearLayout;
                            if (absEmoticonPageLIZ != null) {
                                absEmoticonPageLIZ.LJJIIJZLJL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                view = linearLayout;
                            }
                        }
                    }
                }
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d0f6d, container, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hmw).getContext();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hmw);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 1961));
            TouchAnimationUtils.alphaAnimation(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.hmw));
            List<String> listLJFF = EmojiXEmojiSetting.LIZ().LJFF();
            if (listLJFF != null) {
                IIMInternalService.Companion.getClass();
                IIMMainProxy imMainProxy = C1844710xzm.LIZ().getImMainProxy();
                if (imMainProxy != null && (c1746130vQmUserFrescoImCache = imMainProxy.userFrescoImCache()) != null && c1746130vQmUserFrescoImCache.LIZ) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                LoadParams.Builder builder = new LoadParams.Builder((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hmy));
                String str = listLJFF.get(0);
                LoadParams loadParams = builder.LIZIZ;
                loadParams.LIZJ = str;
                loadParams.LJI = true;
                builder.LIZIZ(z2);
                C1883590z0U.LIZIZ(builder.LIZ());
                LoadParams.Builder builder2 = new LoadParams.Builder((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hmz));
                String str2 = listLJFF.get(1);
                LoadParams loadParams2 = builder2.LIZIZ;
                loadParams2.LIZJ = str2;
                loadParams2.LJI = true;
                builder2.LIZIZ(z2);
                C1883590z0U.LIZIZ(builder2.LIZ());
                LoadParams.Builder builder3 = new LoadParams.Builder((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hm0));
                String str3 = listLJFF.get(2);
                LoadParams loadParams3 = builder3.LIZIZ;
                loadParams3.LIZJ = str3;
                loadParams3.LJI = true;
                builder3.LIZIZ(z2);
                C1883590z0U.LIZIZ(builder3.LIZ());
                LoadParams.Builder builder4 = new LoadParams.Builder((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hm1));
                String str4 = listLJFF.get(3);
                LoadParams loadParams4 = builder4.LIZIZ;
                loadParams4.LIZJ = str4;
                loadParams4.LJI = true;
                builder4.LIZIZ(z2);
                C1883590z0U.LIZIZ(builder4.LIZ());
            }
            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (this.LIZIZ.getCallerType() == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hmy), new ACListenerS40S0100000_2(this, 1962));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hmz), new ACListenerS40S0100000_2(this, 1963));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hm0), new ACListenerS40S0100000_2(this, 1964));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hm1), new ACListenerS40S0100000_2(this, 1965));
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }
        if (Intrinsics.areEqual(Boolean.valueOf(z), Boolean.TRUE) && TiktokSkinHelper.isNightMode() && view != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hm3);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hm2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hl1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackgroundResource(R.drawable.__res_0x7f081c56);
            }
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary));
            }
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), R.color.__res_0x7f060198));
            }
        }
        Intrinsics.checkNotNull(view);
        return view;
    }

    public C1739750vGU(String enterFrom, ViewGroup container, EmojiChooseParams params, XEmojiPageVM pageVM) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pageVM, "pageVM");
        this.LIZ = container;
        this.LIZIZ = params;
        this.LIZJ = pageVM;
    }
}
