package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentEntity;
import com.bytedance.dataplatform.ExperimentPanelDataManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.05Az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public abstract class AbstractC1352605Az<T> extends RecyclerView.Adapter {
    public final List<T> a;
    public final LayoutInflater b;
    public final ACListenerS40S0100000_2 c = new ACListenerS40S0100000_2(this, 4609);
    public final C052B d = new View.OnLongClickListener() { // from class: X.052B
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                return LIZ(this, view);
            }
            OperateMonitor.onLongClick(view, C052B.class.getName());
            return LIZ(this, view);
        }

        public static boolean LIZ(C052B c052b, View view) {
            String simpleName;
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",3,");
                    sb.append(c052b.toString());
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
                CatcherTrace.reportThrowable(e, "c.b.dataplatform.pa.SimpleRecycleAdapter$3", "com_bytedance_dataplatform_panel_SimpleRecycleAdapter$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
            }
            c052b.getClass();
            if (view.getTag() != null && (view.getTag() instanceof C1352505Ay)) {
                RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) view.getTag();
                c052b.a.getItem(viewHolder.getPosition());
                viewHolder.getPosition();
            }
            if (Boolean.FALSE != null) {
                return false;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    };

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<T> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final T getItem(int i) {
        if (i >= 0 && i < this.a.size()) {
            return this.a.get(i);
        }
        return null;
    }

    public final void LLLLIL(C1352505Ay c1352505Ay) {
        int adapterPosition = c1352505Ay.getAdapterPosition();
        if (adapterPosition < 0) {
            return;
        }
        T item = getItem(adapterPosition);
        ((HashMap) c1352505Ay.b).put("__________", item);
        ExperimentEntity experimentEntity = (ExperimentEntity) item;
        String key = experimentEntity.getKey();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = c1352505Ay.a.get(R.id.title);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1352505Ay.itemView, R.id.title);
            c1352505Ay.a.put(R.id.title, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(key);
        CharSequence description = ExperimentPanelDataManager.getInstance().getDescription(experimentEntity);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = c1352505Ay.a.get(R.id.ehv);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1352505Ay.itemView, R.id.ehv);
            c1352505Ay.a.put(R.id.ehv, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setText(description);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.052B] */
    public AbstractC1352605Az(Context context, List<T> list) {
        this.a = list;
        this.b = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        View view;
        if ((viewHolder instanceof C1352505Ay) && (view = viewHolder.itemView) != null && view.isAttachedToWindow()) {
            LLLLIL((C1352505Ay) viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d00bd, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.d);
        final C1352505Ay c1352505Ay = new C1352505Ay(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.05B0
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                this.b.LLLLIL(c1352505Ay);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                AbstractC1352605Az abstractC1352605Az = this.b;
                C1352505Ay c1352505Ay2 = c1352505Ay;
                abstractC1352605Az.getClass();
                c1352505Ay2.getClass();
            }
        });
        return c1352505Ay;
    }
}
