package X;

import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kUE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325430kUE implements InterfaceC20076613aD {
    public final String a;
    public final List<InterfaceC20079613ah> b;
    public final String c;

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ List LIZ() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ String LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ long LIZJ() {
        return 0L;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ void LIZLLL() {
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ C13ZW LJ() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ HashMap LJFF() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ List LJI() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ String LJII() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ float getAspectRatio() {
        return 0.0f;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ String getAwemeId() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final long getDuration() {
        return 0L;
    }

    @Override // X.InterfaceC20076613aD
    public final String getRatio() {
        return "";
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ InterfaceC20084013bP getVideoModel() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final List<InterfaceC20079613ah> LJIIIIZZ() {
        return this.b;
    }

    @Override // X.InterfaceC20076613aD
    public final String getKey() {
        return this.a;
    }

    @Override // X.InterfaceC20076613aD
    public final String getSubTag() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1325430kUE(String templateId, List<? extends InterfaceC20079613ah> videoItems, String subtag) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(videoItems, "videoItems");
        Intrinsics.checkNotNullParameter(subtag, "subtag");
        this.a = templateId;
        this.b = videoItems;
        this.c = subtag;
    }
}
