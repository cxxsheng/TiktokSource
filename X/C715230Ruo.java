package X;

import com.bytedance.ies.nle.editor_jni.INLEMonitor;
import dmt.av.video.editorfactory.NLEMonitorUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ruo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715230Ruo extends INLEMonitor {
    public static final C715230Ruo LIZ = new C715230Ruo();

    @Override // com.bytedance.ies.nle.editor_jni.INLEMonitor
    public void onEvent(String key, int i, String str, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        NLEMonitorUtils.LIZ.onEvent(key, i, str, j);
    }
}
