package X;

import Y.AObjectS280S0100000_4;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TMD, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TMD extends LogicComponent<InterfaceC760270TlG> implements InterfaceC760270TlG, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final String d;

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
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((C0SRB) this.c.getValue(this, e[1])).LIZ.observe(this, new AObjectS280S0100000_4(this, 0));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0TMD.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0TMD.class, "componentLoadConditions", "getComponentLoadConditions()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/ComponentLoadConditions;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC760270TlG
    public final void u51() throws UnsupportedBranchException {
        boolean z;
        String src;
        Pair<Double, Double> pair;
        boolean zIsExifPermissionSwitchOn = SettingServiceImpl.LIZ().isExifPermissionSwitchOn();
        int i = 0;
        int i2 = 1;
        if (Build.VERSION.SDK_INT >= 29 && ContextCompat.checkSelfPermission(C2274291DtI.LJFF(this), "android.permission.ACCESS_MEDIA_LOCATION") != 0) {
            z = false;
        } else {
            z = true;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.d);
        sb.append(", canReadExif-");
        sb.append(zIsExifPermissionSwitchOn);
        sb.append('-');
        sb.append(z);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        if (zIsExifPermissionSwitchOn && z) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            PublishData publishData = ((PublishPageParams) this.b.getValue(this, e[0])).a;
            if (!(publishData instanceof EditModelPublishData)) {
                if (publishData instanceof CreationDataPublishData) {
                    Iterator<T> it = ((CreationDataPublishData) publishData).getCreationData().getEditorData().getPackData().iterator();
                    while (it.hasNext()) {
                        for (InfiniClipOriginalData infiniClipOriginalData : ((InfiniPackData) it.next()).getOriginDataList()) {
                            if (!TextUtils.isEmpty(infiniClipOriginalData.getOriginResourcePath())) {
                                src = infiniClipOriginalData.getOriginResourcePath();
                            } else {
                                src = infiniClipOriginalData.getOriginAbsolutePath();
                            }
                            linkedHashSet.add(src);
                            if (infiniClipOriginalData.getLatlng() != null) {
                                try {
                                    if (infiniClipOriginalData.getLatlngPlain() == null) {
                                        Intrinsics.checkNotNullParameter(src, "src");
                                        C0TMF c0tmf = (C0TMF) ((LinkedHashMap) C0TME.LIZ).get(src);
                                        if (c0tmf != null) {
                                            C0GHI c0ghi2 = C0GHI.LIZIZ;
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(this.d);
                                            sb2.append(", 解析-使用缓存");
                                            C1G59.LJIILIIL(c0ghi2, StringBuilderCache.release(sb2));
                                            infiniClipOriginalData.setLatlngPlain(c0tmf.LIZIZ);
                                        } else {
                                            C0GHI c0ghi3 = C0GHI.LIZIZ;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(this.d);
                                            sb3.append(", 解析");
                                            C1G59.LJIILIIL(c0ghi3, StringBuilderCache.release(sb3));
                                            String latlng = infiniClipOriginalData.getLatlng();
                                            Intrinsics.checkNotNull(latlng);
                                            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) latlng, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, (boolean) i, i, 6, (Object) null);
                                            Map<Character, String> map = C373780EeL.LIZ;
                                            Double dLIZIZ = C373780EeL.LIZIZ((String) listSplit$default.get(i));
                                            Double dLIZIZ2 = C373780EeL.LIZIZ((String) listSplit$default.get(i2));
                                            if (dLIZIZ != null && dLIZIZ2 != null && dLIZIZ.doubleValue() > 0.0d && dLIZIZ2.doubleValue() > 0.0d) {
                                                infiniClipOriginalData.setLatlngPlain(TuplesKt.to(dLIZIZ, dLIZIZ2));
                                            }
                                        }
                                    }
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.com7.mediaexifprocess.MediaExifProcessComponent", "processLatLng", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            } else {
                                try {
                                    Intrinsics.checkNotNullParameter(src, "src");
                                    Map<String, C0TMF> map2 = C0TME.LIZ;
                                    C0TMF c0tmf2 = (C0TMF) ((LinkedHashMap) map2).get(src);
                                    if (c0tmf2 != null) {
                                        C0GHI c0ghi4 = C0GHI.LIZIZ;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append(this.d);
                                        sb4.append(", 新增-使用缓存");
                                        C1G59.LJIILIIL(c0ghi4, StringBuilderCache.release(sb4));
                                        infiniClipOriginalData.setLatlngPlain(c0tmf2.LIZIZ);
                                        infiniClipOriginalData.setLatlng(c0tmf2.LIZ);
                                    } else {
                                        C0GHI c0ghi5 = C0GHI.LIZIZ;
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append(this.d);
                                        sb5.append(", 新增");
                                        C1G59.LJIILIIL(c0ghi5, StringBuilderCache.release(sb5));
                                        int i3 = C534970Krk.LIZ[infiniClipOriginalData.getType().ordinal()];
                                        if (i3 != i2) {
                                            if (i3 != 2) {
                                                pair = null;
                                            } else {
                                                double[] dArrLJIILIIL = FileMetaInfoQueryManager.LJIILIIL(39, src);
                                                pair = TuplesKt.to(Double.valueOf(s0(dArrLJIILIIL[0])), Double.valueOf(s0(dArrLJIILIIL[1])));
                                            }
                                        } else {
                                            C0QW5 c0qw5LIZLLL = FileMetaInfoQueryManager.LIZLLL(39, src, true);
                                            pair = TuplesKt.to(Double.valueOf(s0(c0qw5LIZLLL.LIZIZ)), Double.valueOf(s0(c0qw5LIZLLL.LIZ)));
                                        }
                                        C1G59.LJIILIIL(c0ghi5, this.d + ", " + pair);
                                        if (pair != null) {
                                            try {
                                                if (pair.getFirst().doubleValue() > 0.0d && pair.getSecond().doubleValue() > 0.0d) {
                                                    infiniClipOriginalData.setLatlngPlain(pair);
                                                    StringBuilder sb6 = new StringBuilder();
                                                    Map<Character, String> map3 = C373780EeL.LIZ;
                                                    sb6.append(C373780EeL.LIZ(pair.getFirst().doubleValue()));
                                                    try {
                                                        sb6.append('-');
                                                        sb6.append(C373780EeL.LIZ(pair.getSecond().doubleValue()));
                                                        infiniClipOriginalData.setLatlng(sb6.toString());
                                                        C0TMF c0tmf3 = new C0TMF();
                                                        c0tmf3.LIZ = infiniClipOriginalData.getLatlng();
                                                        c0tmf3.LIZIZ = pair;
                                                        map2.put(src, c0tmf3);
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.com7.mediaexifprocess.MediaExifProcessComponent", "processLatLng", "java/lang/Throwable", ProfileManager.VERSION);
                                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                        i2 = 1;
                                                        i = 0;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.com7.mediaexifprocess.MediaExifProcessComponent", "processLatLng", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                i2 = 1;
                                                i = 0;
                                            }
                                        }
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            }
                            i2 = 1;
                            i = 0;
                        }
                    }
                    try {
                        Result.m1866constructorimpl(Boolean.valueOf(((LinkedHashMap) C0TME.LIZ).keySet().retainAll(linkedHashSet)));
                        return;
                    } catch (Throwable th5) {
                        CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.sho.ui.com.com7.mediaexifprocess.LatlngCache", "cle1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th5));
                        return;
                    }
                }
                throw new IllegalStateException();
            }
            ((EditModelPublishData) publishData).getEditModel();
            throw new UnsupportedBranchException();
        }
    }

    public C0TMD(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = C680170QfM.LIZ(diContainer, C0SRB.class);
        this.d = "FileProcessComponent";
    }

    public static double s0(double d) {
        String str = String.format("%.6f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return Double.parseDouble(str);
    }
}
