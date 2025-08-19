package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269951DmI {
    @JvmStatic
    public static final String LIZ(int i, boolean z) {
        if (i == 400) {
            return "method_illegal_access";
        }
        if (i == 401) {
            return "method_invocation_fail";
        }
        if (i == 404) {
            return "method_not_found";
        }
        switch (i) {
            case 505:
                return !z ? "server_response_null" : "client_response_callback_null";
            case 506:
                return "server_response_too_large";
            case 507:
                return "client_transact_too_large";
            default:
                return "unsuccessful_response";
        }
    }

    @JvmStatic
    public static final String LIZIZ(String failType) {
        Intrinsics.checkNotNullParameter(failType, "failType");
        switch (failType.hashCode()) {
            case -1858745790:
                if (!failType.equals("get_binder_in_main_thread")) {
                    return "Phase {All Time}";
                }
                return "Phase {getting transfer}";
            case -1349320158:
                if (!failType.equals("null_binder_in_service_connected")) {
                    return "Phase {All Time}";
                }
                return "Phase {getting transfer}";
            case -921291357:
                if (!failType.equals("remote_call_wait_overtime")) {
                    return "Phase {All Time}";
                }
                return "Phase {getting transfer}";
            case 48248335:
                if (!failType.equals("method_invocation_fail")) {
                    return "Phase {All Time}";
                }
                return "Phase {server method invoke}";
            case 280787127:
                if (!failType.equals("client_response_callback_null")) {
                    return "Phase {All Time}";
                }
                return "Phase {server callback to client}";
            case 318541163:
                if (!failType.equals("method_illegal_access")) {
                    return "Phase {All Time}";
                }
                return "Phase {server method invoke}";
            case 490092813:
                if (!failType.equals("unsuccessful_response")) {
                    return "Phase {All Time}";
                }
                return "Phase {client receive server's response}";
            case 548240073:
                if (!failType.equals("server_response_null")) {
                    return "Phase {All Time}";
                }
                return "Phase {client transfer request} or Phase {server transfer response}";
            case 1129242936:
                if (!failType.equals("method_not_found")) {
                    return "Phase {All Time}";
                }
                return "Phase {server before method invoke}";
            case 1625540615:
                if (!failType.equals("ICallback_callback_fail")) {
                    return "Phase {All Time}";
                }
                return "Phase {server callback to client}";
            case 1654903950:
                if (!failType.equals("server_response_too_large")) {
                    return "Phase {All Time}";
                }
                return "Phase {server transfer response}";
            case 1755772574:
                if (!failType.equals("iTransfer_transact_error")) {
                    return "Phase {All Time}";
                }
                return "Phase {client transfer request} or Phase {server transfer response}";
            case 1955988591:
                if (!failType.equals("client_transact_too_large")) {
                    return "Phase {All Time}";
                }
                return "Phase {client transfer request}";
            case 1983305397:
                if (!failType.equals("unable_to_bind")) {
                    return "Phase {All Time}";
                }
                return "Phase {getting transfer}";
            case 2074885648:
                if (!failType.equals("server_not_find_ICallback")) {
                    return "Phase {All Time}";
                }
                return "Phase {server callback to client}";
            default:
                return "Phase {All Time}";
        }
    }
}
