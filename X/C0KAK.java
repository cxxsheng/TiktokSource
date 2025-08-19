package X;

import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import defpackage.s1;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KAK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KAK extends s1 {
    public final String c = "ug.cleanLocalStorage";
    public volatile boolean d;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.c;
    }

    public static void LIZ(File file, Function1 function1) {
        if (file == null || !file.exists() || ((Boolean) function1.invoke(file)).booleanValue()) {
            return;
        }
        if (file.isFile()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return;
        }
        if (!file.isDirectory()) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                LIZ((File) it.next(), function1);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CampaignLogger.INSTANCE.d("ug.cleanLocalStorage", "handle start");
        Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(166), 5)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(this, (C0KAK) callback, (CompletionBlock<C0K9S>) 39), 15), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(callback, (CompletionBlock<Object>) 142), 15));
    }
}
