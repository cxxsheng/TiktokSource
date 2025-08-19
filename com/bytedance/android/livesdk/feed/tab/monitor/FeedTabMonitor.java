package com.bytedance.android.livesdk.feed.tab.monitor;

import android.os.SystemClock;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class FeedTabMonitor extends BaseMonitor {
    public long LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes46.dex */
    public static final class Action {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Action[] $VALUES;
        public static final Action DEFAULT;
        public static final Action TRIGGER_ACTION_BOOST;
        public static final Action TRIGGER_ACTION_BOOST_LATE;
        public static final Action TRIGGER_ACTION_ENTER_ROOM;
        public static final Action TRIGGER_ACTION_OPEN_TAB_PAGE;
        public final String action;
        public final String desc;

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }

        public final String getAction() {
            return this.action;
        }

        public final String getDesc() {
            return this.desc;
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }

        static {
            Action action = new Action("TRIGGER_ACTION_BOOST", 0, "boost", "冷启");
            TRIGGER_ACTION_BOOST = action;
            Action action2 = new Action("TRIGGER_ACTION_BOOST_LATE", 1, "boost_1min", "冷启1min");
            TRIGGER_ACTION_BOOST_LATE = action2;
            Action action3 = new Action("TRIGGER_ACTION_ENTER_ROOM", 2, "enter_room", "进房");
            TRIGGER_ACTION_ENTER_ROOM = action3;
            Action action4 = new Action("TRIGGER_ACTION_OPEN_TAB_PAGE", 3, "open_tab_page", "打开tab页面");
            TRIGGER_ACTION_OPEN_TAB_PAGE = action4;
            Action action5 = new Action("DEFAULT", 4, "default", "默认");
            DEFAULT = action5;
            Action[] actionArr = {action, action2, action3, action4, action5};
            $VALUES = actionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionArr);
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public Action(String str, int i, String str2, String str3) {
            this.action = str2;
            this.desc = str3;
        }
    }

    public final void LJIJ(Action action) throws JSONException {
        long jUptimeMillis;
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIIL(jSONObject, "status", 0);
        BaseMonitor.LJIILJJIL(jSONObject, "trigger_action", action.getAction());
        JSONObject jSONObject2 = new JSONObject();
        if (this.LIZ > 0) {
            jUptimeMillis = SystemClock.uptimeMillis() - this.LIZ;
        } else {
            jUptimeMillis = 0;
        }
        this.LIZ = 0L;
        if (jUptimeMillis > 0) {
            BaseMonitor.LJIILIIL(jSONObject2, "latency", jUptimeMillis);
        }
        LiveTracingMonitor.LIZLLL("ttlive_service_request_tab_api_all", LiveTracingMonitor.EventModule.FEED_TAB, LiveTracingMonitor.EventType.SERVER_API_CALL, jSONObject, jSONObject2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(com.bytedance.android.livesdk.feed.tab.monitor.FeedTabMonitor.Action r8, java.lang.Throwable r9) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            long r3 = r7.LIZ
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L10
            android.os.SystemClock.uptimeMillis()
        L10:
            r7.LIZ = r1
            boolean r3 = r9 instanceof com.bytedance.android.live.core.network.CustomApiServerException
            if (r3 == 0) goto La1
            r0 = r9
            com.bytedance.android.live.base.exception.ApiException r0 = (com.bytedance.android.live.base.exception.ApiException) r0
            int r2 = r0.getErrorCode()
        L1d:
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            java.lang.String r1 = "status"
            r0 = 1
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIIL(r4, r1, r0)
            java.lang.String r0 = "status_code"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIIL(r4, r0, r2)
            java.lang.String r1 = "trigger_action"
            java.lang.String r0 = r8.getAction()
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r4, r1, r0)
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            r5 = 0
            if (r3 == 0) goto L91
            r0 = r9
            com.bytedance.android.live.core.network.CustomApiServerException r0 = (com.bytedance.android.live.core.network.CustomApiServerException) r0
            java.lang.String r1 = r0.getXTtLogId()
        L45:
            if (r1 == 0) goto L52
            int r0 = r1.length()
            if (r0 == 0) goto L52
            java.lang.String r0 = "logId"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r6, r0, r1)
        L52:
            java.lang.String r0 = "error_code"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIIL(r6, r0, r2)
            boolean r0 = r9 instanceof com.bytedance.android.live.base.exception.ApiServerException
            if (r0 == 0) goto L7d
            com.bytedance.android.live.base.exception.ApiServerException r9 = (com.bytedance.android.live.base.exception.ApiServerException) r9
            java.lang.String r1 = r9.getErrorMsg()
        L61:
            if (r1 == 0) goto L6e
            int r0 = r1.length()
            if (r0 == 0) goto L6e
            java.lang.String r0 = "error_msg"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r6, r0, r1)
        L6e:
            java.lang.String r1 = "ttlive_service_request_tab_api_error"
            com.bytedance.android.live.core.monitor.LiveTracingMonitor$EventModule r2 = com.bytedance.android.live.core.monitor.LiveTracingMonitor.EventModule.FEED_TAB
            com.bytedance.android.live.core.monitor.LiveTracingMonitor$EventType r3 = com.bytedance.android.live.core.monitor.LiveTracingMonitor.EventType.SERVER_API_CALL
            com.bytedance.android.live.core.monitor.LiveTracingMonitor.LIZLLL(r1, r2, r3, r4, r5, r6)
            java.lang.String r1 = "ttlive_service_request_tab_api_all"
            com.bytedance.android.live.core.monitor.LiveTracingMonitor.LIZLLL(r1, r2, r3, r4, r5, r6)
            return
        L7d:
            boolean r0 = r9 instanceof com.bytedance.android.live.base.model.exception.NetworkErrorException
            if (r0 == 0) goto L88
            com.bytedance.android.live.base.model.exception.NetworkErrorException r9 = (com.bytedance.android.live.base.model.exception.NetworkErrorException) r9
            java.lang.String r1 = r9.getMessage()
            goto L61
        L88:
            boolean r0 = r9 instanceof java.lang.Exception
            if (r0 == 0) goto L6e
            java.lang.String r1 = r9.getMessage()
            goto L61
        L91:
            boolean r0 = r9 instanceof com.bytedance.android.live.api.exceptions.local.ResponseNoDataException
            if (r0 == 0) goto L52
            r0 = r9
            com.bytedance.android.live.api.exceptions.local.ResponseNoDataException r0 = (com.bytedance.android.live.api.exceptions.local.ResponseNoDataException) r0
            X.0nE7 r0 = r0.getResponse()
            if (r0 == 0) goto L52
            java.lang.String r1 = r0.logId
            goto L45
        La1:
            boolean r0 = r9 instanceof com.ss.android.http.legacy.client.HttpResponseException
            if (r0 == 0) goto Lae
            r0 = r9
            com.ss.android.http.legacy.client.HttpResponseException r0 = (com.ss.android.http.legacy.client.HttpResponseException) r0
            int r2 = r0.getStatusCode()
            goto L1d
        Lae:
            boolean r0 = r9 instanceof com.bytedance.android.live.base.exception.ApiException
            if (r0 == 0) goto Lbb
            r0 = r9
            com.bytedance.android.live.base.exception.ApiException r0 = (com.bytedance.android.live.base.exception.ApiException) r0
            int r2 = r0.getErrorCode()
            goto L1d
        Lbb:
            boolean r0 = r9 instanceof com.bytedance.android.live.base.model.exception.NetworkErrorException
            if (r0 == 0) goto Lc6
            r0 = r9
            com.bytedance.android.live.base.model.exception.NetworkErrorException r0 = (com.bytedance.android.live.base.model.exception.NetworkErrorException) r0
            int r2 = r0.statusCode
            goto L1d
        Lc6:
            r2 = -1
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.tab.monitor.FeedTabMonitor.LJIIZILJ(com.bytedance.android.livesdk.feed.tab.monitor.FeedTabMonitor$Action, java.lang.Throwable):void");
    }
}
