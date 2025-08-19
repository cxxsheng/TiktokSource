package X;

import Y.ACallableS415S0100000_28;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ab.DetailFeedPageSize;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.MusicAwemeList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0kmV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336760kmV extends AbstractC1023460cdB<Aweme, MusicAwemeList> {
    public int a;
    public long b = -1;
    public String c = "";
    public Integer d = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((MusicAwemeList) t2).getItems();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((MusicAwemeList) t2).isHasMore()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        T t2 = this.mData;
        if ((t2 == 0 || !((MusicAwemeList) t2).isHasMore()) && CollectionUtils.isEmpty(getItems())) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 2 && (objArr[1] instanceof C1338870kpu)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean deleteItem(Aweme aweme) {
        return C21629519e6.LIZIZ(getItems(), aweme, this.mNotifyListeners);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        C1338870kpu c1338870kpu = (C1338870kpu) objArr[1];
        c1338870kpu.LJII(0L);
        LJIIJJI(c1338870kpu);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.music.model.MusicAwemeList] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        if (this.mData == 0) {
            this.mData = new MusicAwemeList();
        }
        ((MusicAwemeList) this.mData).setHasMore(1);
        ((MusicAwemeList) this.mData).setItems(list);
    }

    public static void LJIILL(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            String stackTraceString = Log.getStackTraceString(new Throwable());
            if (stackTraceString.length() > 1024) {
                stackTraceString = stackTraceString.substring(0, 1024);
            }
            jSONObject.put("error_stack", stackTraceString);
            jSONObject.put("music_id", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.pre.mus103", "momuidhaspa2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TerminalMonitor.monitorCommonLog("music_id_has_space", jSONObject);
    }

    public final void LJIIJJI(C1338870kpu c1338870kpu) {
        String str = c1338870kpu.LJFF;
        this.a = c1338870kpu.LJI();
        this.b = System.currentTimeMillis();
        this.c = str;
        if (!TextUtils.isEmpty(str) && str.endsWith(" ")) {
            LJIILL(str);
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS415S0100000_28(c1338870kpu, 18), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        long cursor;
        C1338870kpu c1338870kpu = (C1338870kpu) objArr[1];
        if (isDataEmpty()) {
            cursor = 0;
        } else {
            cursor = ((MusicAwemeList) this.mData).getCursor();
        }
        c1338870kpu.LJII(Long.valueOf(cursor));
        LJIIJJI(c1338870kpu);
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        int i;
        int i2;
        if (this.b > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("fetch_duration", Long.valueOf(jCurrentTimeMillis));
            EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder2.addValuePair("music_id", this.c);
            Object obj = message.obj;
            if (obj instanceof Exception) {
                eventJsonBuilderNewBuilder2.addValuePair("error_code", (Integer) (-1));
                eventJsonBuilderNewBuilder2.addValuePair("error_msg", ((Throwable) message.obj).getMessage());
            } else if ((obj instanceof BaseResponse) && (i2 = ((BaseResponse) obj).status_code) != 0) {
                eventJsonBuilderNewBuilder2.addValuePair("error_code", Integer.valueOf(i2));
                eventJsonBuilderNewBuilder2.addValuePair("error_msg", ((BaseResponse) message.obj).status_msg);
            } else {
                i = 0;
                TerminalMonitor.monitorStatusAndDuration("request_music_detail_aweme_list_rate", i, eventJsonBuilderNewBuilder.build(), eventJsonBuilderNewBuilder2.build());
                this.b = -1L;
            }
            i = 1;
            TerminalMonitor.monitorStatusAndDuration("request_music_detail_aweme_list_rate", i, eventJsonBuilderNewBuilder.build(), eventJsonBuilderNewBuilder2.build());
            this.b = -1L;
        }
        super.handleMsg(message);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x016f, code lost:
    
        r6.add(r3);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v75, types: [T, com.ss.android.ugc.aweme.music.model.MusicAwemeList] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, com.ss.android.ugc.aweme.music.model.MusicAwemeList] */
    @Override // X.C0G80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1336760kmV.handleData(java.lang.Object):void");
    }

    public final void LJIILIIL(Integer num, Boolean bool, Integer num2, Integer num3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("music_id", this.c);
        eventMapBuilderNewBuilder.appendParam("is_initial", bool.booleanValue() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("has_load_more", num);
        eventMapBuilderNewBuilder.appendParam("current_fetch_aweme_count", ((Number) DetailFeedPageSize.LIZ.getValue()).intValue());
        eventMapBuilderNewBuilder.appendParam("current_fetch_filtered_aweme_count", num2);
        eventMapBuilderNewBuilder.appendParam("current_fetch_number", this.d);
        eventMapBuilderNewBuilder.appendParam("total_aweme_count", num3);
        eventMapBuilderNewBuilder.appendParam("from_detail_page", "music_detail");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tool_performance_music_detail_aweme_load_performance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.presenter.MusicAwemeModel", "com.ss.android.ugc.aweme.music.presenter.MusicAwemeModel", "mobMusicDetailAwemeListLoadPerformance", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "0");
    }
}
