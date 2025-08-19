package com.bytedance.android.livesdk.interactivity.publicscreen.plugin.featureplugin;

import X.C0UVR;
import X.InterfaceC1588540rKb;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.plugin.FeaturePluginType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PublicScreenFeaturePluginStore extends ViewModel implements InterfaceC1588540rKb {
    public final Map<FeaturePluginType, C0UVR> a = new LinkedHashMap();
    public LifecycleStatus b = LifecycleStatus.Init;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LifecycleStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LifecycleStatus[] $VALUES;
        public static final LifecycleStatus Destroy;
        public static final LifecycleStatus Init;
        public static final LifecycleStatus Loaded;
        public static final LifecycleStatus UnLoaded;

        public static EnumEntries<LifecycleStatus> getEntries() {
            return $ENTRIES;
        }

        public static LifecycleStatus[] values() {
            return (LifecycleStatus[]) $VALUES.clone();
        }

        static {
            LifecycleStatus lifecycleStatus = new LifecycleStatus("Init", 0);
            Init = lifecycleStatus;
            LifecycleStatus lifecycleStatus2 = new LifecycleStatus("Loaded", 1);
            Loaded = lifecycleStatus2;
            LifecycleStatus lifecycleStatus3 = new LifecycleStatus("UnLoaded", 2);
            UnLoaded = lifecycleStatus3;
            LifecycleStatus lifecycleStatus4 = new LifecycleStatus("Destroy", 3);
            Destroy = lifecycleStatus4;
            LifecycleStatus[] lifecycleStatusArr = {lifecycleStatus, lifecycleStatus2, lifecycleStatus3, lifecycleStatus4};
            $VALUES = lifecycleStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lifecycleStatusArr);
        }

        public static LifecycleStatus valueOf(String str) {
            return (LifecycleStatus) Enum.valueOf(LifecycleStatus.class, str);
        }

        public LifecycleStatus(String str, int i) {
        }
    }

    @Override // X.InterfaceC1588540rKb
    public final void load() {
        this.b = LifecycleStatus.Loaded;
        Iterator it = ((LinkedHashMap) this.a).values().iterator();
        while (it.hasNext()) {
            ((C0UVR) it.next()).onLoad();
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.b = LifecycleStatus.Destroy;
        Iterator it = ((LinkedHashMap) this.a).values().iterator();
        while (it.hasNext()) {
            ((C0UVR) it.next()).onDestroy();
        }
        ((LinkedHashMap) this.a).clear();
    }

    @Override // X.InterfaceC1588540rKb
    public final void unload() {
        this.b = LifecycleStatus.UnLoaded;
        Iterator it = ((LinkedHashMap) this.a).values().iterator();
        while (it.hasNext()) {
            ((C0UVR) it.next()).onUnload();
        }
    }

    @Override // X.InterfaceC1588540rKb
    public final void pZ0(C0UVR plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        if (this.b == LifecycleStatus.Destroy) {
            return;
        }
        this.a.put(plugin.getType(), plugin);
        plugin.onInit();
        if (this.b == LifecycleStatus.Loaded) {
            plugin.onLoad();
        }
    }
}
