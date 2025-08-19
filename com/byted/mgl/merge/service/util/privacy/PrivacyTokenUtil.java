package com.byted.mgl.merge.service.util.privacy;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.platform.internal.AMglInvCallerService;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class PrivacyTokenUtil {
    public static final PrivacyTokenUtil INSTANCE = new PrivacyTokenUtil();
    public static final HashMap<String, String> mTokenMap = new HashMap<>();
    public static final Lazy mTokenMedia$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(9));
    public static final Lazy mTokenAudio$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(3));
    public static final Lazy mTokenCamera$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(4));
    public static final Lazy mTokenClipboard$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(5));
    public static final Lazy mTokenDevice$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(6));
    public static final Lazy mTokenLocation$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(8));
    public static final Lazy mTokenPermit$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(10));
    public static final Lazy mTokenInstaller$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(7));
    public static final Lazy mTokenStorage$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(11));

    private final String getMTokenAudio() {
        return (String) mTokenAudio$delegate.getValue();
    }

    private final String getMTokenCamera() {
        return (String) mTokenCamera$delegate.getValue();
    }

    private final String getMTokenClipboard() {
        return (String) mTokenClipboard$delegate.getValue();
    }

    private final String getMTokenDevice() {
        return (String) mTokenDevice$delegate.getValue();
    }

    private final String getMTokenInstaller() {
        return (String) mTokenInstaller$delegate.getValue();
    }

    private final String getMTokenLocation() {
        return (String) mTokenLocation$delegate.getValue();
    }

    private final String getMTokenMedia() {
        return (String) mTokenMedia$delegate.getValue();
    }

    private final String getMTokenPermit() {
        return (String) mTokenPermit$delegate.getValue();
    }

    private final String getMTokenStorage() {
        return (String) mTokenStorage$delegate.getValue();
    }

    public final String getAudioToken(String str) {
        if (str == null) {
            return getMTokenAudio();
        }
        String tokenFromMap = getTokenFromMap(str);
        if (tokenFromMap == null) {
            return getMTokenAudio();
        }
        return tokenFromMap;
    }

    public final String getCameraToken(String str) {
        if (str == null) {
            return getMTokenCamera();
        }
        String tokenFromMap = getTokenFromMap(str);
        if (tokenFromMap == null) {
            return getMTokenCamera();
        }
        return tokenFromMap;
    }

    public final String getClipboardToken(String str) {
        if (str == null) {
            return getMTokenClipboard();
        }
        String tokenFromMap = getTokenFromMap(str);
        if (tokenFromMap == null) {
            return getMTokenClipboard();
        }
        return tokenFromMap;
    }

    public final String getDevInfoToken(String str) {
        if (str == null) {
            return getMTokenDevice();
        }
        String tokenFromMap = getTokenFromMap(str);
        if (tokenFromMap == null) {
            return getMTokenDevice();
        }
        return tokenFromMap;
    }

    public final String getInstallerToken(String str) {
        if (str == null) {
            return getMTokenInstaller();
        }
        String tokenFromMap = getTokenFromMap(str);
        if (tokenFromMap == null) {
            return getMTokenInstaller();
        }
        return tokenFromMap;
    }

    public final String getLocToken(String str) {
        if (str == null) {
            return getMTokenLocation();
        }
        String tokenFromMap = getTokenFromMap(str);
        if (tokenFromMap == null) {
            return getMTokenLocation();
        }
        return tokenFromMap;
    }

    public final String getMediaToken(String str) {
        if (str == null) {
            return getMTokenMedia();
        }
        String tokenFromMap = getTokenFromMap(str);
        if (tokenFromMap == null) {
            return getMTokenMedia();
        }
        return tokenFromMap;
    }

    public final String getPermitToken(String str) {
        if (str == null) {
            return getMTokenPermit();
        }
        String tokenFromMap = getTokenFromMap(str);
        if (tokenFromMap == null) {
            return getMTokenPermit();
        }
        return tokenFromMap;
    }

    public final String getStorageToken(String str) {
        if (str == null) {
            return getMTokenStorage();
        }
        String tokenFromMap = getTokenFromMap(str);
        if (tokenFromMap == null) {
            return getMTokenStorage();
        }
        return tokenFromMap;
    }

    private final String getTokenFromMap(String str) {
        HashMap<String, String> map = mTokenMap;
        if (!map.isEmpty()) {
            return map.get(str);
        }
        synchronized (this) {
            if (!map.isEmpty()) {
                return map.get(str);
            }
            JSONObject settings = ((AMglInvCallerService) BdpManager.getInst().getService(AMglInvCallerService.class)).getSettings("mgl_privacy_token_map");
            if (settings != null) {
                Iterator<String> itKeys = settings.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(next, "it.next()");
                    String str2 = next;
                    String strOptString = settings.optString(str2);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(k)");
                    if (!StringsKt__StringsKt.isBlank(strOptString)) {
                        mTokenMap.put(str2, strOptString);
                    }
                }
            }
            return mTokenMap.get(str);
        }
    }
}
