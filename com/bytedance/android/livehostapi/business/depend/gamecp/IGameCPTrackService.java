package com.bytedance.android.livehostapi.business.depend.gamecp;

import X.C19653311o8;
import X.InterfaceC1460390nzu;
import android.view.View;
import java.util.Map;
import kotlin.Deprecated;

/* loaded from: classes25.dex */
public interface IGameCPTrackService {

    public static final class DefaultImpls {
    }

    Map<String, String> LIZ(View view, String str);

    void LJIIL(View view, String str, Map<String, String> map);

    void LJIJJLI(Map<String, String> map);

    @Deprecated(message = "use monitorAppear代替")
    C19653311o8 LJJI(long j, float f, boolean z, boolean z2);

    Map<String, Object> getViewTrackData(View view);

    void sendLog(String str, Map<String, String> map);

    /* renamed from: com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ Map getGPCommonParams$default(IGameCPTrackService iGameCPTrackService, View view, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    str = null;
                }
                return iGameCPTrackService.LIZ(view, str);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGPCommonParams");
        }

        public static /* synthetic */ InterfaceC1460390nzu newGPViewAppearObserver$default(IGameCPTrackService iGameCPTrackService, long j, boolean z, float f, boolean z2, int i, Object obj) {
            boolean z3 = z2;
            float f2 = f;
            boolean z4 = z;
            long j2 = j;
            if (obj == null) {
                if ((i & 1) != 0) {
                    j2 = 200;
                }
                if ((i & 2) != 0) {
                    z4 = true;
                }
                if ((i & 4) != 0) {
                    f2 = 0.5f;
                }
                if ((i & 8) != 0) {
                    z3 = false;
                }
                return iGameCPTrackService.LJJI(j2, f2, z4, z3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newGPViewAppearObserver");
        }
    }
}
