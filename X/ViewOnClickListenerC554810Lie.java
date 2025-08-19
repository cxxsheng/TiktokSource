package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.slides.SlidesPhotosLoader;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.ImageUrlStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC554810Lie extends RecyclerView.Adapter<C554820Lif> implements View.OnClickListener {
    public Function1<? super Integer, Bitmap> b;
    public final List<ImageUrlStruct> a = new ArrayList();
    public final Set<Integer> c = new LinkedHashSet();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLLLIL(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC554810Lie.class.getName());
            LLLLIL(this, view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d106f, parent, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C554820Lif(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public static void LLLLIL(ViewOnClickListenerC554810Lie viewOnClickListenerC554810Lie, View view) {
        String simpleName;
        viewOnClickListenerC554810Lie.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC554810Lie.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con7.pro35.ui.gal.GalleryLayout$ThumbnailAdapter", "com_ss_android_ugc_aweme_control_progressbar_ui_gallery_GalleryLayout$ThumbnailAdapter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Bitmap bitmapInvoke;
        C554820Lif holder = (C554820Lif) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ImageUrlStruct imageUrlStruct = (ImageUrlStruct) ((ArrayList) this.a).get(i);
        Function1<? super Integer, Bitmap> function1 = this.b;
        if (function1 != null && (bitmapInvoke = function1.invoke(Integer.valueOf(i))) != null) {
            holder.a.setRadius(4.0f);
            float f = 0;
            holder.a.setPadding((int) FunctoolsKt.LIZJ(f), (int) FunctoolsKt.LIZJ(f), (int) FunctoolsKt.LIZJ(f), (int) FunctoolsKt.LIZJ(f));
            holder.a.setImageBitmap(bitmapInvoke);
        } else {
            holder.a.setRadius(0.0f);
            float f2 = 2;
            holder.a.setPadding((int) FunctoolsKt.LIZJ(f2), (int) FunctoolsKt.LIZJ(f2), (int) FunctoolsKt.LIZJ(f2), (int) FunctoolsKt.LIZJ(f2));
            C1225960htn<String> c1225960htn = SlidesPhotosLoader.LIZ;
            Context context = holder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SlidesPhotosLoader.LIZJ(context, imageUrlStruct, holder.a, AFLambdaS379S0000000_21.get$arr$(13));
        }
        holder.itemView.setTag(Integer.valueOf(i));
        this.c.add(Integer.valueOf(i));
    }
}
