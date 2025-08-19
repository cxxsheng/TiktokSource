package X;

import android.net.Uri;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1IVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2388461IVd extends C894320Yvz {
    public final /* synthetic */ IECAnnieXLynxLifecycle a;

    @Override // X.C894320Yvz
    public final void onDestroy() {
        this.a.onDestroy();
    }

    public C2388461IVd(IECAnnieXLynxLifecycle.Base base) {
        this.a = base;
    }

    @Override // X.C894320Yvz
    public final void LIZLLL(AnnieXLynxView annieXLynxView) {
        this.a.onViewDetached(annieXLynxView);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
        this.a.onDataUpdated(annieXLynxView);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        this.a.onFirstScreen(annieXLynxView);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
        this.a.onPageUpdate(annieXLynxView);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
        this.a.onRuntimeReady(annieXLynxView);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingSetup(Map<String, Object> map) {
        this.a.onTimingSetup(map);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final String shouldRedirectImageUrl(String str) {
        return this.a.shouldRedirectImageUrl(str);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        this.a.onFirstLoadPerfReady(annieXLynxView, jSONObject);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        this.a.onLoadUriSuccess(uri, annieXLynxView);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
        this.a.onPageStart(annieXLynxView, str);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
        this.a.onReceivedError(annieXLynxView, str);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        this.a.onUpdatePerfReady(annieXLynxView, jSONObject);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        this.a.onLoadFail(uri, e);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.a.onLoadStart(uri, annieXLynxView);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateReady(String resFrom, boolean z) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        this.a.onTemplateReady(resFrom, z);
    }

    @Override // X.C894320Yvz
    public final void LIZ(AnnieXLynxView annieXLynxView, int i, String str) {
        this.a.onLoadFailed(annieXLynxView, i, str);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        this.a.onModuleMethodInvoked(str, str2, i);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        this.a.onTimingUpdate(map, map2, str);
    }
}
