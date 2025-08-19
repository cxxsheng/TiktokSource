package X;

import com.google.gson.Gson;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyMobImpl;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mDQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391890mDQ {
    public final Function0<C0GDR> LIZ;
    public final InterfaceC691050Qwu LIZIZ;
    public final String LIZJ;
    public final Gson LIZLLL;
    public final Function0<Unit> LJ;
    public final InterfaceC1391570mCu LJFF;

    public C1391890mDQ() {
        throw null;
    }

    public C1391890mDQ(Function0 effectPlatformProvider, CKRecordBeautyMobImpl cKRecordBeautyMobImpl, String dataPanel, Gson gson, InterfaceC1391570mCu interfaceC1391570mCu, int i) {
        InterfaceC691050Qwu ckBeautyMob = cKRecordBeautyMobImpl;
        ckBeautyMob = (i & 2) != 0 ? new InterfaceC691050Qwu() { // from class: X.0Rfb
            @Override // X.InterfaceC691050Qwu
            public final void LIZ() {
            }

            @Override // X.InterfaceC691050Qwu
            public final void LIZIZ(C1391640mD1 item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LIZJ(C1391640mD1 item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LIZLLL(boolean z, String errorCode, String msg, C1391640mD1 data, String duration) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(duration, "duration");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LJ(C1391680mD5 data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LJFF(C1391680mD5 data, String eventType) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LJI(int i2, String panel, String msg, String str, Map map) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(map, "map");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LJII(C1391680mD5 data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LJIIIIZZ(int i2, long j, Map map) {
                Intrinsics.checkNotNullParameter(map, "map");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LJIIIZ(String netStatus, String type, String toastStatus) {
                Intrinsics.checkNotNullParameter(netStatus, "netStatus");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(toastStatus, "toastStatus");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LJIIJ(C1391680mD5 tab, C1391680mD5 c1391680mD5, C1391640mD1 data) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LJIIJJI(C1391680mD5 category, C1391640mD1 item) {
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LJIIL(boolean z, BeautifySegmentInfo info) {
                Intrinsics.checkNotNullParameter(info, "info");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LJIILIIL(C1391680mD5 tab, C1391680mD5 c1391680mD5, C1391640mD1 c1391640mD1, C1391640mD1 data) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LJIILJJIL(C1391680mD5 data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LJIILL(C1391680mD5 tab, C1391680mD5 c1391680mD5, C1391640mD1 c1391640mD1, C1391640mD1 data) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC691050Qwu
            public final void LJIILLIIL(List<String> list) {
                Intrinsics.checkNotNullParameter(list, "list");
            }
        } : ckBeautyMob;
        interfaceC1391570mCu = (i & 32) != 0 ? null : interfaceC1391570mCu;
        Intrinsics.checkNotNullParameter(effectPlatformProvider, "effectPlatformProvider");
        Intrinsics.checkNotNullParameter(ckBeautyMob, "ckBeautyMob");
        Intrinsics.checkNotNullParameter(dataPanel, "dataPanel");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.LIZ = effectPlatformProvider;
        this.LIZIZ = ckBeautyMob;
        this.LIZJ = dataPanel;
        this.LIZLLL = gson;
        this.LJ = null;
        this.LJFF = interfaceC1391570mCu;
    }
}
