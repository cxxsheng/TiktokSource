package X;

import android.util.LongSparseArray;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.Cmd;
import com.bytedance.android.xr.xrsdk_api.model.CmdData;
import com.bytedance.android.xr.xrsdk_api.model.CmdType;
import com.bytedance.android.xr.xrsdk_api.model.StopRingBody;
import com.bytedance.android.xr.xrsdk_api.model.StopRingReason;
import com.bytedance.android.xr.xrsdk_api.model.ToastBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xHB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817060xHB {
    public static final C1817060xHB LIZ = new C1817060xHB();
    public static final String LIZIZ = "CmdManager";
    public static final Set<InterfaceC1817160xHL> LIZJ = Collections.synchronizedSet(new LinkedHashSet());

    public static void LIZ(String cmdContentStr, String sequenceId) {
        int value;
        StopRingBody stop_ring_body;
        ToastBody toast_body;
        Intrinsics.checkNotNullParameter(cmdContentStr, "cmdContentStr");
        Intrinsics.checkNotNullParameter(sequenceId, "sequenceId");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive CMD: ");
        sb.append(cmdContentStr);
        sb.append(", sequenceId: ");
        sb.append(sequenceId);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
        Gson gson = C1815290xEK.LIZ;
        Cmd cmd = (Cmd) C1817140xHJ.LIZIZ(Cmd.class, cmdContentStr);
        if (sequenceId.length() == 0) {
            int i = C1816590xGQ.LIZ;
            C1816590xGQ.LIZ(cmd.getCall_id(), cmd.getSequence_id());
        } else {
            LongSparseArray<HashMap<String, Integer>> longSparseArray = C1816570xGO.LIZ;
            if (!C1816570xGO.LIZ(cmd.getCall_id(), sequenceId)) {
                return;
            }
        }
        CmdType cmdTypeFromValue = CmdType.fromValue(cmd.getCmd_type());
        String strValueOf = String.valueOf(cmd.getCall_id());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("notifyCmdListener {");
        sb2.append(cmd);
        sb2.append("} ");
        xrRtcLogger.LIZIZ(strValueOf, str, StringBuilderCache.release(sb2));
        Set<InterfaceC1817160xHL> cmdListener = LIZJ;
        Intrinsics.checkNotNullExpressionValue(cmdListener, "cmdListener");
        for (InterfaceC1817160xHL interfaceC1817160xHL : cmdListener) {
            if (cmdTypeFromValue != null) {
                int i2 = C1819750xLW.LIZ[cmdTypeFromValue.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 == 5) {
                                    interfaceC1817160xHL.LIZIZ(cmd.getCall_id());
                                }
                            } else {
                                interfaceC1817160xHL.LIZ(cmd.getCall_id());
                            }
                        } else {
                            interfaceC1817160xHL.LIZ(cmd.getCall_id());
                        }
                    } else {
                        long call_id = cmd.getCall_id();
                        CmdData data = cmd.getData();
                        if (data != null && (stop_ring_body = data.getStop_ring_body()) != null) {
                            value = stop_ring_body.getReason();
                        } else {
                            value = StopRingReason.NOT_USED.getValue();
                        }
                        interfaceC1817160xHL.LIZJ(value, call_id);
                    }
                } else {
                    CmdData data2 = cmd.getData();
                    if (data2 != null && (toast_body = data2.getToast_body()) != null) {
                        interfaceC1817160xHL.LIZLLL(cmd.getCall_id(), toast_body.getText());
                    }
                }
            }
        }
    }
}
