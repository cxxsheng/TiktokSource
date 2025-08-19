package com.bytedance.android.live.broadcastgame.opengame.service;

import X.C1462970o44;
import X.C1464590o6g;
import X.C18574079d;
import X.C1929407aL;
import X.InterfaceC1162204Zt;
import X.InterfaceC1466590o9u;
import X.InterfaceC1466630o9y;
import X.InterfaceC1466690oA4;
import com.bytedance.android.live.broadcastgame.opengame.performance.OpenPlatformPerfDog;
import com.bytedance.android.live.broadcastgame.opengame.performance.OpenPlatformPerfRuntime;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PerformanceDetectionService implements InterfaceC1466690oA4, InterfaceC1466590o9u, InterfaceC1466630o9y {
    public final PluginContext a;
    public OpenPlatformPerfRuntime b;

    @Override // X.InterfaceC1466590o9u
    public final void fail(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // X.InterfaceC1466630o9y
    public final void onAppStartFail() {
    }

    @Override // X.InterfaceC1466690oA4
    public final void onServiceInit() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void start() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void hide() {
        OpenPlatformPerfDog.LIZ.getClass();
        OpenPlatformPerfDog.LJII = false;
    }

    @Override // X.InterfaceC1466590o9u
    public final void launch() {
        if (this.b == null) {
            OpenPlatformPerfRuntime openPlatformPerfRuntime = new OpenPlatformPerfRuntime(this.a.getRoomId(), this.a.getContext(), this.a.getMessageChannel());
            this.b = openPlatformPerfRuntime;
            openPlatformPerfRuntime.LIZIZ();
        }
    }

    @Override // X.InterfaceC1466630o9y
    public final void onAppStartSuc() {
        String customField;
        String customField2;
        String customField3;
        C1464590o6g pluginInfo = this.a.getPluginInfo();
        OpenPlatformPerfRuntime openPlatformPerfRuntime = this.b;
        if (openPlatformPerfRuntime != null) {
            String str = pluginInfo.LJI;
            Intrinsics.checkNotNullParameter(str, "<this>");
            LiveSchemaInfo.Companion companion = LiveSchemaInfo.Companion;
            LiveSchemaInfo liveSchemaInfo = companion.parse(str);
            if (liveSchemaInfo != null) {
                customField = liveSchemaInfo.getCustomField("needPerformance");
            } else {
                customField = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(customField, ProfileManager.VERSION);
            String str2 = pluginInfo.LIZIZ;
            String str3 = pluginInfo.LJI;
            Intrinsics.checkNotNullParameter(str3, "<this>");
            LiveSchemaInfo liveSchemaInfo2 = companion.parse(str3);
            if (liveSchemaInfo2 == null || (customField2 = liveSchemaInfo2.getCustomField("report_id")) == null) {
                customField2 = "";
            }
            String str4 = pluginInfo.LJI;
            Intrinsics.checkNotNullParameter(str4, "<this>");
            LiveSchemaInfo liveSchemaInfo3 = companion.parse(str4);
            if (liveSchemaInfo3 == null || (customField3 = liveSchemaInfo3.getCustomField("live_app_version")) == null) {
                customField3 = "0.0";
            }
            openPlatformPerfRuntime.LIZJ(str2, customField2, customField3, zAreEqual);
        }
    }

    @Override // X.InterfaceC1466590o9u
    public final void stop() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtOl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtTl1;
        OpenPlatformPerfRuntime openPlatformPerfRuntime = this.b;
        if (openPlatformPerfRuntime != null) {
            openPlatformPerfRuntime.g.getValue().getClass();
            Disposable disposable = OpenPlatformPerfDog.LJIILL;
            if (disposable != null) {
                disposable.dispose();
            }
            C18574079d c18574079d = OpenPlatformPerfDog.LJIILJJIL;
            ((ArrayList) c18574079d.LIZJ).clear();
            OpenPlatformPerfDog.LJFF = 0;
            OpenPlatformPerfDog.LJIILIIL = 0L;
            openPlatformPerfRuntime.LIZLLL(3);
            openPlatformPerfRuntime.k = false;
            openPlatformPerfRuntime.l = false;
            C1462970o44.P.getClass();
            C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
            if (c1462970o44LIZ != null && (interfaceC1162204ZtTl1 = c1462970o44LIZ.tl1()) != null) {
                interfaceC1162204ZtTl1.setValue(Boolean.FALSE);
            }
            C1462970o44 c1462970o44LIZ2 = C1929407aL.LIZ();
            if (c1462970o44LIZ2 != null && (interfaceC1162204ZtOl1 = c1462970o44LIZ2.ol1()) != null) {
                interfaceC1162204ZtOl1.setValue(Boolean.FALSE);
            }
            ((CompositeDisposable) openPlatformPerfRuntime.d.getValue()).clear();
            openPlatformPerfRuntime.g.getValue().getClass();
            Disposable disposable2 = OpenPlatformPerfDog.LJIILL;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            ((ArrayList) c18574079d.LIZJ).clear();
            OpenPlatformPerfDog.LJFF = 0;
            OpenPlatformPerfDog.LJIILIIL = 0L;
        }
    }

    @Override // X.InterfaceC1466630o9y
    public final void passMessage(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public PerformanceDetectionService(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = pluginContext;
    }

    @Override // X.InterfaceC1466590o9u
    public final void show(Map<String, String> map) {
        OpenPlatformPerfDog.LIZ.getClass();
        OpenPlatformPerfDog.LJII = true;
    }
}
