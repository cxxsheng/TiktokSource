package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q3B, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q3B {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final C0C6U LIZJ;
    public final Map<String, C0Q3E> LIZLLL;

    public final void LIZ(String str) {
        View viewGQ;
        ViewGroup viewGroupLJIILLIIL;
        View viewGQ2;
        C0Q3E c0q3eRemove = this.LIZLLL.remove(str);
        if (c0q3eRemove != null) {
            c0q3eRemove.LIZIZ();
            InterfaceC668390Q3m interfaceC668390Q3m = c0q3eRemove.LJII;
            if (interfaceC668390Q3m != null && (viewGQ = interfaceC668390Q3m.GQ()) != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(viewGQ)) != null) {
                InterfaceC668390Q3m interfaceC668390Q3m2 = c0q3eRemove.LJII;
                if (interfaceC668390Q3m2 != null) {
                    viewGQ2 = interfaceC668390Q3m2.GQ();
                } else {
                    viewGQ2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, viewGQ2);
            }
        }
    }

    public C0Q3B(Context mContext, DataCenter dataCenter, C0C6U callback) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = mContext;
        this.LIZIZ = dataCenter;
        this.LIZJ = callback;
        this.LIZLLL = new LinkedHashMap();
    }

    public final void LIZIZ(String type, JsonObject data, final C0C3W updateCallback) {
        final String asString;
        int asInt;
        int asInt2;
        int asInt3;
        int asInt4;
        String asString2;
        String asString3;
        boolean z;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateViewInLiveBgEvent type=");
        sb.append(type);
        sb.append(" data=");
        sb.append(data);
        ALogger.i("MultiLinkUpdateViewInLiveBgManager", StringBuilderCache.release(sb));
        View viewLLILL = this.LIZJ.LLILL();
        JsonElement jsonElement = data.get("id");
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            asString = "";
        }
        JsonElement jsonElement2 = data.get("x");
        if (jsonElement2 != null) {
            asInt = jsonElement2.getAsInt();
        } else {
            asInt = 0;
        }
        JsonElement jsonElement3 = data.get("y");
        if (jsonElement3 != null) {
            asInt2 = jsonElement3.getAsInt();
        } else {
            asInt2 = 0;
        }
        JsonElement jsonElement4 = data.get("width");
        if (jsonElement4 != null) {
            asInt3 = jsonElement4.getAsInt();
        } else {
            asInt3 = 0;
        }
        JsonElement jsonElement5 = data.get("height");
        if (jsonElement5 != null) {
            asInt4 = jsonElement5.getAsInt();
        } else {
            asInt4 = 0;
        }
        JsonElement jsonElement6 = data.get("schema");
        if (jsonElement6 == null || (asString2 = jsonElement6.getAsString()) == null) {
            asString2 = "";
        }
        JsonElement jsonElement7 = data.get("url");
        if (jsonElement7 == null || (asString3 = jsonElement7.getAsString()) == null) {
            asString3 = "";
        }
        JsonElement jsonElement8 = data.get("use_schema");
        if (jsonElement8 != null && jsonElement8.getAsBoolean()) {
            z = true;
        } else {
            z = false;
        }
        if ((viewLLILL instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLLILL) != null) {
            if (Intrinsics.areEqual(type, "insert")) {
                C0Q3E c0q3e = (C0Q3E) ((LinkedHashMap) this.LIZLLL).get(asString);
                if (c0q3e != null) {
                    c0q3e.LIZIZ();
                    this.LIZLLL.remove(asString);
                }
                Context context = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("dynamicBg_");
                sb2.append(asString);
                C0Q3E c0q3e2 = new C0Q3E(context, asString2, asString3, z, StringBuilderCache.release(sb2), new C0Q3I() { // from class: X.0Q3C
                    @Override // X.C0Q3I
                    public final void LIZ(String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                    }

                    @Override // X.C0Q3I
                    public final void onRelease() {
                    }

                    @Override // X.C0Q3I
                    public final void onSuccess() {
                    }

                    @Override // X.C0Q3I
                    public final void onFail() {
                        this.LIZ.LIZ(asString);
                        updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Failed, "", null);
                    }
                });
                this.LIZLLL.put(asString, c0q3e2);
                InterfaceC668390Q3m interfaceC668390Q3mLIZ = c0q3e2.LIZ(this.LIZIZ);
                if (interfaceC668390Q3mLIZ == null) {
                    return;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(asInt3), C1621630sBy.LIZJ(asInt4));
                layoutParams.topMargin = C1621630sBy.LIZJ(asInt2);
                layoutParams.leftMargin = C1621630sBy.LIZJ(asInt);
                View viewGQ = interfaceC668390Q3mLIZ.GQ();
                if (viewGQ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGQ, layoutParams);
                }
                viewGroup.addView(interfaceC668390Q3mLIZ.GQ());
                updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
                return;
            }
            if (Intrinsics.areEqual(type, "remove")) {
                LIZ(asString);
                updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
            }
        }
    }
}
