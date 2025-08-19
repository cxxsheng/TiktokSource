package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.widget.ui.ImageEditingThumbnailContainer;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SCE, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SCE extends RecyclerView.Adapter<C0SCD> {
    public List<String> a = new ArrayList(0);
    public C0SCA b;
    public C0SCF c;
    public C0SCC d;
    public Integer e;
    public final /* synthetic */ ImageEditingThumbnailContainer f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C0SCE(ImageEditingThumbnailContainer imageEditingThumbnailContainer) {
        this.f = imageEditingThumbnailContainer;
    }

    public final void LLLLIL(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Integer num = this.e;
        if (num != null) {
            int iIntValue = num.intValue();
            this.e = null;
            this.f.n = viewHolder.getAdapterPosition();
            int adapterPosition = viewHolder.getAdapterPosition();
            C0SCF c0scf = this.c;
            if (c0scf != null) {
                c0scf.LIZ(iIntValue, adapterPosition);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0288, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        final FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return new RecyclerView.ViewHolder(frameLayout) { // from class: X.0SCD
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(frameLayout);
                Intrinsics.checkNotNullParameter(frameLayout, "itemView");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C0SCD holder = (C0SCD) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.lim);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        final SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.r2f).setVisibility(8);
        if (!Intrinsics.areEqual(((ArrayList) this.a).get(i), simpleDraweeView.getTag())) {
            simpleDraweeView.setTag(((ArrayList) this.a).get(i));
            Context context = holder.itemView.getContext();
            Intrinsics.checkNotNull(context);
            int iDip2Px = (int) UIUtils.dip2Px(context, this.f.r);
            int iDip2Px2 = (int) UIUtils.dip2Px(context, this.f.r);
            if (TextUtils.isEmpty((CharSequence) ((ArrayList) this.a).get(i))) {
                simpleDraweeView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060040));
            } else {
                AVFrescoHelper.bindImage(simpleDraweeView, Uri.fromFile(new File((String) ((ArrayList) this.a).get(i))).toString(), iDip2Px, iDip2Px2);
            }
            final ImageEditingThumbnailContainer imageEditingThumbnailContainer = this.f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new View.OnClickListener() { // from class: X.0SCB
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C0SCB.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C0SCB c0scb, View view) {
                    String simpleName;
                    C0SCC c0scc = c0scb.a.d;
                    if (c0scc != null) {
                        c0scc.action();
                    }
                    imageEditingThumbnailContainer.n = holder.getLayoutPosition();
                    C0SCA c0sca = c0scb.a.b;
                    if (c0sca != null) {
                        c0sca.LIZ(simpleDraweeView, holder.getLayoutPosition());
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c0scb.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima.ima78.w.ui.ImageEditingThumbnailContainer$ImageThumbnailAdapter$onBindViewHolder$1", "com_ss_android_ugc_gamora_editor_image_imagesthumb_widget_ui_ImageEditingThumbnailContainer$ImageThumbnailAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List payloads) {
        View view;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i, payloads);
            return;
        }
        Object obj = payloads.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        if (i != ((Integer) obj).intValue() || (view = this.f.g) == null) {
            return;
        }
        View view2 = holder.itemView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view2;
        ViewParent parent = view.getParent();
        if (parent != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
        viewGroup.addView(view);
    }
}
