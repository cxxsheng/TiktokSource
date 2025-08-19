package X;

import Y.ACListenerS71S0100000_34;
import Y.ATListenerS640S0100000_34;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small.SmallEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small.SmallPageVM;
import com.ss.android.ugc.aweme.emoji.experiment.EmojiPanelFirstFrameMobSetting;
import com.ss.android.ugc.aweme.emoji.experiment.IMEnableEmojiPanelUp;
import com.ss.android.ugc.aweme.emoji.experiment.ImAnimateEmojiDiskOpt;
import com.ss.android.ugc.aweme.emoji.experiment.SmallEmojiAdaptiveUIOpt;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMSmallEmojiRecentUseOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS582S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0vGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739830vGc extends BaseAdapter<BaseEmoji> implements InterfaceC1740400vHX {
    public RecyclerView A;
    public C1739850vGe B;
    public C2259671DPu C;
    public WrapGridLayoutManager D;
    public final Context x;
    public final EmojiChooseParams y;
    public final SmallPageVM z;

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.mShowFooter) {
            return getBasicItemCount() + 1;
        }
        return getBasicItemCount();
    }

    @Override // X.InterfaceC1740400vHX
    public final void updateData(List<? extends BaseEmoji> showData) {
        Intrinsics.checkNotNullParameter(showData, "showData");
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((BaseEmoji) this.mItems.get(i)).LJIIJ;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (ABIMEmojiMobOpt.LIZ() && (holder instanceof SmallEmoticonHolder)) {
            SmallEmoticonHolder smallEmoticonHolder = (SmallEmoticonHolder) holder;
            this.z.LJIIIIZZ(smallEmoticonHolder.getAdapterPosition(), smallEmoticonHolder.c, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1740400vHX
    public final void LLIIJI(List<? extends BaseEmoji> showData, boolean z) {
        Intrinsics.checkNotNullParameter(showData, "showData");
        if (z) {
            setData(showData);
        } else {
            this.mItems = showData;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C1739670vGM c1739670vGM;
        GenericDraweeHierarchy hierarchy;
        int i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i != 1 && i != 3) {
            SmallPageVM smallPageVM = this.z;
            SmallEmoticonHolder smallEmoticonHolder = new SmallEmoticonHolder(smallPageVM.LIZ.LJJI.LIZ(viewGroup, R.layout.__res_0x7f0d0f7a, smallPageVM.LIZJ()), this.z);
            EmojiChooseParams params = this.y;
            Intrinsics.checkNotNullParameter(params, "params");
            RemoteImageView remoteImageViewH2 = smallEmoticonHolder.h2();
            if (remoteImageViewH2 != null && (hierarchy = remoteImageViewH2.getHierarchy()) != null) {
                if (params.lightDarkMode && TiktokSkinHelper.isNightMode()) {
                    i2 = R.color.__res_0x7f060510;
                } else {
                    i2 = R.color.__res_0x7f060d25;
                }
                hierarchy.setPlaceholderImage(i2);
            }
            C1739850vGe c1739850vGe = this.B;
            c1739670vGM = smallEmoticonHolder;
            if (c1739850vGe != null) {
                c1739670vGM = smallEmoticonHolder;
                if (c1739850vGe.LJI > 1.0f) {
                    float f = c1739850vGe.LJI;
                    View itemView = smallEmoticonHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    ViewExtensionsKt.LIZ(itemView, f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 54, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    c1739670vGM = smallEmoticonHolder;
                }
            }
        } else {
            if (viewGroup != null) {
                SmallPageVM smallPageVM2 = this.z;
                smallPageVM2.getClass();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = smallPageVM2.LIZ.LJJI.LIZJ(viewGroup, R.layout.__res_0x7f0d0f7d, "emoticon_panel_title_item");
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d0f7c, viewGroup, false);
            }
            Context context = this.x;
            EmojiChooseParams emojiChooseParams = this.y;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            c1739670vGM = new C1739670vGM(context, emojiChooseParams, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        C1740790vIA.LJ(this.z, new C1739890vGi(c1739670vGM.hashCode(), (int) (System.currentTimeMillis() - jCurrentTimeMillis)));
        return c1739670vGM;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        View view;
        ALambdaS582S0200000_4 aLambdaS582S0200000_4;
        int i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<T> list = this.mItems;
        int iHashCode = 0;
        if (list != null && !list.isEmpty() && viewHolder != null) {
            viewHolder.itemView.setVisibility(0);
            if (viewHolder instanceof C1739670vGM) {
                C1739670vGM c1739670vGM = (C1739670vGM) viewHolder;
                c1739670vGM.reset();
                int itemViewType = getItemViewType(i);
                if (itemViewType != 1) {
                    if (itemViewType != 3) {
                        c1739670vGM.itemView.setVisibility(8);
                    } else {
                        i2 = R.string.__res_0x7f112ab6;
                    }
                } else if (1 == this.y.getCallerType()) {
                    i2 = R.string.__res_0x7f112af9;
                } else {
                    i2 = R.string.__res_0x7f112ae6;
                }
                String string = this.x.getString(i2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                c1739670vGM.h2(string);
            } else if (viewHolder instanceof SmallEmoticonHolder) {
                if (this.z != null) {
                    final SmallEmoticonHolder smallEmoticonHolder = (SmallEmoticonHolder) viewHolder;
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    BaseEmoji baseEmoji = (BaseEmoji) obj;
                    Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
                    RemoteImageView remoteImageViewH2 = smallEmoticonHolder.h2();
                    if (remoteImageViewH2 != null) {
                        remoteImageViewH2.setVisibility(8);
                    }
                    smallEmoticonHolder.itemView.setVisibility(0);
                    smallEmoticonHolder.c = baseEmoji;
                    smallEmoticonHolder.d = i;
                    if (TextUtils.isEmpty(baseEmoji.getText()) && baseEmoji.LIZ <= 0 && TextUtils.isEmpty(baseEmoji.getLocalFilePath())) {
                        smallEmoticonHolder.itemView.setVisibility(8);
                    } else {
                        RemoteImageView remoteImageViewH22 = smallEmoticonHolder.h2();
                        if (remoteImageViewH22 != null) {
                            C1752580vbB c1752580vbBLIZ = null;
                            String staticType = null;
                            if (((Boolean) SmallEmojiAdaptiveUIOpt.LIZ.getValue()).booleanValue()) {
                                aLambdaS582S0200000_4 = new ALambdaS582S0200000_4(smallEmoticonHolder, remoteImageViewH22, 2);
                            } else {
                                aLambdaS582S0200000_4 = null;
                            }
                            if (((Boolean) ImAnimateEmojiDiskOpt.LIZLLL.getValue()).booleanValue()) {
                                SmallPageVM smallPageVM = smallEmoticonHolder.a;
                                String text = baseEmoji.getText();
                                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                                smallPageVM.LJIIZILJ(text);
                            }
                            ISmallEmojiAdapter iSmallEmojiAdapterLJIIJJI = EmojiViewHelper.LJIIJJI();
                            RemoteImageView remoteImageViewH23 = smallEmoticonHolder.h2();
                            if (EmojiPanelFirstFrameMobSetting.LIZ()) {
                                boolean zLIZIZ = C1752560vb9.LIZIZ("emoji_panel");
                                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                                smallEmoticonHolder.a.getClass();
                                String strLJFF = EmojiBusinessMobHelper.LJFF(1, baseEmoji, null);
                                Boolean bool = Boolean.TRUE;
                                Emoji detailEmoji = baseEmoji.getDetailEmoji();
                                if (detailEmoji != null) {
                                    staticType = detailEmoji.getStaticType();
                                }
                                c1752580vbBLIZ = C1752560vb9.LIZ(new C1752590vbC("emoji_panel", strLJFF, bool, staticType, false, Boolean.valueOf(smallEmoticonHolder.a.LJ), zLIZIZ, smallEmoticonHolder.a.LIZJ(), null, 560));
                            }
                            iSmallEmojiAdapterLJIIJJI.LIZJ(remoteImageViewH23, baseEmoji, c1752580vbBLIZ, aLambdaS582S0200000_4);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smallEmoticonHolder.itemView, new ACListenerS71S0100000_34(smallEmoticonHolder, 3));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(smallEmoticonHolder.itemView, new View.OnLongClickListener() { // from class: X.0vGd
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view2) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view2);
                            }
                            OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC1739840vGd.class.getName());
                            return LIZ(this, view2);
                        }

                        public static boolean LIZ(ViewOnLongClickListenerC1739840vGd viewOnLongClickListenerC1739840vGd, View view2) {
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",3,");
                                    sb.append(viewOnLongClickListenerC1739840vGd.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pag.small.SmallEmoticonHolder$bindClickEvent$2", "com_ss_android_ugc_aweme_emoji_emoticonpanel_page_small_SmallEmoticonHolder$bindClickEvent$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            boolean z = false;
                            if (smallEmoticonHolder.h2() != null) {
                                BaseEmoji baseEmoji2 = smallEmoticonHolder.c;
                                if (baseEmoji2 == null) {
                                    CrashlyticsWrapper.catchException(new NullPointerException("baseEmoji null"));
                                } else if (baseEmoji2.LIZ()) {
                                    SmallEmoticonHolder smallEmoticonHolder2 = smallEmoticonHolder;
                                    SmallPageVM smallPageVM2 = smallEmoticonHolder2.a;
                                    RemoteImageView remoteImageViewH24 = smallEmoticonHolder2.h2();
                                    Intrinsics.checkNotNull(remoteImageViewH24);
                                    smallPageVM2.LJIIJ(remoteImageViewH24, smallEmoticonHolder.getAdapterPosition(), baseEmoji2);
                                    z = true;
                                } else if (2 != smallEmoticonHolder.a.LIZ.LIZIZ.getCallerType()) {
                                    IMLog.LIZIZ("emojiarch2", "emojiarch2 pop small emoji");
                                    SmallEmoticonHolder smallEmoticonHolder3 = smallEmoticonHolder;
                                    SmallPageVM smallPageVM3 = smallEmoticonHolder3.a;
                                    RemoteImageView remoteImageViewH25 = smallEmoticonHolder3.h2();
                                    Intrinsics.checkNotNull(remoteImageViewH25);
                                    smallPageVM3.LJIIJ(remoteImageViewH25, smallEmoticonHolder.getAdapterPosition(), baseEmoji2);
                                    smallEmoticonHolder.j2(false);
                                    SmallEmoticonHolder smallEmoticonHolder4 = smallEmoticonHolder;
                                    smallEmoticonHolder4.e = Integer.valueOf(smallEmoticonHolder4.getAdapterPosition());
                                }
                            }
                            Boolean boolValueOf = Boolean.valueOf(z);
                            if (boolValueOf != null) {
                                return boolValueOf.booleanValue();
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(smallEmoticonHolder.itemView, new ATListenerS640S0100000_34(smallEmoticonHolder, 1));
                    View view2 = smallEmoticonHolder.itemView;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(baseEmoji.getText());
                    sb.append(", ");
                    sb.append(smallEmoticonHolder.itemView.getContext().getString(R.string.__res_0x7f11016b));
                    view2.setContentDescription(StringBuilderCache.release(sb));
                }
            } else {
                viewHolder.itemView.setVisibility(8);
            }
        }
        if (C1740790vIA.LIZ()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            SmallPageVM smallPageVM2 = this.z;
            if (viewHolder != null) {
                iHashCode = viewHolder.hashCode();
            }
            C1740790vIA.LIZLLL(iHashCode, smallPageVM2, (int) (jCurrentTimeMillis2 - jCurrentTimeMillis));
            Runnable runnable = new Runnable() { // from class: X.0vGf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView.LayoutManager layoutManager;
                    int iFindLastVisibleItemPosition;
                    int i3;
                    if (C1740790vIA.LIZ()) {
                        RecyclerView recyclerView = this.a.A;
                        if (recyclerView != null) {
                            layoutManager = recyclerView.getLayoutManager();
                        } else {
                            layoutManager = null;
                        }
                        if ((layoutManager instanceof WrapGridLayoutManager) && (iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition()) == (i3 = i)) {
                            SmallPageVM smallPageVM3 = this.a.z;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("lastPosition: ");
                            sb2.append(iFindLastVisibleItemPosition);
                            sb2.append(", position: ");
                            sb2.append(i3);
                            sb2.append(", emojiType: ");
                            Lazy lazy2 = EmojiBusinessMobHelper.LIZ;
                            smallPageVM3.getClass();
                            sb2.append(EmojiBusinessMobHelper.LJFF(1, null, null));
                            IMLog.LIZIZ("EmojiPerformanceMonitor", StringBuilderCache.release(sb2));
                            C1740790vIA.LIZIZ(smallPageVM3.LJ, smallPageVM3, i3, null);
                        }
                    }
                }
            };
            if (viewHolder != null && (view = viewHolder.itemView) != null) {
                TimonTransmit.android_view_View_post(view, runnable);
            }
        }
    }

    public C1739830vGc(Context ctx, EmojiChooseParams params, SmallPageVM pageVM) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pageVM, "pageVM");
        this.x = ctx;
        this.y = params;
        this.z = pageVM;
        this.mShowFooter = false;
    }

    @Override // X.InterfaceC1740400vHX
    public final void LLILZ(RecyclerView rv, boolean z, boolean z2, C1739850vGe pageViewParams) {
        C2259681DPv c2259681DPv;
        int iLJIILLIIL;
        int iDip2Px;
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(pageViewParams, "pageViewParams");
        if (rv.getAdapter() == this && !z2) {
            return;
        }
        this.B = pageViewParams;
        final int i = pageViewParams.LIZ;
        ViewGroup.LayoutParams layoutParams = rv.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        int iRoundToInt = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(pageViewParams.LIZJ, 0, pageViewParams.LIZLLL, 0);
        WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(this.x, i, 0);
        this.D = wrapGridLayoutManager;
        rv.setLayoutManager(wrapGridLayoutManager);
        if (z) {
            if (ABIMSmallEmojiRecentUseOpt.LIZ()) {
                iLJIILLIIL = this.z.LJIILLIIL() + 1;
            } else {
                iLJIILLIIL = 2;
            }
            if (IMEnableEmojiPanelUp.LIZ() && this.y.isIMScene() && !this.y.isLandscape) {
                iDip2Px = 0;
            } else {
                iDip2Px = (int) UIUtils.dip2Px(this.x, 16.0f);
            }
            c2259681DPv = new C2259681DPv(0, iDip2Px, 0, iLJIILLIIL, 0, 0, (int) UIUtils.dip2Px(this.x, 9.0f), (int) UIUtils.dip2Px(this.x, 9.0f), false, 256);
        } else {
            c2259681DPv = null;
        }
        RecyclerView.ItemDecoration itemDecoration = this.C;
        if (itemDecoration != null) {
            rv.removeItemDecoration(itemDecoration);
        }
        int iLIZIZ = pageViewParams.LIZIZ(this.y.isLandscape);
        int iDip2Px2 = (int) UIUtils.dip2Px(this.x, 60.0f);
        if (!IMEnableEmojiPanelUp.LIZ() || !this.y.isIMScene() || this.y.isLandscape) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        C2259671DPu c2259671DPu = new C2259671DPu(i, iLIZIZ, 0, iRoundToInt, iDip2Px2, c2259681DPv);
        this.C = c2259671DPu;
        rv.addItemDecoration(c2259671DPu);
        this.A = rv;
        rv.setAdapter(this);
        WrapGridLayoutManager wrapGridLayoutManager2 = this.D;
        if (wrapGridLayoutManager2 != null) {
            wrapGridLayoutManager2.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0vGh
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i2) {
                    C1739830vGc c1739830vGc = this.LIZ;
                    int i3 = i;
                    int itemViewType = c1739830vGc.getItemViewType(i2);
                    if (itemViewType != 1 && itemViewType != 3) {
                        return 1;
                    }
                    return i3;
                }
            });
        }
    }
}
