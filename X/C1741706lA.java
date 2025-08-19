package X;

import X.C0XNL;
import X.C1741906lC;
import X.C941030aUE;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.api.SendLarkInterface;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.06lA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1741706lA extends RecyclerView.Adapter<C1741806lB> {
    public final List<C1741906lC> a;
    public final FragmentActivity b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C1741706lA(List<C1741906lC> values, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.a = values;
        this.b = fragmentActivity;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d128f, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1741806lB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        C1741806lB holder = (C1741806lB) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final C1741906lC c1741906lC = this.a.get(i);
        TextView textView = holder.a;
        StringBuilder sb = StringBuilderCache.get();
        if (c1741906lC.LIZJ) {
            str = "TOP";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(this.a.size() - i);
        textView.setText(StringBuilderCache.release(sb));
        holder.b.setText(c1741906lC.LIZ.toString());
        Uri uri = Uri.parse(c1741906lC.LIZ.getQueryParameter("url"));
        holder.c.setText(uri.getHost());
        holder.d.setText(uri.getPath());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.e, new ACListenerS41S0100000_3(c1741906lC, 31));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.g, new ACListenerS17S0200000_3(this, c1741906lC, 13));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.h, new ACListenerS17S0200000_3(this, c1741906lC, 14));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.i, new ACListenerS17S0200000_3(this, c1741906lC, 15));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.j, new View.OnClickListener() { // from class: com.bytedance.android.live.browser.debug.mock.HybridHistoryListAdapter$onBindViewHolder$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, HybridHistoryListAdapter$onBindViewHolder$5.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(HybridHistoryListAdapter$onBindViewHolder$5 hybridHistoryListAdapter$onBindViewHolder$5, View view) {
                hybridHistoryListAdapter$onBindViewHolder$5.getClass();
                final EditText editText = new EditText(view.getContext());
                AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());
                PluginProperty<String> pluginProperty = LivePluginProperties.LYNX_HISTORY_SEND_TO_USER;
                String strLIZ = pluginProperty.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getValue(...)");
                if (strLIZ.length() > 0) {
                    editText.setText(pluginProperty.LIZ());
                }
                builder.setTitle("输入邮箱前缀(yangxiaodong.06)");
                builder.setView(editText);
                builder.setNegativeButton("Cancel", (DialogInterface.OnClickListener) null);
                final C1741906lC c1741906lC2 = c1741906lC;
                builder.setPositiveButton("Ok", new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.browser.debug.mock.HybridHistoryListAdapter$onBindViewHolder$5.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialog, int i2) throws JSONException {
                        Observable<C941030aUE<Object>> observableSubscribeOn;
                        Observable<C941030aUE<Object>> observableObserveOn;
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                        if (editText.getText().toString().length() == 0) {
                            ToastUtil.centerToast("邮箱为空");
                            return;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("email", editText.getText().toString());
                        jSONObject.put("msg", c1741906lC2.LIZIZ.toString());
                        jSONObject.put("msg_title", "线上url");
                        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
                        Observable<C941030aUE<Object>> observablePostLarkMessage = ((SendLarkInterface) LiveClient.get().getService(SendLarkInterface.class)).postLarkMessage("https://cloudapi.bytedance.net/faas/services/tt41066dui1tz32x31/invoke/sendMessageToUser", requestBodyCreate);
                        if (observablePostLarkMessage != null && (observableSubscribeOn = observablePostLarkMessage.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                            observableObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS914S0100000_30(dialog, 749), 26), new AConsumerS91S0100000_3((Function1) new ALambdaS914S0100000_30(dialog, 750), 26));
                        }
                    }
                });
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShowX(builder);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + hybridHistoryListAdapter$onBindViewHolder$5.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.deb.moc.HybridHistoryListAdapter$onBindViewHolder$5", "com_bytedance_android_live_browser_debug_mock_HybridHistoryListAdapter$onBindViewHolder$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.f, new ACListenerS17S0200000_3(this, c1741906lC, 16));
    }
}
