package X;

import android.net.Uri;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cjq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326230Cjq {
    public final AnchorV4VM LIZ;
    public final ConcurrentHashMap<String, C326200Cjn> LIZIZ;
    public List<String> LIZJ;

    public C326230Cjq(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.LIZ = anchorV4VM;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    public static String LIZIZ(String str) {
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return "";
            }
            String queryParameter = uri.getQueryParameter("unique_id");
            if (queryParameter == null) {
                return "";
            }
            return queryParameter;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.lyn19.pdp13", "tk", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    public final void LIZ(String schema, C326200Cjn value) {
        C326220Cjp c326220Cjp;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(value, "value");
        String strLIZIZ = LIZIZ(schema);
        if (strLIZIZ.length() == 0) {
            return;
        }
        if (this.LIZIZ.containsKey(strLIZIZ)) {
            C492501pA.LIZ("PDPLynxCardPreloadHelper release old cache as during put");
            C326200Cjn c326200CjnRemove = this.LIZIZ.remove(strLIZIZ);
            if (c326200CjnRemove != null && (c326220Cjp = c326200CjnRemove.LIZ) != null) {
                c326220Cjp.LIZJ();
            }
        }
        this.LIZIZ.put(strLIZIZ, value);
    }
}
