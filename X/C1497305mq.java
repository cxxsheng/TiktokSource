package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.05mq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1497305mq {

    @SerializedName("network_status_min_wait_time")
    public long LIZ = 1000;

    @SerializedName("dis_connected_max_wait_show_time")
    public long LIZIZ = PageSessionHandleDelay.DEFAULT;

    @SerializedName("loading_anim_duration_in_ms")
    public long LIZJ = 700;

    @SerializedName("dis_connected_tips")
    public C1497205mp[] LIZLLL;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final C1497205mp[] LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C1497305mq() {
        C1497205mp c1497205mp = new C1497205mp();
        c1497205mp.LIZLLL("您的设备未连接到网络，请按照以下方式检查：");
        c1497205mp.LIZJ(new String[]{"您的设备未连接到网络，请按照以下方式检查："});
        C1497205mp c1497205mp2 = new C1497205mp();
        c1497205mp2.LIZLLL("请确保您的设备已连接到 Wi-Fi 或蜂窝网络");
        c1497205mp2.LIZJ(new String[0]);
        C1497205mp c1497205mp3 = new C1497205mp();
        c1497205mp3.LIZLLL("连接 Wi-Fi：可以在设备的“设置”-“Wi-Fi 网络”设置面板中选择一个可用的 Wi-Fi 热点接入\n 使用蜂窝数据：可在设备的“设置”设置面板中启用蜂窝数据（启用后运营商可能会收取数据通信费用）\n");
        c1497205mp3.LIZJ(new String[]{"设置", "Wi-Fi 网络", "蜂窝网络", "蜂窝数据"});
        C1497205mp c1497205mp4 = new C1497205mp();
        c1497205mp4.LIZLLL("如果您已接入 Wi-Fi 网络：\n\n 请检查您所连接的 Wi-Fi 热点是否已接入互联网，或该热点是否已允许您的设备访问互联网");
        c1497205mp4.LIZJ(new String[0]);
        this.LIZLLL = new C1497205mp[]{c1497205mp, c1497205mp2, c1497205mp3, c1497205mp4};
    }
}
