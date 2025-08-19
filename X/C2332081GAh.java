package X;

import Y.AConsumerS132S0100000_45;
import android.app.Activity;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.view.dump.CanvasOpType;
import com.bytedance.common.jato.view.dump.RenderInfoDump;
import com.bytedance.common.jato.view.dump.RenderLifeType;
import com.bytedance.common.jato.view.dump.RenderMetrics;
import com.bytedance.common.jato.view.dump.RenderMetricsListener;
import com.bytedance.common.jato.view.dump.RenderOpType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.scene.Scene;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.ab.ViewInfoDumpAB;
import com.ss.android.ugc.aweme.interfaces.IMemoryMonitor;
import com.ss.android.ugc.aweme.legoImp.task.jarvis.JarvisUploader;
import com.ss.android.ugc.aweme.legoImp.task.memory.lightleak.ViewDetailMonitor;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GAh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332081GAh implements InterfaceC2372351Hn4 {
    public final C969020bDN LIZ;
    public JSONObject LIZIZ;
    public long LIZJ;
    public JSONObject LIZLLL;
    public int LJ;
    public volatile File LJFF;

    @Override // X.InterfaceC1262360iqV
    public final /* synthetic */ boolean LIZ(boolean z) {
        return false;
    }

    @Override // X.InterfaceC1262360iqV
    public final /* synthetic */ boolean LIZIZ(String str) {
        return false;
    }

    @Override // X.InterfaceC1262360iqV
    public final /* synthetic */ int getPriority() {
        return 0;
    }

    @Override // X.InterfaceC1262360iqV
    public final boolean isEnable(String str) {
        return true;
    }

    @Override // X.InterfaceC1262360iqV
    public final /* synthetic */ void report() {
    }

    @Override // X.InterfaceC1262360iqV
    public final C969020bDN LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1262360iqV
    public final IMemoryMonitor.Type getType() {
        return IMemoryMonitor.Type.ViewInfoDumper;
    }

    public C2332081GAh() {
        C969020bDN c969020bDN = new C969020bDN();
        this.LIZ = c969020bDN;
        this.LIZJ = 0L;
        this.LJ = -1;
        c969020bDN.LIZLLL(ViewInfoDumpAB.LIZIZ().LIZ());
        c969020bDN.LJFF(ViewInfoDumpAB.LIZIZ().LJ());
        c969020bDN.LJ(ViewInfoDumpAB.LIZIZ().LIZJ());
    }

    public static File LJ() {
        Application application = ApplicationHolder.getApplication();
        if (application == null) {
            return null;
        }
        return new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application), "view_info_dump"), String.valueOf(C709802j7.LIZ()));
    }

    @Override // X.InterfaceC1262360iqV
    public final void stop() {
        int i;
        if (JatoXL.isInited() && (i = this.LJ) != -1) {
            this.LJ = -1;
            final JSONObject jSONObject = new JSONObject();
            RenderInfoDump.getInstance().stopDump(i, new RenderMetricsListener() { // from class: X.1F9M
                @Override // com.bytedance.common.jato.view.dump.RenderMetricsListener
                public final void onRenderMetrics(int i2, RenderMetrics renderMetrics) throws JSONException {
                    try {
                        if (i2 == -2) {
                            jSONObject.put("input", C2332081GAh.LIZLLL(renderMetrics));
                            return;
                        }
                        if (i2 == -1) {
                            jSONObject.put("sum", C2332081GAh.LIZLLL(renderMetrics));
                            return;
                        }
                        jSONObject.put("drop_" + i2, C2332081GAh.LIZLLL(renderMetrics));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.mem.lig10.ViewInfoDumper$1", "onRenderMetrics", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            });
            this.LIZLLL = jSONObject;
            File file = this.LJFF;
            if (file != null && file.exists()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(file.getName());
                sb.append(".saved");
                String strRelease = StringBuilderCache.release(sb);
                File fileLJ = LJ();
                if (fileLJ != null) {
                    if (fileLJ.exists() || fileLJ.mkdirs()) {
                        File file2 = new File(fileLJ, strRelease);
                        file.renameTo(file2);
                        if (file2.exists()) {
                            ApplicationHolder.getApplication();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            String deviceId = DeviceRegisterManager.getDeviceId();
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put("appId", AppContextManager.INSTANCE.getAppId());
                                jSONObject2.put("deviceId", deviceId);
                                jSONObject2.put("sceneId", 0);
                                jSONObject2.put("currentTimeMs", jCurrentTimeMillis);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.mem.lig10.ViewDetailMonitor", "up", "org/json/JSONException", ProfileManager.VERSION);
                            }
                            C21753719y8 c21753719y8 = new C21753719y8(Collections.singletonList(new C21753819y9(file2)));
                            RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("text/plain"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                            List<Header> listEmptyList = Collections.emptyList();
                            if (LocalTest.get().scalpelUseBoeEnv()) {
                                listEmptyList = Arrays.asList(new Header("x-use-ppe", ProfileManager.VERSION), new Header("x-tt-env", "ppe_view_data"));
                            }
                            if (ViewDetailMonitor.LIZ == null) {
                                synchronized (JarvisUploader.class) {
                                    if (ViewDetailMonitor.LIZ == null) {
                                        ViewDetailMonitor.LIZ = (ViewDetailMonitor.ApiService) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://scalpel-perf.zijieapi.com").build().create(ViewDetailMonitor.ApiService.class);
                                    }
                                }
                            }
                            ViewDetailMonitor.LIZ.report(c21753719y8, requestBodyCreate, listEmptyList).subscribe(new AConsumerS132S0100000_45(c21753719y8, 3), new AConsumerS132S0100000_45(c21753719y8, 4));
                        }
                        this.LJFF = null;
                        return;
                    }
                    return;
                }
                return;
            }
            this.LJFF = null;
        }
    }

    public static JSONObject LIZLLL(RenderMetrics renderMetrics) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("view_count", renderMetrics.viewInfo.viewCount);
            jSONObject.put("view_children_duration", renderMetrics.viewInfo.viewChildrenDuration);
            jSONObject.put("view_self_duration", renderMetrics.viewInfo.viewSelfDuration);
            jSONObject.put("view_total_duration", renderMetrics.viewInfo.viewTotalDuration);
            int i = 0;
            while (true) {
                int[] iArr = renderMetrics.viewInfo.viewData;
                if (i >= iArr.length) {
                    break;
                }
                if (iArr[i] > 0) {
                    if (i == 0) {
                        jSONObject.put("view_sum", iArr[0]);
                    } else {
                        RenderOpType renderOpType = RenderOpType.unknownRenderType;
                        if (i < renderOpType.index()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("view_");
                            sb.append(RenderLifeType.values()[i]);
                            jSONObject.put(StringBuilderCache.release(sb), renderMetrics.viewInfo.viewData[i]);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("view_");
                            sb2.append(RenderOpType.values()[i - renderOpType.index()]);
                            jSONObject.put(StringBuilderCache.release(sb2), renderMetrics.viewInfo.viewData[i]);
                        }
                    }
                }
                i++;
            }
            jSONObject.put("frame_total_duration", renderMetrics.frameInfo.totalDuration);
            jSONObject.put("frame_total_count", renderMetrics.frameInfo.totalCount);
            jSONObject.put("frame_input_count", renderMetrics.frameInfo.inputCount);
            jSONObject.put("frame_frame_interval", renderMetrics.frameInfo.frameInterval);
            jSONObject.put("frame_input_wait_duration", renderMetrics.frameInfo.inputWaitDuration);
            jSONObject.put("frame_input_duration", renderMetrics.frameInfo.inputDuration);
            jSONObject.put("frame_animation_duration", renderMetrics.frameInfo.animationDuration);
            jSONObject.put("frame_traversal_duration", renderMetrics.frameInfo.traversalDuration);
            jSONObject.put("frame_draw_ui_duration", renderMetrics.frameInfo.drawUIDuration);
            jSONObject.put("frame_sync_wait_duration", renderMetrics.frameInfo.syncWaitDuration);
            jSONObject.put("frame_sync_duration", renderMetrics.frameInfo.syncDuration);
            jSONObject.put("frame_command_duration", renderMetrics.frameInfo.commandDuration);
            jSONObject.put("frame_gpu_duration", renderMetrics.frameInfo.gpuDuration);
            jSONObject.put("frame_queue_buffer_duration", renderMetrics.frameInfo.queueBufferDuration);
            jSONObject.put("frame_dequeue_buffer_duration", renderMetrics.frameInfo.dequeueBufferDuration);
            jSONObject.put("frame_swap_buffers_duration", renderMetrics.frameInfo.swapBuffersDuration);
            int i2 = 0;
            while (true) {
                int[] iArr2 = renderMetrics.canvasInfo.data;
                if (i2 >= iArr2.length) {
                    break;
                }
                if (iArr2[i2] > 0) {
                    if (i2 == 0) {
                        jSONObject.put("canvas_sum", iArr2[0]);
                    } else if (i2 < CanvasOpType.canvasOpMax.index) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("canvas_");
                        sb3.append(CanvasOpType.values()[i2]);
                        jSONObject.put(StringBuilderCache.release(sb3), renderMetrics.canvasInfo.data[i2]);
                    }
                }
                i2++;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.mem.lig10.ViewInfoDumper", "con1", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    @Override // X.InterfaceC1262360iqV
    public final void start(String str) throws JSONException {
        int i;
        File file;
        if (JatoXL.isInited() && System.currentTimeMillis() - this.LIZJ > ViewInfoDumpAB.LIZIZ().LIZLLL() && this.LJ == -1 && this.LJFF == null) {
            Activity topActivity = ActivityStack.getTopActivity();
            this.LIZJ = System.currentTimeMillis();
            File fileLJ = LJ();
            if (fileLJ != null) {
                C1901280zT1.LIZ(fileLJ);
            }
            if (this.LIZIZ == null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("app_time", C997103oM.LIZ.LJIIIIZZ);
                    jSONObject.put("build_time", Long.valueOf(C468000IGt.LIZIZ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0")));
                    jSONObject.put("version", AppContextManager.INSTANCE.getUpdateVersionCode());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.mem.lig10.ViewInfoDumper", "ghea", "org/json/JSONException", ProfileManager.VERSION);
                }
                this.LIZIZ = jSONObject;
            }
            JSONObject jSONObject2 = this.LIZIZ;
            try {
                jSONObject2.put(Scene.SCENE_SERVICE, str);
                if (topActivity == null) {
                    jSONObject2.put("activity", "null");
                } else {
                    jSONObject2.put("activity", topActivity.getClass().getName());
                }
                if (ViewInfoDumpAB.LIZIZ().LIZIZ() > 0 && RangesKt___RangesKt.random(new IntRange(1, ViewInfoDumpAB.LIZIZ().LIZIZ()), Random.Default) == 1) {
                    i = 3;
                } else {
                    i = 2;
                }
                RenderInfoDump renderInfoDump = RenderInfoDump.getInstance();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dump");
                sb.append(System.currentTimeMillis());
                sb.append(".bin");
                String strRelease = StringBuilderCache.release(sb);
                File fileLJ2 = LJ();
                if (fileLJ2 != null && (fileLJ2.exists() || fileLJ2.mkdirs())) {
                    file = new File(fileLJ2, strRelease);
                } else {
                    file = null;
                }
                this.LJFF = file;
                int iStartDump = renderInfoDump.startDump(this.LJFF, jSONObject2, i);
                this.LJ = iStartDump;
                if (iStartDump == -1) {
                    this.LJFF = null;
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.mem.lig10.ViewInfoDumper", "st", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
