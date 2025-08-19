package X;

import android.app.Activity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.download.DownloadImageManager;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.RemoteMediaData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SlidesCoverComponent$initSlidesCoverWhenReedit$1;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditMixedDownloadComponent$startDownload$2;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Gjf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428040Gjf extends LogicComponent<InterfaceC428050Gjg> implements InterfaceC1882870yzK, InterfaceC428050Gjg, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final DownloadImageManager c;
    public final C0TF3 d;
    public volatile boolean e;
    public final String f;
    public Function0<Unit> g;
    public boolean h;
    public InterfaceC679930Qey i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC428050Gjg
    public final boolean L0() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C428040Gjf.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        j = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC428050Gjg
    public final void y5(Function0<Unit> function0) {
        this.g = function0;
    }

    public C428040Gjf(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = new DownloadImageManager();
        this.d = new C0TF3("ReeditMixedDownloadComponent");
        this.f = "ReeditMixedDownloadComponent";
    }

    @Override // X.InterfaceC428050Gjg
    public final synchronized void dK0(boolean z, SlidesCoverComponent$initSlidesCoverWhenReedit$1 callback) {
        RemoteMediaData remoteMediaData;
        RemoteMediaData.Images images;
        List<ImageUrlStruct> urls;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReeditData reeditData = ((PublishPageParams) this.b.getValue(this, j[0])).a.getReeditData();
        if (reeditData != null) {
            remoteMediaData = reeditData.c;
        } else {
            remoteMediaData = null;
        }
        if ((remoteMediaData instanceof RemoteMediaData.Images) && (images = (RemoteMediaData.Images) remoteMediaData) != null && (urls = images.getUrls()) != null) {
            if (!z) {
                Activity activityLJ = C2274291DtI.LJ(this);
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                creativeStyleProgressBuilder.LIZ.LIZJ = "加载中...";
                InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activityLJ, 1701, creativeStyleProgressBuilder);
                interfaceC679930QeyLIZ.show();
                this.i = interfaceC679930QeyLIZ;
                if (this.h) {
                    this.d.LIZ("isDownloading: return");
                    return;
                }
            }
            this.h = true;
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C428030Gje(CoroutineExceptionHandler.Key, this)), null, new ReeditMixedDownloadComponent$startDownload$2(urls, this, callback, null), 2, null);
        }
    }
}
