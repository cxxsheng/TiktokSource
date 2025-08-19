package X;

import android.app.Activity;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.google.common.collect.Lists;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kyh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344320kyh extends AbstractC1344390kyo {
    @Override // X.AbstractC1344390kyo
    public final void LIZLLL(final ScanResult data, String gradeKey) {
        final InterfaceC1342010kuy reuseStickerHelper;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(gradeKey, "gradeKey");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && (reuseStickerHelper = ShareProxyService.shareService().getReuseStickerHelper(currentActivity, "scan")) != null) {
            reuseStickerHelper.LJFF(false);
            reuseStickerHelper.LJIIIZ(new InterfaceC1343590kxW() { // from class: X.0kyi
                @Override // X.InterfaceC1343590kxW
                public final void LIZ(Effect effect, String str) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("creation_id", str);
                    eventMapBuilderNewBuilder.appendParam("shoot_way", "scan");
                    eventMapBuilderNewBuilder.appendParam("prop_id", data.LJI);
                    eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.action.StickerSchemaAction", "com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.action.StickerSchemaAction$startRecordAct$1$1$1", "onIntercept", "(Ljava/lang/String;Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)V", "0");
                }
            });
            reuseStickerHelper.LJIILJJIL(this.LIZJ);
            final RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
            renamedArrayMap.put(Scene.SCENE_SERVICE, "qrcode");
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "StickerSchemaAction_startRecordAct");
            transmitHandler.post(new Runnable() { // from class: X.0kyj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1342010kuy interfaceC1342010kuy = reuseStickerHelper;
                    ArrayList arrayListLIZ = Lists.LIZ(data.LJI);
                    Intrinsics.checkNotNullExpressionValue(arrayListLIZ, "newArrayList(...)");
                    interfaceC1342010kuy.LJIIZILJ(arrayListLIZ, renamedArrayMap);
                }
            });
        }
    }
}
