package Y;

import X.C1782700wNl;
import X.InterfaceC1787130wUu;
import android.app.Activity;
import android.content.Intent;
import android.os.Binder;
import android.view.ViewGroup;
import com.oplus.pantanal.seedling.util.Logger;
import com.oplus.pantanal.seedling.util.e;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.cut_downloader.AbsDownloadService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ARunnableS167S0200000_35 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$3(ARunnableS167S0200000_35 aRunnableS167S0200000_35) {
        MiniAppService.lambda$startActivityWithSnapshot$1((Activity) aRunnableS167S0200000_35.l0, (Intent) aRunnableS167S0200000_35.l1);
    }

    public static final void run$4(ARunnableS167S0200000_35 aRunnableS167S0200000_35) {
        MiniAppService.lambda$startActivityWithSnapshot$0((Activity) aRunnableS167S0200000_35.l0, (Intent) aRunnableS167S0200000_35.l1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$2(ARunnableS167S0200000_35 aRunnableS167S0200000_35) {
        TECameraServer tECameraServer = (TECameraServer) aRunnableS167S0200000_35.l0;
        Runnable runnable = (Runnable) aRunnableS167S0200000_35.l1;
        TECameraServer tECameraServer2 = TECameraServer.INSTANCE;
        tECameraServer.collectCameraCapabilities(runnable);
    }

    public static final void run$0(ARunnableS167S0200000_35 aRunnableS167S0200000_35) {
        ((ViewGroup) aRunnableS167S0200000_35.l1).addView(((C1782700wNl) aRunnableS167S0200000_35.l0).LIZIZ, new ViewGroup.LayoutParams(-1, -1));
    }

    public static final void run$1(ARunnableS167S0200000_35 aRunnableS167S0200000_35) {
        final Function1 run = (Function1) aRunnableS167S0200000_35.l0;
        final Object obj = aRunnableS167S0200000_35.l1;
        Intrinsics.checkNotNullParameter(run, "$run");
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.oplus.pantanal.seedling.util.b$a
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                run.invoke(obj);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                a();
                return Unit.INSTANCE;
            }
        };
        Lazy lazy = e.LIZ;
        try {
            function0.invoke();
        } catch (Throwable th) {
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Logger.INSTANCE.e(Intrinsics.stringPlus("SEEDLING_SUPPORT_SDK(3000004)", "_ERR"), Intrinsics.stringPlus("run action has error:", thM1869exceptionOrNullimpl.getMessage()));
            }
        }
    }

    public static final void run$5(ARunnableS167S0200000_35 aRunnableS167S0200000_35) {
        AbsDownloadService this$0 = (AbsDownloadService) aRunnableS167S0200000_35.l0;
        InterfaceC1787130wUu interfaceC1787130wUu = (InterfaceC1787130wUu) aRunnableS167S0200000_35.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        List<InterfaceC1787130wUu> arrayList = (List) ((LinkedHashMap) this$0.b).get(Integer.valueOf(Binder.getCallingPid()));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this$0.b.put(Integer.valueOf(Binder.getCallingPid()), arrayList);
        }
        arrayList.add(interfaceC1787130wUu);
    }

    public ARunnableS167S0200000_35(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
