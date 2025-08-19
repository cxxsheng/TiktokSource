package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Q1m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C667870Q1m extends AbstractC312010C4u {
    public final C0C8C LIZLLL;
    public final String LJ;
    public C0PO1 LJFF;

    @Override // X.AbstractC312010C4u
    public final void LIZLLL() {
        super.LIZLLL();
        C0PO1 c0po1 = this.LJFF;
        if (c0po1 != null) {
            c0po1.release();
        }
        this.LJFF = null;
    }

    public final void LJI(C668030Q2c updateStatus, C0C3W updateCallback) {
        JsonObject jsonObjectHandleDynamicJsbUpdateAction;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(updateStatus, "updateStatus");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        JsonObject jsonObject = updateStatus.LIZLLL;
        if (jsonObject == null) {
            return;
        }
        int i = C0Q28.LIZ[updateStatus.LIZIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Integer numLJI = C309430Bxq.LJI();
                if (numLJI != null && numLJI.intValue() == 61) {
                    return;
                }
                JsonObject jsonObject2 = updateStatus.LIZLLL;
                if (jsonObject2 != null) {
                    jsonElement = jsonObject2.get("user_id");
                } else {
                    jsonElement = null;
                }
                String strReplace$default = StringsKt__StringsJVMKt.replace$default(String.valueOf(jsonElement), "\"", "", false, 4, (Object) null);
                if (strReplace$default != null && strReplace$default.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OPEN_EMOJI_PANEL ");
                    sb.append(updateStatus.LIZLLL);
                    sb.append(' ');
                    sb.append(strReplace$default);
                    ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
                    DataCenter dataCenter = this.LIZIZ;
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("data_dynamic_show_emoji_panel", strReplace$default);
                    }
                } else {
                    return;
                }
            }
        } else {
            C0PO1 c0po1 = this.LJFF;
            if (c0po1 != null && (jsonObjectHandleDynamicJsbUpdateAction = c0po1.handleDynamicJsbUpdateAction(jsonObject)) != null) {
                C312020C4v.LIZ(updateCallback, jsonObjectHandleDynamicJsbUpdateAction);
            } else {
                LJFF(updateCallback, "");
            }
        }
        LJ(updateCallback, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C667870Q1m(Context context, DataCenter dataCenter, C0C8C c0c8c) {
        C0PO1 c0po1LoadChorusDynamicJsbService;
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZLLL = c0c8c;
        this.LJ = "RealTimeChorusDynamicHandler";
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            c0po1LoadChorusDynamicJsbService = iKtvService.loadChorusDynamicJsbService(context, dataCenter, c0c8c);
        } else {
            c0po1LoadChorusDynamicJsbService = null;
        }
        this.LJFF = c0po1LoadChorusDynamicJsbService;
    }
}
