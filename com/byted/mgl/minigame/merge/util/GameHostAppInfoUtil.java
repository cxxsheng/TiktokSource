package com.byted.mgl.minigame.merge.util;

import android.text.TextUtils;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.info.ICallHostInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GameHostAppInfoUtil {
    public static ICallHostInfo callHostInfo;
    public static final GameHostAppInfoUtil INSTANCE = new GameHostAppInfoUtil();
    public static String sDeviceId = "";
    public static String sInstallId = "";

    public final String getDeviceId() {
        int i;
        boolean z;
        int i2;
        boolean z2;
        if (!TextUtils.isEmpty(sDeviceId)) {
            return sDeviceId;
        }
        String did = HostAppInfoUtil.getHostInfo().getDeviceId("");
        if (isValid(did)) {
            Intrinsics.checkNotNullExpressionValue(did, "did");
            int length = did.length() - 1;
            int i3 = 0;
            boolean z3 = false;
            while (i3 <= length) {
                if (!z3) {
                    i2 = i3;
                } else {
                    i2 = length;
                }
                if (Intrinsics.compare((int) did.charAt(i2), 32) <= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z3) {
                    if (!z2) {
                        z3 = true;
                    } else {
                        i3++;
                    }
                } else {
                    if (!z2) {
                        break;
                    }
                    length--;
                }
            }
            String string = did.subSequence(i3, length + 1).toString();
            sDeviceId = string;
            return string;
        }
        if (callHostInfo == null) {
            callHostInfo = (ICallHostInfo) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(ICallHostInfo.class);
        }
        try {
            ICallHostInfo iCallHostInfo = callHostInfo;
            if (iCallHostInfo != null) {
                did = iCallHostInfo.getDeviceId();
            } else {
                did = null;
            }
        } catch (IpcException e) {
            BdpLogger.e("HostAppInfoUtil", "get deviceId ipc error", e);
        }
        if (isValid(did)) {
            Intrinsics.checkNotNullExpressionValue(did, "did");
            int length2 = did.length() - 1;
            int i4 = 0;
            boolean z4 = false;
            while (i4 <= length2) {
                if (!z4) {
                    i = i4;
                } else {
                    i = length2;
                }
                if (Intrinsics.compare((int) did.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z4) {
                    if (!z) {
                        z4 = true;
                    } else {
                        i4++;
                    }
                } else {
                    if (!z) {
                        break;
                    }
                    length2--;
                }
            }
            String string2 = did.subSequence(i4, length2 + 1).toString();
            sDeviceId = string2;
            return string2;
        }
        BdpLogger.e("HostAppInfoUtil", "No legal deviceId is found.");
        return sDeviceId;
    }

    public final String getInstallId() {
        int i;
        boolean z;
        int i2;
        boolean z2;
        if (!TextUtils.isEmpty(sInstallId)) {
            return sInstallId;
        }
        String iid = HostAppInfoUtil.getHostInfo().getInstallId();
        if (isValid(iid)) {
            Intrinsics.checkNotNullExpressionValue(iid, "iid");
            int length = iid.length() - 1;
            int i3 = 0;
            boolean z3 = false;
            while (i3 <= length) {
                if (!z3) {
                    i2 = i3;
                } else {
                    i2 = length;
                }
                if (Intrinsics.compare((int) iid.charAt(i2), 32) <= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z3) {
                    if (!z2) {
                        z3 = true;
                    } else {
                        i3++;
                    }
                } else {
                    if (!z2) {
                        break;
                    }
                    length--;
                }
            }
            String string = iid.subSequence(i3, length + 1).toString();
            sInstallId = string;
            return string;
        }
        if (callHostInfo == null) {
            callHostInfo = (ICallHostInfo) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(ICallHostInfo.class);
        }
        try {
            ICallHostInfo iCallHostInfo = callHostInfo;
            Intrinsics.checkNotNull(iCallHostInfo);
            iid = iCallHostInfo.getInstallId();
        } catch (IpcException unused) {
            BdpLogger.e("HostAppInfoUtil", "get installId ipc error");
        }
        if (isValid(iid)) {
            Intrinsics.checkNotNullExpressionValue(iid, "iid");
            int length2 = iid.length() - 1;
            int i4 = 0;
            boolean z4 = false;
            while (i4 <= length2) {
                if (!z4) {
                    i = i4;
                } else {
                    i = length2;
                }
                if (Intrinsics.compare((int) iid.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z4) {
                    if (!z) {
                        z4 = true;
                    } else {
                        i4++;
                    }
                } else {
                    if (!z) {
                        break;
                    }
                    length2--;
                }
            }
            String string2 = iid.subSequence(i4, length2 + 1).toString();
            sInstallId = string2;
            return string2;
        }
        BdpLogger.e("HostAppInfoUtil", "No legal installId is found.");
        return sInstallId;
    }

    private final boolean isValid(String str) {
        int i;
        boolean z;
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            int length = str.length() - 1;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length) {
                if (!z2) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i2++;
                    }
                } else {
                    if (!z) {
                        break;
                    }
                    length--;
                }
            }
            if (TextUtils.isDigitsOnly(str.subSequence(i2, length + 1).toString())) {
                return true;
            }
            BdpLogger.e("HostAppInfoUtil", "Illegal format DID: ", str);
            return false;
        }
        BdpLogger.e("HostAppInfoUtil", "DID is empty.");
        return false;
    }
}
