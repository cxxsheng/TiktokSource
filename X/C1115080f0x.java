package X;

import com.bytedance.ies.nle.editor_jni.NLEResourceCallback;
import com.bytedance.ies.nle.editor_jni.NLEResourceManager;
import com.ss.android.ugc.asve.editor.nlepro.resource.ResourceType;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0f0x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115080f0x extends NLEResourceManager {
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceManager
    public final int cancelTask(String str) {
        return 0;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceManager
    public final String fetchResource(final String str, final NLEResourceCallback nLEResourceCallback) {
        ResourceType resourceType;
        if (str == null) {
            return null;
        }
        if (StringsKt__StringsKt.isBlank(str)) {
            resourceType = ResourceType.UNKNOWN;
        } else if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "effect_platform", false, 2, (Object) null)) {
            resourceType = ResourceType.EP;
        } else if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "music", false, 2, (Object) null)) {
            resourceType = ResourceType.BGM;
        } else {
            resourceType = ResourceType.UNKNOWN;
        }
        int i = C775170UMe.LIZ[resourceType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            InterfaceC708860RkX interfaceC708860RkX = C1115070f0w.LIZ;
            if (interfaceC708860RkX != null) {
                interfaceC708860RkX.LIZ(StringsKt__StringsKt.substringAfter$default(str, "=", (String) null, 2, (Object) null), new InterfaceC708840RkV() { // from class: X.0f0z
                    @Override // X.InterfaceC708840RkV
                    public final void onFailure(Exception exc) {
                        String message;
                        NLEResourceCallback nLEResourceCallback2 = nLEResourceCallback;
                        if (nLEResourceCallback2 != null) {
                            if (exc == null || (message = exc.getMessage()) == null) {
                                message = "";
                            }
                            nLEResourceCallback2.onError(0, message);
                        }
                    }

                    @Override // X.InterfaceC708840RkV
                    public final void onSuccess(String path, boolean z) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        NLEResourceCallback nLEResourceCallback2 = nLEResourceCallback;
                        if (nLEResourceCallback2 != null) {
                            nLEResourceCallback2.onSuccess(str, path, z);
                        }
                    }
                });
            }
        } else {
            ((ArrayList) C1115060f0v.LIZIZ).add(nLEResourceCallback);
            InterfaceC708860RkX interfaceC708860RkX2 = C1115060f0v.LIZ;
            if (interfaceC708860RkX2 != null) {
                interfaceC708860RkX2.LIZ(StringsKt__StringsKt.substringAfter$default(str, "effect_id=", (String) null, 2, (Object) null), new InterfaceC708840RkV() { // from class: X.0f0y
                    @Override // X.InterfaceC708840RkV
                    public final void onFailure(Exception exc) {
                        NLEResourceCallback nLEResourceCallback2 = nLEResourceCallback;
                        if (nLEResourceCallback2 != null) {
                            nLEResourceCallback2.onError(0, "");
                        }
                        ((ArrayList) C1115060f0v.LIZIZ).remove(nLEResourceCallback);
                    }

                    @Override // X.InterfaceC708840RkV
                    public final void onSuccess(String path, boolean z) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        NLEResourceCallback nLEResourceCallback2 = nLEResourceCallback;
                        if (nLEResourceCallback2 != null) {
                            String str2 = str;
                            String strSubstringAfter$default = null;
                            if (str2 != null) {
                                strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default(str2, "effect_id=", (String) null, 2, (Object) null);
                            }
                            nLEResourceCallback2.onSuccess(strSubstringAfter$default, path, z);
                        }
                        ((ArrayList) C1115060f0v.LIZIZ).remove(nLEResourceCallback);
                    }
                });
            }
        }
        this.LIZ.put(str, str);
        return str;
    }
}
