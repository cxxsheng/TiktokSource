package com.bytedance.android.live.room.share.jsbridge;

import X.C1483860obl;
import X.InterfaceC1484120ocB;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.share.jsbridge.UseReturnDataCallbackHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class UseReturnDataCallbackHandler extends C1483860obl {
    public static final /* synthetic */ int LIZJ = 0;
    public final InterfaceC1484120ocB LIZ;
    public SelectType LIZIZ;

    @Override // X.C1483860obl
    public final void LJI() {
        this.LIZIZ = SelectType.IM_USER_ING;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SelectType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SelectType[] $VALUES;
        public static final SelectType DIRECT;
        public static final SelectType IM_RELATION;
        public static final SelectType IM_USER_ING;
        public static final SelectType NONE;

        public static EnumEntries<SelectType> getEntries() {
            return $ENTRIES;
        }

        public static SelectType[] values() {
            return (SelectType[]) $VALUES.clone();
        }

        static {
            SelectType selectType = new SelectType("NONE", 0);
            NONE = selectType;
            SelectType selectType2 = new SelectType("IM_RELATION", 1);
            IM_RELATION = selectType2;
            SelectType selectType3 = new SelectType("IM_USER_ING", 2);
            IM_USER_ING = selectType3;
            SelectType selectType4 = new SelectType("DIRECT", 3);
            DIRECT = selectType4;
            SelectType[] selectTypeArr = {selectType, selectType2, selectType3, selectType4};
            $VALUES = selectTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(selectTypeArr);
        }

        public static SelectType valueOf(String str) {
            return (SelectType) Enum.valueOf(SelectType.class, str);
        }

        public SelectType(String str, int i) {
        }
    }

    @Override // X.C1483860obl
    public final void LJFF() {
        ALogger.d("UseReturnDataCallbackHandler", " onDialogDismiss curSelectType:" + this.LIZIZ);
        try {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "UseReturnDataCallbackHandler_onDialogDismiss");
            Result.m1866constructorimpl(Boolean.valueOf(transmitHandler.postDelayed(new Runnable() { // from class: X.0ocC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    if (this.a.LIZIZ == UseReturnDataCallbackHandler.SelectType.NONE) {
                        ALogger.d("UseReturnDataCallbackHandler", "actionFinishWithFailure user cancel dialog ");
                        this.a.LJIIIIZZ(null);
                    }
                }
            }, 200L)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.r.sha.j.use65", "odidis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C1483860obl
    public final void LJ(boolean z) {
        if (!z) {
            this.LIZIZ = SelectType.NONE;
        }
    }

    public UseReturnDataCallbackHandler(InterfaceC1484120ocB action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
        this.LIZIZ = SelectType.NONE;
    }

    @Override // X.C1483850obk, X.C14NT
    public final void LIZ(Throwable th) throws JSONException {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onFail message: ");
        String message2 = null;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        ALogger.d("UseReturnDataCallbackHandler", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("actionFinishWithFailure  ");
        if (th != null) {
            message2 = th.getMessage();
        }
        sb2.append(message2);
        ALogger.d("UseReturnDataCallbackHandler", StringBuilderCache.release(sb2));
        LJIIIIZZ(th);
    }

    public final void LJIIIIZZ(Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("button", "cancel");
        if (th != null) {
            jSONObject.put("msg", th.getMessage());
        }
        this.LIZ.LIZ(jSONObject);
    }

    @Override // X.C1483860obl, X.C1483850obk
    public final void LIZLLL(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onChannelShare channel:");
        sb.append(channel);
        ALogger.d("UseReturnDataCallbackHandler", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(channel, "chat_merge")) {
            this.LIZIZ = SelectType.IM_RELATION;
        } else {
            if (!CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"weixin", "weixin_moments", "qzone", "qq", "more", "weibo", "qr_code", "generate_image"}).contains(channel)) {
                return;
            }
            this.LIZIZ = SelectType.DIRECT;
        }
    }

    @Override // X.C1483850obk, X.C14NT
    public final void onSuccess(String str, String str2) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onSuccess platform:");
        sb.append(str);
        sb.append(" shareType:");
        sb.append(str2);
        ALogger.d("UseReturnDataCallbackHandler", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(str, "chat_merge")) {
            LJIIIZ(str, null);
        }
    }

    public final void LJIIIZ(String str, Map map) throws JSONException {
        List list;
        List list2;
        Object objFirstOrNull;
        Object objFirstOrNull2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        jSONObject.put("button", str);
        List list3 = null;
        if (map != null) {
            list = (List) ((HashMap) map).get("to_user_ids");
        } else {
            list = null;
        }
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("uid", jSONArray);
        jSONObject.put("extra_info", jSONObject2);
        if (map != null) {
            List list4 = (List) ((HashMap) map).get("im_checked");
            if (list4 != null && (objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list4)) != null) {
                jSONObject.put("im_checked", Intrinsics.areEqual(objFirstOrNull2, "true"));
            }
            List list5 = (List) ((HashMap) map).get("token_alert_checked");
            if (list5 != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list5)) != null) {
                jSONObject.put("token_alert_checked", Intrinsics.areEqual(objFirstOrNull, "true"));
            }
        }
        InterfaceC1484120ocB interfaceC1484120ocB = this.LIZ;
        if (map != null) {
            list3 = (List) ((HashMap) map).get("code");
        }
        if (list3 != null && !list3.isEmpty()) {
            Object obj = list3.get(0);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            jSONObject.put("code", Integer.parseInt((String) obj));
        }
        if (map != null && (list2 = (List) ((HashMap) map).get("qrcode_alert_platform")) != null && !list2.isEmpty()) {
            jSONObject.put("qrcode_alert_platform", list2.get(0));
        }
        interfaceC1484120ocB.LIZ(jSONObject);
    }

    @Override // X.C1483850obk, X.InterfaceC1440310nTW
    public final void LIZIZ(String str, String str2, Map<String, ? extends List<String>> map) throws JSONException {
        LJIIIZ(str, map);
    }
}
