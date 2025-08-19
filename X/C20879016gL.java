package X;

import com.bytedance.android.live.revlink.impl.audience.SeiLoadPkSource;
import com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.16gL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20879016gL {
    public final InterfaceC20901816k1 LIZ;
    public final int LIZIZ;
    public final InterfaceC20879116gM LIZJ;
    public final InterfaceC20879216gN LIZLLL;
    public final C283960Axr LJ;
    public final long LJFF;
    public long LJI;
    public long LJII;
    public int LJIIIIZZ;

    public final long LIZ() {
        return System.currentTimeMillis() - this.LJFF;
    }

    public C20879016gL(InterfaceC20901816k1 interfaceC20901816k1, int i) {
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = i;
        C20951916s6 c20951916s6 = C20951916s6.LIZ;
        c20951916s6.getClass();
        ReadOnlyProperty readOnlyProperty = C20951916s6.LJJIFFI;
        KProperty<?>[] kPropertyArr = C20951916s6.LIZIZ;
        this.LIZJ = (InterfaceC20879116gM) readOnlyProperty.getValue(c20951916s6, kPropertyArr[23]);
        this.LIZLLL = (InterfaceC20879216gN) C20951916s6.LJJIII.getValue(c20951916s6, kPropertyArr[25]);
        this.LJ = new C283960Axr();
        this.LJFF = System.currentTimeMillis();
    }

    public final void LIZIZ(String str, boolean z) {
        C21042017Fv c21042017FvLIZ;
        IPkAudienceLoadService iPkAudienceLoadServiceW2;
        C21042017Fv c21042017FvLIZ2;
        InterfaceC20879816gT interfaceC20879816gTLLLLLLLLLL;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20887716hk interfaceC20887716hkO;
        C20877916gA c20877916gAG1;
        InterfaceC20901816k1 interfaceC20901816k12;
        InterfaceC20887716hk interfaceC20887716hkO2;
        C20877916gA c20877916gAG12;
        if (str != null && str.length() != 0) {
            if (!z && (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Android", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_IOS", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Windows", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":15", false, 2, (Object) null))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scene=");
                sb.append(this.LIZIZ);
                sb.append(" commonLiveSeiCount=");
                sb.append(this.LJIIIIZZ);
                sb.append(" sei=");
                sb.append(str);
                C21223317um.LIZLLL("ttlive_pk_sei_unload", StringBuilderCache.release(sb));
                int i = this.LJIIIIZZ + 1;
                this.LJIIIIZZ = i;
                if (i > this.LIZLLL.getUnloadBySeiSourceCount() && LIZ() > this.LIZLLL.getUnloadBySourceTimeLimit()) {
                    if (this.LIZIZ == 1) {
                        InterfaceC20901816k1 interfaceC20901816k13 = this.LIZ;
                        if (interfaceC20901816k13 != null && (c20877916gAG12 = interfaceC20901816k13.G1()) != null) {
                            c20877916gAG12.LJIILLIIL(1, this.LJIIIIZZ, LIZ(), str);
                        }
                        if (this.LIZJ.getUnloadPkBySource() && (interfaceC20901816k12 = this.LIZ) != null && (interfaceC20887716hkO2 = interfaceC20901816k12.O()) != null) {
                            interfaceC20887716hkO2.o4(4, false, false);
                        }
                    }
                    if (this.LIZIZ == 7) {
                        InterfaceC20901816k1 interfaceC20901816k14 = this.LIZ;
                        if (interfaceC20901816k14 != null && (c20877916gAG1 = interfaceC20901816k14.G1()) != null) {
                            c20877916gAG1.LJIILLIIL(7, this.LJIIIIZZ, LIZ(), str);
                        }
                        if (this.LIZJ.getUnloadMultiBySource() && (interfaceC20901816k1 = this.LIZ) != null && (interfaceC20887716hkO = interfaceC20901816k1.O()) != null) {
                            interfaceC20887716hkO.o4(64, false, false);
                        }
                    }
                }
            }
            if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "app_data", false, 2, (Object) null)) {
                if (this.LIZIZ == 1 && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":6", false, 2, (Object) null)) {
                    C21223317um.LIZLLL("ttlive_pk_sei_unload", "pk receive multi link sei loadedTime=" + LIZ() + ' ' + str);
                    if (LIZ() < this.LIZLLL.getUnloadByVerTimeLimit()) {
                        return;
                    }
                    this.LJ.getClass();
                    JSONObject jSONObjectLIZIZ = C283960Axr.LIZIZ(str);
                    if (jSONObjectLIZIZ != null) {
                        this.LJ.getClass();
                        JSONObject jSONObjectLIZ = C283960Axr.LIZ(jSONObjectLIZIZ);
                        if (jSONObjectLIZ != null && (c21042017FvLIZ2 = C21041917Fu.LIZ(str, jSONObjectLIZ)) != null && c21042017FvLIZ2.getVersion() == 6) {
                            C21223317um.LIZLLL("ttlive_pk_sei_unload", "try unload pk, launch multi link");
                            if (System.currentTimeMillis() - this.LJII < this.LIZLLL.getUnloadByVerFrequencyTime()) {
                                return;
                            }
                            if (this.LIZJ.getUnloadPkBySeiVer()) {
                                this.LJII = System.currentTimeMillis();
                                InterfaceC20901816k1 interfaceC20901816k15 = this.LIZ;
                                if (interfaceC20901816k15 != null && (interfaceC20879816gTLLLLLLLLLL = interfaceC20901816k15.LLLLLLLLLL()) != null) {
                                    interfaceC20879816gTLLLLLLLLLL.Ha(Long.parseLong(c21042017FvLIZ2.getChannelId()), str, true);
                                }
                            }
                        }
                    }
                }
                if (this.LIZIZ == 7 && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":2,", false, 2, (Object) null)) {
                    C21223317um.LIZLLL("ttlive_pk_sei_unload", "multi link receive pk sei loadedTime=" + LIZ() + ' ' + str);
                    if (LIZ() < this.LIZLLL.getUnloadByVerTimeLimit()) {
                        return;
                    }
                    this.LJ.getClass();
                    JSONObject jSONObjectLIZIZ2 = C283960Axr.LIZIZ(str);
                    if (jSONObjectLIZIZ2 != null) {
                        this.LJ.getClass();
                        JSONObject jSONObjectLIZ2 = C283960Axr.LIZ(jSONObjectLIZIZ2);
                        if (jSONObjectLIZ2 != null && (c21042017FvLIZ = C21041917Fu.LIZ(str, jSONObjectLIZ2)) != null && c21042017FvLIZ.getVersion() == 2) {
                            C21223317um.LIZLLL("ttlive_pk_sei_unload", "try unload multi link, launch pk");
                            if (System.currentTimeMillis() - this.LJI >= this.LIZLLL.getUnloadByVerFrequencyTime() && this.LIZJ.getUnloadMultiBySeiVer()) {
                                this.LJI = System.currentTimeMillis();
                                InterfaceC20901816k1 interfaceC20901816k16 = this.LIZ;
                                if (interfaceC20901816k16 != null && (iPkAudienceLoadServiceW2 = interfaceC20901816k16.w2()) != null) {
                                    iPkAudienceLoadServiceW2.rz0(str, SeiLoadPkSource.UNLOAD_LINK);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
