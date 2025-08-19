package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiCreator;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.live.MixedStreamVideoType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PAK, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PAK implements InterfaceC641520OzD {
    public Config LIZ;
    public C0PAA LIZIZ;

    @Override // X.InterfaceC641520OzD
    public final boolean LIZ(C641810Ozg c641810Ozg, C641880Ozn c641880Ozn) {
        return false;
    }

    @Override // X.InterfaceC641520OzD
    public final String LIZIZ(int i, int i2, List<? extends C641740OzZ> list) {
        List<Integer> uiFeatureList;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        ClientUIInfo clientUIInfo;
        C0PAA c0paa;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (list.isEmpty()) {
            return "";
        }
        C641740OzZ c641740OzZ = new C641740OzZ();
        Iterator it = ((ArrayList) list).iterator();
        while (true) {
            uiFeatureList = null;
            String str6 = null;
            uiFeatureList = null;
            uiFeatureList = null;
            uiFeatureList = null;
            if (!it.hasNext()) {
                break;
            }
            C641740OzZ c641740OzZ2 = (C641740OzZ) it.next();
            if (c641740OzZ2 != null && c641740OzZ2.LIZIZ != null) {
                if (c641740OzZ2 != null) {
                    str = c641740OzZ2.LIZIZ;
                } else {
                    str = null;
                }
                C0PAA c0paa2 = this.LIZIZ;
                if (c0paa2 != null) {
                    str2 = c0paa2.LIZ;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str, str2)) {
                    C0PAA c0paa3 = this.LIZIZ;
                    if (c0paa3 != null && c0paa3.LIZIZ) {
                        c641740OzZ2.LJIIJ = true;
                        c641740OzZ2.LJIJJ = 0;
                    } else {
                        if (c641740OzZ2 != null) {
                            str3 = c641740OzZ2.LJIJI;
                        } else {
                            str3 = null;
                        }
                        c641740OzZ.LJIJI = str3;
                        if (c641740OzZ2 != null) {
                            str4 = c641740OzZ2.LIZIZ;
                        } else {
                            str4 = null;
                        }
                        c641740OzZ.LIZIZ = str4;
                        c641740OzZ.LJIL = MixedStreamVideoType.MIXED_STREAM_VIDEO_TYPE_MAIN;
                        c641740OzZ.LJIIJ = true;
                        if (c641740OzZ2 != null) {
                            c641740OzZ.LIZ = c641740OzZ2.LIZ;
                            str5 = c641740OzZ2.LIZJ;
                        } else {
                            str5 = null;
                        }
                        c641740OzZ.LIZJ = str5;
                        if (c641740OzZ2 != null) {
                            c641740OzZ.LJIJ = c641740OzZ2.LJIJ;
                            c641740OzZ.LJIILLIIL = c641740OzZ2.LJIILLIIL;
                            c641740OzZ.LJII = c641740OzZ2.LJII;
                        }
                        c641740OzZ2.LJIL = MixedStreamVideoType.MIXED_STREAM_VIDEO_TYPE_3RD;
                        if (c0paa3 != null) {
                            str6 = c0paa3.LIZJ;
                        }
                        c641740OzZ2.LJIJI = str6;
                    }
                }
            }
        }
        String str7 = c641740OzZ.LIZIZ;
        if (str7 != null && str7.length() != 0 && (c0paa = this.LIZIZ) != null && !c0paa.LIZIZ) {
            ((ArrayList) list).add(c641740OzZ);
        }
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        Config config = this.LIZ;
        long channelId = C0C58.LJIIL().getChannelId();
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (clientUIInfo = c0c5mLJJIII.LJ) != null) {
            uiFeatureList = clientUIInfo.getUiFeatureList();
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LiveSeiCreator.LIZIZ(list, null, config, mapEmptyMap, channelId, 63, false, -1, uiFeatureList, 8));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mixStream appData ");
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        C644930PBg.LIZIZ("VideoChorusStreamMixer", StringBuilderCache.release(sb));
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
