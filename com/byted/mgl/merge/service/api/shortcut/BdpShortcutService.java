package com.byted.mgl.merge.service.api.shortcut;

import android.app.Activity;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public interface BdpShortcutService extends IBdpService {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void checkCanShowDesktopGuide(String str, String str2, Function1<? super Boolean, Unit> function1);

    void goAddDesktopPermissionSettingsPage(Activity activity);

    int isRomPermissionGranted();

    boolean isWidgetInstalled(String str);

    void onCouponPageClose(String str);

    void onGameEnter(String str, String str2, String str3);

    void showDesktopGuide(String str, String str2, String str3, String str4, String str5, String str6, OnMiniGameWidgetStatusListener onMiniGameWidgetStatusListener);
}
