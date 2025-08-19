package X;

import android.content.Context;
import android.view.MotionEvent;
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
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.052O, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C052O extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<String> a = CollectionsKt__CollectionsKt.emptyList();
    public final List<C374520EfX> b = new ArrayList();
    public Function2<? super Integer, ? super C374520EfX, Unit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.03zX, X.03zY, android.view.View] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final ?? r3 = new AbstractC1066403zX(context) { // from class: X.03zY
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC1066403zX, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.localize.deb.v.LocalizeTableRowView", "com_ss_android_ugc_aweme_localize_debug_view_LocalizeTableRowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, new ViewGroup.LayoutParams(-1, -2));
        r3.LIZ(this.a);
        return new RecyclerView.ViewHolder(r3) { // from class: X.052P
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) {
        AbstractC1066403zX abstractC1066403zX;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final C374520EfX c374520EfX = (C374520EfX) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        if (c374520EfX == null) {
            return;
        }
        View view = holder.itemView;
        if ((view instanceof C1066503zY) && (abstractC1066403zX = (AbstractC1066403zX) view) != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1066403zX, R.id.wqe);
            if (textView != null) {
                textView.setText(String.valueOf(i));
            }
            int i2 = 0;
            for (Object obj : abstractC1066403zX.getColumnKeyList()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                TextView textView2 = (TextView) CollectionsKt___CollectionsKt.getOrNull(abstractC1066403zX.getTvList(), i2);
                if (textView2 != null) {
                    textView2.setText(c374520EfX.LIZIZ.get(obj));
                }
                i2 = i3;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(holder.itemView, new View.OnLongClickListener() { // from class: X.052C
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view2);
                }
                OperateMonitor.onLongClick(view2, C052C.class.getName());
                return LIZ(this, view2);
            }

            public static boolean LIZ(C052C c052c, View view2) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c052c.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.localize.deb.v.LocalizeRowAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_localize_debug_view_LocalizeRowAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Function2<? super Integer, ? super C374520EfX, Unit> function2 = c052c.a.c;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(i), c374520EfX);
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}
