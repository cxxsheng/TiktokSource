package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape.gallery.LandscapePhotosGalleryLayout;
import com.bytedance.ies.ugc.aweme.slides.ab.AWEPadAlbumDetailAdapt2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0dzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewOnClickListenerC1075580dzF extends RecyclerView.Adapter<AbstractC1075590dzG> implements View.OnClickListener {
    public final View a;
    public final Function0<InterfaceC1075570dzE> b;
    public final List<InterfaceC1075640dzL> c;
    public final Set<Integer> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        ((InterfaceC1075640dzL) ((ArrayList) this.c).get(i)).getType();
        return 1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLLLIL(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1075580dzF.class.getName());
            LLLLIL(this, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewOnClickListenerC1075580dzF(View rootView, Function0<? extends InterfaceC1075570dzE> listener) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = rootView;
        this.b = listener;
        this.c = new ArrayList();
        this.d = new LinkedHashSet();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1075590dzG holder = (AbstractC1075590dzG) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2((InterfaceC1075640dzL) ((ArrayList) this.c).get(i));
        holder.itemView.setTag(Integer.valueOf(i));
        this.d.add(Integer.valueOf(i));
    }

    public static void LLLLIL(ViewOnClickListenerC1075580dzF viewOnClickListenerC1075580dzF, View view) {
        int iIntValue;
        Integer num;
        String simpleName = null;
        if (view != null) {
            InterfaceC1075570dzE interfaceC1075570dzEInvoke = viewOnClickListenerC1075580dzF.b.invoke();
            if (interfaceC1075570dzEInvoke != null) {
                Object tag = view.getTag();
                if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                interfaceC1075570dzEInvoke.onItemClick(iIntValue);
            }
        } else {
            viewOnClickListenerC1075580dzF.getClass();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1075580dzF.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.flo.pag.lan.gal.LandscapePhotosGalleryLayout$ThumbnailAdapter", "com_bytedance_ies_ugc_aweme_photos_detail_flow_page_landscape_gallery_LandscapePhotosGalleryLayout$ThumbnailAdapter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            final View view = new View(parent.getContext());
            AbstractC1075590dzG abstractC1075590dzG = new AbstractC1075590dzG(view) { // from class: X.0dzH
                @Override // X.AbstractC1075590dzG
                public final void h2(InterfaceC1075640dzL item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(view);
                    Intrinsics.checkNotNullParameter(view, "itemView");
                }
            };
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) (DuxUnitExtensionKt.LJ(395 - ((int) 40.0f)) / 2);
                layoutParams.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new RecyclerView.LayoutParams((int) (DuxUnitExtensionKt.LJ(395 - ((int) 40.0f)) / 2), -1));
            }
            TimonTransmit.android_view_View_post(parent, new Runnable() { // from class: X.0dzM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                }
            });
            return abstractC1075590dzG;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d27ea, parent, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        if (AWEPadAlbumDetailAdapt2.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jp_).setAlpha(0.34f);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new LandscapePhotosGalleryLayout.ThumbnailViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
