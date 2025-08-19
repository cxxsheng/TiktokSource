package X;

import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0XWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C854220XWf extends IBulletLifeCycle.Base {
    public final String a;
    public long b;
    public long c;
    public int d;
    public String e;

    public final void LJJIIZI() throws JSONException {
        C109X.LIZ("PadBulletLifeCycle", "onRenderView tabName=" + this.a + "， enterTime=" + this.b + ", kitViewCreateTime=" + this.c);
        if (this.b != 0 && this.c != 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", this.d);
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, this.e);
            jSONObject.put("webkit_duration", this.c - this.b);
            jSONObject.put("tab_name", this.a);
            jSONObject.put("total_duration", SystemClock.elapsedRealtime() - this.b);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_pad_web_enter", jSONObject, "com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.PadBulletLifeCycle", "com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.PadBulletLifeCycle", "onRenderView", "()V", "0");
            this.b = 0L;
            this.c = 0L;
        }
    }

    public C854220XWf(String pageKey) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        this.a = pageKey;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.c = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.b = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.d = 0;
        LJJIIZI();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadFail(Uri uri, Throwable e) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        C109X.LIZLLL("PadBulletLifeCycle", "onLoadFail");
        this.d = -1;
        this.e = e.getMessage();
        LJJIIZI();
    }
}
