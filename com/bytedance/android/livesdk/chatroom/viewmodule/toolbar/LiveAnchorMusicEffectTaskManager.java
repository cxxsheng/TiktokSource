package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.C1424090n3M;
import X.C1424440n3v;
import X.InterfaceC1424080n3L;
import X.InterfaceC1424100n3N;
import Y.AConsumerS112S0100000_25;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveAnchorMusicEffectTaskManager {
    public static final List<String> LIZLLL = new ArrayList();
    public InterfaceC1424100n3N LIZIZ;
    public final C1424090n3M LIZ = new InterfaceC1424100n3N() { // from class: X.0n3M
        @Override // X.InterfaceC1424100n3N
        public final void onFinish() {
            InterfaceC1424100n3N interfaceC1424100n3N;
            List<InterfaceC1424080n3L> list = this.LIZ.LIZJ;
            ArrayList arrayList = new ArrayList();
            for (InterfaceC1424080n3L interfaceC1424080n3L : list) {
                if (!interfaceC1424080n3L.isFinished()) {
                    arrayList.add(interfaceC1424080n3L);
                }
            }
            if (arrayList.isEmpty() && (interfaceC1424100n3N = this.LIZ.LIZIZ) != null) {
                interfaceC1424100n3N.onFinish();
            }
        }
    };
    public final List<InterfaceC1424080n3L> LIZJ = new ArrayList();

    /* loaded from: classes19.dex */
    public static final class Companion {
        public static void LIZ() {
            List<String> list = LiveAnchorMusicEffectTaskManager.LIZLLL;
            final List list2 = CollectionsKt___CollectionsKt.toList(list);
            ((ArrayList) list).clear();
            if (list2.isEmpty()) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(Single.create(new SingleOnSubscribe() { // from class: X.0IEq
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Boolean> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    for (String str : list2) {
                        try {
                            if ("mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState()) && !TextUtils.isEmpty(str)) {
                                File file = new File(str);
                                if (file.exists() && file.canWrite()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.FileUtils", "issdcwri", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    emitter.onSuccess(Boolean.TRUE);
                }
            }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(110), 1), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(111), 1)), "subscribe(...)");
        }
    }

    public final void LIZ(InterfaceC1424080n3L task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task instanceof C1424440n3v) {
            ((ArrayList) this.LIZJ).add(task);
        } else {
            ((ArrayList) this.LIZJ).add(0, task);
        }
    }
}
