package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.core.linkage.AbsNLETrackSlotLinkageConfig;
import com.ss.android.ugc.aweme.tools.infini.core.linkage.NLETrackSlotLinkageType;
import com.ss.android.ugc.aweme.tools.infini.featurebinding.configs.EffectLinkageConfig;
import com.ss.android.ugc.aweme.tools.infini.featurebinding.configs.InfoStickerLinkageConfig;
import com.ss.android.ugc.aweme.tools.infini.featurebinding.configs.SoundEffectLinkageConfig;
import com.ss.android.ugc.aweme.tools.infini.featurebinding.configs.SubTrackMusicSyncLinkageConfig;
import com.ss.android.ugc.aweme.tools.infini.featurebinding.configs.SubtitleLinkageConfig;
import com.ss.android.ugc.aweme.tools.infini.featurebinding.configs.SubtitleNewLinkageConfig;
import com.ss.android.ugc.aweme.tools.infini.featurebinding.configs.TextStickerLinkageConfig;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723860SKv extends LogicComponent<InterfaceC723900SKz> implements InterfaceC723900SKz, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final String c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C723860SKv.class, "mainTrackLinkageApi", "getMainTrackLinkageApi()Lcom/ss/android/ugc/aweme/tools/infini/core/linkage/InfiniNLEMainTrackLinkageApi;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0SOl] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InterfaceC723850SKu) this.b.getValue(this, d[0])).oG0(new InterfaceC724870SOs() { // from class: X.0SOl
            @Override // X.InterfaceC724870SOs
            public final AbsNLETrackSlotLinkageConfig LIZ(NLETrackSlotLinkageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                C723860SKv c723860SKv = this.LIZ;
                ObjectContainer objectContainer = c723860SKv.a;
                c723860SKv.getClass();
                switch (C723840SKt.LIZ[type.ordinal()]) {
                    case 1:
                        return new TextStickerLinkageConfig(objectContainer);
                    case 2:
                        return new SubtitleLinkageConfig(objectContainer);
                    case 3:
                        return new SubtitleNewLinkageConfig(objectContainer);
                    case 4:
                        return new InfoStickerLinkageConfig(objectContainer);
                    case 5:
                        return new EffectLinkageConfig(objectContainer);
                    case 6:
                        return new SubTrackMusicSyncLinkageConfig(objectContainer);
                    case 7:
                        return new SoundEffectLinkageConfig(objectContainer);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        });
    }

    public C723860SKv(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC723850SKu.class);
        this.c = "InfiniNLEMainTrackLinkageConfigComponent";
    }
}
