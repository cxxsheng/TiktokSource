package Y;

import X.C0XNL;
import X.C1781100wLB;
import X.C1781110wLC;
import X.C1781120wLD;
import X.C1781130wLE;
import X.C1781280wLT;
import X.C1781290wLU;
import X.C1781750wME;
import X.C1782000wMd;
import X.C1782010wMe;
import X.C1782170wMu;
import X.C1782200wMx;
import X.C1782230wN0;
import X.C1782890wO4;
import X.C1783220wOb;
import X.C1783230wOc;
import X.C1791470wbu;
import X.InterfaceC1791490wbw;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.se.debug.filemanager.Node;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.media.BdpMediaEntity;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.minigame.merge.miniapphost.entity.MediaEntity;
import com.ss.android.mannor.ability.feedback.IFeedbackApi;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$initMannor$6$createRetrofit$1;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ACListenerS34S0300000_35 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS34S0300000_35 aCListenerS34S0300000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS34S0300000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0300000_35.class.getName());
            LIZ$0(aCListenerS34S0300000_35, view);
        }
    }

    public static final void onClick$1(ACListenerS34S0300000_35 aCListenerS34S0300000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS34S0300000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0300000_35.class.getName());
            LIZ$1(aCListenerS34S0300000_35, view);
        }
    }

    public static final void onClick$5(ACListenerS34S0300000_35 aCListenerS34S0300000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS34S0300000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0300000_35.class.getName());
            LIZ$2(aCListenerS34S0300000_35, view);
        }
    }

    public static final void onClick$6(ACListenerS34S0300000_35 aCListenerS34S0300000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS34S0300000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S0300000_35.class.getName());
            LIZ$3(aCListenerS34S0300000_35, view);
        }
    }

    public static final void onClick$2(ACListenerS34S0300000_35 aCListenerS34S0300000_35, View view) {
        C1783230wOc params = (C1783230wOc) aCListenerS34S0300000_35.l0;
        Dialog dialog = (Dialog) aCListenerS34S0300000_35.l1;
        Function1 function1 = (Function1) aCListenerS34S0300000_35.l2;
        Intrinsics.checkNotNullParameter(params, "$params");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        C1783220wOb.LIZIZ(params, "unclose");
        C1782890wO4 c1782890wO4 = new C1782890wO4(0);
        c1782890wO4.LIZ = 1;
        c1782890wO4.LIZLLL = dialog.getContext().getResources().getString(R.string.__res_0x7f112541);
        C1783220wOb.LIZ(dialog, function1, c1782890wO4);
    }

    public static final void onClick$3(ACListenerS34S0300000_35 aCListenerS34S0300000_35, View view) {
        C1783230wOc params = (C1783230wOc) aCListenerS34S0300000_35.l0;
        Dialog dialog = (Dialog) aCListenerS34S0300000_35.l1;
        Function1 function1 = (Function1) aCListenerS34S0300000_35.l2;
        Intrinsics.checkNotNullParameter(params, "$params");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        C1783220wOb.LIZIZ(params, "unshow");
        C1782890wO4 c1782890wO4 = new C1782890wO4(0);
        c1782890wO4.LIZ = 1;
        c1782890wO4.LIZLLL = dialog.getContext().getResources().getString(R.string.__res_0x7f112542);
        C1783220wOb.LIZ(dialog, function1, c1782890wO4);
    }

    public static final void onClick$4(ACListenerS34S0300000_35 aCListenerS34S0300000_35, View view) throws JSONException {
        long jLongValue;
        IFeedbackApi iFeedbackApi;
        JsonObject jsonObject;
        C1783230wOc params = (C1783230wOc) aCListenerS34S0300000_35.l0;
        final Dialog dialog = (Dialog) aCListenerS34S0300000_35.l1;
        final Function1 function1 = (Function1) aCListenerS34S0300000_35.l2;
        Intrinsics.checkNotNullParameter(params, "$params");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        JSONObject jSONObject = new JSONObject();
        Long l = params.LIZIZ;
        if (l == null) {
            jLongValue = 0;
        } else {
            jLongValue = l.longValue();
        }
        jSONObject.put("creative_id", jLongValue);
        jSONObject.put("dislike_id", "4:3");
        jSONObject.put("dislike_name", "不感兴趣");
        String str = params.LIZ;
        if (str == null) {
            str = "";
        }
        jSONObject.put("log_extra", str);
        InterfaceC1791490wbw interfaceC1791490wbwLIZ = C1791470wbu.LIZ();
        if (interfaceC1791490wbwLIZ != null && (iFeedbackApi = (IFeedbackApi) ((BdpMannorAdServiceImpl$initMannor$6$createRetrofit$1) interfaceC1791490wbwLIZ).LIZ(IFeedbackApi.class)) != null) {
            JsonElement jsonElement = GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            if (jsonElement instanceof JsonObject) {
                jsonObject = (JsonObject) jsonElement;
            } else {
                jsonObject = null;
            }
            Call<String> callDoPostJson = iFeedbackApi.doPostJson("/api/ad/v1/dislike/", jsonObject, null, null, true);
            if (callDoPostJson != null) {
                callDoPostJson.enqueue(new Callback<String>() { // from class: X.0wOa
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<String> call, Throwable t2) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        Dialog dialog2 = dialog;
                        Function1<C1782890wO4, Unit> function12 = function1;
                        C1782890wO4 c1782890wO4 = new C1782890wO4(0);
                        c1782890wO4.LIZ = 1;
                        c1782890wO4.LIZLLL = dialog2.getContext().getResources().getString(R.string.__res_0x7f112549);
                        C1783220wOb.LIZ(dialog2, function12, c1782890wO4);
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<String> call, SsResponse<String> response) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                        Dialog dialog2 = dialog;
                        Function1<C1782890wO4, Unit> function12 = function1;
                        C1782890wO4 c1782890wO4 = new C1782890wO4(0);
                        c1782890wO4.LIZ = 1;
                        c1782890wO4.LIZLLL = dialog2.getContext().getResources().getString(R.string.__res_0x7f112549);
                        C1783220wOb.LIZ(dialog2, function12, c1782890wO4);
                    }
                });
            }
        }
    }

    public static void LIZ$0(ACListenerS34S0300000_35 aCListenerS34S0300000_35, View view) {
        String simpleName;
        Node node = ((C1781100wLB) aCListenerS34S0300000_35.l0).d.get(((C1781120wLD) aCListenerS34S0300000_35.l1).getLayoutPosition());
        int i = 0;
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentNode is ");
            sb.append(node.LIZJ());
            BdpLogger.d("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb));
        }
        if (((Node) aCListenerS34S0300000_35.l2).LIZLLL()) {
            C1781280wLT.LJFF(((C1781100wLB) aCListenerS34S0300000_35.l0).b, "empty folder");
        } else {
            int iIndexOf = ((C1781100wLB) aCListenerS34S0300000_35.l0).d.indexOf(node) + 1;
            if (!node.LJFF) {
                C1781100wLB c1781100wLB = (C1781100wLB) aCListenerS34S0300000_35.l0;
                c1781100wLB.getClass();
                if (!node.LIZLLL() && node.LIZIZ().isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("first time adding nodes: ");
                    sb2.append(node.LIZ.getName());
                    BdpLogger.i("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb2));
                    node.LIZ();
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("has already added nodes: ");
                    sb3.append(node.LIZ.getName());
                    BdpLogger.i("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb3));
                }
                if (node.LIZIZ == 0) {
                    for (Node node2 : node.LIZIZ()) {
                        if (c1781100wLB.c.invoke(node2.LIZJ()).booleanValue()) {
                            c1781100wLB.d.add(iIndexOf + i, node2);
                            i++;
                        }
                    }
                } else {
                    Iterator<Node> it = node.LIZIZ().iterator();
                    while (it.hasNext()) {
                        c1781100wLB.d.add(iIndexOf + i, it.next());
                        i++;
                    }
                }
                c1781100wLB.notifyItemRangeInserted(iIndexOf, i);
                ((C1781120wLD) aCListenerS34S0300000_35.l1).b.setRotation(90.0f);
            } else {
                C1781100wLB c1781100wLB2 = (C1781100wLB) aCListenerS34S0300000_35.l0;
                c1781100wLB2.notifyItemRangeRemoved(iIndexOf, c1781100wLB2.LLLLLIL(node));
                ((C1781120wLD) aCListenerS34S0300000_35.l1).b.setRotation(0.0f);
            }
            ((Node) aCListenerS34S0300000_35.l2).LJFF = !r1.LJFF;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(System.currentTimeMillis());
                sb4.append(",2,");
                sb4.append(aCListenerS34S0300000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.fil17.ProjectSettingFileManagerAdapter$onBindViewHolder$1$1", "com_bytedance_bdp_app_miniapp_se_debug_filemanager_ProjectSettingFileManagerAdapter$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS34S0300000_35 aCListenerS34S0300000_35, View view) {
        String simpleName;
        com.minigame.merge.miniapp.debug.filemanager.Node node = ((C1781110wLC) aCListenerS34S0300000_35.l0).d.get(((C1781130wLE) aCListenerS34S0300000_35.l1).getLayoutPosition());
        int i = 0;
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentNode is ");
            sb.append(node.LIZJ());
            BdpLogger.d("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb));
        }
        if (((com.minigame.merge.miniapp.debug.filemanager.Node) aCListenerS34S0300000_35.l2).LIZLLL()) {
            C1781290wLU.LJFF(((C1781110wLC) aCListenerS34S0300000_35.l0).b, "empty folder");
        } else {
            int iIndexOf = ((C1781110wLC) aCListenerS34S0300000_35.l0).d.indexOf(node) + 1;
            if (!node.LJFF) {
                C1781110wLC c1781110wLC = (C1781110wLC) aCListenerS34S0300000_35.l0;
                c1781110wLC.getClass();
                if (!node.LIZLLL() && node.LIZIZ().isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("first time adding nodes: ");
                    sb2.append(node.LIZ.getName());
                    BdpLogger.i("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb2));
                    node.LIZ();
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("has already added nodes: ");
                    sb3.append(node.LIZ.getName());
                    BdpLogger.i("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb3));
                }
                if (node.LIZIZ == 0) {
                    for (com.minigame.merge.miniapp.debug.filemanager.Node node2 : node.LIZIZ()) {
                        if (c1781110wLC.c.invoke(node2.LIZJ()).booleanValue()) {
                            c1781110wLC.d.add(iIndexOf + i, node2);
                            i++;
                        }
                    }
                } else {
                    Iterator<com.minigame.merge.miniapp.debug.filemanager.Node> it = node.LIZIZ().iterator();
                    while (it.hasNext()) {
                        c1781110wLC.d.add(iIndexOf + i, it.next());
                        i++;
                    }
                }
                c1781110wLC.notifyItemRangeInserted(iIndexOf, i);
                ((C1781130wLE) aCListenerS34S0300000_35.l1).b.setRotation(90.0f);
            } else {
                C1781110wLC c1781110wLC2 = (C1781110wLC) aCListenerS34S0300000_35.l0;
                c1781110wLC2.notifyItemRangeRemoved(iIndexOf, c1781110wLC2.LLLLLIL(node));
                ((C1781130wLE) aCListenerS34S0300000_35.l1).b.setRotation(0.0f);
            }
            ((com.minigame.merge.miniapp.debug.filemanager.Node) aCListenerS34S0300000_35.l2).LJFF = !r1.LJFF;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(System.currentTimeMillis());
                sb4.append(",2,");
                sb4.append(aCListenerS34S0300000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.fil17.ProjectSettingFileManagerAdapter$onBindViewHolder$1$1", "com_minigame_merge_miniapp_debug_filemanager_ProjectSettingFileManagerAdapter$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS34S0300000_35 aCListenerS34S0300000_35, View view) {
        String simpleName;
        boolean zContains = ((C1782170wMu) aCListenerS34S0300000_35.l2).c.contains((BdpMediaEntity) aCListenerS34S0300000_35.l0);
        C1782170wMu c1782170wMu = (C1782170wMu) aCListenerS34S0300000_35.l2;
        BdpMediaEntity bdpMediaEntity = (BdpMediaEntity) aCListenerS34S0300000_35.l0;
        int i = 0;
        if (c1782170wMu.c.size() >= c1782170wMu.d && !zContains) {
            ToastManager.getGlobalInstance().showToast(c1782170wMu.a, ResUtils.getString(R.string.__res_0x7f110cc0), 1500L);
        } else if (bdpMediaEntity.size > c1782170wMu.e) {
            ToastManager globalInstance = ToastManager.getGlobalInstance();
            Activity activity = c1782170wMu.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ResUtils.getString(R.string.__res_0x7f110cc1));
            sb.append(IOUtils.fileSize(c1782170wMu.e));
            globalInstance.showToast(activity, StringBuilderCache.release(sb), 1500L);
        } else {
            View view2 = ((C1782200wMx) aCListenerS34S0300000_35.l1).c;
            if (zContains) {
                i = 4;
            }
            view2.setVisibility(i);
            ((C1782200wMx) aCListenerS34S0300000_35.l1).b.setSelected(!zContains);
            if (zContains) {
                ((C1782170wMu) aCListenerS34S0300000_35.l2).c.remove((BdpMediaEntity) aCListenerS34S0300000_35.l0);
            } else {
                ((C1782170wMu) aCListenerS34S0300000_35.l2).c.add((BdpMediaEntity) aCListenerS34S0300000_35.l0);
            }
            ((C1782230wN0) ((C1782170wMu) aCListenerS34S0300000_35.l2).f).LIZ.setupBtnText();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS34S0300000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.app.med.cho3.ada.BdpMediaGridAdapter$3", "com_bytedance_bdp_appbase_media_chooser_adapter_BdpMediaGridAdapter$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS34S0300000_35 aCListenerS34S0300000_35, View view) {
        int i;
        Context context;
        int i2;
        String simpleName;
        int iLLLLIL = ((C1782000wMd) aCListenerS34S0300000_35.l2).LLLLIL((MediaEntity) aCListenerS34S0300000_35.l0);
        long size = ((C1782000wMd) aCListenerS34S0300000_35.l2).c.size();
        C1782000wMd c1782000wMd = (C1782000wMd) aCListenerS34S0300000_35.l2;
        if (size >= c1782000wMd.d && iLLLLIL < 0) {
            ToastManager globalInstance = ToastManager.getGlobalInstance();
            Context context2 = ((C1782000wMd) aCListenerS34S0300000_35.l2).b;
            globalInstance.showToast(context2, context2.getString(R.string.__res_0x7f115a2a), 0L);
        } else if (((MediaEntity) aCListenerS34S0300000_35.l0).e > c1782000wMd.e) {
            ToastManager globalInstance2 = ToastManager.getGlobalInstance();
            Context context3 = ((C1782000wMd) aCListenerS34S0300000_35.l2).b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((C1782000wMd) aCListenerS34S0300000_35.l2).b.getString(R.string.__res_0x7f115a2b));
            sb.append(IOUtils.fileSize(((C1782000wMd) aCListenerS34S0300000_35.l2).e));
            globalInstance2.showToast(context3, StringBuilderCache.release(sb), 1L);
        } else {
            View view2 = ((C1781750wME) aCListenerS34S0300000_35.l1).c;
            if (iLLLLIL >= 0) {
                i = 4;
            } else {
                i = 0;
            }
            view2.setVisibility(i);
            ImageView imageView = ((C1781750wME) aCListenerS34S0300000_35.l1).b;
            if (iLLLLIL >= 0) {
                context = ((C1782000wMd) aCListenerS34S0300000_35.l2).b;
                i2 = R.drawable.__res_0x7f0847f9;
            } else {
                context = ((C1782000wMd) aCListenerS34S0300000_35.l2).b;
                i2 = R.drawable.__res_0x7f0847f8;
            }
            imageView.setImageDrawable(com.bytedance.minigame.merge.appbase.util.ResUtils.getDrawable(context, i2));
            C1782000wMd c1782000wMd2 = (C1782000wMd) aCListenerS34S0300000_35.l2;
            MediaEntity mediaEntity = (MediaEntity) aCListenerS34S0300000_35.l0;
            int iLLLLIL2 = c1782000wMd2.LLLLIL(mediaEntity);
            if (iLLLLIL2 == -1) {
                c1782000wMd2.c.add(mediaEntity);
            } else {
                c1782000wMd2.c.remove(iLLLLIL2);
            }
            ((C1782010wMe) ((C1782000wMd) aCListenerS34S0300000_35.l2).h).LIZ.Y3();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS34S0300000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.cho3.ada.MediaGridAdapter$3", "com_minigame_merge_miniapp_chooser_adapter_MediaGridAdapter$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS34S0300000_35(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
