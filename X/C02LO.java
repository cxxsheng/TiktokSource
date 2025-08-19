package X;

import X.C02LQ;
import com.bytedance.android.latch.prefetch.internal.ProcessManager;
import com.bytedance.android.latch.prefetch.internal.UriWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02LO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02LO implements C02LS {
    public final C02LQ LIZ;
    public final C02LN LIZIZ;

    public C02LO(ProcessManager processManager, C02LJ configManager) {
        Intrinsics.checkNotNullParameter(processManager, "processManager");
        Intrinsics.checkNotNullParameter(configManager, "configManager");
        this.LIZ = processManager;
        this.LIZIZ = configManager;
        final WeakReference weakReference = null;
        configManager.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.latch.prefetch.internal.PrefetchHandler$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [X.02LP] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C02LQ c02lq = this.this$0.LIZ;
                final WeakReference<Function0<Unit>> weakReference2 = weakReference;
                c02lq.LIZIZ(new Function0<Unit>() { // from class: X.02LP
                    @Override // kotlin.jvm.functions.Function0
                    public final Unit invoke() {
                        Function0<Unit> function0;
                        WeakReference<Function0<Unit>> weakReference3 = weakReference2;
                        if (weakReference3 != null && (function0 = weakReference3.get()) != null) {
                            function0.invoke();
                        }
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C02LS
    public final C02LM LIZ(String pageUrl, InterfaceC618002Ml dataHolder) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start prefetch, page url: ");
        sb.append(pageUrl);
        C02LG.LIZ(StringBuilderCache.release(sb));
        C02LM c02lmLIZ = this.LIZIZ.LIZ(new UriWrapper(pageUrl), dataHolder);
        if (c02lmLIZ == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("No config found for page ");
            sb2.append(pageUrl);
            sb2.append(", skipping...");
            String message = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(message, "message");
            C02LG.LIZ.onLog(message);
            return null;
        }
        return c02lmLIZ;
    }

    @Override // X.C02LS
    public final void LIZIZ(String pageUrl, C02LM config, InterfaceC618002Ml dataHolder, InterfaceC617402Mf bridge) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        UriWrapper uriWrapper = new UriWrapper(pageUrl);
        Map<String, C617302Me> map = config.LIZIZ;
        JSONObject jSONObject = config.LIZJ;
        SortedMap sortedMap = (SortedMap) uriWrapper.LIZLLL.getValue();
        this.LIZ.LIZ();
        for (Map.Entry<String, C617302Me> entry : map.entrySet()) {
            C02LQ c02lq = this.LIZ;
            C617302Me value = entry.getValue();
            String strLIZ = C02LX.LIZ(entry.getKey(), jSONObject);
            if (strLIZ == null) {
                strLIZ = "0";
            }
            c02lq.LIZJ(pageUrl, sortedMap, dataHolder, bridge, value, strLIZ);
        }
    }
}
