package com.bytedance.android.gamecp.hybrid_impl.lynx.ui.gamecpHierarchyPicker;

import X.C1459105gg;
import X.C21055086o;
import X.C320210Ca8;
import Y.ACListenerS51S0100000_14;
import Y.ACListenerS74S0100000_37;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.picker.OnWheelChangedListener;
import com.bytedance.dux.picker.WheelView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxEventDetail;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GamecpPickerLynxView extends LynxUI<C1459105gg> {
    public boolean a;
    public boolean b;
    public final List<C320210Ca8> c;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public final boolean dispatchEvent(LynxEventDetail lynxEventDetail) {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamecpPickerLynxView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new ArrayList();
    }

    @LynxProp(name = MiPushMessage.KEY_TITLE)
    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView titleView = ((C1459105gg) this.mView).getTitleView();
        if (titleView != null) {
            titleView.setText(title);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1459105gg c1459105gg = new C1459105gg(context);
        TextView confirmView = c1459105gg.getConfirmView();
        if (confirmView != null) {
            confirmView.setText("确定");
        }
        TextView cancelView = c1459105gg.getCancelView();
        if (cancelView != null) {
            cancelView.setText("取消");
        }
        return c1459105gg;
    }

    public final JavaOnlyMap LIZ(JavaOnlyMap javaOnlyMap) {
        for (Map.Entry<String, Object> entry : javaOnlyMap.entrySet()) {
            if (entry.getValue() instanceof JavaOnlyMap) {
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyMap");
                JavaOnlyMap javaOnlyMap2 = (JavaOnlyMap) value;
                if (javaOnlyMap2.containsKey("__lynx_val__")) {
                    javaOnlyMap.put(entry.getKey(), javaOnlyMap2.get("__lynx_val__"));
                } else {
                    String key = entry.getKey();
                    LIZ(javaOnlyMap2);
                    javaOnlyMap.put(key, javaOnlyMap2);
                }
            } else {
                javaOnlyMap.put(entry.getKey(), entry.getValue());
            }
        }
        return javaOnlyMap;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void setEvents(Map<String, EventsListener> map) {
        TextView confirmView;
        TextView cancelView;
        super.setEvents(map);
        if (map != null) {
            this.a = map.containsKey("onCancel");
            this.b = map.containsKey("onConfirm");
            if (this.a && (cancelView = ((C1459105gg) this.mView).getCancelView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cancelView, new ACListenerS51S0100000_14(this, 1));
            }
            if (this.b && (confirmView = ((C1459105gg) this.mView).getConfirmView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(confirmView, new ACListenerS74S0100000_37(this, 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.bytedance.dux.picker.DuxPicker] */
    /* JADX WARN: Type inference failed for: r5v3 */
    @LynxProp(name = "items")
    public final void setItems(ReadableArray items) {
        ?? EmptyList;
        final List<WheelView> entries;
        WheelView wheelView;
        List<C21055086o> listLIZIZ;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(items, "items");
        C1459105gg c1459105gg = (C1459105gg) this.mView;
        ?? pickerView = 0;
        if (c1459105gg != null) {
            pickerView = c1459105gg.getPickerView();
        }
        ((ArrayList) this.c).clear();
        ArrayList<Object> arrayListAsArrayList = items.asArrayList();
        Intrinsics.checkNotNullExpressionValue(arrayListAsArrayList, "asArrayList(...)");
        Iterator<Object> it = arrayListAsArrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof JavaOnlyMap) {
                JavaOnlyMap javaOnlyMap = (JavaOnlyMap) next;
                try {
                    Gson gson = GsonHelper.get();
                    LIZ(javaOnlyMap);
                    objCreateFailure = (C320210Ca8) gson.fromJson(gson.toJson(javaOnlyMap), new TypeToken<C320210Ca8>() { // from class: X.0zPS
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.ly.ui.gam130.gam131", "tra5fma", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                    ((ArrayList) this.c).add(objCreateFailure);
                }
            }
        }
        C320210Ca8 c320210Ca8 = (C320210Ca8) CollectionsKt___CollectionsKt.getOrNull(this.c, 0);
        List<C320210Ca8> list = this.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<C320210Ca8> it2 = list.iterator();
        while (true) {
            String str = "";
            if (!it2.hasNext()) {
                break;
            }
            String strLIZJ = it2.next().LIZJ();
            if (strLIZJ != null) {
                str = strLIZJ;
            }
            arrayList.add(str);
        }
        if (c320210Ca8 != null && (listLIZIZ = c320210Ca8.LIZIZ()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            Iterator it3 = listLIZIZ.iterator();
            while (it3.hasNext()) {
                String strLIZIZ = ((C21055086o) it3.next()).LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                EmptyList.add(strLIZIZ);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (pickerView != 0 && (entries = pickerView.setEntries(arrayList, EmptyList)) != null && (wheelView = (WheelView) CollectionsKt___CollectionsKt.getOrNull(entries, 0)) != null) {
            wheelView.setOnWheelChangedListener(new OnWheelChangedListener() { // from class: X.0zPQ
                @Override // com.bytedance.dux.picker.OnWheelChangedListener
                public final void onChanged(int i, int i2) {
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v6, types: [com.bytedance.dux.picker.WheelView] */
                /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
                @Override // com.bytedance.dux.picker.OnWheelChangedListener
                public final void onStopped(int i) {
                    ?? EmptyList2;
                    ?? r0;
                    List<C21055086o> listLIZIZ2;
                    C320210Ca8 c320210Ca82 = (C320210Ca8) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.c, i);
                    if (c320210Ca82 != null && (listLIZIZ2 = c320210Ca82.LIZIZ()) != null) {
                        EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ2, 10));
                        Iterator it4 = listLIZIZ2.iterator();
                        while (it4.hasNext()) {
                            String strLIZIZ2 = ((C21055086o) it4.next()).LIZIZ();
                            if (strLIZIZ2 == null) {
                                strLIZIZ2 = "";
                            }
                            EmptyList2.add(strLIZIZ2);
                        }
                    } else {
                        EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<WheelView> list2 = entries;
                    if (list2 != null && (r0 = (WheelView) CollectionsKt___CollectionsKt.getOrNull(list2, 1)) != 0) {
                        r0.setEntries(EmptyList2);
                    }
                }
            });
        }
    }
}
