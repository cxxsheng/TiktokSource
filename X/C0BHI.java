package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0BHI, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BHI extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final List<Pair<String, Object>> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.b.get(i).getSecond() instanceof JSONObject) {
            return 1;
        }
        return 2;
    }

    public C0BHI(Context context, List<Pair<String, Object>> schemaInfoList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaInfoList, "schemaInfoList");
        this.a = context;
        this.b = schemaInfoList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (i == 2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2513, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(viewGroup.context)\n…v_pair, viewGroup, false)");
            return new C0BHM(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2512, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "from(viewGroup.context)\n…object, viewGroup, false)");
        return new C0BHK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final Pair<String, Object> pair = this.b.get(i);
        if (holder instanceof C0BHM) {
            C0BHM c0bhm = (C0BHM) holder;
            TextView textView = c0bhm.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(pair.getFirst());
            sb.append(" : ");
            textView.setText(StringBuilderCache.release(sb));
            c0bhm.b.setText(pair.getSecond().toString());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c0bhm.c, new View.OnLongClickListener() { // from class: X.0B7b
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC287120B7b.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC287120B7b viewOnLongClickListenerC287120B7b, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",3,");
                            sb2.append(viewOnLongClickListenerC287120B7b.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.sc.ShowSchemaAdapter$onBindViewHolder$1", "com_minigame_merge_miniapp_debug_schema_ShowSchemaAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    String str = pair.getSecond().toString();
                    Context context = this.a;
                    Intrinsics.checkNotNullParameter(str, "str");
                    Intrinsics.checkNotNullParameter(context, "context");
                    C1792680wdr.LIZ(str, context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context.getApplicationContext(), "Copied to clipboard", 1));
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            return;
        }
        if (!(holder instanceof C0BHK)) {
            return;
        }
        C0BHK c0bhk = (C0BHK) holder;
        TextView textView2 = c0bhk.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(pair.getFirst());
        sb2.append(" : ");
        textView2.setText(StringBuilderCache.release(sb2));
        Object second = pair.getSecond();
        Intrinsics.checkNotNull(second, "null cannot be cast to non-null type org.json.JSONObject");
        JSONObject jsonObject = (JSONObject) second;
        TextView textView3 = c0bhk.b;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> itKeys = jsonObject.keys();
        if (itKeys != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("\t\t");
                sb3.append(next);
                sb3.append(" : ");
                sb3.append(jsonObject.opt(next));
                sb3.append('\n');
                stringBuffer.append(StringBuilderCache.release(sb3));
            }
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        textView3.setText(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c0bhk.c, new View.OnLongClickListener() { // from class: X.0B7c
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC287130B7c.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC287130B7c viewOnLongClickListenerC287130B7c, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(System.currentTimeMillis());
                        sb4.append(",3,");
                        sb4.append(viewOnLongClickListenerC287130B7c.toString());
                        sb4.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb4.append(simpleName);
                        sb4.append(',');
                        sb4.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb4.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.sc.ShowSchemaAdapter$onBindViewHolder$2", "com_minigame_merge_miniapp_debug_schema_ShowSchemaAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                String str = pair.getSecond().toString();
                Context context = this.a;
                Intrinsics.checkNotNullParameter(str, "str");
                Intrinsics.checkNotNullParameter(context, "context");
                C1792680wdr.LIZ(str, context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context.getApplicationContext(), "Copied to clipboard", 1));
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}
