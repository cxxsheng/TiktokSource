package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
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
import com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn;
import com.ss.android.ugc.aweme.usercenter.internal.debug.TableRowView;
import com.ss.android.ugc.aweme.utils.RelationLog;
import defpackage.v2;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EsC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382370EsC extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<String> a;
    public final List<Object> b;
    public Function2<? super Integer, Object, Unit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getItemCount ");
        sb.append(((ArrayList) this.b).size());
        RelationLog.i("uc_debug", StringBuilderCache.release(sb));
        return ((ArrayList) this.b).size();
    }

    public C382370EsC(List<String> columns) {
        Intrinsics.checkNotNullParameter(columns, "columns");
        this.a = columns;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final TableRowView tableRowView = new TableRowView(context, null, 6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tableRowView, new ViewGroup.LayoutParams(-1, -2));
        tableRowView.LIZ(this.a);
        return new RecyclerView.ViewHolder(tableRowView) { // from class: X.0EsD
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        final AbstractC380560EpH abstractC380560EpH;
        TableRowView tableRowView;
        String strLIZ;
        String str;
        String string;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        if ((orNull instanceof AbstractC380560EpH) && (abstractC380560EpH = (AbstractC380560EpH) orNull) != null) {
            View view = holder.itemView;
            if ((view instanceof TableRowView) && (tableRowView = (TableRowView) view) != null) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tableRowView, R.id.wqe);
                if (textView != null) {
                    textView.setText(String.valueOf(i));
                }
                for (Field field : C530710Kks.LIZ(abstractC380560EpH.getClass())) {
                    EntityColumn entityColumn = (EntityColumn) field.getAnnotation(EntityColumn.class);
                    if (entityColumn != null) {
                        int iIndexOf = ((ArrayList) tableRowView.a).indexOf(entityColumn.name());
                        String str2 = "";
                        if (iIndexOf >= 0) {
                            field.setAccessible(true);
                            Object obj = field.get(abstractC380560EpH);
                            TextView textView2 = (TextView) CollectionsKt___CollectionsKt.getOrNull(tableRowView.b, iIndexOf);
                            if (textView2 != null) {
                                if (obj == null || (string = obj.toString()) == null) {
                                    string = "";
                                }
                                textView2.setText(string);
                            }
                        }
                        if (entityColumn.isEncrypted()) {
                            List<String> list = tableRowView.a;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(entityColumn.name());
                            sb.append('*');
                            int iIndexOf2 = ((ArrayList) list).indexOf(StringBuilderCache.release(sb));
                            if (iIndexOf2 >= 0) {
                                field.setAccessible(true);
                                Object obj2 = field.get(abstractC380560EpH);
                                if ((obj2 instanceof String) && (str = (String) obj2) != null) {
                                    strLIZ = C453470Hja.LIZ(str);
                                } else {
                                    strLIZ = null;
                                }
                                TextView textView3 = (TextView) CollectionsKt___CollectionsKt.getOrNull(tableRowView.b, iIndexOf2);
                                if (textView3 != null) {
                                    if (strLIZ != null) {
                                        str2 = strLIZ;
                                    }
                                    textView3.setText(str2);
                                }
                            }
                        }
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(holder.itemView, new View.OnLongClickListener() { // from class: X.052D
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, C052D.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(C052D c052d, View view2) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ2 = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",3,");
                            sb2.append(c052d.toString());
                            sb2.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ2);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.use.in.deb.RowAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_usercenter_internal_debug_RowAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    Function2<? super Integer, Object, Unit> function2 = c052d.a.c;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(i), abstractC380560EpH);
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }
}
