package Y;

import X.C1765280vvf;
import X.C1766020vwr;
import X.C1766150vx4;
import X.C2317371Fga;
import X.C302200zZ;
import android.app.Activity;
import android.app.Application;
import androidx.appcompat.app.AppCompatActivity;
import com.byted.mgl.merge.service.api.im.BdpImGroupService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaPermissionService;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.gson.Gson;
import com.ss.android.ttve.nativePort.TEEffectUtils;
import com.ss.android.ugc.aweme.experiment.EffectAMGDiskCacheConfigModel;
import com.ss.android.ugc.aweme.legoimpl.task.CleanEffectsTask;
import com.ss.android.ugc.aweme.minigame.merge.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.port.in.CameraGson;
import com.ss.android.vesdk.VESDK;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class AObjectS514S0100000_35 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static final Object invoke$2(AObjectS514S0100000_35 aObjectS514S0100000_35) {
        ((MainProcessProxyActivity) aObjectS514S0100000_35.l0).W3(null, false);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS514S0100000_35 aObjectS514S0100000_35) {
        ((BdpImGroupService.JoinUnionGroupListener) aObjectS514S0100000_35.l0).onCancel();
        ((BdpImGroupService.JoinUnionGroupListener) aObjectS514S0100000_35.l0).onDismiss();
        return null;
    }

    public static final Object invoke$7(AObjectS514S0100000_35 aObjectS514S0100000_35) {
        ((com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity) aObjectS514S0100000_35.l0).W3(null, false);
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS514S0100000_35 aObjectS514S0100000_35) {
        EffectAMGDiskCacheConfigModel effectAMGDiskCacheConfigModel = (EffectAMGDiskCacheConfigModel) aObjectS514S0100000_35.l0;
        boolean z = CleanEffectsTask.a;
        if (effectAMGDiskCacheConfigModel.getEnable()) {
            TEEffectUtils.clearDiskCache(new C1765280vvf(effectAMGDiskCacheConfigModel.getTimeoutInDay() * 24 * 3600, effectAMGDiskCacheConfigModel.getMaxSizeKB()));
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS514S0100000_35 aObjectS514S0100000_35) {
        MainProcessProxyActivity mainProcessProxyActivity = (MainProcessProxyActivity) aObjectS514S0100000_35.l0;
        mainProcessProxyActivity.getClass();
        ((BdpBpeaPermissionService) BdpManager.getInst().getService(BdpBpeaPermissionService.class)).requestPermissionsByActivityCompat(mainProcessProxyActivity, new String[]{"android.permission.READ_CONTACTS"}, 1, "bpea-miniapp_checkContactPermission_permission");
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS514S0100000_35 aObjectS514S0100000_35) {
        Application application = ((Activity) ((ObjectContainer) aObjectS514S0100000_35.l0).LJII(null, AppCompatActivity.class)).getApplication();
        C1766150vx4 c1766150vx4 = C1766150vx4.LIZ;
        Object value = new CameraGson().LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C1766020vwr.LIZIZ(application, (Gson) value, C2317371Fga.LJJIIJZLJL).LIZJ(c1766150vx4.LIZ());
        VESDK.setEffectJsonConfig(C302200zZ.LIZ());
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS514S0100000_35 aObjectS514S0100000_35) {
        Application application = ((Activity) ((ObjectContainer) aObjectS514S0100000_35.l0).LJII(null, AppCompatActivity.class)).getApplication();
        C1766150vx4 c1766150vx4 = C1766150vx4.LIZ;
        Object value = new CameraGson().LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C1766020vwr.LIZIZ(application, (Gson) value, C2317371Fga.LJJIIJZLJL).LIZJ(c1766150vx4.LIZ());
        VESDK.setEffectJsonConfig(C302200zZ.LIZ());
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS514S0100000_35 aObjectS514S0100000_35) {
        com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity mainProcessProxyActivity = (com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity) aObjectS514S0100000_35.l0;
        mainProcessProxyActivity.getClass();
        ((BdpBpeaPermissionService) BdpManager.getInst().getService(BdpBpeaPermissionService.class)).requestPermissionsByActivityCompat(mainProcessProxyActivity, new String[]{"android.permission.READ_CONTACTS"}, 1, "bpea-miniapp_checkContactPermission_permission");
        return Unit.INSTANCE;
    }

    public AObjectS514S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
