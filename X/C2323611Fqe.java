package X;

import android.net.Uri;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.gamecp.common.setting.config.GamePromoteIconLocation;
import java.util.Map;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Fqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2323611Fqe extends AbstractC2323601Fqd {
    public final AbstractC2323601Fqd a;
    public final String b;
    public final C1884220z1V c;
    public final Map<String, Object> d;

    public final boolean LIZIZ() {
        return Intrinsics.areEqual(this.b, GamePromoteIconLocation.GAME_PROMOTE_ICON.getLocation());
    }

    public final Triple<String, String, String> LIZ() {
        Object obj = "";
        if (LIZIZ()) {
            Object obj2 = this.d.get("room_id");
            if (!(obj2 instanceof String) || obj2 == null) {
                obj2 = "";
            }
            Object obj3 = this.d.get("unique_key");
            if (!(obj3 instanceof String) || obj3 == null) {
                obj3 = "";
            }
            Object obj4 = this.d.get("source");
            if ((obj4 instanceof String) && obj4 != null) {
                obj = obj4;
            }
            return new Triple<>(obj2, obj3, obj);
        }
        return new Triple<>("", "", "");
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onDataUpdated(annieXLynxView);
        }
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onFirstScreen(annieXLynxView);
        }
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onPageUpdate(annieXLynxView);
        }
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onRuntimeReady(annieXLynxView);
        }
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingSetup(Map<String, Object> map) {
        IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onTimingSetup(map);
        }
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final String shouldRedirectImageUrl(String str) {
        IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            return abstractC2323601Fqd.shouldRedirectImageUrl(str);
        }
        return null;
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onFirstLoadPerfReady(annieXLynxView, jSONObject);
        }
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onLoadFailed(annieXLynxView, str);
        }
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onLoadStart(uri, annieXLynxView);
        }
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onLoadUriSuccess(uri, annieXLynxView);
        }
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onPageStart(annieXLynxView, str);
        }
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateReady(String resFrom, boolean z) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, resFrom, z);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onTemplateReady(resFrom, z);
        }
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onUpdatePerfReady(annieXLynxView, jSONObject);
        }
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        super.onLoadFail(uri, e);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onLoadFail(uri, e);
        }
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onModuleMethodInvoked(str, str2, i);
        }
    }

    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
        AbstractC2323601Fqd abstractC2323601Fqd = this.a;
        if (abstractC2323601Fqd != null) {
            abstractC2323601Fqd.onTimingUpdate(map, map2, str);
        }
    }

    public C2323611Fqe(AbstractC2323601Fqd abstractC2323601Fqd, String sense, C1884220z1V preloadItemConfig, Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(preloadItemConfig, "preloadItemConfig");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = abstractC2323601Fqd;
        this.b = sense;
        this.c = preloadItemConfig;
        this.d = params;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e3  */
    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void loadImage(android.content.Context r24, java.lang.String r25, java.lang.String r26, float r27, float r28, javax.xml.transform.Transformer r29, com.lynx.tasm.behavior.ImageInterceptor.CompletionHandler r30) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2323611Fqe.loadImage(android.content.Context, java.lang.String, java.lang.String, float, float, javax.xml.transform.Transformer, com.lynx.tasm.behavior.ImageInterceptor$CompletionHandler):void");
    }
}
