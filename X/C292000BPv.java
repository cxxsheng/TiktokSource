package X;

import X.C0XNL;
import X.C433360GsF;
import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292000BPv extends BaseAdapter<NewMvItem> {
    public AbstractC423170Gbo x;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3302, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C291990BPu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C291990BPu c291990BPu;
        int width;
        final NewMvItem newMvItem = (NewMvItem) this.mItems.get(i);
        if ((viewHolder instanceof C291990BPu) && (c291990BPu = (C291990BPu) viewHolder) != null) {
            Intrinsics.checkNotNull(newMvItem);
            Intrinsics.checkNotNullParameter(newMvItem, "newMvItem");
            c291990BPu.i = newMvItem;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c291990BPu.itemView, new ACListenerS19S0200000_6(c291990BPu, newMvItem, 131));
            ImageView imageView = c291990BPu.e;
            if (imageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS19S0200000_6(c291990BPu, newMvItem, 132));
            }
            DmtTextView dmtTextView = c291990BPu.h;
            if (dmtTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.external.profile.viewholder.TemplateCollectHolder$bindView$3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, TemplateCollectHolder$bindView$3.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(TemplateCollectHolder$bindView$3 templateCollectHolder$bindView$3, View view) {
                        String simpleName;
                        templateCollectHolder$bindView$3.getClass();
                        Context context = c291990BPu.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C433360GsF.LIZJ(context, newMvItem, "collection_mv", CollectionType.TemplateCollectionType.getTabKeyWord(), new ALambdaS837S0100000_6(c291990BPu, 341), new ALambdaS837S0100000_6(c291990BPu, 342));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(templateCollectHolder$bindView$3.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.pr.vie.TemplateCollectHolder$bindView$3", "com_ss_android_ugc_aweme_tools_external_profile_viewholder_TemplateCollectHolder$bindView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            UrlModel cover = newMvItem.getVideo().getCover();
            if (cover != null) {
                RemoteImageView remoteImageView = c291990BPu.b;
                int height = -1;
                if (remoteImageView != null) {
                    width = remoteImageView.getWidth();
                } else {
                    width = -1;
                }
                RemoteImageView remoteImageView2 = c291990BPu.b;
                if (remoteImageView2 != null) {
                    height = remoteImageView2.getHeight();
                }
                FrescoHelper.LIZLLL(remoteImageView, cover, width, height, null);
            }
            DmtTextView dmtTextView2 = c291990BPu.c;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(newMvItem.getTemplateName());
            }
            String strH2 = C291990BPu.h2(newMvItem.getUsageCount());
            DmtTextView dmtTextView3 = c291990BPu.d;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(strH2);
            }
            View view = c291990BPu.itemView;
            Intrinsics.checkNotNull(view);
            LayoutParamExtensionsKt.LIZLLL(view, -2);
            LayoutParamExtensionsKt.LJII((int) UIUtils.dip2Px(4.0f), view);
            LayoutParamExtensionsKt.setLayoutMarginBottom(view, (int) UIUtils.dip2Px(16.0f));
            RemoteImageView remoteImageView3 = c291990BPu.b;
            if (remoteImageView3 != null) {
                ViewGroup.LayoutParams layoutParams = remoteImageView3.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = (int) UIUtils.dip2Px(56.0f);
                }
                ViewGroup.LayoutParams layoutParams2 = remoteImageView3.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = (int) UIUtils.dip2Px(56.0f);
                }
            }
            ViewGroup viewGroup = c291990BPu.f;
            if (viewGroup != null) {
                LayoutParamExtensionsKt.setLayoutMarginLeft(viewGroup, (int) UIUtils.dip2Px(12.0f));
            }
            DmtTextView dmtTextView4 = c291990BPu.c;
            if (dmtTextView4 != null) {
                LayoutParamExtensionsKt.LJFF(dmtTextView4, (int) UIUtils.dip2Px(12.0f));
            }
            DmtTextView dmtTextView5 = c291990BPu.d;
            if (dmtTextView5 != null) {
                dmtTextView5.setVisibility(8);
            }
            DmtTextView dmtTextView6 = c291990BPu.g;
            if (dmtTextView6 != null) {
                dmtTextView6.setVisibility(0);
                dmtTextView6.setText(C291990BPu.h2(newMvItem.getUsageCount()));
            }
            ImageView imageView2 = c291990BPu.e;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            DmtTextView dmtTextView7 = c291990BPu.h;
            if (dmtTextView7 != null) {
                dmtTextView7.setVisibility(0);
            }
            ProfileLargeFontModeUtil.LIZ.LIZLLL(56, c291990BPu.b);
            ImageView imageView3 = c291990BPu.e;
            if (imageView3 != null) {
                LayoutParamExtensionsKt.setLayoutWidth(imageView3, ProfileLargeFontModeUtil.LJIIZILJ(12) + ((int) UIUtils.dip2Px(16.0f)));
            }
            DmtTextView dmtTextView8 = c291990BPu.h;
            if (dmtTextView8 != null) {
                LayoutParamExtensionsKt.setLayoutWidth(dmtTextView8, ProfileLargeFontModeUtil.LJIIZILJ(68));
                LayoutParamExtensionsKt.LIZLLL(dmtTextView8, ProfileLargeFontModeUtil.LJIIZILJ(28));
            }
            c291990BPu.K1();
        }
    }
}
