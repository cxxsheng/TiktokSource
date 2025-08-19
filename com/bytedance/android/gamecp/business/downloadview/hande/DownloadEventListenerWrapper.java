package com.bytedance.android.gamecp.business.downloadview.hande;

import X.C11RY;
import X.C19545211Sd;
import android.os.SystemClock;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DownloadEventListenerWrapper extends C11RY {
    public final C19545211Sd b;
    public final long c;
    public long d;
    public final AtomicBoolean e;
    public boolean f;
    public Integer g;

    public final HashMap<String, String> LIZIZ(String str) {
        HashMap<String, String> map = new HashMap<>();
        map.put("event_scene", str);
        map.put("game_id", this.b.LJIIJ);
        map.put("promote_scene", String.valueOf(this.b.LJIIL));
        map.put("anchor_id", this.b.LJII);
        map.put("room_id", this.b.LJIIIIZZ);
        map.put("video_id", this.b.LJIIZILJ);
        map.put("promote_instance_id", this.b.LJJJJJ);
        map.put("enter_from_host", this.b.LJIILJJIL);
        map.put("enter_from", this.b.LJIILIIL);
        map.put("page", this.b.LJFF);
        map.put("start_page", this.b.LJI);
        return map;
    }

    @Override // X.C11RY, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJIJJ(int i) {
        long jElapsedRealtime;
        Integer num;
        super.LJIJJ(i);
        if (this.e.compareAndSet(false, true)) {
            HashMap<String, String> mapLIZIZ = LIZIZ("download_btn_show");
            mapLIZIZ.put("download_state", String.valueOf(i));
            mapLIZIZ.put("duration", String.valueOf(SystemClock.elapsedRealtime() - this.c));
            HostProxy.getHostService().getLogService().logV3("dygame_technology_duration", mapLIZIZ);
        }
        Integer num2 = this.g;
        if (num2 != null && this.f) {
            if (num2.intValue() == i && (num = this.g) != null && num.intValue() == 1) {
                return;
            }
            this.f = false;
            Integer num3 = this.g;
            Intrinsics.checkNotNull(num3);
            int iIntValue = num3.intValue();
            if (this.d == 0) {
                jElapsedRealtime = -1;
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
            }
            HashMap<String, String> mapLIZIZ2 = LIZIZ("download_btn_click");
            mapLIZIZ2.put("dest_state", String.valueOf(iIntValue));
            mapLIZIZ2.put("target_state", String.valueOf(i));
            mapLIZIZ2.put("click_intercept", "0");
            mapLIZIZ2.put("duration", String.valueOf(jElapsedRealtime));
            HostProxy.getHostService().getLogService().logV3("dygame_technology_duration", mapLIZIZ2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadEventListenerWrapper(IGameDownloadListener iGameDownloadListener, C19545211Sd downloadInfo) {
        super(iGameDownloadListener);
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        this.b = downloadInfo;
        this.c = SystemClock.elapsedRealtime();
        this.e = new AtomicBoolean(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Function2<Boolean, Pair<Integer, String>, Unit> LIZ(final Integer num, final Function2<? super Boolean, ? super Pair<Integer, String>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (num == null) {
            return callback;
        }
        if (!this.f) {
            this.f = true;
            this.g = num;
            this.d = SystemClock.elapsedRealtime();
            return new Function2<Boolean, Pair<? extends Integer, ? extends String>, Unit>() { // from class: com.bytedance.android.gamecp.business.downloadview.hande.DownloadEventListenerWrapper$getCallback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Pair<? extends Integer, ? extends String> pair) {
                    int iIntValue;
                    String second;
                    boolean zBooleanValue = bool.booleanValue();
                    Pair<? extends Integer, ? extends String> pair2 = pair;
                    callback.invoke(Boolean.valueOf(zBooleanValue), pair2);
                    if (!zBooleanValue) {
                        DownloadEventListenerWrapper downloadEventListenerWrapper = this;
                        downloadEventListenerWrapper.f = false;
                        int iIntValue2 = num.intValue();
                        if (pair2 != null) {
                            iIntValue = pair2.getFirst().intValue();
                        } else {
                            iIntValue = -1;
                        }
                        if (pair2 == null || (second = pair2.getSecond()) == null) {
                            second = "unknown";
                        }
                        downloadEventListenerWrapper.LIZJ(iIntValue2, iIntValue, SystemClock.elapsedRealtime() - this.d, second);
                    }
                    return Unit.INSTANCE;
                }
            };
        }
        LIZJ(num.intValue(), -1, 0L, "no last response");
        return callback;
    }

    public final void LIZJ(int i, int i2, long j, String str) {
        HashMap<String, String> mapLIZIZ = LIZIZ("download_btn_click");
        mapLIZIZ.put("dest_state", String.valueOf(i));
        mapLIZIZ.put("errorCode", String.valueOf(i2));
        mapLIZIZ.put("errorMsg", str);
        mapLIZIZ.put("duration", String.valueOf(j));
        mapLIZIZ.put("click_intercept", ProfileManager.VERSION);
        HostProxy.getHostService().getLogService().logV3("dygame_technology_duration", mapLIZIZ);
    }
}
