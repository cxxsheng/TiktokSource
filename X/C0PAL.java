package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiCreator;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.live.MixedStreamVideoType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PAL, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PAL implements InterfaceC641520OzD {
    public Config LIZ;
    public InterfaceC645010PBo LIZIZ;
    public C0CCD LIZJ;

    @Override // X.InterfaceC641520OzD
    public final boolean LIZ(C641810Ozg c641810Ozg, C641880Ozn c641880Ozn) {
        return false;
    }

    @Override // X.InterfaceC641520OzD
    public final String LIZIZ(int i, int i2, List<? extends C641740OzZ> list) {
        boolean z;
        String strDa;
        String strW5;
        boolean zG8;
        int iA3;
        List<Integer> listA;
        String str;
        String str2;
        String str3;
        String str4;
        C641190Oyg c641190Oyg;
        String str5;
        C641190Oyg c641190Oyg2;
        if (list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        C311420C2n.c.getClass();
        InterfaceC648780PQb interfaceC648780PQbLIZJ = C648770PQa.LIZJ();
        if (interfaceC648780PQbLIZJ != null) {
            strDa = interfaceC648780PQbLIZJ.da();
        } else {
            strDa = null;
        }
        InterfaceC648780PQb interfaceC648780PQbLIZJ2 = C648770PQa.LIZJ();
        if (interfaceC648780PQbLIZJ2 != null) {
            strW5 = interfaceC648780PQbLIZJ2.W5();
        } else {
            strW5 = null;
        }
        C0CCD c0ccd = this.LIZJ;
        if (c0ccd != null && (c641190Oyg2 = c0ccd.LIZLLL) != null) {
            c641190Oyg2.LJIIIIZZ = "";
        }
        C641740OzZ c641740OzZ = new C641740OzZ();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C641740OzZ c641740OzZ2 = (C641740OzZ) it.next();
            if (c641740OzZ2 != null && c641740OzZ2.LIZIZ != null) {
                if (c641740OzZ2 != null) {
                    str = c641740OzZ2.LIZIZ;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, strDa)) {
                    C0CCD c0ccd2 = this.LIZJ;
                    if (c0ccd2 != null && (c641190Oyg = c0ccd2.LIZLLL) != null) {
                        if (c641740OzZ2 != null) {
                            str5 = c641740OzZ2.LIZIZ;
                        } else {
                            str5 = null;
                        }
                        c641190Oyg.LJIIIIZZ = str5;
                    }
                    if (c641740OzZ2 != null) {
                        str2 = c641740OzZ2.LJIJI;
                    } else {
                        str2 = null;
                    }
                    c641740OzZ.LJIJI = str2;
                    if (c641740OzZ2 != null) {
                        str3 = c641740OzZ2.LIZIZ;
                    } else {
                        str3 = null;
                    }
                    c641740OzZ.LIZIZ = str3;
                    c641740OzZ.LJIL = MixedStreamVideoType.MIXED_STREAM_VIDEO_TYPE_MAIN;
                    c641740OzZ.LJIIJ = true;
                    if (c641740OzZ2 != null) {
                        c641740OzZ.LIZ = c641740OzZ2.LIZ;
                        str4 = c641740OzZ2.LIZJ;
                    } else {
                        str4 = null;
                    }
                    c641740OzZ.LIZJ = str4;
                    if (c641740OzZ2 != null) {
                        c641740OzZ.LJIJ = c641740OzZ2.LJIJ;
                        c641740OzZ.LJIILLIIL = c641740OzZ2.LJIILLIIL;
                        c641740OzZ.LJII = c641740OzZ2.LJII;
                    }
                    c641740OzZ2.LJIL = MixedStreamVideoType.MIXED_STREAM_VIDEO_TYPE_3RD;
                    c641740OzZ2.LJIJI = strW5;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("leadSingerId : ");
                    sb.append(c641740OzZ2.LIZIZ);
                    sb.append(" subRoom ");
                    sb.append(strW5);
                    C0AZG.LIZ("ChorusCDNStreamMixer", StringBuilderCache.release(sb));
                }
            }
        }
        String str6 = c641740OzZ.LIZIZ;
        if (str6 != null && str6.length() != 0) {
            ((ArrayList) list).add(c641740OzZ);
        }
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        Config config = this.LIZ;
        long channelId = C0C58.LJIIL().getChannelId();
        InterfaceC645010PBo interfaceC645010PBo = this.LIZIZ;
        if (interfaceC645010PBo != null) {
            zG8 = interfaceC645010PBo.G8();
        } else {
            zG8 = false;
        }
        InterfaceC645010PBo interfaceC645010PBo2 = this.LIZIZ;
        if (interfaceC645010PBo2 != null) {
            iA3 = interfaceC645010PBo2.a3();
        } else {
            iA3 = -1;
        }
        InterfaceC645010PBo interfaceC645010PBo3 = this.LIZIZ;
        if (interfaceC645010PBo3 != null) {
            listA = interfaceC645010PBo3.A();
        } else {
            listA = null;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LiveSeiCreator.LIZIZ(list, null, config, mapEmptyMap, channelId, 61, zG8, iA3, listA, 9));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mixStream appData ");
        sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        C0AZG.LIZ("ChorusCDNStreamMixer", StringBuilderCache.release(sb2));
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
