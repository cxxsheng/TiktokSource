package X;

import android.content.Context;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.simkit.ISimKitConfig;
import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator;

/* renamed from: X.13Tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public interface InterfaceC20059313Tw {
    void addGlobalPlayListener(OnUIPlayListener onUIPlayListener);

    InterfaceC1662260tFV createPlayer();

    InterfaceC1324570kSq createSimKit();

    boolean getAutoAudioFocus();

    C13O4 getBitrateManager();

    int getBitrateQuality();

    ISimKitConfig getConfig();

    C13PD getLegacy();

    InterfaceC1664220tIf getPreLoader();

    C0W6Y getSimAudioFocusManager();

    InterfaceC1664770tJY getSimRadar();

    ISpeedCalculator getSpeedCalculator();

    int getSpeedInKBps();

    void init(Context context, ISimKitConfig iSimKitConfig);

    void initInWorkThread();

    void removeGlobalPlayListener(OnUIPlayListener onUIPlayListener);

    void setAutoAudioFocus(boolean z);

    void setBitrateQuality(int i);

    void updateAppState(boolean z);
}
