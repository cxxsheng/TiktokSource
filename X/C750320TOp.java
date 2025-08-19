package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.commerce.MicroApp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750320TOp implements InterfaceC749250TKm<MicroApp> {
    public final VideoPublishEditModel LIZ;

    public C750320TOp(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(MicroApp microApp) {
        MicroApp microApp2 = microApp;
        if (microApp2 != null) {
            this.LIZ.microAppId = microApp2.getMicroAppId();
            this.LIZ.microAppModel = microApp2.getMicroAppModel();
            this.LIZ.microAppExtraInfo = microApp2.getMicroAppExtraInfo();
        }
    }
}
