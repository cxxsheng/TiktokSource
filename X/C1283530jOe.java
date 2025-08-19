package X;

import com.bytedance.apm6.consumer.slardar.config.SlardarHandlerConfig;
import com.bytedance.apm6.consumer.slardar.config.SlardarHandlerConfigService;
import com.bytedance.apm6.hub.config.internal.ConfigManager;

/* renamed from: X.0jOe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283530jOe implements SlardarHandlerConfigService {
    public volatile SlardarHandlerConfig LIZ;

    @Override // com.bytedance.apm6.consumer.slardar.config.SlardarHandlerConfigService
    public final SlardarHandlerConfig getConfig() {
        return this.LIZ;
    }

    public C1283530jOe() {
        ConfigManager.getInstance().init();
        ConfigManager.getInstance().registerConfigListener(new InterfaceC1267160iyF() { // from class: X.0jPu
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0101  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0216  */
            /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r7v8, types: [java.util.List] */
            @Override // X.InterfaceC1267160iyF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(org.json.JSONObject r18) {
                /*
                    Method dump skipped, instructions count: 538
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1284310jPu.LIZ(org.json.JSONObject):void");
            }
        });
    }
}
