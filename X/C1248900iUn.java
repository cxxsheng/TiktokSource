package X;

import com.bytedance.timon.network.hook.api.config.Constant$HookType;

/* renamed from: X.0iUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1248900iUn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Constant$HookType.values().length];
        LIZ = iArr;
        iArr[Constant$HookType.TTNET.ordinal()] = 1;
        iArr[Constant$HookType.OKHTTP.ordinal()] = 2;
        iArr[Constant$HookType.URL_CONNECTION.ordinal()] = 3;
        iArr[Constant$HookType.WEBVIEW.ordinal()] = 4;
    }
}
