package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;

/* renamed from: X.0RSz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700500RSz implements InterfaceC1390160mAd {
    public Effect LIZ;

    @Override // X.InterfaceC1390160mAd
    public final String LIZ() {
        return "duet_vertical_layout.zip";
    }

    @Override // X.InterfaceC1390160mAd
    public final String LIZIZ() {
        return "{\"duet_layout_mode\": \"{\\\"name\\\":\\\"vertical\\\",\\\"change_direction_mode\\\":0,\\\"safety_status\\\":[\\\"new_down\\\"]}\"}";
    }

    @Override // X.InterfaceC1390160mAd
    public final String LIZLLL() {
        return "duet_layout_file_copied_vertical";
    }

    @Override // X.InterfaceC1390160mAd
    public final void LJFF() {
    }

    @Override // X.InterfaceC1390160mAd
    public final String LJI() {
        return "duet_layout_version_vertical";
    }

    @Override // X.InterfaceC1390160mAd
    public final String getEffectName() {
        return "上下";
    }

    @Override // X.InterfaceC1390160mAd
    public final Effect LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1390160mAd
    public final String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()).getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("duet");
        sb.append(str);
        sb.append("vertical");
        return StringBuilderCache.release(sb);
    }
}
