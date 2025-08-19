package X;

import X.C0WTH;
import X.C0XNL;
import Y.ACListenerS28S0200000_15;
import android.app.AlertDialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.oscar.filecache.extension.FileExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.ALambdaS61S1000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826790WOs extends RecyclerView.Adapter<C826800WOt> {
    public static final List<String> e = CollectionsKt__CollectionsKt.mutableListOf("com.bytedance.oscar.deps.test.IndexActivity", "com.ss.android.ugc.aweme.main.MainActivity");
    public final LayoutInflater a;
    public ArrayList<C0WG1> b;
    public C0QIO c;
    public final Context d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C826790WOs(Context context) {
        this.d = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkExpressionValueIsNotNull(layoutInflaterFrom, "LayoutInflater.from(context)");
        this.a = layoutInflaterFrom;
        this.b = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a, R.layout.__res_0x7f0d2773, viewGroup, false);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "layoutInflater.inflate(R…case_item, parent, false)");
        return new C826800WOt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C826800WOt c826800WOt = (C826800WOt) viewHolder;
        C0WG1 c0wg1 = this.b.get(i);
        Intrinsics.checkExpressionValueIsNotNull(c0wg1, "dataList[position]");
        C0WG1 c0wg12 = c0wg1;
        c826800WOt.a.setText(c0wg12.LIZ);
        if (!TextUtils.isEmpty(c0wg12.LIZJ)) {
            c826800WOt.b.setText(c0wg12.LIZJ);
        } else {
            c826800WOt.b.setText(c0wg12.LIZIZ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c826800WOt.e, new ACListenerS28S0200000_15(this, c826800WOt, 7));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c826800WOt.c, new ViewOnClickListenerC823980WDx(c0wg12));
        c826800WOt.d.setTag(R.id.c60, c0wg12.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c826800WOt.d, new View.OnClickListener() { // from class: com.bytedance.oscar.common.view.ui.case_.CaseAdapter$onBindViewHolder$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, CaseAdapter$onBindViewHolder$3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(CaseAdapter$onBindViewHolder$3 caseAdapter$onBindViewHolder$3, View view) throws JSONException {
                String text$default;
                caseAdapter$onBindViewHolder$3.getClass();
                Object tag = view.getTag(R.id.c60);
                if (tag != null) {
                    OscarCaseListActivity.c.getClass();
                    File file = (File) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(FileExtensionKt.LIZJ(C0WTH.LIZ().toFile(), false), new ALambdaS61S1000000_10((String) tag, 1)));
                    if (file != null && (text$default = FilesKt__FileReadWriteKt.readText$default(file, null, 1, null)) != null) {
                        JSONObject jSONObject = new JSONObject(text$default);
                        jSONObject.put("actions", new JSONArray(jSONObject.optString("actions")));
                        AlertDialog.Builder builder = new AlertDialog.Builder(caseAdapter$onBindViewHolder$3.a.d);
                        builder.setMessage(jSONObject.toString(4));
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + caseAdapter$onBindViewHolder$3.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.os.com.v.ui.case_.CaseAdapter$onBindViewHolder$3", "com_bytedance_oscar_common_view_ui_case__CaseAdapter$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
        });
    }
}
