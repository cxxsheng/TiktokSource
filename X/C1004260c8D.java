package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedAppLogParams;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0c8D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004260c8D extends BaseListPresenter<C1008740cFR> {
    public boolean a;
    public C0Z31 b;
    public boolean c;
    public boolean d;
    public String e;
    public String f = "";
    public final C20060513Ui g = new C20060513Ui();

    public final void LJJJJZI() {
        if (this.a) {
            this.a = false;
            ((C1008740cFR) this.mModel).b = false;
        }
        EventBusWrapper.post(new C20222813xn());
        EventBusWrapper.post(new C20222813xn("CHANNELS"));
        EventBusWrapper.post(new C20222813xn("FAMILIAR"));
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ
    public final void showLoading() {
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType != 2) {
                    if (listQueryType != 4) {
                        if (listQueryType != 8) {
                            return;
                        }
                    } else {
                        ((C0XH9) this.mView).showLoadMoreLoading();
                        return;
                    }
                } else {
                    ((C0XH9) this.mView).showLoadLatestLoading();
                    return;
                }
            }
            ((C0XH9) this.mView).showLoading();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0G80] */
    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        boolean z;
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        FrameTabReporter.LJIILIIL(this.e);
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJIIIZ("feed_parse_to_ui") && !c1259950imc.LJIIJ("feed_parse_to_ui")) {
            c1259950imc.LJI("feed_parse_to_ui", true);
        }
        if (!c1259950imc.LJIIIZ("feed_ui_duration")) {
            c1259950imc.LIZLLL("feed_ui_duration", true);
        }
        c1259950imc.LJI("cold_boot_start_to_feed_ui", false);
        C20060513Ui c20060513Ui = this.g;
        if (c20060513Ui != null) {
            String requestMethod = this.f;
            FeedAppLogParams feedAppLogParams = new FeedAppLogParams((FeedItemList) getModel().getData(), ((C1008740cFR) getModel()).d, ((AbstractC1023460cdB) getModel()).getItems());
            Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
            c20060513Ui.LIZ(1, requestMethod, feedAppLogParams, null);
        }
        LJJJJZI();
        C0Z31 c0z31 = this.b;
        if (c0z31 != null) {
            if (this.c && !this.d) {
                z = false;
            } else {
                z = true;
            }
            c0z31.Sn(z);
        }
        this.c = false;
        this.d = false;
        super.onSuccess();
        if (c1259950imc.LJIIIZ("feed_ui_duration") && !c1259950imc.LJIIJ("feed_ui_duration")) {
            c1259950imc.LJI("feed_ui_duration", true);
        }
        if (!c1259950imc.LJIIIZ("feed_ui_to_video")) {
            c1259950imc.LIZLLL("feed_ui_to_video", true);
        }
        c1259950imc.LIZLLL("feed_ui_to_texture_available", false);
        if (this.mModel != 0 && this.mView != 0) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0c83
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String strLJIIJJI;
                    String strLJIIJJI2;
                    String imprId;
                    C1004260c8D c1004260c8D = this.a;
                    T t2 = c1004260c8D.mModel;
                    if (t2 != 0) {
                        FeedItemList feedItemList = ((C1008740cFR) t2).d;
                        c1004260c8D.getClass();
                        if (feedItemList != null && !CollectionUtils.isEmpty(feedItemList.getItems())) {
                            int i = 0;
                            int i2 = 0;
                            for (Aweme aweme : feedItemList.getItems()) {
                                if (aweme.isLive()) {
                                    i++;
                                } else if (aweme.getVideo() != null) {
                                    i2++;
                                }
                            }
                            if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
                                strLJIIJJI2 = C1006140cBF.LIZJ();
                            } else {
                                strLJIIJJI2 = C1006140cBF.LJIIJJI();
                            }
                            LogPbBean logPb = feedItemList.getLogPb();
                            if (logPb != null) {
                                imprId = logPb.getImprId();
                            } else {
                                imprId = "";
                            }
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("type", LiveAudienceAvatarConfig.DEFAULT);
                                jSONObject.put("video_count", i2);
                                jSONObject.put("live_count", i);
                                jSONObject.put("request_id", imprId);
                                jSONObject.put("city_code", strLJIIJJI2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.dat.liv171", "msu", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            ApmAgent.monitorEvent("nearby_feed_abnormal_monitor", new JSONObject(), jSONObject, new JSONObject());
                            return;
                        }
                        if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
                            strLJIIJJI = C1006140cBF.LIZJ();
                        } else {
                            strLJIIJJI = C1006140cBF.LJIIJJI();
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("type", "server_empty");
                            jSONObject2.put(MiPushCommandMessage.KEY_REASON, "server_empty");
                            jSONObject2.put("city_code", strLJIIJJI);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xt.new10.dat.liv171", "memp", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        ApmAgent.monitorEvent("nearby_feed_abnormal_monitor", null, null, jSONObject2);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.InterfaceC1023640cdT
    public final boolean onItemInsertedNew(C21012084x c21012084x) {
        InterfaceC1023630cdS interfaceC1023630cdS = this.mItemDeletedView;
        if (interfaceC1023630cdS != null) {
            return interfaceC1023630cdS.onItemInsertedNew(c21012084x);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(final Exception exc) {
        String string;
        boolean z;
        if (exc != null) {
            CrashlyticsWrapper.logException(new RuntimeException("feed fetch fail", exc));
        } else {
            CrashlyticsWrapper.log(6, "LiveSubMultiTabFeedPresenter", "feed fetch fail,don't know why!");
        }
        C20060513Ui c20060513Ui = this.g;
        if (c20060513Ui != null) {
            c20060513Ui.LIZ(0, this.f, null, exc);
        }
        if (exc != null) {
            string = exc.toString();
        } else {
            string = "";
        }
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        FrameTabReporter.LJIIJJI(this.e, string);
        LJJJJZI();
        C0Z31 c0z31 = this.b;
        if (c0z31 != null) {
            if (this.c && !this.d) {
                z = false;
            } else {
                z = true;
            }
            c0z31.Sn(z);
        }
        this.c = false;
        this.d = false;
        super.onFailed(exc);
        Lego lego = Lego.INSTANCE;
        lego.firstRenderWithTimeout();
        lego.bootFinish();
        ThreadPoolHelper.getIOExecutor().execute(new Runnable(exc) { // from class: X.0c84
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strLJIIJJI;
                this.a.getClass();
                if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
                    strLJIIJJI = C1006140cBF.LIZJ();
                } else {
                    strLJIIJJI = C1006140cBF.LJIIJJI();
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", "server_empty");
                    jSONObject.put(MiPushCommandMessage.KEY_REASON, "network_error");
                    jSONObject.put("city_code", strLJIIJJI);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.dat.liv171", "mfai", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                ApmAgent.monitorEvent("nearby_feed_abnormal_monitor", null, null, jSONObject);
            }
        });
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        String str;
        C1008830cFa c1008830cFa = (C1008830cFa) objArr[1];
        int i = c1008830cFa.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    str = "";
                } else {
                    str = "load_more";
                }
            } else {
                str = "load_latest";
            }
        } else {
            str = "refresh";
        }
        this.f = str;
        this.g.LIZIZ(str);
        this.e = c1008830cFa.LIZJ;
        if (this.mModel != 0 && !isLoading()) {
            Map<String, Boolean> map = FrameTabReporter.LIZ;
            FrameTabReporter.LJIIL(c1008830cFa.LIZ, this.e);
        }
        C0Z31 c0z31 = this.b;
        if (c0z31 != null) {
            c0z31.Sn(this.d);
        }
        boolean zSendRequest = super.sendRequest(objArr);
        this.c = zSendRequest;
        return zSendRequest;
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.InterfaceC1023640cdT
    public final void onItemDeletedNew(int i, String str) {
        InterfaceC1023630cdS interfaceC1023630cdS = this.mItemDeletedView;
        if (interfaceC1023630cdS != null) {
            interfaceC1023630cdS.onItemDeletedNew(i, str);
        }
    }
}
