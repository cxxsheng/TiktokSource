package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0shc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641250shc extends C1641240shb {
    public Long LJIIJ;

    @Override // X.C1641240shb, X.AbstractC1642150sj4
    public final void LIZLLL() {
        String str;
        String str2;
        C0AYD c0ayd = this.LJFF;
        if (c0ayd != null) {
            str = c0ayd.e;
        } else {
            str = null;
        }
        try {
            if (Intrinsics.areEqual(this.LIZIZ.get("data_is_portrait", (String) Boolean.TRUE), Boolean.FALSE)) {
                C21198317qk.LIZ(R.string.__res_0x7f119169, 0);
                return;
            }
            C1641230sha.LIZIZ(this.LJIIJ, str);
            Context context = this.LIZJ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (str != null) {
                str2 = str;
            } else {
                str2 = "";
            }
            Uri uri = Uri.parse(str2);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            C1486690ogK.LIZ(context, uri);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.bli.bli1", "oclban", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed to open uri ");
            sb.append(str);
            C21223317um.LIZIZ("GiftBannerView", StringBuilderCache.release(sb), th);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1641250shc(Context context, DataCenter dataCenter) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }

    @Override // X.C1641240shb
    public final void LJIIIIZZ(int i, IImageModel imageModel) {
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        JSONObject jSONObject = new JSONObject();
        C1641230sha.LJFF(jSONObject, "uri", String.valueOf(imageModel.getUri()));
        C1641230sha.LJ("ttlive_blind_box_banner_res_status_all", i, jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_blind_box_banner_res_status_all");
        sb.append(' ');
        sb.append(jSONObject);
        C21223317um.LIZ("ttlive_blind_box", StringBuilderCache.release(sb));
    }
}
