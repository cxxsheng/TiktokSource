package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsame.resourcefetcher.ResourceFetcher;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0eyk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1113710eyk {
    public final ResourceFetcher.ResourceSchema LIZ;
    public final String LIZIZ;

    public static C1113710eyk LIZ(String str) {
        int iIndexOf;
        if (str != null && (iIndexOf = str.indexOf("://")) > 0) {
            try {
                return new C1113710eyk(ResourceFetcher.ResourceSchema.valueOf(str.substring(0, iIndexOf).toUpperCase()), str.substring(iIndexOf + 3));
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.cut1.resourcefetcher.ResourceFetcher$InputArgs", "pa", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public C1113710eyk(ResourceFetcher.ResourceSchema resourceSchema, String str) {
        this.LIZ = resourceSchema;
        this.LIZIZ = str;
    }
}
