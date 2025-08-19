package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ywe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C894730Ywe extends ILynxClientDelegate.Base {
    public final /* synthetic */ DefaultBulletContainer a;

    public C894730Ywe(DefaultBulletContainer defaultBulletContainer) {
        this.a = defaultBulletContainer;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onFirstScreen(IKitViewService iKitViewService) {
        a0 a0Var;
        super.onFirstScreen(iKitViewService);
        int i = C1220080hkJ.LIZ;
        C0YSS c0yssLIZ = C1220080hkJ.LIZ(this.a.a);
        if (c0yssLIZ != null && (a0Var = c0yssLIZ.LIZ) != null) {
            a0Var.LJIJ();
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onDataUpdated(IKitViewService iKitViewService) throws JSONException {
        String schema;
        String schema2;
        String imprId;
        super.onDataUpdated(iKitViewService);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("log lifecycle onDataUpdated ");
        sb.append(this.a.d);
        sb.append(' ');
        DynamicPatch dynamicPatch = this.a.v;
        if (dynamicPatch != null) {
            schema = dynamicPatch.getSchema();
        } else {
            schema = null;
        }
        sb.append(schema);
        StringBuilderCache.release(sb);
        if (this.a.D && (!((ArrayList) r1.F).isEmpty())) {
            DefaultBulletContainer defaultBulletContainer = this.a;
            Iterator it = ((ArrayList) defaultBulletContainer.F).iterator();
            while (it.hasNext()) {
                it.next();
                defaultBulletContainer.LJJZZIII();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("log show ");
                sb2.append(defaultBulletContainer.d);
                sb2.append(' ');
                sb2.append(defaultBulletContainer.b);
                sb2.append(' ');
                DynamicPatch dynamicPatch2 = defaultBulletContainer.v;
                if (dynamicPatch2 != null) {
                    schema2 = dynamicPatch2.getSchema();
                } else {
                    schema2 = null;
                }
                sb2.append(schema2);
                sb2.append(' ');
                LogPbBean logPbBean = defaultBulletContainer.u;
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
                sb2.append(imprId);
                StringBuilderCache.release(sb2);
            }
            ((ArrayList) this.a.F).clear();
            this.a.D = false;
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onPageUpdate(IKitViewService iKitViewService) throws JSONException {
        String schema;
        String schema2;
        String imprId;
        super.onPageUpdate(iKitViewService);
        this.a.LJJJZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("log lifecycle onPageUpdate ");
        sb.append(this.a.d);
        sb.append(' ');
        DynamicPatch dynamicPatch = this.a.v;
        if (dynamicPatch != null) {
            schema = dynamicPatch.getSchema();
        } else {
            schema = null;
        }
        sb.append(schema);
        StringBuilderCache.release(sb);
        if (!((ArrayList) this.a.F).isEmpty()) {
            DefaultBulletContainer defaultBulletContainer = this.a;
            Iterator it = ((ArrayList) defaultBulletContainer.F).iterator();
            while (it.hasNext()) {
                it.next();
                defaultBulletContainer.LJJZZIII();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("log show ");
                sb2.append(defaultBulletContainer.d);
                sb2.append(' ');
                sb2.append(defaultBulletContainer.b);
                sb2.append(' ');
                DynamicPatch dynamicPatch2 = defaultBulletContainer.v;
                if (dynamicPatch2 != null) {
                    schema2 = dynamicPatch2.getSchema();
                } else {
                    schema2 = null;
                }
                sb2.append(schema2);
                sb2.append(' ');
                LogPbBean logPbBean = defaultBulletContainer.u;
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
                sb2.append(imprId);
                StringBuilderCache.release(sb2);
            }
            ((ArrayList) this.a.F).clear();
        }
        this.a.D = false;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
        String msg;
        String msg2;
        String strOptString;
        View viewRealView;
        LynxView lynxView;
        Integer numValueOf;
        int i;
        String queryParameter;
        super.onReceivedError(iKitViewService, lynxError);
        String queryParameter2 = null;
        if (lynxError != null) {
            msg = lynxError.getMsg();
        } else {
            msg = null;
        }
        Throwable th = new Throwable(msg);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedError: ");
        DefaultBulletContainer defaultBulletContainer = this.a;
        sb.append(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, defaultBulletContainer.f), TuplesKt.to("spanCount", Integer.valueOf(defaultBulletContainer.LJJIIJ())), TuplesKt.to("position", defaultBulletContainer.d), TuplesKt.to("prevSchema", defaultBulletContainer.e), TuplesKt.to("hasPendingJS", Boolean.valueOf(defaultBulletContainer.j)), TuplesKt.to("enableAsyncPendingJS", Boolean.valueOf(defaultBulletContainer.i))));
        Ensure.ensureNotReachHereWithLogType("SearchDynamic", th, StringBuilderCache.release(sb));
        if (lynxError != null && C015B.LIZIZ.contains(Integer.valueOf(lynxError.getCode()))) {
            return;
        }
        C1192580h1x c1192580h1x = C1192580h1x.LIZIZ;
        if (lynxError != null) {
            msg2 = lynxError.getMsg();
        } else {
            msg2 = null;
        }
        JSONObject jsonObject = c1192580h1x.jsonObject(msg2);
        JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("user_define_info");
        DynamicPatch dynamicPatch = this.a.v;
        if (dynamicPatch == null || (strOptString = dynamicPatch.getCardTypeName()) == null) {
            strOptString = "";
        }
        String strOptString2 = jsonObject.optString("error", jsonObject.optString("throwable"));
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strOptString3 = "card";
        String strOptString4 = "catch error";
        if (jSONObjectOptJSONObject != null) {
            strOptString3 = jSONObjectOptJSONObject.optString("error_category", "card");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            strOptString = jSONObjectOptJSONObject.optString("error_position", strOptString);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            strOptString4 = jSONObjectOptJSONObject.optString(PushMessageHelper.ERROR_TYPE, "catch error");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            strOptString2 = jSONObjectOptJSONObject.optString("error_desc", strOptString2);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        }
        IKitViewService iKitViewService2 = this.a.q;
        if (iKitViewService2 != null) {
            viewRealView = iKitViewService2.realView();
        } else {
            viewRealView = null;
        }
        if (viewRealView instanceof LynxView) {
            lynxView = (LynxView) viewRealView;
        } else {
            lynxView = null;
        }
        C894820Ywn c894820Ywn = new C894820Ywn();
        DefaultBulletContainer defaultBulletContainer2 = this.a;
        c894820Ywn.LIZIZ(strOptString3);
        c894820Ywn.LJ(strOptString);
        c894820Ywn.LJFF(strOptString4);
        c894820Ywn.LIZLLL(strOptString2);
        if (lynxError != null) {
            numValueOf = Integer.valueOf(lynxError.getCode());
        } else {
            numValueOf = null;
        }
        c894820Ywn.LIZJ(numValueOf);
        if (defaultBulletContainer2.k) {
            i = 1;
        } else {
            i = 0;
        }
        c894820Ywn.LJI(i);
        StringBuilder sb2 = StringBuilderCache.get();
        Uri uri = defaultBulletContainer2.e;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("channel");
        } else {
            queryParameter = null;
        }
        sb2.append(queryParameter);
        sb2.append('/');
        Uri uri2 = defaultBulletContainer2.e;
        if (uri2 != null) {
            queryParameter2 = uri2.getQueryParameter("bundle");
        }
        sb2.append(queryParameter2);
        c894820Ywn.LJII(StringBuilderCache.release(sb2));
        C894810Ywm c894810YwmLJJ = this.a.LJJ();
        c894810YwmLJJ.LIZLLL(jSONObjectOptJSONObject);
        C2291071EfG.LIZJ(lynxView, c894820Ywn, c894810YwmLJJ);
    }
}
