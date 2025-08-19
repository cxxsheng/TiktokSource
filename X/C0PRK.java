package X;

import Y.AConsumerS274S0200000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.model.bean.DownloadResourceType;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0PRK, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PRK {
    public final InterfaceC271070Ad4 LIZ;
    public final boolean LIZIZ;
    public final Map<String, Long> LIZJ;
    public final Map<String, Long> LIZLLL;
    public final C0PRL LJ;

    public final long LIZ(MusicPanel musicPanel) {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = (Long) ((LinkedHashMap) this.LIZJ).get(String.valueOf(musicPanel.getMusic().getId()));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return jCurrentTimeMillis - jLongValue;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0PRL] */
    public C0PRK(C648710PPu downloadCallback, boolean z) {
        Intrinsics.checkNotNullParameter(downloadCallback, "downloadCallback");
        this.LIZ = downloadCallback;
        this.LIZIZ = z;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new InterfaceC271070Ad4() { // from class: X.0PRL
            @Override // X.InterfaceC271070Ad4
            public final void LIZJ(int i, MusicPanel panel) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                this.LIZ.LIZ.LIZJ(i, panel);
                panel.setState(2);
                panel.setProgress(i);
                C655070Pfy.LIZ(i, panel.getMusic().LJIILIIL());
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZ(MusicPanel musicPanel, int i, String errorMsg) throws JSONException {
                long jLongValue;
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                if (musicPanel == null) {
                    return;
                }
                musicPanel.setProgress(0);
                musicPanel.setState(1);
                C0PRG c0prg = C0PRG.LIZIZ;
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("err_code", String.valueOf(i)));
                c0prg.getClass();
                C0PRG.LJJIJIL(musicPanel, "choose_download_fail", mapHashMapOf);
                C0PQD.LJII(musicPanel, i, errorMsg);
                if (KtvMusicManager.LJIIJ.invoke(errorMsg).booleanValue()) {
                    ToastUtil.centerToast(R.string.__res_0x7f119e93);
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f119e27);
                }
                this.LIZ.LIZ.LIZ(musicPanel, i, errorMsg);
                C655070Pfy.LIZ(-1, musicPanel.getMusic().LJIILIIL());
                KtvLoggerHelper.LJJJ(musicPanel, "0", this.LIZ.LIZ(musicPanel));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("main_resource download fail duration == ");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = (Long) ((LinkedHashMap) this.LIZ.LIZJ).get(String.valueOf(musicPanel.getMusic().getId()));
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                sb.append(jCurrentTimeMillis - jLongValue);
                sb.append(" ;; songName == ");
                sb.append(musicPanel.getMusic().LJIJJ());
                ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb));
                C0PRK c0prk = this.LIZ;
                C0PDC c0pdc = new C0PDC(DownloadResourceType.OTHER_RESOURCE, false);
                c0prk.getClass();
                C0PRK.LIZIZ(musicPanel, c0pdc);
                this.LIZ.LIZJ.remove(String.valueOf(musicPanel.getMusic().getId()));
                this.LIZ.LIZLLL.remove(String.valueOf(musicPanel.getMusic().getId()));
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZIZ(MusicPanel musicPanel, String str, String str2) throws JSONException {
                long jLongValue;
                long jLongValue2;
                if (musicPanel == null) {
                    return;
                }
                Long l = (Long) ((LinkedHashMap) this.LIZ.LIZJ).get(String.valueOf(musicPanel.getMusic().getId()));
                long jLongValue3 = 0;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                if (jLongValue == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("KtvMusicDownloadOptManager ;; repeat main_resource success callback ;; songName == ");
                    sb.append(musicPanel.getMusic().LJIJJ());
                    sb.append(' ');
                    ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb));
                    if (KtvUtilsKt.LJIIL(musicPanel)) {
                        musicPanel.setState(1);
                        this.LIZ.LIZ.LIZIZ(musicPanel, str, str2);
                        C0PRG.LIZIZ.getClass();
                        C0PRG.LJJIJIL(musicPanel, "choose_download_success", null);
                        C0PQD.LJIIIIZZ(musicPanel);
                        C655070Pfy.LIZ(100, musicPanel.getMusic().LJIILIIL());
                        return;
                    }
                    return;
                }
                musicPanel.setState(1);
                this.LIZ.LIZ.LIZIZ(musicPanel, str, str2);
                C0PRG.LIZIZ.getClass();
                C0PRG.LJJIJIL(musicPanel, "choose_download_success", null);
                C0PQD.LJIIIIZZ(musicPanel);
                C655070Pfy.LIZ(100, musicPanel.getMusic().LJIILIIL());
                KtvLoggerHelper.LJJJ(musicPanel, ProfileManager.VERSION, this.LIZ.LIZ(musicPanel));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("main_resource download success duration == ");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l2 = (Long) ((LinkedHashMap) this.LIZ.LIZJ).get(String.valueOf(musicPanel.getMusic().getId()));
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                sb2.append(jCurrentTimeMillis - jLongValue2);
                sb2.append(" ;; songName == ");
                sb2.append(musicPanel.getMusic().LJIJJ());
                ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb2));
                this.LIZ.LIZJ.remove(String.valueOf(musicPanel.getMusic().getId()));
                this.LIZ.LIZLLL.put(String.valueOf(musicPanel.getMusic().getId()), Long.valueOf(System.currentTimeMillis()));
                if (!KtvUtilsKt.LJJIJ(musicPanel)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("other_resource not need download duration == ");
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    Long l3 = (Long) ((LinkedHashMap) this.LIZ.LIZLLL).get(String.valueOf(musicPanel.getMusic().getId()));
                    if (l3 != null) {
                        jLongValue3 = l3.longValue();
                    }
                    sb3.append(jCurrentTimeMillis2 - jLongValue3);
                    sb3.append(" ;; songName == ");
                    sb3.append(musicPanel.getMusic().LJIJJ());
                    ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb3));
                    C0PRK c0prk = this.LIZ;
                    C0PDC c0pdc = new C0PDC(DownloadResourceType.OTHER_RESOURCE, false);
                    c0prk.getClass();
                    C0PRK.LIZIZ(musicPanel, c0pdc);
                    this.LIZ.LIZLLL.remove(String.valueOf(musicPanel.getMusic().getId()));
                    return;
                }
                C0PRK c0prk2 = this.LIZ;
                C0PDC c0pdc2 = new C0PDC(DownloadResourceType.OTHER_RESOURCE, true);
                c0prk2.getClass();
                C0PRK.LIZIZ(musicPanel, c0pdc2);
                Lazy lazy = KtvSettingHelper.LJZ;
                if (((C0BQM) lazy.getValue()).LIZIZ()) {
                    Observable.just(new Object()).delay(((C0BQM) lazy.getValue()).LIZ(), TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS274S0200000_15(this.LIZ, musicPanel, 2));
                    return;
                }
                C0PRK c0prk3 = this.LIZ;
                c0prk3.getClass();
                KtvMusicManager.LJ(KtvMusicManager.LIZ, musicPanel, new C0PRP(c0prk3), false, null, c0prk3.LIZIZ, 12);
            }
        };
    }

    public static void LIZIZ(MusicPanel musicPanel, C0PDC c0pdc) {
        KtvContext.L1.getClass();
        Map<String, C0PDC> value = C0PWP.LJI().yl1().getValue();
        value.put(com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt.LIZLLL(musicPanel), c0pdc);
        ALogger.i("ktv_music_resource_download_opt_tag", c0pdc.toString());
        C0PWP.LJI().yl1().setValue(value);
    }
}
