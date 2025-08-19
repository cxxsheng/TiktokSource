package X;

import com.bytedance.android.live.ktv.common.util.MusicInfoError;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0PSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649390PSk {
    public static InterfaceC649400PSl LIZ;

    public static void LJ(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        InterfaceC649400PSl interfaceC649400PSl = LIZ;
        if (interfaceC649400PSl != null) {
            interfaceC649400PSl.LJII(musicPanel);
        }
    }

    @JvmStatic
    public static final void LJII(KtvMusic ktvMusic, MusicInfoError errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        InterfaceC649400PSl interfaceC649400PSl = LIZ;
        if (interfaceC649400PSl != null) {
            interfaceC649400PSl.LJIIIZ(ktvMusic, errorInfo);
        }
    }

    public static void LJFF(long j, String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        InterfaceC649400PSl interfaceC649400PSl = LIZ;
        if (interfaceC649400PSl != null) {
            interfaceC649400PSl.LIZJ(j, page, MapsKt__MapsKt.emptyMap());
        }
    }

    @JvmStatic
    public static final void LJI(MusicPanel musicPanel, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        InterfaceC649400PSl interfaceC649400PSl = LIZ;
        if (interfaceC649400PSl != null) {
            interfaceC649400PSl.LIZLLL(musicPanel, path, null);
        }
    }

    public static void LIZ(LinkMonitorData data, long j, Throwable th) {
        JSONObject jSONObject = new JSONObject();
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC649400PSl interfaceC649400PSl = LIZ;
        if (interfaceC649400PSl != null) {
            interfaceC649400PSl.LJI(data, j, th, jSONObject);
        }
    }

    public static void LIZIZ(LinkMonitorData data, long j, String logId) {
        JSONObject jSONObject = new JSONObject();
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(logId, "logId");
        InterfaceC649400PSl interfaceC649400PSl = LIZ;
        if (interfaceC649400PSl != null) {
            interfaceC649400PSl.LJIIJ(data, j, logId, jSONObject);
        }
    }

    @JvmStatic
    public static final void LIZLLL(long j, MusicPanel musicPanel, String type, String downloadUrl) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        InterfaceC649400PSl interfaceC649400PSl = LIZ;
        if (interfaceC649400PSl != null) {
            interfaceC649400PSl.LIZIZ(j, musicPanel, type, downloadUrl);
        }
    }

    @JvmStatic
    public static final void LIZJ(MusicPanel musicPanel, String type, String downloadUrl, int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        InterfaceC649400PSl interfaceC649400PSl = LIZ;
        if (interfaceC649400PSl != null) {
            interfaceC649400PSl.LJIIIIZZ(musicPanel, type, downloadUrl, i, errorMsg);
        }
    }
}
