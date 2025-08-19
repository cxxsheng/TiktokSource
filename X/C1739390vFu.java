package X;

import Y.ACListenerS3S0201000_4;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.DiscoverEmoticonViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.TitleViewHolder;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vFu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739390vFu extends AbstractC1359205Dn<AbstractC1739430vFy> {
    public final InterfaceC2155408Pt a;
    public final int b;
    public final int c;
    public final List<AbstractC1739430vFy> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    public C1739390vFu(C1739060vFN clickProxy) {
        Intrinsics.checkNotNullParameter(clickProxy, "clickProxy");
        this.a = clickProxy;
        this.b = 1;
        this.c = 2;
        this.d = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (((ArrayList) this.d).get(i) instanceof C1739420vFx) {
            return this.c;
        }
        return this.b;
    }

    @Override // X.AbstractC1359205Dn
    public final void setData(List<? extends AbstractC1739430vFy> list) {
        if (list == null) {
            return;
        }
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        GridLayoutManager gridLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof WrapGridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
            final int spanCount = gridLayoutManager.getSpanCount();
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0vFv
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZ.getItemViewType(i) == this.LIZ.c) {
                        return spanCount;
                    }
                    return 1;
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == this.c) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a5d, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new TitleViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0f90, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new DiscoverEmoticonViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) {
        C1739420vFx c1739420vFx;
        C1739410vFw c1739410vFw;
        final Emoji emoji;
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String string = null;
        C1752580vbB c1752580vbBLJFF = null;
        if (holder instanceof DiscoverEmoticonViewHolder) {
            Object obj = ((ArrayList) this.d).get(i);
            if (obj instanceof C1739410vFw) {
                c1739410vFw = (C1739410vFw) obj;
            } else {
                c1739410vFw = null;
            }
            final DiscoverEmoticonViewHolder discoverEmoticonViewHolder = (DiscoverEmoticonViewHolder) holder;
            if (c1739410vFw != null) {
                emoji = c1739410vFw.LIZ;
                if (emoji != null) {
                    int i3 = discoverEmoticonViewHolder.c;
                    int width = emoji.getWidth();
                    int height = emoji.getHeight();
                    if (width != 0 && height != 0) {
                        i2 = (width * i3) / height;
                    } else {
                        i2 = i3;
                    }
                    Pair pair = new Pair(Integer.valueOf(i2), Integer.valueOf(i3));
                    ViewGroup.LayoutParams layoutParams = ((View) discoverEmoticonViewHolder.b.getValue()).getLayoutParams();
                    layoutParams.height = ((Number) pair.getSecond()).intValue();
                    layoutParams.width = ((Number) pair.getFirst()).intValue();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) discoverEmoticonViewHolder.b.getValue(), layoutParams);
                    Pair pair2 = new Pair(Integer.valueOf(emoji.getWidth()), Integer.valueOf(emoji.getHeight()));
                    if (EmojiServiceProxy.get().LJIIJ("emoji_panel")) {
                        c1752580vbBLJFF = EmojiServiceProxy.get().LJFF(new C1752590vbC("emoji_panel", String.valueOf(emoji.getEmojiType()), Boolean.FALSE, emoji.getStaticType(), false, null, false, null, null, 1008));
                    }
                    UrlModel staticUrl = emoji.getStaticUrl();
                    C555440Ljf c555440Ljf = new C555440Ljf((ImageView) discoverEmoticonViewHolder.b.getValue());
                    c555440Ljf.LIZ.setUrlModel(staticUrl);
                    c555440Ljf.LIZ.setFrescoDisplayListener(c1752580vbBLJFF);
                    c555440Ljf.LIZ.LJFF = ((Number) pair2.getFirst()).intValue();
                    int iIntValue = ((Number) pair2.getSecond()).intValue();
                    FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                    frescoLoadParams.LJI = iIntValue;
                    frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                    c555440Ljf.LIZ("emoji_panel");
                    c555440Ljf.LIZ.setAutoPlayAnimations(true);
                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                    discoverEmoticonViewHolder.a.LIZJ(emoji, i);
                }
                View itemView = discoverEmoticonViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS3S0201000_4(i, emoji, discoverEmoticonViewHolder, 14));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(discoverEmoticonViewHolder.itemView, new View.OnLongClickListener() { // from class: X.08Ps
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2155308Ps.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC2155308Ps viewOnLongClickListenerC2155308Ps, View view) {
                        boolean zLIZLLL;
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC2155308Ps.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.searchemoji.DiscoverEmoticonViewHolder$bind$3", "com_ss_android_ugc_aweme_im_business_chat_feature_searchemoji_DiscoverEmoticonViewHolder$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        if (emoji == null) {
                            zLIZLLL = true;
                        } else {
                            InterfaceC2155408Pt interfaceC2155408Pt = discoverEmoticonViewHolder.a;
                            Intrinsics.checkNotNull(view);
                            zLIZLLL = interfaceC2155408Pt.LIZLLL(i, view, emoji);
                        }
                        Boolean boolValueOf = Boolean.valueOf(zLIZLLL);
                        if (boolValueOf != null) {
                            return boolValueOf.booleanValue();
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
                return;
            }
            emoji = null;
            ((SimpleDraweeView) discoverEmoticonViewHolder.b.getValue()).setActualImageResource(R.drawable.__res_0x7f08170c);
            View itemView2 = discoverEmoticonViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView2, new ACListenerS3S0201000_4(i, emoji, discoverEmoticonViewHolder, 14));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(discoverEmoticonViewHolder.itemView, new View.OnLongClickListener() { // from class: X.08Ps
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2155308Ps.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC2155308Ps viewOnLongClickListenerC2155308Ps, View view) {
                    boolean zLIZLLL;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC2155308Ps.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.searchemoji.DiscoverEmoticonViewHolder$bind$3", "com_ss_android_ugc_aweme_im_business_chat_feature_searchemoji_DiscoverEmoticonViewHolder$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (emoji == null) {
                        zLIZLLL = true;
                    } else {
                        InterfaceC2155408Pt interfaceC2155408Pt = discoverEmoticonViewHolder.a;
                        Intrinsics.checkNotNull(view);
                        zLIZLLL = interfaceC2155408Pt.LIZLLL(i, view, emoji);
                    }
                    Boolean boolValueOf = Boolean.valueOf(zLIZLLL);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            return;
        }
        if (!(holder instanceof TitleViewHolder)) {
            return;
        }
        Object obj2 = ((ArrayList) this.d).get(i);
        if (obj2 instanceof C1739420vFx) {
            c1739420vFx = (C1739420vFx) obj2;
        } else {
            c1739420vFx = null;
        }
        TitleViewHolder titleViewHolder = (TitleViewHolder) holder;
        if (c1739420vFx != null) {
            string = c1739420vFx.LIZ;
        }
        TextView textView = (TextView) titleViewHolder.a.getValue();
        if (string == null) {
            string = titleViewHolder.itemView.getContext().getString(R.string.__res_0x7f114c3d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        textView.setText(string);
    }
}
