package X;

import com.bytedance.android.livesdk.livecommerce.model.ECV2DelayParam;
import com.bytedance.android.livesdk.livecommerce.model.ECV2PopMsgProductInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OTI, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OTI extends C0OTH {
    public static final /* synthetic */ int g = 0;
    public int b;
    public int c;
    public long d;
    public ECV2DelayParam e;
    public ECV2PopMsgProductInfo f;

    @Override // X.C0OTH
    public final String LIZ() {
        try {
            String json = new Gson().toJson(this);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.str.liv481", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return toString();
        }
    }
}
