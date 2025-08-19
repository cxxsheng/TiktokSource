package com.bytedance.android.live.broadcastgame.opengame;

import X.InterfaceC1162204Zt;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.app.Dialog;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public final class OpenOpenPlatformGameUtils {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.bytedance.android.livesdk.widget.LiveLoadingDialog] */
    public static void LIZ() {
        T tSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        Observable<Boolean> observableOnValueChanged;
        Observable<Boolean> observableObserveOn;
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ?? liveLoadingDialog = new LiveLoadingDialog(activityLIZLLL);
        objectRef2.element = liveLoadingDialog;
        liveLoadingDialog.setLoadingText("加载中");
        ALogger.i("OpenOpenPlatformGameUtils", String.valueOf(activityLIZLLL));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((Dialog) objectRef2.element);
        ALambdaS528S0200000_3 aLambdaS528S0200000_3 = new ALambdaS528S0200000_3(objectRef, (Ref.ObjectRef<Disposable>) objectRef2, (Ref.ObjectRef<Dialog>) 2);
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162204ZtFl1 = interactGameContextLIZJ.fl1()) != null && (observableOnValueChanged = interfaceC1162204ZtFl1.onValueChanged()) != null && (observableObserveOn = observableOnValueChanged.observeOn(AndroidSchedulers.mainThread())) != null) {
            tSubscribe = observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(aLambdaS528S0200000_3, (Function0<Unit>) 520), 232));
        } else {
            tSubscribe = 0;
        }
        objectRef.element = tSubscribe;
        UtilityKotlinExtentionsKt.LJIIZILJ(PageSessionHandleDelay.DEFAULT, false, false, new ALambdaS861S0100000_30(aLambdaS528S0200000_3, (Function0<Unit>) 337));
    }
}
