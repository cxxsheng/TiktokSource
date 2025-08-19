package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.setting.SimpleZDanmakuSettingDialogFragment;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rgq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1602330rgq {
    public final C1602310rgo LIZ;
    public final InterfaceC1602380rgv LIZIZ;

    public abstract int LIZ();

    public void LIZIZ() {
    }

    public void LIZJ(LayoutInflater inflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }

    public void LIZLLL() {
    }

    public void LJ() {
    }

    public final void LJFF(Map map) {
        this.LIZIZ.sendLog("livesdk_preview_bullet_comment_setting_change", map);
    }

    public AbstractC1602330rgq(C1602310rgo danmakuSetting, SimpleZDanmakuSettingDialogFragment panelCallback) {
        Intrinsics.checkNotNullParameter(danmakuSetting, "danmakuSetting");
        Intrinsics.checkNotNullParameter(panelCallback, "panelCallback");
        this.LIZ = danmakuSetting;
        this.LIZIZ = panelCallback;
    }
}
