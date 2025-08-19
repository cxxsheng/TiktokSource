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
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.vesdkpanel.PanelEntity;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public abstract class AbstractC1351605Ap<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<? extends T> a;
    public final LayoutInflater b;
    public final ACListenerS40S0100000_2 c;
    public final ViewOnLongClickListenerC1351105Ak d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends T> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final T getItem(int i) {
        if (i >= 0 && i < this.a.size()) {
            return this.a.get(i);
        }
        return null;
    }

    public final void LLLLIL(C1351705Aq simpleViewHolder) {
        T item;
        Intrinsics.checkNotNullParameter(simpleViewHolder, "simpleViewHolder");
        int adapterPosition = simpleViewHolder.getAdapterPosition();
        if (adapterPosition >= 0 && (item = getItem(adapterPosition)) != null) {
            ((HashMap) simpleViewHolder.b).put("__________", item);
            PanelEntity panelEntity = (PanelEntity) item;
            Intrinsics.checkNotNullParameter(panelEntity, "panelEntity");
            String key = panelEntity.getKey();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = simpleViewHolder.a.get(R.id.title);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(simpleViewHolder.itemView, R.id.title);
                simpleViewHolder.a.put(R.id.title, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type V of com.ss.android.ugc.aweme.property.vesdkpanel.SimpleViewHolder.getView");
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(key);
            CharSequence description = panelEntity.getDescription();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = simpleViewHolder.a.get(R.id.ehv);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(simpleViewHolder.itemView, R.id.ehv);
                simpleViewHolder.a.put(R.id.ehv, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type V of com.ss.android.ugc.aweme.property.vesdkpanel.SimpleViewHolder.getView");
            ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setText(description);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        View view;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C1351705Aq) && (view = holder.itemView) != null && view.isAttachedToWindow()) {
            C1351705Aq simpleViewHolder = (C1351705Aq) holder;
            Intrinsics.checkNotNullParameter(simpleViewHolder, "simpleViewHolder");
            LLLLIL(simpleViewHolder);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.05Ak] */
    public AbstractC1351605Ap(Context context, List<? extends T> mData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mData, "mData");
        this.a = mData;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.b = layoutInflaterFrom;
        this.c = new ACListenerS40S0100000_2(this, 4536);
        this.d = new View.OnLongClickListener(this) { // from class: X.05Ak
            public final /* synthetic */ AbstractC1351605Ap<T> a;

            {
                this.a = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1351105Ak.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC1351105Ak viewOnLongClickListenerC1351105Ak, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1351105Ak.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.ves3.SimpleRecycleAdapter$longClickListener$1", "com_ss_android_ugc_aweme_property_vesdkpanel_SimpleRecycleAdapter$longClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC1351105Ak.getClass();
                if (view.getTag() != null && (view.getTag() instanceof C1351705Aq)) {
                    Object tag = view.getTag();
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.property.vesdkpanel.SimpleViewHolder");
                    RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) tag;
                    if (viewOnLongClickListenerC1351105Ak.a.getItem(viewHolder.getPosition()) != null) {
                        RecyclerView.Adapter adapter = viewOnLongClickListenerC1351105Ak.a;
                        viewHolder.getPosition();
                        adapter.getClass();
                    }
                }
                if (Boolean.FALSE != null) {
                    return false;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d1d91, parent, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.d);
        final C1351705Aq c1351705Aq = new C1351705Aq(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(this) { // from class: X.05Ar
            public final /* synthetic */ AbstractC1351605Ap<T> a;

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LLLLIL(c1351705Aq);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                RecyclerView.Adapter adapter = this.a;
                C1351705Aq simpleViewHolder = c1351705Aq;
                adapter.getClass();
                Intrinsics.checkNotNullParameter(simpleViewHolder, "simpleViewHolder");
                simpleViewHolder.getClass();
            }

            {
                this.a = this;
            }
        });
        return c1351705Aq;
    }
}
